package com.download.library;

import android.os.Looper;
import p063c.p245l.p246a.ExecutorC3145c;

/* renamed from: com.download.library.a */
/* loaded from: classes.dex */
public class C3979a {

    /* renamed from: a */
    private static final ExecutorC3145c f14983a = new ExecutorC3145c(Looper.getMainLooper());

    /* renamed from: com.download.library.a$a */
    /* loaded from: classes.dex */
    class RunnableC3980a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Integer[] f14984a;

        RunnableC3980a(Integer[] numArr) {
            this.f14984a = numArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3979a.this.mo14206b(this.f14984a);
        }
    }

    /* renamed from: b */
    protected void mo14206b(Integer... numArr) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo14207c(Integer... numArr) {
        f14983a.mo10611f(new RunnableC3980a(numArr));
    }
}
