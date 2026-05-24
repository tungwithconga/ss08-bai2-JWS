package re.bai2_ss8.dto;

import jakarta.validation.constraints.NotBlank;

public class BookingRequestDTO {

    @NotBlank(message = "Flight number cannot be blank")
    private String flightNumber;

    @NotBlank(message = "Passenger name cannot be blank")
    private String passengerName;

    public BookingRequestDTO() {
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }
}
