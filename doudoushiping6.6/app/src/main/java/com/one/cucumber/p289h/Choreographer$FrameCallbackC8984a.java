package com.one.cucumber.p289h;

import android.view.Choreographer;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.h.a */
/* loaded from: classes4.dex */
public class Choreographer$FrameCallbackC8984a implements Choreographer.FrameCallback {

    /* renamed from: a */
    private static final String f29645a = "FPSFrameCallback";

    /* renamed from: b */
    private long f29646b;

    /* renamed from: c */
    private final long f29647c = 16666666;

    public Choreographer$FrameCallbackC8984a(long j) {
        this.f29646b = j;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.f29646b == 0) {
            this.f29646b = j;
        }
        long j2 = j - this.f29646b;
        long j3 = this.f29647c;
        if (j2 >= j3) {
            long j4 = j2 / j3;
            if (j4 > 30) {
                C1002b.AbstractC1005b a = C1002b.m70391a(f29645a);
                a.mo70352c("Skipped " + j4 + " frames!  The application may be doing too much work on its main thread.", new Object[0]);
            }
        }
        this.f29646b = j;
        Choreographer.getInstance().postFrameCallback(this);
    }
}
