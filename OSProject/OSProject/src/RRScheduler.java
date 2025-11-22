import java.util.*;

public class RRScheduler {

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

    public static Map<String, Double> calculateRR(List<Process> processes, double timeQuantum, int processCounter) {
        double totalWT = 0;
        double totalTAT = 0;
        double currentTime = 0;

        Queue<Process> readyQueue = new LinkedList<>();
        Map<String, Double> remainingBurstTime = new HashMap<>();

        // Initialize remaining burst time for each process
        for (Process process : processes) {
            remainingBurstTime.put(process.name, process.burstTime);
        }

        // Sort processes by arrival time
        processes.sort(Comparator.comparingDouble(p -> p.arrivalTime));

        while (!processes.isEmpty() || !readyQueue.isEmpty()) {
            // Move processes that have arrived to the ready queue
            while (!processes.isEmpty() && processes.get(0).arrivalTime <= currentTime) {
                readyQueue.add(processes.remove(0));
            }

            if (!readyQueue.isEmpty()) {
                Process currentProcess = readyQueue.poll();
                double burstTimeLeft = remainingBurstTime.get(currentProcess.name);
                double executionTime = Math.min(timeQuantum, burstTimeLeft);

                // Update current time
                currentTime += executionTime;
                remainingBurstTime.put(currentProcess.name, burstTimeLeft - executionTime);

                // Add processes arriving during the execution to the ready queue
                while (!processes.isEmpty() && processes.get(0).arrivalTime <= currentTime) {
                    readyQueue.add(processes.remove(0));
                }

                if (remainingBurstTime.get(currentProcess.name) > 0) {
                    // If the process is not finished, re-add it to the queue
                    readyQueue.add(currentProcess);
                } else {
                    // Process finished
                    double turnaroundTime = currentTime - currentProcess.arrivalTime;
                    totalTAT += turnaroundTime;
                    double waitingTime = turnaroundTime - currentProcess.burstTime;
                    totalWT += waitingTime;
                }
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
    }
}