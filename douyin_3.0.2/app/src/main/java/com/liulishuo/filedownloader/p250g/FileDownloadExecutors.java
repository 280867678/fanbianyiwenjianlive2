package com.liulishuo.filedownloader.p250g;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.liulishuo.filedownloader.g.c */
/* loaded from: classes2.dex */
public class FileDownloadExecutors {

    /* renamed from: a */
    private static final int f25234a = 15;

    /* renamed from: a */
    public static ThreadPoolExecutor m11351a(String str) {
        return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC4425a(str));
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m11353a(int i, String str) {
        return m11352a(i, new LinkedBlockingQueue(), str);
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m11352a(int i, LinkedBlockingQueue<Runnable> linkedBlockingQueue, String str) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, linkedBlockingQueue, new ThreadFactoryC4425a(str));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileDownloadExecutors.java */
    /* renamed from: com.liulishuo.filedownloader.g.c$a */
    /* loaded from: classes2.dex */
    public static class ThreadFactoryC4425a implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f25235a = new AtomicInteger(1);

        /* renamed from: b */
        private final String f25236b;

        /* renamed from: d */
        private final AtomicInteger f25238d = new AtomicInteger(1);

        /* renamed from: c */
        private final ThreadGroup f25237c = Thread.currentThread().getThreadGroup();

        ThreadFactoryC4425a(String str) {
            this.f25236b = FileDownloadUtils.m11274l(str);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f25237c;
            Thread thread = new Thread(threadGroup, runnable, this.f25236b + this.f25238d.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }
}
