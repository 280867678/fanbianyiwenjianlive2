package com;

import java.util.concurrent.ThreadFactory;

/* compiled from: ۢۢۖۖۢۖۖۢۢۖۖۢۖۢۢۢۖۢۖۖۖۖۖۖۖۢۖۢۖۢ */
/* renamed from: com.ha */
/* loaded from: classes6.dex */
public final class ThreadFactoryC7575ha implements ThreadFactory {

    /* renamed from: a */
    public final String f25317a;

    /* renamed from: b */
    public final AbstractC7576hb f25318b;

    /* renamed from: c */
    public final boolean f25319c;

    /* renamed from: d */
    public int f25320d;

    public ThreadFactoryC7575ha(String str, AbstractC7576hb hbVar, boolean z) {
        this.f25317a = str;
        this.f25318b = hbVar;
        this.f25319c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public synchronized Thread newThread(Runnable runnable) {
        C5195gZ gZVar;
        gZVar = new C5195gZ(this, runnable, "glide-" + this.f25317a + "-thread-" + this.f25320d);
        this.f25320d = this.f25320d + 1;
        return gZVar;
    }
}
