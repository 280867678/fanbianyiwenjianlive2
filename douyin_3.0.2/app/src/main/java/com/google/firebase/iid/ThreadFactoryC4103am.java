package com.google.firebase.iid;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.am */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC4103am implements ThreadFactory {

    /* renamed from: a */
    static final ThreadFactory f23165a = new ThreadFactoryC4103am();

    private ThreadFactoryC4103am() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return C4100aj.m14004a(runnable);
    }
}
