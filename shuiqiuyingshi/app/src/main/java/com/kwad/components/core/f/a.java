package com.kwad.components.core.f;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.core.response.kwai.a implements com.kwad.sdk.core.b {
    private static SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: a  reason: collision with root package name */
    public int f2562a;

    /* renamed from: b  reason: collision with root package name */
    public long f2563b;

    public final void a() {
        this.f2563b = System.currentTimeMillis();
        this.f2562a++;
        com.kwad.sdk.core.d.b.a("AdForceActiveInfo", "doAddCount, lastForceActiveTimestamp: " + this.f2563b + ", currentActiveCount " + this.f2562a);
    }

    public final boolean a(int i, int i2) {
        com.kwad.sdk.core.d.b.a("AdForceActiveInfo", "checkAndAddCount forceActiveIntervalHour: " + i + ", forceActiveThreshold: " + i2);
        if (this.f2563b <= 0) {
            a();
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String format = c.format(new Date(this.f2563b));
        String format2 = c.format(new Date(currentTimeMillis));
        com.kwad.sdk.core.d.b.a("AdForceActiveInfo", "checkAndAddCount lastDate: " + format + ", currentDate: " + format2);
        if (!format.equals(format2)) {
            this.f2562a = 0;
            a();
            return true;
        }
        long j = this.f2563b + (i * 60 * 60 * 1000);
        com.kwad.sdk.core.d.b.a("AdForceActiveInfo", "checkAndAddCount minTimestamp: " + j + ", currentActiveCount: " + this.f2562a);
        if (j >= currentTimeMillis || this.f2562a > i2) {
            return false;
        }
        a();
        return true;
    }
}
