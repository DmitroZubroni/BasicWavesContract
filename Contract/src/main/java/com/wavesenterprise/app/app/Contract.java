package com.wavesenterprise.app.app;

import com.wavesenterprise.app.api.IContract;
import com.wavesenterprise.app.domain.Message;
import com.wavesenterprise.app.domain.User;
import com.wavesenterprise.sdk.contract.api.domain.ContractCall;
import com.wavesenterprise.sdk.contract.api.state.ContractState;
import com.wavesenterprise.sdk.contract.api.state.TypeReference;
import com.wavesenterprise.sdk.contract.api.state.mapping.Mapping;

import static com.wavesenterprise.app.api.IContract.Keys.*;

public class Contract implements IContract {
    private final ContractState contractState;
    private final ContractCall call;

    private final Mapping<User> users;
    // Mapping теперь хранит Message, а ключом будет String (например "1", "2")
    private final Mapping<Message> messages;

    public Contract(ContractState contractState, ContractCall call) {
        this.contractState = contractState;
        this.call = call;
        this.users = contractState.getMapping(new TypeReference<User>() {}, USER_MAPPING);
        this.messages = contractState.getMapping(new TypeReference<Message>() {}, MESSAGE_MAPPING);
    }

    @Override
    public void init() {
        // Инициализируем создателя контракта как Админа
        String caller = call.getCaller();
        User admin = new User(caller, "Admin User", "Headquarters", "System Admin", ADMIN_ROLE);
        users.put(caller, admin);

        // Инициализируем счетчик сообщений нулем
        contractState.put(MESSAGE_COUNT, 0L);
    }

    private User getUserOrThrow(String userAddress) {
        return users.tryGet(userAddress)
                .orElseThrow(() -> new IllegalStateException("Пользователь не найден: " + userAddress));
    }

    private void checkAdminRights() {
        String caller = call.getCaller();
        User user = users.tryGet(caller).orElse(null);

        if (user == null || !ADMIN_ROLE.equals(user.getRole())) {
            throw new IllegalStateException("Только администратор может выполнять это действие");
        }
    }

    @Override
    public void createUser(String userAddress, String name, String homeAddress, String jobTitle) {
        checkAdminRights(); // Только админ создает пользователей

        User newUser = new User(userAddress, name, homeAddress, jobTitle, USER_ROLE);
        users.put(userAddress, newUser);
    }

    @Override
    public void setWorkerInfo(String name, String homeAddress, String jobTitle) {
        String caller = call.getCaller();
        User user = getUserOrThrow(caller);

        // Обновляем данные
        user.setName(name);
        user.setHomeAddress(homeAddress);
        user.setJobTitle(jobTitle);

        users.put(caller, user);
    }

    @Override
    public void postMessage(String messageText) {
        String caller = call.getCaller();
        // 1. Проверяем, что пользователь существует в системе
        User user = getUserOrThrow(caller);

        // 2. Получаем текущий ID для сообщения (счетчик)
        Long currentId = contractState.getLong(MESSAGE_COUNT);
        if (currentId == null) currentId = 0L;

        // 3. Создаем сообщение
        Message msg = new Message(
                currentId,
                caller,
                user.getName(),
                messageText,
                call.getTimestamp()
        );

        // Ключ преобразуем в строку, чтобы использовать Mapping<Message>
        messages.put(String.valueOf(currentId), msg);

        // 5. Увеличиваем счетчик для следующего сообщения
        contractState.put(MESSAGE_COUNT, currentId + 1);
    }
}