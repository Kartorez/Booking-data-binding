package com.example.booking_binding;
import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.example.booking_binding.BR;

import java.time.LocalDate;
import java.util.Objects;

public class Booking extends BaseObservable {
    @Bindable
    private LocalDate checkInDate;
    @Bindable
    private String firstGuestName;
    @Bindable
    private String firstGuestSurname;
    @Bindable
    private String roomType = "Одномісний";
    @Bindable
    private String secondGuestName;
    @Bindable
    private String secondGuestSurname;

    public LocalDate getCheckInDate() {
        return checkInDate;
    }


    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
        notifyPropertyChanged(BR.checkInDate);
    }

    public String getFirstGuestName() {
        return firstGuestName;
    }

    public void setFirstGuestName(String firstGuestName) {
        this.firstGuestName = firstGuestName;
        notifyPropertyChanged(BR.firstGuestName);

    }

    public String getFirstGuestSurname() {
        return firstGuestSurname;
    }

    public void setFirstGuestSurname(String firstGuestSurname) {
        this.firstGuestSurname = firstGuestSurname;
        notifyPropertyChanged(BR.firstGuestSurname);
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
        notifyPropertyChanged(BR.roomType);

    }

    public String getSecondGuestName() {
        return secondGuestName;
    }

    public void setSecondGuestName(String secondGuestName) {
        this.secondGuestName = secondGuestName;
        notifyPropertyChanged(BR.secondGuestName);
    }

    public String getSecondGuestSurname() {
        return secondGuestSurname;
    }

    public void setSecondGuestSurname(String secondGuestSurname) {
        this.secondGuestSurname = secondGuestSurname;
        notifyPropertyChanged(BR.secondGuestSurname);
    }
    public Booking(LocalDate checkInDate, String firstGuestName, String firstGuestSurname, String roomType, String secondGuestName, String secondGuestSurname) {
        this.checkInDate = checkInDate;
        this.firstGuestName = firstGuestName;
        this.firstGuestSurname = firstGuestSurname;
        this.roomType = roomType;
        this.secondGuestName = secondGuestName;
        this.secondGuestSurname = secondGuestSurname;
    }

    public Booking() {
    }

    @Override
    public String toString() {
        return "Booking{" +
                "checkInDate=" + checkInDate +
                ", firstGuestFirstName='" + firstGuestName + '\'' +
                ", firstGuestLastName='" + firstGuestSurname + '\'' +
                ", roomType='" + roomType + '\'' +
                ", secondGuestFirstName='" + secondGuestName + '\'' +
                ", secondGuestLastName='" + secondGuestSurname + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return Objects.equals(checkInDate, booking.checkInDate) && Objects.equals(firstGuestName, booking.firstGuestName) && Objects.equals(firstGuestSurname, booking.firstGuestSurname) && Objects.equals(roomType, booking.roomType) && Objects.equals(secondGuestName, booking.secondGuestName) && Objects.equals(secondGuestSurname, booking.secondGuestSurname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(checkInDate, firstGuestName, firstGuestSurname, roomType, secondGuestName, secondGuestSurname);
    }
}
