package com.kwad.components.ad.fullscreen.a;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes6.dex */
public class b extends com.kwad.sdk.core.response.kwai.a {
    private static SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: a  reason: collision with root package name */
    public long f1593a;

    /* renamed from: b  reason: collision with root package name */
    public int f1594b;

    public b() {
        this.f1593a = -1L;
        this.f1594b = -1;
    }

    public b(long j, int i) {
        this.f1593a = -1L;
        this.f1594b = -1;
        this.f1593a = j;
        this.f1594b = 1;
    }

    public final boolean a(int i) {
        int i2 = this.f1594b;
        return i2 > 0 && i2 >= i;
    }

    public final boolean a(long j) {
        if (this.f1593a > 0 && j > 0) {
            try {
                return c.format(new Date(this.f1593a)).equals(c.format(new Date(j)));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.b(e);
            }
        }
        return false;
    }
}
