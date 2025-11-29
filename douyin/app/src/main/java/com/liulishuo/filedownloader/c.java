package com.liulishuo.filedownloader;

import android.os.SystemClock;
import com.liulishuo.filedownloader.w;

/* compiled from: DownloadSpeedMonitor.java */
/* loaded from: classes2.dex */
public class c implements w.b, w.a {

    /* renamed from: a  reason: collision with root package name */
    private long f7822a;

    /* renamed from: b  reason: collision with root package name */
    private long f7823b;

    /* renamed from: c  reason: collision with root package name */
    private long f7824c;

    /* renamed from: d  reason: collision with root package name */
    private long f7825d;
    private int e;
    private long f;
    private int g = 1000;

    @Override // com.liulishuo.filedownloader.w.b
    public void a(long j) {
        if (this.f7825d > 0) {
            long j2 = j - this.f7824c;
            this.f7822a = 0L;
            long uptimeMillis = SystemClock.uptimeMillis() - this.f7825d;
            if (uptimeMillis <= 0) {
                this.e = (int) j2;
            } else {
                this.e = (int) (j2 / uptimeMillis);
            }
        }
    }

    @Override // com.liulishuo.filedownloader.w.b
    public void b(long j) {
        this.f7825d = SystemClock.uptimeMillis();
        this.f7824c = j;
    }

    @Override // com.liulishuo.filedownloader.w.b
    public void c(long j) {
        if (this.g > 0) {
            boolean z = true;
            if (this.f7822a != 0) {
                long uptimeMillis = SystemClock.uptimeMillis() - this.f7822a;
                if (uptimeMillis >= this.g || (this.e == 0 && uptimeMillis > 0)) {
                    this.e = (int) ((j - this.f7823b) / uptimeMillis);
                    this.e = Math.max(0, this.e);
                } else {
                    z = false;
                }
            }
            if (z) {
                this.f7823b = j;
                this.f7822a = SystemClock.uptimeMillis();
            }
        }
    }

    @Override // com.liulishuo.filedownloader.w.a
    public int g() {
        return this.e;
    }

    @Override // com.liulishuo.filedownloader.w.b
    public void a() {
        this.e = 0;
        this.f7822a = 0L;
    }

    @Override // com.liulishuo.filedownloader.w.a
    public void a(int i) {
        this.g = i;
    }
}
