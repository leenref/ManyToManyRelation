package com.example.schoolmangementonetoone.Service;

import com.example.schoolmangementonetoone.ApiResponse.ApiException;
import com.example.schoolmangementonetoone.DTO.AddressDTO;
import com.example.schoolmangementonetoone.Model.Address;
import com.example.schoolmangementonetoone.Model.Teacher;
import com.example.schoolmangementonetoone.Repository.AddressRepository;
import com.example.schoolmangementonetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<Address> findAll(){
        return addressRepository.findAll();
    }
    public void addAddress(AddressDTO addressDTO) {
        Teacher teacher = teacherRepository.findTeacherById(addressDTO.getTeacher_id());
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        Address address = new Address(null, addressDTO.getArea(), addressDTO.getStreet(), addressDTO.getBuilding_number(), teacher
        );
        addressRepository.save(address);
    }

    public void updateAddress(AddressDTO addressDTO) {
        Address address=addressRepository.findAddressById(addressDTO.getTeacher_id());
        if (address == null) {
            throw new ApiException("Address not found");
        }

        address.setArea(addressDTO.getArea());
        address.setBuildingNumber(addressDTO.getBuilding_number());
        address.setStreet(addressDTO.getStreet());


        addressRepository.save(address);
    }

    public void deleteAddress(Integer teacherId) {
        Address address = addressRepository.findAddressById(teacherId);
        if (address == null) {
            throw new ApiException("Address not found");
        }

        addressRepository.delete(address);
    }
}
