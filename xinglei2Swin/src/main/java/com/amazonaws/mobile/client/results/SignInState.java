package com.amazonaws.mobile.client.results;

public enum SignInState {
    SMS_MFA("CONFIRMATION_CODE"),
    PASSWORD_VERIFIER(r3),
    CUSTOM_CHALLENGE(r4),
    DEVICE_SRP_AUTH(r5),
    DEVICE_PASSWORD_VERIFIER(r6),
    ADMIN_NO_SRP_AUTH(r7),
    NEW_PASSWORD_REQUIRED(r8),
    DONE("This means the flow is complete."),
    UNKNOWN(r9);
    
    private final String serviceText;

    private SignInState(String str) {
        this.serviceText = str;
    }

    public boolean equals(String str) {
        return this.serviceText.equals(str);
    }
}
