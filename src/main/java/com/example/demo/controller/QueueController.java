package com.example.demo.controller;

import com.example.demo.dto.QueueDTO;
import com.example.demo.entity.Queue;
import com.example.demo.repository.DoctorRepository;
import com.example.demo.repository.PatientRepository;
import com.example.demo.repository.QueueRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/queue")
@CrossOrigin("*")
public class QueueController {

    private final QueueRepository queueRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public QueueController(
            QueueRepository queueRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository) {

        this.queueRepository = queueRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @GetMapping
    public List<Queue> getAllQueue() {

        List<Queue> queues =
                queueRepository.findAllByOrderByTokenNumberAsc();

        queues.sort((q1, q2) -> {

            if ("Emergency".equalsIgnoreCase(q1.getPriorityLevel())
                    && !"Emergency".equalsIgnoreCase(q2.getPriorityLevel())) {
                return -1;
            }

            if (!"Emergency".equalsIgnoreCase(q1.getPriorityLevel())
                    && "Emergency".equalsIgnoreCase(q2.getPriorityLevel())) {
                return 1;
            }

            return q1.getTokenNumber()
                    .compareTo(q2.getTokenNumber());
        });

        return queues;
    }

    @GetMapping("/details")
    public List<QueueDTO> getQueueDetails() {

        return queueRepository.findAll()
                .stream()
                .map(queue -> new QueueDTO(

                        queue.getQueueId(),

                        queue.getTokenNumber(),

                        patientRepository
                                .findById(queue.getPatientId())
                                .orElseThrow()
                                .getPatientName(),

                        doctorRepository
                                .findById(queue.getDoctorId())
                                .orElseThrow()
                                .getDoctorName(),

                        queue.getStatus(),

                        queue.getPriorityLevel()

                ))
                .toList();
    }

    @PostMapping
    public Queue addQueue(@RequestBody Queue queue) {

        Queue lastQueue =
                queueRepository.findTopByOrderByTokenNumberDesc();

        int nextToken = 1;

        if (lastQueue != null) {
            nextToken = lastQueue.getTokenNumber() + 1;
        }

        queue.setTokenNumber(nextToken);

        if (queue.getStatus() == null ||
                queue.getStatus().isEmpty()) {

            queue.setStatus("Waiting");
        }

        if (queue.getPriorityLevel() == null ||
                queue.getPriorityLevel().isEmpty()) {

            queue.setPriorityLevel("Normal");
        }

        return queueRepository.save(queue);
    }

    @PutMapping("/{id}/start")
    public Queue startPatient(@PathVariable Long id) {

        Queue queue =
                queueRepository.findById(id).orElseThrow();

        queue.setStatus("In Progress");

        return queueRepository.save(queue);
    }

    @PutMapping("/{id}/complete")
    public Queue completePatient(@PathVariable Long id) {

        Queue queue =
                queueRepository.findById(id).orElseThrow();

        queue.setStatus("Completed");

        return queueRepository.save(queue);
    }

    @DeleteMapping("/{id}")
    public String deleteQueue(@PathVariable Long id) {

        queueRepository.deleteById(id);

        return "Queue Entry Deleted Successfully";
    }
}