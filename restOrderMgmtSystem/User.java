package restOrderMgmtSystem;

import java.util.UUID;

public class User {

    private final String userId;
    private final String userName;
    private final long phoneNo;
    private final int pinCode;
    private final String completeAddress;

    public User(String userName, long phoneNo, int pinCode, String completeAddress) {
        this.userId = UUID.randomUUID().toString().replace("-", "");
        this.userName = userName;
        this.phoneNo = phoneNo;
        this.pinCode = pinCode;
        this.completeAddress = completeAddress;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public long getPhoneNo() {
        return phoneNo;
    }

    public String getCompleteAddress() {
        return completeAddress;
    }

    public int getPinCode() {
        return pinCode;
    }

}
