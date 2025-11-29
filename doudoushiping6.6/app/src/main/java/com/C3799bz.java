package com;

import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: ۖۢۢۖۢۢۖۢۢۖۢۖۖۢۢۢۢۢۖۖۢۖۢۢۢۢۖۖۖۖ */
/* renamed from: com.bz */
/* loaded from: classes6.dex */
public class C3799bz extends AbstractC3455ay {

    /* renamed from: a */
    public final Object f11166a = new Object();

    /* renamed from: b */
    public final ExecutorService f11167b = Executors.newFixedThreadPool(2, new ThreadFactoryC3493bh(this));

    @Override // com.AbstractC3455ay
    /* renamed from: a */
    public boolean mo57868a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
