package com.tencent.qcloud.core.task;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p452u.p462c.p463a.p466c.UIThreadExecutor;

/* loaded from: classes2.dex */
public class TaskExecutors {
    public static final ThreadPoolExecutor COMMAND_EXECUTOR = new ThreadPoolExecutor(5, 5, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(Integer.MAX_VALUE), new ThreadFactoryC3466a("Command-", 8));
    public static final ThreadPoolExecutor UPLOAD_EXECUTOR = new ThreadPoolExecutor(2, 2, 5, TimeUnit.SECONDS, new PriorityBlockingQueue(), new ThreadFactoryC3466a("Upload-", 3));
    public static final ThreadPoolExecutor DOWNLOAD_EXECUTOR = new ThreadPoolExecutor(3, 3, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(Integer.MAX_VALUE), new ThreadFactoryC3466a("Download-", 3));
    public static final UIThreadExecutor UI_THREAD_EXECUTOR = new UIThreadExecutor();

    /* renamed from: com.tencent.qcloud.core.task.TaskExecutors$a */
    /* loaded from: classes2.dex */
    public static final class ThreadFactoryC3466a implements ThreadFactory {

        /* renamed from: b */
        public final AtomicInteger f10365b = new AtomicInteger(1);

        /* renamed from: c */
        public final String f10366c;

        /* renamed from: d */
        public final int f10367d;

        public ThreadFactoryC3466a(String str, int i) {
            this.f10366c = str;
            this.f10367d = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "QCloud-" + this.f10366c + this.f10365b.getAndIncrement());
            thread.setDaemon(false);
            thread.setPriority(this.f10367d);
            return thread;
        }
    }

    static {
        UPLOAD_EXECUTOR.allowCoreThreadTimeOut(true);
        COMMAND_EXECUTOR.allowCoreThreadTimeOut(true);
        DOWNLOAD_EXECUTOR.allowCoreThreadTimeOut(true);
    }
}
