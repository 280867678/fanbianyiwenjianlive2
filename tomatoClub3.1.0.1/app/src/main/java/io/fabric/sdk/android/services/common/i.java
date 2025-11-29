package io.fabric.sdk.android.services.common;

/* compiled from: Crash.java */
/* loaded from: classes2.dex */
public abstract class i {
    private final String a;
    private final String b;

    /* compiled from: Crash.java */
    /* loaded from: classes2.dex */
    public static class a extends i {
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    public i(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }
}
