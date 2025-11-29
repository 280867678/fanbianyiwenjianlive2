package com.one.cucumber.p278c;

import android.support.annotation.AbstractC0208af;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.one.cucumber.c.a */
/* loaded from: classes4.dex */
public class C8866a implements AbstractExecutorC8887b {

    /* renamed from: a */
    private static final int f28812a = 3;

    /* renamed from: b */
    private static final int f28813b = 5;

    /* renamed from: c */
    private static final int f28814c = 10;

    /* renamed from: d */
    private static final TimeUnit f28815d = TimeUnit.SECONDS;

    /* renamed from: e */
    private final BlockingQueue<Runnable> f28816e;

    /* renamed from: f */
    private final ThreadPoolExecutor f28817f;

    /* renamed from: g */
    private final ThreadFactory f28818g;

    private C8866a() {
        this.f28816e = new LinkedBlockingQueue();
        this.f28818g = new ThreadFactoryC8869b();
        this.f28817f = new ThreadPoolExecutor(3, 5, 10L, f28815d, this.f28816e, this.f28818g);
    }

    private C8866a(int i, int i2) {
        this.f28816e = new LinkedBlockingQueue();
        this.f28818g = new ThreadFactoryC8869b();
        this.f28817f = new ThreadPoolExecutor(i, i2, 10L, f28815d, this.f28816e, this.f28818g);
    }

    /* renamed from: a */
    public static C8866a m41471a() {
        return C8868a.f28819a;
    }

    /* renamed from: a */
    public static C8866a m41469a(int i, int i2) {
        return new C8866a(i, i2);
    }

    /* renamed from: b */
    public ThreadPoolExecutor m41468b() {
        return this.f28817f;
    }

    /* renamed from: a */
    public static C8866a m41470a(int i) {
        return new C8866a(0, i);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@AbstractC0208af Runnable runnable) {
        this.f28817f.execute(runnable);
    }

    /* renamed from: com.one.cucumber.c.a$a */
    /* loaded from: classes4.dex */
    private static final class C8868a {

        /* renamed from: a */
        static final C8866a f28819a = new C8866a();

        private C8868a() {
        }
    }

    /* renamed from: com.one.cucumber.c.a$b */
    /* loaded from: classes4.dex */
    private static class ThreadFactoryC8869b implements ThreadFactory {

        /* renamed from: a */
        private static final String f28820a = "android_";

        /* renamed from: b */
        private static int f28821b;

        private ThreadFactoryC8869b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@AbstractC0208af Runnable runnable) {
            Thread thread = new Thread(runnable, f28820a + f28821b);
            f28821b = f28821b + 1;
            return thread;
        }
    }
}
