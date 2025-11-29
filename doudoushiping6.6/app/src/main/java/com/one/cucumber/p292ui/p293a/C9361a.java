package com.one.cucumber.p292ui.p293a;

import android.net.TrafficStats;

/* renamed from: com.one.cucumber.ui.a.a */
/* loaded from: classes4.dex */
public class C9361a {

    /* renamed from: a */
    private static final String f31087a = "a";

    /* renamed from: b */
    private long f31088b = 0;

    /* renamed from: c */
    private long f31089c = 0;

    /* renamed from: a */
    public String m40289a(int i) {
        long b = m40288b(i);
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.f31089c;
        if (j == 0) {
            j = 1;
        }
        this.f31089c = currentTimeMillis;
        this.f31088b = b;
        return (((b - this.f31088b) * 1000) / j) + " KB/S";
    }

    /* renamed from: b */
    public long m40288b(int i) {
        if (TrafficStats.getUidRxBytes(i) == -1) {
            return 0L;
        }
        return TrafficStats.getTotalRxBytes() / 1024;
    }
}
