package com.jspiders.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "auditorium")
public class AuditoriumEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long auditoriumId;

    @Column(name = "audi_name")
    private String name;

    @Column(name = "seat_rows")
    private Integer seatRows;

    @Column(name = "seat_cols")
    private Integer seatCols;

    public long getAuditoriumId() {
        return auditoriumId;
    }

    public void setAuditoriumId(long auditoriumId) {
        this.auditoriumId = auditoriumId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSeatRows() {
        return seatRows;
    }

    public void setSeatRows(Integer seatRows) {
        this.seatRows = seatRows;
    }

    public Integer getSeatCols() {
        return seatCols;
    }

    public void setSeatCols(Integer seatCols) {
        this.seatCols = seatCols;
    }
}
