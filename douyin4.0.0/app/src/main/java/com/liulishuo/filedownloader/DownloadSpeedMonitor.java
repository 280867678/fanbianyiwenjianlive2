package com.liulishuo.filedownloader;

import android.os.SystemClock;
import com.liulishuo.filedownloader.IDownloadSpeed;

/* renamed from: com.liulishuo.filedownloader.c */
/* loaded from: classes2.dex */
public class DownloadSpeedMonitor implements IDownloadSpeed.AbstractC4858a, IDownloadSpeed.AbstractC4859b {

    /* renamed from: a */
    private long f27197a;

    /* renamed from: b */
    private long f27198b;

    /* renamed from: c */
    private long f27199c;

    /* renamed from: d */
    private long f27200d;

    /* renamed from: e */
    private int f27201e;

    /* renamed from: f */
    private long f27202f;

    /* renamed from: g */
    private int f27203g = 1000;

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4859b
    /* renamed from: a */
    public void mo13338a(long j) {
        this.f27200d = SystemClock.uptimeMillis();
        this.f27199c = j;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4859b
    /* renamed from: b */
    public void mo13337b(long j) {
        if (this.f27200d > 0) {
            long j2 = j - this.f27199c;
            this.f27197a = 0L;
            long uptimeMillis = SystemClock.uptimeMillis() - this.f27200d;
            if (uptimeMillis <= 0) {
                this.f27201e = (int) j2;
            } else {
                this.f27201e = (int) (j2 / uptimeMillis);
            }
        }
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4859b
    /* renamed from: c */
    public void mo13336c(long j) {
        if (this.f27203g > 0) {
            boolean z = true;
            if (this.f27197a != 0) {
                long uptimeMillis = SystemClock.uptimeMillis() - this.f27197a;
                if (uptimeMillis >= this.f27203g || (this.f27201e == 0 && uptimeMillis > 0)) {
                    this.f27201e = (int) ((j - this.f27198b) / uptimeMillis);
                    this.f27201e = Math.max(0, this.f27201e);
                } else {
                    z = false;
                }
            }
            if (z) {
                this.f27198b = j;
                this.f27197a = SystemClock.uptimeMillis();
            }
        }
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4859b
    /* renamed from: a */
    public void mo13339a() {
        this.f27201e = 0;
        this.f27197a = 0L;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4858a
    /* renamed from: b */
    public int mo13340b() {
        return this.f27201e;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4858a
    /* renamed from: a */
    public void mo13341a(int i) {
        this.f27203g = i;
    }
}
