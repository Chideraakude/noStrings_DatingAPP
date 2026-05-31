package africa.semicolon.noStrings.semicolon.services;

import africa.semicolon.noStrings.semicolon.data.enums.Gender;
import africa.semicolon.noStrings.semicolon.data.repositories.SeekerRepository;
import africa.semicolon.noStrings.semicolon.data.repositories.SeekerRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class OnboardingServicesImplTest {
    private OnboardingServices onboardingServices;
    private SeekerRepository seekerRepository;


    @BeforeEach
    public void setUp(){
        seekerRepository = new SeekerRepositoryImpl();
        onboardingServices = new OnboardingServicesImpl();
        SeekerRepositoryImpl.getInstance().deleteAll();
    }

    @Test
    public void registerSeeker_seekerRepositoryIsOneTest(){
        onboardingServices.registerUser("firstName", "lastName","email","password", Gender.MALE, LocalDate.now());
        asserEquals(1, SeekerRepositoryImpl.getInstance().count());
    }

}