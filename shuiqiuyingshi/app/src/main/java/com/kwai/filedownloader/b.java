package com.kwai.filedownloader;

import android.os.SystemClock;
import com.kwai.filedownloader.s;

/* loaded from: classes6.dex */
public final class b implements s.a, s.b {

    /* renamed from: a  reason: collision with root package name */
    private long f3838a;

    /* renamed from: b  reason: collision with root package name */
    private long f3839b;
    private long c;
    private long d;
    private int e;
    private int f = 1000;

    @Override // com.kwai.filedownloader.s.b
    public final void a() {
        this.e = 0;
        this.f3838a = 0L;
    }

    @Override // com.kwai.filedownloader.s.b
    public final void a(long j) {
        this.d = SystemClock.uptimeMillis();
        this.c = j;
    }

    @Override // com.kwai.filedownloader.s.a
    public final int b() {
        return this.e;
    }

    @Override // com.kwai.filedownloader.s.b
    public final void b(long j) {
        if (this.d <= 0) {
            return;
        }
        long j2 = j - this.c;
        this.f3838a = 0L;
        long uptimeMillis = SystemClock.uptimeMillis() - this.d;
        if (uptimeMillis > 0) {
            j2 /= uptimeMillis;
        }
        this.e = (int) j2;
    }

    @Override // com.kwai.filedownloader.s.b
    public final void c(long j) {
        if (this.f <= 0) {
            return;
        }
        boolean z = true;
        if (this.f3838a != 0) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.f3838a;
            if (uptimeMillis >= this.f || (this.e == 0 && uptimeMillis > 0)) {
                int i = (int) ((j - this.f3839b) / uptimeMillis);
                this.e = i;
                this.e = Math.max(0, i);
            } else {
                z = false;
            }
        }
        if (!z) {
            return;
        }
        this.f3839b = j;
        this.f3838a = SystemClock.uptimeMillis();
    }
}
