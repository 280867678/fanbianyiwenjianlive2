package com.amazonaws.mobile.client.results;

public enum MFAOptions {
    SMS_MFA("SMS_MFA"),
    TOTP_MFA("TOTP_MFA");
    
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
