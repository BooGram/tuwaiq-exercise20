package com.example.tuwaiqexercise20.Service;

import com.example.tuwaiqexercise20.Api.ApiException;
import com.example.tuwaiqexercise20.Model.Address;
import com.example.tuwaiqexercise20.Model.Teacher;
import com.example.tuwaiqexercise20.Repository.AddressRepository;
import com.example.tuwaiqexercise20.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public void addAddress(Integer teacherId, Address address) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        if (addressRepository.findAddressById(teacherId) != null) {
            throw new ApiException("Teacher already has an address");
        }

        address.setTeacher(teacher);
        addressRepository.save(address);
    }

    public void updateAddress(Integer teacherId, Address address) {
        Address oldAddress = addressRepository.findAddressById(teacherId);

        if (oldAddress == null) {
            throw new ApiException("Address not found");
        }

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        oldAddress.setArea(address.getArea());
        oldAddress.setStreet(address.getStreet());
        oldAddress.setBuildingNumber(address.getBuildingNumber());
        oldAddress.setTeacher(teacher);

        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer teacherId) {
        Address address = addressRepository.findAddressById(teacherId);

        if (address == null) {
            throw new ApiException("Address not found");
        }

        addressRepository.delete(address);
    }
}
