package com.dairyproject.services;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Set;

import com.dairyproject.dto.ChangePassword;
import com.dairyproject.dto.Login;
import com.dairyproject.dto.SellerDTO;
import com.dairyproject.dto.SellerProducts;
import com.dairyproject.entities.ProductDetails;
import com.dairyproject.entities.SellerDetails;
import com.dairyproject.exceptions.*;

public interface SellerService {
    SellerDetails registerNewSeller(SellerDetails sellerDetails) 
            throws EmailAddressFoundException, UsernameFoundException, PhoneNumberFoundException;

    SellerDetails getSellerDetailsByEmailAndPassword(String emailId, String password) 
            throws UnsupportedEncodingException;

    SellerDetails getSellerDetailsByUsernameAndPassword(String username, String password);

    SellerDetails getSellerDetailsByPhoneNumberAndPassword(String phoneNumber, String password);

    SellerDetails getSellerDetailsByEmailId(String emailId);

    SellerDetails getSellerDetailsByUsername(String username);

    SellerDetails getSellerDetailsByPhoneNumer(String phoneNumber);

    String deleteSellerDetailsByEmailId(Login login) throws UnsupportedEncodingException;

    String deleteSellerDetailsBySellerId(int sellerId);
    
    
    List<SellerDetails> getAllSellerList();

    List<SellerDetails> getSellerDetailsByFirstName(String firstName);

    List<SellerDetails> getSellerListByPincode(String pincode);

    List<SellerDetails> getSellerListByDistrict(String district);

    List<SellerDetails> getSellerListByTown(String town);

    Set<SellerDetails> getSellerListByLocality(String emailId);

    Set<SellerDTO> getSellersByProductAndLocality(String emailId, String productName);

    SellerDetails updateSellerDetails(SellerDetails sellerDetails);

    String changeSellerPassword(ChangePassword changePassword) throws UnsupportedEncodingException, IncorrectPasswordException, UnmatchedPasswordException;

    Set<ProductDetails> addProducts(SellerProducts sellerProducts)throws ProductNotFoundException, SellerNotFoundException;

    Set<ProductDetails> getSellerAllProductDetails(String emailId)throws SellerNotFoundException;

    List<SellerDetails> getSellersByProductName(String name);

    String removeProductFromList(String emailId, Integer pid) throws ProductNotFoundException;

	int deleteSellerDetailsByEmailIdOnly(String emailId);
}
