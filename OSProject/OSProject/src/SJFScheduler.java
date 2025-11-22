import java.util.*;

public class SJFScheduler {

    public static class Process {
        String name;
        double burstTime;
        double arrivalTime;
        public Process(String name, double burstTime, double arrivalTime) {
            this.name = name;
            this.burstTime = burstTime;
            this.arrivalTime = arrivalTime;
        }
    }
    public static Map<String, Double> calculateSJF(List<Process> processes, int processCounter) {
        double totalWT = 0;
        double totalTAT = 0;
        double currentTime = 0;
        List<Process> readyQueue = new ArrayList<>();
        // Sort processes by arrival time (initial order)
        processes.sort(Comparator.comparingDouble(p -> p.arrivalTime));
        while (!processes.isEmpty() || !readyQueue.isEmpty()) {
            // Move processes that have arrived to the ready queue
            while (!processes.isEmpty() && processes.get(0).arrivalTime <= currentTime) {
                readyQueue.add(processes.remove(0));
            }
            // If there are processes in the ready queue, pick the one with the shortest burst time
            if (!readyQueue.isEmpty()) {
                // Sort readyQueue by burst time (shortest burst time first)
                readyQueue.sort(Comparator.comparingDouble(p -> p.burstTime));
                Process currentProcess = readyQueue.remove(0);
                double waitingTime = currentTime - currentProcess.arrivalTime;
                totalWT += waitingTime;
                currentTime += currentProcess.burstTime; // Process finishes
                double turnaroundTime = currentTime - currentProcess.arrivalTime;
                totalTAT += turnaroundTime;
            } else {
                // If no processes are ready to execute, advance time
                currentTime = processes.get(0).arrivalTime;
            }
        }
        Map<String, Double> results = new HashMap<>();
        results.put("TotalWT", totalWT);
        results.put("AverageWT", totalWT / processCounter);
        results.put("TotalTAT", totalTAT);
        results.put("AverageTAT", totalTAT / processCounter);
        return results;
    }}
