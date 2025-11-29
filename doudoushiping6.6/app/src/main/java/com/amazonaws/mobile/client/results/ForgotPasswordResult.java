package com.amazonaws.mobile.client.results;

/* loaded from: classes2.dex */
public class ForgotPasswordResult {

    /* renamed from: a */
    private final ForgotPasswordState f6860a;

    /* renamed from: b */
    private UserCodeDeliveryDetails f6861b;

    public ForgotPasswordResult(ForgotPasswordState forgotPasswordState) {
        this.f6860a = forgotPasswordState;
    }

    /* renamed from: a */
    public ForgotPasswordState m65333a() {
        return this.f6860a;
    }

    /* renamed from: a */
    public void m65332a(UserCodeDeliveryDetails userCodeDeliveryDetails) {
        this.f6861b = userCodeDeliveryDetails;
    }

    /* renamed from: b */
    public UserCodeDeliveryDetails m65331b() {
        return this.f6861b;
    }
}
