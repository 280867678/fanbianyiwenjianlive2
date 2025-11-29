package com.amazonaws.mobile.client.results;

/* loaded from: classes2.dex */
public final class SignUpResult {

    /* renamed from: a */
    private final boolean f6871a;

    /* renamed from: b */
    private final UserCodeDeliveryDetails f6872b;

    /* renamed from: c */
    private final String f6873c;

    public SignUpResult(boolean z, UserCodeDeliveryDetails userCodeDeliveryDetails, String str) {
        this.f6871a = z;
        this.f6872b = userCodeDeliveryDetails;
        this.f6873c = str;
    }

    /* renamed from: a */
    public String m65325a() {
        return this.f6873c;
    }

    /* renamed from: b */
    public boolean m65324b() {
        return this.f6871a;
    }

    /* renamed from: c */
    public UserCodeDeliveryDetails m65323c() {
        return this.f6872b;
    }
}
