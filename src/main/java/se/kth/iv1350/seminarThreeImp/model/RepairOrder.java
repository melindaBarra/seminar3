/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package se.kth.iv1350.seminarThreeImp.model;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.security.SecureRandom;


/**
 * Represents a repair order created when a {@link Customer} reports a problem.
 * 
 * The order contains customer and bike information, the reported problem,
 * a diagnostic report and the list of repair tasks. It progresses through
 * different {@link RepairOrderState} values until the repair is completed.
 * 
 * {@code STANDARD_COMPLETION} defines the default number of days needed to
 * complete a repair, and {@code MAX_ORDER_ID_VALUE} is used when generating
 * random order IDs.
 */
public class RepairOrder {
    private static final int STANDARD_COMPLETION = 5;
    private static final int MAX_ORDER_ID_VALUE = 1000;
    private final SecureRandom idGenerator = new SecureRandom();
    private final Integer orderId;
    private final String problemDescription;
    private String diagnosticReport;
    private final Customer customer;
    private final LocalDate date;
    private LocalDate estimatedCompletionDate;
    private RepairOrderState state;
    private double totalCost;
    private final List<RepairTask> repairTasks = new ArrayList<>();
    
    /**
     * Creates an instance of {@code RepairOrder}.
     * <p>
     * This constructor saves the date when the order was created
     * assigns a unique order ID and sets the order state to
     * {@code NEWLY_CREATED}.
     * </p>
     * @param problemDescription  a description of the bike's problems (provided by the customer).
     * @param customer the {@code Customer} who requested the repair.
    */
    public RepairOrder(String problemDescription, Customer customer) {
        this.problemDescription = problemDescription;
        this.customer = customer;
        this.date = LocalDate.now();
        this.orderId = generateOrderId();
        this.state = RepairOrderState.NEWLY_CREATED;
        this.totalCost = 0;
    }

    /**
     * Adds a single instance of {@link RepairTask} to this repair order.
     *
     * @param task the repair task to add
     */
    public void addRepairTask(RepairTask task) {
        repairTasks.add(task);
    }
    
    /**
     * Adds all repair tasks given by a technician to this repair order.
     * This method is called after the diagnostic phase when the
     * technician has identified multiple tasks that need to be performed.
     *
     * @param tasks the list of repair tasks to add.
     */
    public void addRepairTasks(List<RepairTask> tasks) {
        repairTasks.addAll(tasks);
    }

    /**
     * Generates a unique identifier for this repair order.
     * The value is randomly generated and used to distinguish
     * this order from all other repair orders in the system.
     *
     * @return a randomly generated order ID
     */
    private Integer generateOrderId() {
        return idGenerator.nextInt(MAX_ORDER_ID_VALUE);
    }
    

    
    
    public Integer getOrderId() {
        return this.orderId;
    }
    
    public String getProblemDescription() {
        return this.problemDescription;
    }
    
    public Customer getCustomer() {
        return this.customer;
    }
    
    public RepairOrderState getState() {
        return this.state;
    }
        
    public double getTotalCost() {
        return this.totalCost;
    }
        
    public LocalDate getEstimatedCompletionDate() {
        return this.estimatedCompletionDate;
    }
    
    public LocalDate getDate() {
        return this.date;
    }
    
    public String getDiagnosticReport() {
        return this.diagnosticReport;
    }
    
    public List<RepairTask> getRepairTasks() {
        return this.repairTasks;
    }
    
    public int getStandardCompletion() {
        return this.STANDARD_COMPLETION;
    }

    
    /**
     * Updates this {@code RepairOrder} after the diagnostic phase has been completed.
     * <p>
     * The repair order is updated by adding repair tasks, attaching the
     * provided diagnostic report and changing the order's state to
     * {@code READY_FOR_APPROVAL}.
     * </p>
     *
     * @param tasks the list of repair tasks identified during the diagnostic.
     * @param diagnosticReport the diagnostic report created by the technician.
     */
   public void updateRepairOrderAfterDiagnosis(List<RepairTask> tasks, String diagnosticReport) {
        addRepairTasks(tasks);
        this.diagnosticReport = diagnosticReport;
        this.state = RepairOrderState.READY_FOR_APPROVAL;
        this.totalCost = calculateTotalCost();
    }
   
   /**
    * Updates this repair order after the customer has accepted the repair.
    * The order state is set to {@code ACCEPTED} and an estimated completion
    * date is calculated based on the standard number of days needed for a repair.
    */
   public void updateAfterAcceptance() {
       this.state = RepairOrderState.ACCEPTED;
       estimateCompletionDate();
   }
   


    /**
      * Calculates and sets the estimated completion date for this repair order.
      * The date is based on the date when the repair was accepted and the
      * standard number of days needed for a repair
      * defined by {@code STANDARD_COMPLETION}.
      */
    private void estimateCompletionDate() {
        LocalDate dateOfAcceptance = LocalDate.now();
        this.estimatedCompletionDate = dateOfAcceptance.plusDays(STANDARD_COMPLETION);
    }
    
    /**
     * Calculates the total cost of every individual {@code RepairTask} associated with
     * this {@code RepairOrder}.
     *
     * @return the total cost.
     */
    private double calculateTotalCost() {
        double total = 0;
        
        for(RepairTask task : repairTasks ) {
            total += task.getCost();
        }

        return total;
    }
       
}
