package com.amazonaws.mobileconnectors.cognitoidentityprovider;

/* loaded from: classes2.dex */
public class CognitoUserDetails {

    /* renamed from: a */
    private CognitoUserAttributes f7170a;

    /* renamed from: b */
    private CognitoUserSettings f7171b;

    /* JADX INFO: Access modifiers changed from: protected */
    public CognitoUserDetails(CognitoUserAttributes cognitoUserAttributes, CognitoUserSettings cognitoUserSettings) {
        this.f7170a = cognitoUserAttributes;
        this.f7171b = cognitoUserSettings;
    }

    /* renamed from: a */
    public CognitoUserAttributes m65139a() {
        return this.f7170a;
    }

    /* renamed from: b */
    public CognitoUserSettings m65138b() {
        return this.f7171b;
    }
}
