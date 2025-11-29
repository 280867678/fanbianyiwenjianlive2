package com;

import java.util.concurrent.ThreadFactory;

/* compiled from: ۖۖۖۖۖۖۢۢۖۖۢۖۖۢۖۢۖۢۖۖۢۖۖۖۢۢۖۢۖۢ */
/* renamed from: com.gU */
/* loaded from: classes6.dex */
public class ThreadFactoryC5190gU implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(new RunnableC5189gT(this, runnable), "glide-active-resources");
    }
}
