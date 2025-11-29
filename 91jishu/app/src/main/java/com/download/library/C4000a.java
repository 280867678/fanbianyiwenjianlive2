package com.download.library;

import android.os.Looper;
import p063c.p245l.p246a.ExecutorC3163c;

/* renamed from: com.download.library.a */
/* loaded from: classes.dex */
public class C4000a {

    /* renamed from: a */
    private static final ExecutorC3163c f14994a = new ExecutorC3163c(Looper.getMainLooper());

    /* renamed from: com.download.library.a$a */
    /* loaded from: classes.dex */
    class RunnableC4001a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Integer[] f14995a;

        RunnableC4001a(Integer[] numArr) {
            this.f14995a = numArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4000a.this.mo12796b(this.f14995a);
        }
    }

    /* renamed from: b */
    protected void mo12796b(Integer... numArr) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m12901c(Integer... numArr) {
        f14994a.m14914f(new RunnableC4001a(numArr));
    }
}
