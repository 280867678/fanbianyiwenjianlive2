package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserCodeDeliveryDetails;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler;

/* loaded from: classes2.dex */
public class ForgotPasswordContinuation implements CognitoIdentityProviderContinuation<CognitoUserCodeDeliveryDetails> {

    /* renamed from: a */
    public static final boolean f7237a = true;

    /* renamed from: b */
    public static final boolean f7238b = false;

    /* renamed from: c */
    private final ForgotPasswordHandler f7239c;

    /* renamed from: d */
    private final CognitoUser f7240d;

    /* renamed from: e */
    private final CognitoUserCodeDeliveryDetails f7241e;

    /* renamed from: f */
    private final boolean f7242f;

    /* renamed from: g */
    private String f7243g = null;

    /* renamed from: h */
    private String f7244h = null;

    public ForgotPasswordContinuation(CognitoUser cognitoUser, CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails, boolean z, ForgotPasswordHandler forgotPasswordHandler) {
        this.f7239c = forgotPasswordHandler;
        this.f7240d = cognitoUser;
        this.f7241e = cognitoUserCodeDeliveryDetails;
        this.f7242f = z;
    }

    /* renamed from: a */
    public CognitoUserCodeDeliveryDetails mo65061c() {
        return this.f7241e;
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        if (this.f7242f) {
            this.f7240d.m65217a(this.f7244h, this.f7243g, this.f7239c);
        } else {
            this.f7240d.m65186b(this.f7244h, this.f7243g, this.f7239c);
        }
    }

    /* renamed from: a */
    public void m65082a(String str) {
        this.f7243g = str;
    }

    /* renamed from: b */
    public void m65081b(String str) {
        this.f7244h = str;
    }
}
