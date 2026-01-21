package com.leads.clientregistrationopenarchitecture.repository;

import com.leads.clientregistrationopenarchitecture.dto.request.AccountRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.ClientDetailsResponse;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.Types;

@Repository
public class AccountRepository {

    private final JdbcTemplate jdbcTemplate;

    public AccountRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ClientDetailsResponse saveAccount(AccountRequest request, String recordUserId) {

        return jdbcTemplate.execute((ConnectionCallback<ClientDetailsResponse>) connection -> {

            CallableStatement cs = connection.prepareCall(
                    "{ call pkg_mreg_ac_rafi.save_account(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) }"
            );

            // -------- IN parameters --------
            cs.setLong(1, request.getOfficeId());
            cs.setLong(2, request.getClientAccountSerialNo());
            cs.setString(3, request.getAccountNumber());
            cs.setLong(4, request.getClientId());
            cs.setString(5, request.getAccountTitle());
            cs.setDate(6, Date.valueOf(request.getAccountOpeningDate()));
            cs.setDate(7, Date.valueOf(request.getAccountEffectiveDate()));
            cs.setDate(8, Date.valueOf(request.getAccountExpiryDate()));
            cs.setBigDecimal(9, request.getLimitAmount());
            cs.setString(10, request.getEntityId());
            cs.setString(11, recordUserId);

            // -------- OUT parameters --------
            cs.registerOutParameter(12, Types.VARCHAR);
            cs.registerOutParameter(13, Types.VARCHAR);

            cs.execute();

            return new ClientDetailsResponse(
                    request.getClientId(),
                    cs.getString(13), // message
                    cs.getString(12)  // status
            );
        });
    }
}

