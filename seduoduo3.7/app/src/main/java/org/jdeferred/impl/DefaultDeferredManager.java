package org.jdeferred.impl;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public class DefaultDeferredManager extends AbstractDeferredManager {

    /* renamed from: c */
    public boolean f44378c = true;

    /* renamed from: b */
    public final ExecutorService f44377b = Executors.newCachedThreadPool();

    @Override // org.jdeferred.impl.AbstractDeferredManager
    /* renamed from: a */
    public void mo334a(Runnable runnable) {
        this.f44377b.submit(runnable);
    }

    @Override // org.jdeferred.impl.AbstractDeferredManager
    /* renamed from: a */
    public boolean mo335a() {
        return this.f44378c;
    }
}
