
# Create Simulator
set ns [new Simulator]

# Open Trace and NAM files
set ntrace [open prog1.tr w]
$ns trace-all $ntrace
set namfile [open prog1.nam w]
$ns namtrace-all $namfile

# Create Nodes
set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]

# Label Nodes
$n0 label "TCP Source"
$n2 label "Sink"

# Set Color
$ns color 1 Blue

# Create Duplex Links
$ns duplex-link $n0 $n1 1Mb 10ms DropTail
$ns duplex-link $n1 $n2 1Mb 10ms DropTail

# Set Link Orientation
$ns duplex-link-op $n0 $n1 orient right
$ns duplex-link-op $n1 $n2 orient right

# Set Queue Size
$ns queue-limit $n0 $n1 10
$ns queue-limit $n1 $n2 10

# Create TCP Agent
set tcp0 [new Agent/TCP]
$ns attach-agent $n0 $tcp0

# Create TCP Sink
set sink0 [new Agent/TCPSink]
$ns attach-agent $n2 $sink0

# Connect TCP and Sink
$ns connect $tcp0 $sink0

# Create CBR Traffic
set cbr0 [new Application/Traffic/CBR]
$cbr0 set packetSize_ 100
$cbr0 set rate_ 1Mb
$cbr0 set random_ false
$cbr0 attach-agent $tcp0

$tcp0 set class_ 1

# Finish Procedure
proc Finish {} {
    global ns ntrace namfile
    $ns flush-trace
    close $ntrace
    close $namfile
    exec nam prog1.nam &
    exit 0
}

# Schedule Events
$ns at 0.0 "$cbr0 start"
$ns at 5.0 "Finish"

# Run Simulation
$ns run

# AWK Code for Packet Drop Count
# Save the following lines separately as prog1.awk:
# BEGIN { count=0 }
# { if ($1=="d" && $3=="0") count++ }
# END { printf("Total packets dropped: %d\n",count) }
