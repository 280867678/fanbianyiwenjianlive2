package com.google.firebase.iid;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.am */
/* loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC4466am implements ThreadFactory {

    /* renamed from: a */
    static final ThreadFactory f25191a = new ThreadFactoryC4466am();

    private ThreadFactoryC4466am() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return C4463aj.m16589a(runnable);
    }
}
