package com.google.firebase.crashlytics.internal.common;

/* loaded from: classes2.dex */
public enum DeliveryMechanism {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);
    

    /* renamed from: f */
    public final int f27022f;

    DeliveryMechanism(int i) {
        this.f27022f = i;
    }

    /* renamed from: a */
    public static DeliveryMechanism m16286a(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int getId() {
        return this.f27022f;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f27022f);
    }
}
