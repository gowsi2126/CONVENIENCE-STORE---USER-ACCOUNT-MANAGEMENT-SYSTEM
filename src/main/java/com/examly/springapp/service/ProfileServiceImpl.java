package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile saveProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    @Override
    public Profile getProfileById(Long id) {
        Optional<Profile> opt = profileRepo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public Profile updateProfile(Long id, Profile profile) {
        Optional<Profile> opt = profileRepo.findById(id);
        if (opt.isEmpty()) {
            return null;
        }
        Profile existing = opt.get();
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setAddress(profile.getAddress());
        existing.setDob(profile.getDob());
        existing.setGender(profile.getGender());
        existing.setUser(profile.getUser());
        return profileRepo.save(existing);
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepo.deleteById(id);
    }

    @Override
    public List<Profile> getProfilesByFirstName(String firstName) {
        return profileRepo.findByFirstName(firstName);
    }

    @Override
    public List<Profile> searchProfiles(String firstName, String address) {
        return profileRepo.findByFirstNameAndAddress(firstName, address);
    }
}
