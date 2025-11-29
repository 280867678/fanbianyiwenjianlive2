package com.mixpanel.android.viewcrawler;

import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.mixpanel.android.viewcrawler.h */
/* loaded from: classes3.dex */
class C8464h<T> {

    /* renamed from: a */
    private Set<T> f27336a = new HashSet();

    /* renamed from: b */
    public void mo42322b(T t) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            this.f27336a.add(t);
            return;
        }
        throw new RuntimeException("Can't add an activity when not on the UI thread");
    }

    /* renamed from: a */
    public void mo42324a(T t) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            this.f27336a.remove(t);
            return;
        }
        throw new RuntimeException("Can't remove an activity when not on the UI thread");
    }

    /* renamed from: a */
    public Set<T> m42325a() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return Collections.unmodifiableSet(this.f27336a);
        }
        throw new RuntimeException("Can't remove an activity when not on the UI thread");
    }

    /* renamed from: b */
    public boolean m42323b() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return this.f27336a.isEmpty();
        }
        throw new RuntimeException("Can't check isEmpty() when not on the UI thread");
    }
}
