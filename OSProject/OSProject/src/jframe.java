import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;
import java.util.List;
import java.util.Map;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Hamdy Mohamed
 */
public class jframe extends JFrame {
    private int processCounter = 0;
    public jframe() {
        initComponents();
    }
    private void initComponents() {

        jScrollPane1 = new JScrollPane();
        table = new JTable();
        jLabel1 = new JLabel();
        addBtn = new JButton();
        removeBtn = new JButton();
        jLabel2 = new JLabel();
        jLabel3 = new JLabel();
        jLabel4 = new JLabel();
        jLabel5 = new JLabel();
        computeBtn = new JButton();
        jComboBox1 = new JComboBox<>();
        jLabel6 = new JLabel();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        table.setAutoCreateRowSorter(false);
        table.setModel(new DefaultTableModel(
                new Object[][]{

                },
                new String[]{
                        "Processes", "Burst Time", "Arrival Time", "Priority", "Ready Queue Arrive Time "
                }
        ));
        table.setFillsViewportHeight(true);
        table.getTableHeader().setReorderingAllowed(false);
        table.setUpdateSelectionOnSort(false);
        table.setVerifyInputWhenFocusTarget(false);
        jScrollPane1.setViewportView(table);
        addBtn.setText("Add");
        addBtn.setMaximumSize(new Dimension(73, 23));
        addBtn.setMinimumSize(new Dimension(73, 23));
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });
        removeBtn.setText("Remove");
        removeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                removeBtnActionPerformed(evt);
            }
        });
        jLabel2.setText(" Waiting Time = ");
        jLabel3.setText(" Average Waiting Time = ");
        jLabel4.setText(" Turnaround Time =  ");
        jLabel5.setText(" Average Turnaround Time =  ");
        computeBtn.setText("Calculate");
        computeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                computeBtnActionPerformed(evt);
            }
        });
        jComboBox1.setModel(new DefaultComboBoxModel<>(new String[]{"FCFS", "SJF", "RR", "PNP"}));
        jComboBox1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jLabel6.setText("CPU Scheduling Algorithms");
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addGap(0, 0, Short.MAX_VALUE)
                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                                .addComponent(jLabel6)
                                                                .addGap(286, 286, 286))
                                                        .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                                .addComponent(addBtn, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(7, 7, 7)
                                                                .addComponent(removeBtn)
                                                                .addContainerGap())))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                   /*     .addComponent( , GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)*/
                                                        .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 727, Short.MAX_VALUE)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                                                        .addComponent(jLabel3, GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel4, GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel5, GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel2, GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel1, GroupLayout.Alignment.LEADING))
                                                                .addGap(0, 0, Short.MAX_VALUE))
                                                        .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                                .addGap(0, 0, Short.MAX_VALUE)
                                                                .addComponent(jComboBox1, GroupLayout.PREFERRED_SIZE, 75, GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(computeBtn)))
                                                .addContainerGap())))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel6)
                                .addGap(8, 8, 8)
                                .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(removeBtn)
                                        .addComponent(addBtn, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                                .addGap(2, 2, 2)
                                .addComponent(jLabel1)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                   /*             .addComponent( , GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)*/
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel4)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jComboBox1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(computeBtn))
                                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        addBtn.getAccessibleContext().setAccessibleDescription("");

        pack();
    }

    public void jComboBox1ActionPerformed(ActionEvent evt) {
    }

    private void computeBtnActionPerformed(ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        int rowCount = model.getRowCount();

        // // Display a Message if there is no proccesses entered (No Rows Added)
        if (rowCount == 0) {
            JOptionPane.showMessageDialog(this, "No processes to schedule.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // Create lists to hold processes for each algorithm
        List<PNPScheduler.Process> processesPNP = new ArrayList<>();
        List<FCScheduler.Process> processesFCFS = new ArrayList<>();
        List<SJFScheduler.Process> processesSJF = new ArrayList<>();
        List<RRScheduler.Process> processesRR = new ArrayList<>(); // For Round Robin

        // Collect inputs from the table for all algorithms
        for (int i = 0; i < rowCount; i++) {
            try {
                String name = model.getValueAt(i, 0).toString();
                String burstTimeStr = model.getValueAt(i, 1).toString().trim();
                String arrivalTimeStr = model.getValueAt(i, 2).toString().trim();
                String priorityStr = model.getValueAt(i, 3).toString().trim();  // for PNP only

                // Check if the values are empty or invalid before parsing
                if (burstTimeStr.isEmpty() || arrivalTimeStr.isEmpty() || priorityStr.isEmpty()) {
                    throw new Exception("Empty value detected");
                }

                double burstTime = Double.parseDouble(burstTimeStr);
                double arrivalTime = Double.parseDouble(arrivalTimeStr);
                int priority = Integer.parseInt(priorityStr);  // For PNP only

                processesPNP.add(new PNPScheduler.Process(name, burstTime, arrivalTime, priority));
                processesFCFS.add(new FCScheduler.Process(name, burstTime, arrivalTime));
                processesSJF.add(new SJFScheduler.Process(name, burstTime, arrivalTime));
                processesRR.add(new RRScheduler.Process(name, burstTime, arrivalTime));

            } catch (Exception e) {
                // Handle invalid input or empty fields
                JOptionPane.showMessageDialog(this, "Invalid input in row " + (i + 1) + ": " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Changing Between Algorithms and using each Algorithm's Class Method to display its calculations
        String selectedAlgorithm = (String) jComboBox1.getSelectedItem();
        switch (selectedAlgorithm) {
            case "FCFS":
                Map<String, Double> resultsFCFS = FCScheduler.calculateFCFS(processesFCFS, processCounter);
                jLabel2.setText(String.format(" Waiting Time = %.2f", resultsFCFS.get("TotalWT")));
                jLabel3.setText(String.format(" Average Waiting Time = %.2f milliseconds", resultsFCFS.get("AverageWT")));
                jLabel4.setText(String.format(" Turnaround Time = %.2f", resultsFCFS.get("TotalTAT")));
                jLabel5.setText(String.format(" Average Turnaround Time = %.2f milliseconds", resultsFCFS.get("AverageTAT")));
                break;
            case "PNP":
                Map<String, Double> resultsPNP = PNPScheduler.handlePNP(processesPNP, processCounter);
                jLabel2.setText(String.format(" Waiting Time = %.2f", resultsPNP.get("TotalWT")));
                jLabel3.setText(String.format(" Average Waiting Time = %.2f milliseconds", resultsPNP.get("AverageWT")));
                jLabel4.setText(String.format(" Turnaround Time = %.2f", resultsPNP.get("TotalTAT")));
                jLabel5.setText(String.format(" Average Turnaround Time = %.2f milliseconds", resultsPNP.get("AverageTAT")));
                break;
            case "SJF":
                Map<String, Double> resultsSJF = SJFScheduler.calculateSJF(processesSJF, processCounter);
                jLabel2.setText(String.format(" Waiting Time = %.2f", resultsSJF.get("TotalWT")));
                jLabel3.setText(String.format(" Average Waiting Time = %.2f milliseconds", resultsSJF.get("AverageWT")));
                jLabel4.setText(String.format(" Turnaround Time = %.2f", resultsSJF.get("TotalTAT")));
                jLabel5.setText(String.format(" Average Turnaround Time = %.2f milliseconds", resultsSJF.get("AverageTAT")));
                break;
            case "RR":
                // // Display a Message for the User to input the time quantum
                String quantumInput = JOptionPane.showInputDialog(this, "Enter Time Quantum:");
                try {
                    double timeQuantum = Double.parseDouble(quantumInput);
                    if (timeQuantum <= 0) {
                        throw new NumberFormatException("Time quantum must be positive.");
                    }
                    Map<String, Double> resultsRR = RRScheduler.calculateRR(processesRR, timeQuantum, processCounter);
                    jLabel2.setText(String.format(" Waiting Time = %.2f", resultsRR.get("TotalWT")));
                    jLabel3.setText(String.format(" Average Waiting Time = %.2f milliseconds", resultsRR.get("AverageWT")));
                    jLabel4.setText(String.format(" Turnaround Time = %.2f", resultsRR.get("TotalTAT")));
                    jLabel5.setText(String.format(" Average Turnaround Time = %.2f milliseconds", resultsRR.get("AverageTAT")));
             // Display a Message if the time quantum input is invalid
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid Time Quantum: " + e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + selectedAlgorithm);
        }
    }

    private void addBtnActionPerformed(ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        processCounter++;
        String processName = "P" + processCounter;
        model.addRow(new Object[]{processName, " ", "0", " ", " "});
    }

    private void removeBtnActionPerformed(ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length > 0) {
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                model.removeRow(selectedRows[i]);
            }
            updateProcessNames();
        }
    }

    // Variables declaration
    JButton addBtn;
    JButton computeBtn;
    JComboBox<String> jComboBox1;
    JLabel jLabel1;
    JLabel jLabel2;
    JLabel jLabel3;
    JLabel jLabel4;
    JLabel jLabel5;
    JLabel jLabel6;
    JScrollPane jScrollPane1;
    JButton removeBtn;
    JTable table;
    // End of variables declaration

    // Method to Update the process names after rows are removed and modify the remaining rows and the newly added processes
    private void updateProcessNames() {
        for (int i = 0; i < table.getRowCount(); i++) {
            table.setValueAt("P" + (i + 1), i, 0);
        }
        processCounter = table.getRowCount();
    }
}