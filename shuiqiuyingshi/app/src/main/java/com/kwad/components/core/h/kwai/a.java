package com.kwad.components.core.h.kwai;

import android.os.SystemClock;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private String f2569a;

    /* renamed from: b */
    private long f2570b;
    private long c;
    private long d;
    private boolean e;

    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        az.a(new Runnable() { // from class: com.kwad.components.core.h.kwai.a.1
            {
                a.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.d = SystemClock.uptimeMillis();
                a.this.b();
            }
        });
    }

    public final void a(long j) {
        this.f2570b = j;
        this.c = SystemClock.uptimeMillis();
    }

    public final void a(String str) {
        this.f2569a = str;
    }

    public final void b() {
        b bVar = new b();
        bVar.f2572a = this.f2569a;
        long j = this.f2570b;
        long j2 = 0;
        bVar.c = j != 0 ? this.c - j : 0L;
        long j3 = this.c;
        bVar.d = j3 != 0 ? this.d - j3 : 0L;
        long j4 = this.f2570b;
        if (j4 != 0) {
            j2 = this.d - j4;
        }
        bVar.f2573b = j2;
        com.kwad.components.core.i.a.a().a(bVar);
        com.kwad.sdk.core.d.b.a("PageMonitor", bVar.toString());
    }
}
