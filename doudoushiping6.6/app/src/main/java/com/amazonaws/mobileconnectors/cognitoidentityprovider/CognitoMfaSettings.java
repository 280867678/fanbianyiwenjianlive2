package com.amazonaws.mobileconnectors.cognitoidentityprovider;

/* loaded from: classes2.dex */
public class CognitoMfaSettings {

    /* renamed from: a */
    public static final String f6916a = "SMS_MFA";

    /* renamed from: b */
    public static final String f6917b = "TOTP_MFA";

    /* renamed from: c */
    private String f6918c;

    /* renamed from: d */
    private boolean f6919d = false;

    /* renamed from: e */
    private boolean f6920e = false;

    private CognitoMfaSettings() {
    }

    public CognitoMfaSettings(String str) {
        this.f6918c = str;
    }

    /* renamed from: a */
    public boolean m65276a() {
        return this.f6919d;
    }

    /* renamed from: a */
    public void m65275a(boolean z) {
        this.f6919d = z;
    }

    /* renamed from: b */
    public boolean m65274b() {
        return this.f6920e;
    }

    /* renamed from: b */
    public void m65273b(boolean z) {
        this.f6920e = z;
    }

    /* renamed from: c */
    public String m65272c() {
        return this.f6918c;
    }
}
