import java.util.*;

public class PNPScheduler {

    // Process class to hold process details
    static class Process {
        String name;
        double burstTime;
        double arrivalTime;
        int priority;
        double startTime;
        double completionTime;
        double waitingTime;
        double turnaroundTime;

        // Constructor for a process
        public Process(String name, double burstTime, double arrivalTime, int priority) {
            this.name = name;
            this.burstTime = burstTime;
            this.arrivalTime = arrivalTime;
            this.priority = priority;
        }
    }

    // Method to handle Priority Non-Preemptive scheduling
    public static Map<String, Double> handlePNP(List<Process> processes, int processCounter) {
        // Sort processes by arrival time
        processes.sort(Comparator.comparingDouble(p -> p.arrivalTime));

        double currentTime = 0;
        double totalWaitingTime = 0;
        double totalTurnaroundTime = 0;

        List<Process> readyQueue = new ArrayList<>();

        while (!processes.isEmpty() || !readyQueue.isEmpty()) {
            // Add processes to the ready queue that have arrived by current time
            Iterator<Process> iterator = processes.iterator();
            while (iterator.hasNext()) {
                Process process = iterator.next();
                if (process.arrivalTime <= currentTime) {
                    readyQueue.add(process);
                    iterator.remove();
                }
            }

            if (!readyQueue.isEmpty()) {
                // Sort ready queue by priority (lower value = higher priority)
                readyQueue.sort(Comparator.comparingInt(p -> p.priority));

                // Select the highest-priority process
                Process selectedProcess = readyQueue.remove(0);
                selectedProcess.startTime = currentTime;
                selectedProcess.waitingTime = currentTime - selectedProcess.arrivalTime;
                currentTime += selectedProcess.burstTime;
                selectedProcess.completionTime = currentTime;
                selectedProcess.turnaroundTime = selectedProcess.completionTime - selectedProcess.arrivalTime;

                totalWaitingTime += selectedProcess.waitingTime;
                totalTurnaroundTime += selectedProcess.turnaroundTime;

            } else {
                // If no process is ready, increment time
                currentTime++;
            }
        }

        // Calculate average metrics
        Map<String, Double> results = new HashMap<>();
        results.put("TotalWT", totalWaitingTime);
        results.put("AverageWT", totalWaitingTime / processCounter);
        results.put("TotalTAT", totalTurnaroundTime);
        results.put("AverageTAT", totalTurnaroundTime / processCounter);
        return results;
    }
}
