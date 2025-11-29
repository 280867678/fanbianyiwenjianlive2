package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;

/* loaded from: classes.dex */
public final /* synthetic */ class Uploader$$Lambda$1 implements Runnable {

    /* renamed from: a */
    public final Uploader f13589a;

    /* renamed from: b */
    public final TransportContext f13590b;

    /* renamed from: c */
    public final int f13591c;

    /* renamed from: d */
    public final Runnable f13592d;

    public Uploader$$Lambda$1(Uploader uploader, TransportContext transportContext, int i, Runnable runnable) {
        this.f13589a = uploader;
        this.f13590b = transportContext;
        this.f13591c = i;
        this.f13592d = runnable;
    }

    /* renamed from: a */
    public static Runnable m30944a(Uploader uploader, TransportContext transportContext, int i, Runnable runnable) {
        return new Uploader$$Lambda$1(uploader, transportContext, i, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        Uploader.m30946a(this.f13589a, this.f13590b, this.f13591c, this.f13592d);
    }
}
