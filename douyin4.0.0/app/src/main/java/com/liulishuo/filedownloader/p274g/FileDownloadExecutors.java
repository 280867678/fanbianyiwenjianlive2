package com.liulishuo.filedownloader.p274g;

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
    private static final int f27418a = 15;

    /* renamed from: a */
    public static ThreadPoolExecutor m13753a(String str) {
        return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC4814a(str));
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m13755a(int i, String str) {
        return m13754a(i, new LinkedBlockingQueue(), str);
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m13754a(int i, LinkedBlockingQueue<Runnable> linkedBlockingQueue, String str) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, linkedBlockingQueue, new ThreadFactoryC4814a(str));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileDownloadExecutors.java */
    /* renamed from: com.liulishuo.filedownloader.g.c$a */
    /* loaded from: classes2.dex */
    public static class ThreadFactoryC4814a implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f27419a = new AtomicInteger(1);

        /* renamed from: b */
        private final String f27420b;

        /* renamed from: d */
        private final AtomicInteger f27422d = new AtomicInteger(1);

        /* renamed from: c */
        private final ThreadGroup f27421c = Thread.currentThread().getThreadGroup();

        ThreadFactoryC4814a(String str) {
            this.f27420b = FileDownloadUtils.m13676l(str);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f27421c;
            Thread thread = new Thread(threadGroup, runnable, this.f27420b + this.f27422d.getAndIncrement(), 0L);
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
