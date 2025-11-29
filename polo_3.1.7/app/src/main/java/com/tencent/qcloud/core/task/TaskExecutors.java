package com.tencent.qcloud.core.task;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class TaskExecutors {
    public static final ThreadPoolExecutor COMMAND_EXECUTOR = new ThreadPoolExecutor(5, 5, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(Integer.MAX_VALUE), new a("Command-", 8));
    public static final ThreadPoolExecutor UPLOAD_EXECUTOR = new ThreadPoolExecutor(2, 2, 5, TimeUnit.SECONDS, new PriorityBlockingQueue(), new a("Upload-", 3));
    public static final ThreadPoolExecutor DOWNLOAD_EXECUTOR = new ThreadPoolExecutor(3, 3, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(Integer.MAX_VALUE), new a("Download-", 3));
    public static final e.u.c.a.c.a UI_THREAD_EXECUTOR = new e.u.c.a.c.a();

    /* loaded from: classes2.dex */
    public static final class a implements ThreadFactory {

        /* renamed from: b  reason: collision with root package name */
        public final AtomicInteger f6390b = new AtomicInteger(1);

        /* renamed from: c  reason: collision with root package name */
        public final String f6391c;

        /* renamed from: d  reason: collision with root package name */
        public final int f6392d;

        public a(String str, int i2) {
            this.f6391c = str;
            this.f6392d = i2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "QCloud-" + this.f6391c + this.f6390b.getAndIncrement());
            thread.setDaemon(false);
            thread.setPriority(this.f6392d);
            return thread;
        }
    }

    static {
        UPLOAD_EXECUTOR.allowCoreThreadTimeOut(true);
        COMMAND_EXECUTOR.allowCoreThreadTimeOut(true);
        DOWNLOAD_EXECUTOR.allowCoreThreadTimeOut(true);
    }
}
