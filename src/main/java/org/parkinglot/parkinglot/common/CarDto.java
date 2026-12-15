package org.parkinglot.parkinglot.common;

public class CarDto {
    Long id;
    String licensePlate;
    String parkingSpot;
    String ownerName;
    boolean hasPhoto;

    public CarDto(Long id, String licensePlate, String parkingSpot, String ownerName,  boolean hasPhoto) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.parkingSpot = parkingSpot;
        this.ownerName = ownerName;
        this.hasPhoto = hasPhoto;
    }

    public Long getId() {
        return id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getParkingSpot() {
        return parkingSpot;
    }

    public String getOwnerName() {
        return ownerName;
    }
    public boolean isHasPhoto() {
        return hasPhoto;
    }
}
