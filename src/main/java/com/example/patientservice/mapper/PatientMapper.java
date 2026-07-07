package com.example.patientservice.mapper;

import com.example.patientservice.dto.PatientRequestDTO;
import com.example.patientservice.dto.PatientResponseDTO;
import com.example.patientservice.model.Patient;

import java.time.LocalDate;
import java.util.UUID;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient patient)
    {
        PatientResponseDTO patientDTO = new PatientResponseDTO();
        System.out.println(patient.getId());
        patientDTO.setId(patient.getId().toString());
        patientDTO.setAddress(patient.getAddress().toString());
        patientDTO.setEmail(patient.getEmail().toString());
        patientDTO.setName(patient.getName().toString());
        patientDTO.setDateofBirth(patient.getDateofbirth().toString());
        return patientDTO;
    }
    public static Patient toPatient(PatientRequestDTO patientRequestDTO)
    {
        Patient patient = new Patient();
                patient.setName(patientRequestDTO.getName());
                patient.setEmail(patientRequestDTO.getEmail());
                patient.setAddress(patientRequestDTO.getAddress());
                patient.setDateofbirth(LocalDate.parse(patientRequestDTO.getDateofBirth()));
                patient.setRegisterDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
        return patient;
    }
}
