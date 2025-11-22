import java.util.*;
public class FCScheduler {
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
    public static Map<String, Double> calculateFCFS(List<Process> processes, int processCounter) {
        double totalWT = 0;
        double totalTAT = 0;
        double currentTime = 0;
        for (Process process : processes) {
            if (currentTime < process.arrivalTime) {
                currentTime = process.arrivalTime; // CPU idle until process arrives
            }
            double waitingTime = currentTime - process.arrivalTime;
            totalWT += waitingTime;
            currentTime += process.burstTime; // Process finishes
            double turnaroundTime = currentTime - process.arrivalTime;
            totalTAT += turnaroundTime;
        }
        Map<String, Double> results = new HashMap<>();
        results.put("TotalWT", totalWT);
        results.put("AverageWT", totalWT / processCounter);
        results.put("TotalTAT", totalTAT);
        results.put("AverageTAT", totalTAT / processCounter);
        return results;
    }
}