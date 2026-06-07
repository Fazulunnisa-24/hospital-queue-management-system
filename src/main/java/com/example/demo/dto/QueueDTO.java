package com.example.demo.dto;

public class QueueDTO {

    private Long queueId;
    private Integer tokenNumber;
    private String patientName;
    private String doctorName;
    private String status;
    private String priorityLevel;

    public QueueDTO() {
    }

    public QueueDTO(
            Long queueId,
            Integer tokenNumber,
            String patientName,
            String doctorName,
            String status,
            String priorityLevel) {

        this.queueId = queueId;
        this.tokenNumber = tokenNumber;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.status = status;
        this.priorityLevel = priorityLevel;
    }

    public Long getQueueId() {
        return queueId;
    }

    public Integer getTokenNumber() {
        return tokenNumber;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getStatus() {
        return status;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }
}