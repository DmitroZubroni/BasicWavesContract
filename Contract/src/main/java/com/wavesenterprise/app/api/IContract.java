package com.wavesenterprise.app.api;

import com.wavesenterprise.sdk.contract.api.annotation.ContractAction;
import com.wavesenterprise.sdk.contract.api.annotation.ContractInit;

public interface IContract {

    @ContractInit
    void init();

    @ContractAction
    void createUser(String userAddress, String name, String homeAddress, String jobTitle);

    @ContractAction
    void setWorkerInfo(String name, String homeAddress, String jobTitle);

    @ContractAction
    void postMessage(String messageText);

    class Keys {
        public static final String USER_MAPPING = "USER_MAPPING";
        public static final String MESSAGE_MAPPING = "MESSAGE_MAPPING"; // Хранит сами сообщения
        public static final String MESSAGE_COUNT = "MESSAGE_COUNT";     // Хранит кол-во сообщений
        public static final String ADMIN_ROLE = "ADMIN";
        public static final String USER_ROLE = "USER";
    }
}