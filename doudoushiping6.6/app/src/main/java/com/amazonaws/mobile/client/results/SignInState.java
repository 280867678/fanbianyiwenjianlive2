package com.amazonaws.mobile.client.results;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;

/* loaded from: classes2.dex */
public enum SignInState {
    SMS_MFA("CONFIRMATION_CODE"),
    PASSWORD_VERIFIER(CognitoServiceConstants.f7338i),
    CUSTOM_CHALLENGE(CognitoServiceConstants.f7339j),
    DEVICE_SRP_AUTH(CognitoServiceConstants.f7340k),
    DEVICE_PASSWORD_VERIFIER(CognitoServiceConstants.f7341l),
    ADMIN_NO_SRP_AUTH("ADMIN_NO_SRP_AUTH"),
    NEW_PASSWORD_REQUIRED(CognitoServiceConstants.f7342m),
    DONE("This means the flow is complete."),
    UNKNOWN("UNKNOWN");
    
    private final String serviceText;

    SignInState(String str) {
        this.serviceText = str;
    }

    public boolean equals(String str) {
        return this.serviceText.equals(str);
    }
}
