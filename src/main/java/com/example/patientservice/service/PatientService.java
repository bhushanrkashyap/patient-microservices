package com.example.patientservice.service;

import com.example.patientservice.Exception.EmailAlreadyExistsException;
import com.example.patientservice.Exception.PatientNotFoundException;
import com.example.patientservice.dto.PatientRequestDTO;
import com.example.patientservice.dto.PatientResponseDTO;
import com.example.patientservice.mapper.PatientMapper;
import com.example.patientservice.model.Patient;
import com.example.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private PatientRepository repo;

    public PatientService(PatientRepository repo) {
        this.repo = repo;
    }

    public List<PatientResponseDTO> getPatients()
    {
        List<Patient> patients = repo.findAll();

        return patients.stream()
                .map(patient -> PatientMapper.toDTO(patient)).toList();

    }

    public PatientResponseDTO createPatient(PatientRequestDTO requestDTO)
    {
        if(repo.existsByEmail(requestDTO.getEmail()))
        {
            throw new EmailAlreadyExistsException("A patient with this email already exists " + requestDTO.getEmail());
        }
        Patient newPatient = repo.save(PatientMapper.toPatient(requestDTO));
        return PatientMapper.toDTO(newPatient);

    }

    public PatientResponseDTO updatePatient(UUID id , PatientRequestDTO requestDTO)
    {
        Patient patient = repo.findById(id)
                .orElseThrow(() ->
                        new PatientNotFoundException(
                                "Patient not found with ID: " + id
                        ));
        if (repo.existsByEmailAndIdNot(requestDTO.getEmail() , id))
        {
            throw new EmailAlreadyExistsException(
                    "A patient with this mail id already exists" + id
            );
        }
        patient.setName(requestDTO.getName());
        patient.setAddress(requestDTO.getAddress());
        patient.setEmail(requestDTO.getEmail());
        patient.setDateofbirth(LocalDate.parse(requestDTO.getDateofBirth()));
        patient.setRegisterDate(LocalDate.parse(requestDTO.getRegisteredDate()));

        Patient updatedPatient = repo.save(patient);
        return PatientMapper.toDTO(updatedPatient);
    }

    public void deletePatient(UUID id)
    {
        repo.deleteById(id);

    }

}
