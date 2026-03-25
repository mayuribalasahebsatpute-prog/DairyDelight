package com.dairyproject.services;

import java.util.List;
import com.dairyproject.dto.QueryMessage;
import com.dairyproject.entities.ConsumerQuery;
import com.dairyproject.entities.SellerQuery;

public interface QueryService {
	String insertNewConsumerQuery(QueryMessage consumerQuery);

	List<ConsumerQuery> getAllConsumerQueries();

	List<ConsumerQuery> getConsumerQueriesByDateTime(String dateTime);

	List<ConsumerQuery> getConsumerQueriesByConsumerEmailId(String emailId);

	String insertNewSellerQuery(QueryMessage sellerQuery);

	List<SellerQuery> getAllSellerQueries();

	List<SellerQuery> getSellerQueriesByDateTime(String dateTime);

	List<SellerQuery> getSellerQueriesBySellerEmailId(String emailId);
}
