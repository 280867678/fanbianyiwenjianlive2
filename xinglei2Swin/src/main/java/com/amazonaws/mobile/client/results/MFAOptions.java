package com.amazonaws.mobile.client.results;

public enum MFAOptions {
    SMS_MFA(r2),
    TOTP_MFA(r3);
    
    private final String serviceText;

    private MFAOptions(String str) {
        this.serviceText = str;
    }

    public boolean equals(String str) {
        return this.serviceText.equals(str);
    }

    public String getServiceText() {
        return this.serviceText;
    }
}
