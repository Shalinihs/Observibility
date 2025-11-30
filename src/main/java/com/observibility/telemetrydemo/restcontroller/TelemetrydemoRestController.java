package com.observibility.telemetrydemo.restcontroller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TelemetrydemoRestController {

//    Simulated Error

    @GetMapping("/departments/error")
    public ResponseEntity<String> errorDemo() {
        throw new RuntimeException("Simulated error");
    }

//    Slow Response / Latency
@GetMapping("/departments/slow")
public ResponseEntity<String> slowDemo() throws InterruptedException {
    Thread.sleep(2000); // 2 sec delay
    return ResponseEntity.ok("Delayed response");
}
//    System-Level Trace Tests (Pixie/eBPF)

    @GetMapping("/cpu")
    public String cpuSpikeDemo() {
        for(long i=0;i<1_000_000_000L;i++) Math.sqrt(i);
        return "CPU spike done";
    }
//    Network Latency
//kubectl delete pod <department-pod-name> -n dev


//    Resource Exhaustion
//kubectl run stress --image=busybox -n dev -- sh -c "while true; do dd if=/dev/zero of=/dev/null; done"

}
