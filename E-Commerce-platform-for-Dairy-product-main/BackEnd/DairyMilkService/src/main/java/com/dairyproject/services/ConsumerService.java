package com.dairyproject.services;

import java.io.UnsupportedEncodingException;
import java.util.List;
import com.dairyproject.dto.ChangePassword;
import com.dairyproject.dto.Login;
import com.dairyproject.entities.ConsumerDetails;
import com.dairyproject.exceptions.*;

public interface ConsumerService {
	ConsumerDetails registerNewConsumer(ConsumerDetails consumerDetails)
			throws EmailAddressFoundException, UsernameFoundException, PhoneNumberFoundException;

	ConsumerDetails getConsumerDetailsByEmailAndPassword(String emailId, String password)
			throws UnsupportedEncodingException, ConsumerNotFoundException;

	ConsumerDetails getConsumerDetailsByUsernameAndPassword(String username, String password);

	ConsumerDetails getConsumerDetailsByPhoneNumber(String phoneNumber, String password);

	ConsumerDetails getConsumerDetailsByEmailId(String emailId);

	ConsumerDetails getConsumerDetailsByUsername(String username);

	ConsumerDetails getConsumerDetailsByPhoneNumber(String phoneNumber);

	String deleteConsumerDetailsByEmailId(Login login) throws UnsupportedEncodingException;

	String deleteConsumerDetailsByConsumerId(Integer consumerId);

	List<ConsumerDetails> getAllConsumerList();

	List<ConsumerDetails> getConsumerDetailsByFirstName(String firstName);

	List<ConsumerDetails> getConsumerListByPincode(String pincode);

	List<ConsumerDetails> getConsumerListByDistrict(String district);

	List<ConsumerDetails> getConsumerListByTown(String town);

	List<ConsumerDetails> getConsumerByAid(Integer aid);

	ConsumerDetails updateConsumerDetails(ConsumerDetails consumerDetails) throws UnsupportedEncodingException;

	String changeConsumerPassword(ChangePassword changePassword)
			throws UnsupportedEncodingException, IncorrectPasswordException, UnmatchedPasswordException;
}
