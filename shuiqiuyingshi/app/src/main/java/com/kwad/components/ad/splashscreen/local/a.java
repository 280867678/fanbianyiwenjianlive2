package com.kwad.components.ad.splashscreen.local;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.core.response.kwai.a {
    private static SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: a  reason: collision with root package name */
    public long f2438a;

    /* renamed from: b  reason: collision with root package name */
    public int f2439b;

    public a() {
        this.f2438a = -1L;
        this.f2439b = -1;
    }

    public a(long j, int i) {
        this.f2438a = -1L;
        this.f2439b = -1;
        this.f2438a = j;
        this.f2439b = 1;
    }

    public final boolean a(int i) {
        int i2 = this.f2439b;
        return i2 > 0 && i2 >= i;
    }

    public final boolean a(long j) {
        if (this.f2438a > 0 && j > 0) {
            try {
                return c.format(new Date(this.f2438a)).equals(c.format(new Date(j)));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.b(e);
            }
        }
        return false;
    }
}
