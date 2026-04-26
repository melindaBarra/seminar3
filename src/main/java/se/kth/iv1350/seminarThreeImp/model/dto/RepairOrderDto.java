/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package se.kth.iv1350.seminarThreeImp.model.dto;
import se.kth.iv1350.seminarThreeImp.model.RepairOrder;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import se.kth.iv1350.seminarThreeImp.model.RepairOrderState;
import se.kth.iv1350.seminarThreeImp.model.RepairTask;
import se.kth.iv1350.seminarThreeImp.util.StringRepresentationUtil;

/**
 * A Data Transfer Object (DTO) that provides read-only access to 
 * {@link RepairOrder} information. 
 * <p>
 * This class is used to safely transfer 
 * repair order data between different layers of the application 
 * without exposing the internal state of the domain model..
 * </p>
 */

public class RepairOrderDto {
    private final Integer orderID;
    private final String problemDescription;
    private final CustomerDto customerDto;
    private final LocalDate date;
    private final LocalDate estimatedCompletionDate;
    private final RepairOrderState state;
    private final double totalCost;
    private final String diagnosticReport;
    private final List<RepairTaskDto> repairTasks;

    /**
     * Creates a new {@code RepairOrderDto} that represents the given {@code RepairOrder}.
     * <p>
     * Before the customer accepts this order, only some order information is initialized.
     * This includes information about the order's ID, problem description, state, date,
     * {@code ustomerDto} and {@code BikeDto}.
     * After acceptance, this DTO also includes the order's diagnostic report, proposed repair tasks and the
     * estimated completion date.
     * </p>
     *
     * @param repairOrder the repair order to create a DTO from. Must not be {@code null}.
     */
    public RepairOrderDto(RepairOrder repairOrder) {
        this.orderID = repairOrder.getOrderId();
        this.problemDescription = repairOrder.getProblemDescription();
        this.state = repairOrder.getState();
        this.date = repairOrder.getDate();
        this.customerDto = new CustomerDto(repairOrder.getCustomer());

        this.diagnosticReport = repairOrder.getDiagnosticReport();
        this.estimatedCompletionDate = repairOrder.getEstimatedCompletionDate();
        this.repairTasks = createRepairTaskDtos(repairOrder);
        this.totalCost = repairOrder.getTotalCost();
    }

    /**
     * Converts the list of {@code RepairTask} objects in the given {@code RepairOrder}
     * into a list of {@code RepairTaskDto} objects. 
     * <p>
     * If the repair order has no repair tasks
     * the returned list will be empty.
     * </p>
     *
     * @param repairOrder the repair order containing the domain repair tasks
     * @return a list of {@code RepairTaskDto} representing the repair tasks.
     */
    private List<RepairTaskDto> createRepairTaskDtos(RepairOrder repairOrder) {
        List<RepairTaskDto> taskDtos = new ArrayList<>();

        if (repairOrder.getRepairTasks() != null) {
            for (RepairTask task : repairOrder.getRepairTasks()) {
                taskDtos.add(new RepairTaskDto(task));
            }
        }
        
        return taskDtos;
    }

   public String getProblemDescription(){
       return this.problemDescription;
   }
  
   public Integer getOrderId(){
       return this.orderID;
   }
   
   public CustomerDto getCustomerDto(){
       return this.customerDto;
   }
   
   public LocalDate getDate(){
       return this.date;
   }
   
   public RepairOrderState getState(){
       return this.state;
   }
   
    public String getDiagnosticReport(){
       return this.diagnosticReport;
   }
    
   public double getTotalCost(){
       return this.totalCost;
   }
   
   public LocalDate getEstimatedCompletionDate(){
       return this.estimatedCompletionDate;
   }
   
    public List<RepairTaskDto> getRepairTasks() {
        return this.repairTasks;
    }
    

    /**
     * Returns a string representation of this {@code RepairOrderDto}. 
     * @return A string representation of this dto.
     */
    @Override
    public String toString() {
        return StringRepresentationUtil.repairOrderToString(this);
    }


}