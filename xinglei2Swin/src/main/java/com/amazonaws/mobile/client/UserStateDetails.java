package com.amazonaws.mobile.client;

import java.util.Map;

public class UserStateDetails {
    private final Map<String, String> details;
    private Exception exception;
    private final UserState userState;

    public UserStateDetails(UserState userState, Map<String, String> map) {
        this.userState = userState;
        this.details = map;
    }

    public UserState getUserState() {
        return this.userState;
    }

    public Map<String, String> getDetails() {
        return this.details;
    }

    protected void setException(Exception exception) {
        this.exception = exception;
    }

    protected Exception getException() {
        return this.exception;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UserStateDetails)) {
            return super.equals(obj);
        }
        UserStateDetails userStateDetails = (UserStateDetails) obj;
        if (!this.userState.equals(userStateDetails.userState)) {
            return false;
        }
        Map map = userStateDetails.details;
        Map map2 = this.details;
        if (map == map2) {
            return true;
        }
        if (map2 == null) {
            return false;
        }
        return map2.equals(map);
    }
}
