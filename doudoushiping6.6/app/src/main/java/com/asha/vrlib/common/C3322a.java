package com.asha.vrlib.common;

import android.util.Log;

/* renamed from: com.asha.vrlib.common.a */
/* loaded from: classes2.dex */
public class C3322a {

    /* renamed from: a */
    private static final String f9910a = "fps";

    /* renamed from: b */
    private int f9911b;

    /* renamed from: c */
    private long f9912c;

    /* renamed from: a */
    public void m60883a() {
        if (this.f9911b % 120 == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.f9912c;
            if (j != 0) {
                Log.w(f9910a, "fps:" + ((this.f9911b * 1000.0f) / ((float) (currentTimeMillis - j))));
            }
            this.f9911b = 0;
            this.f9912c = currentTimeMillis;
        }
        this.f9911b++;
    }
}
