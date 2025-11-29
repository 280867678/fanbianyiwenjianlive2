package com.download.library;

import android.os.Looper;
import p063c.p249m.p250a.ExecutorC3192c;

/* renamed from: com.download.library.a */
/* loaded from: classes.dex */
public class C4073a {

    /* renamed from: a */
    private static final ExecutorC3192c f15167a = new ExecutorC3192c(Looper.getMainLooper());

    /* renamed from: com.download.library.a$a */
    /* loaded from: classes.dex */
    class RunnableC4074a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Integer[] f15168a;

        RunnableC4074a(Integer[] numArr) {
            this.f15168a = numArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4073a.this.mo13707b(this.f15168a);
        }
    }

    /* renamed from: b */
    protected void mo13707b(Integer... numArr) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m13812c(Integer... numArr) {
        f15167a.m15901f(new RunnableC4074a(numArr));
    }
}
