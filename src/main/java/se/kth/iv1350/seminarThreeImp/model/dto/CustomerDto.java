/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package se.kth.iv1350.seminarThreeImp.model.dto;
import se.kth.iv1350.seminarThreeImp.model.Customer;
import se.kth.iv1350.seminarThreeImp.util.StringRepresentationUtil;

/**
 * A Data Transfer Object (DTO) that provides read-only access to 
 * customer information. 
 * <p>
 * This class is used to safely transfer 
 * customer data between different layers of the application 
 * without exposing the internal state of the domain model..
 * </p>
 */
public class CustomerDto {
    private final String phoneNo;
    private final String email;
    private final String name;
    private final BikeDto bikeDto;
    
   /**
    * Creates a instance of {@code CustomerDto}.
    * @param customer is the {@link Customer} which the CustomerDto is based on. 
   */
   public CustomerDto(Customer customer ) {
        this.phoneNo = customer.getPhoneNo();
        this.email = customer.getEmail();
        this.name = customer.getName();
        this.bikeDto = new BikeDto(customer.getBike());
   }

   public String getName(){
       return this.name;
   }
   public String getEmail(){
       return this.email;
   }
   public String getPhoneNo(){
       return this.phoneNo;
   }
   public BikeDto getBikeDto() {
       return this.bikeDto;
   }
    
    /**
     * Returns a string representation of this {@code CustomerDto}. 
     * @return A string representation of this dto.
     */
    @Override
    public String toString() {
        return StringRepresentationUtil.customerToString(this);
    }



}
