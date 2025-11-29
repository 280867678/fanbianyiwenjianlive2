package com.liulishuo.filedownloader;

import android.os.SystemClock;
import com.liulishuo.filedownloader.IDownloadSpeed;

/* renamed from: com.liulishuo.filedownloader.c */
/* loaded from: classes2.dex */
public class DownloadSpeedMonitor implements IDownloadSpeed.AbstractC4469a, IDownloadSpeed.AbstractC4470b {

    /* renamed from: a */
    private long f25013a;

    /* renamed from: b */
    private long f25014b;

    /* renamed from: c */
    private long f25015c;

    /* renamed from: d */
    private long f25016d;

    /* renamed from: e */
    private int f25017e;

    /* renamed from: f */
    private long f25018f;

    /* renamed from: g */
    private int f25019g = 1000;

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4470b
    /* renamed from: a */
    public void mo10936a(long j) {
        this.f25016d = SystemClock.uptimeMillis();
        this.f25015c = j;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4470b
    /* renamed from: b */
    public void mo10935b(long j) {
        if (this.f25016d > 0) {
            long j2 = j - this.f25015c;
            this.f25013a = 0L;
            long uptimeMillis = SystemClock.uptimeMillis() - this.f25016d;
            if (uptimeMillis <= 0) {
                this.f25017e = (int) j2;
            } else {
                this.f25017e = (int) (j2 / uptimeMillis);
            }
        }
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4470b
    /* renamed from: c */
    public void mo10934c(long j) {
        if (this.f25019g > 0) {
            boolean z = true;
            if (this.f25013a != 0) {
                long uptimeMillis = SystemClock.uptimeMillis() - this.f25013a;
                if (uptimeMillis >= this.f25019g || (this.f25017e == 0 && uptimeMillis > 0)) {
                    this.f25017e = (int) ((j - this.f25014b) / uptimeMillis);
                    this.f25017e = Math.max(0, this.f25017e);
                } else {
                    z = false;
                }
            }
            if (z) {
                this.f25014b = j;
                this.f25013a = SystemClock.uptimeMillis();
            }
        }
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4470b
    /* renamed from: a */
    public void mo10937a() {
        this.f25017e = 0;
        this.f25013a = 0L;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4469a
    /* renamed from: b */
    public int mo10938b() {
        return this.f25017e;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4469a
    /* renamed from: a */
    public void mo10939a(int i) {
        this.f25019g = i;
    }
}
