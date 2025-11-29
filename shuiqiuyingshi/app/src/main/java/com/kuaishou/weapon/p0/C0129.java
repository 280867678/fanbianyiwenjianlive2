package com.kuaishou.weapon.p0;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.kuaishou.weapon.p0.ʽˆ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0129 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final C0129 f184 = new C0129();

    /* renamed from: ʽ  reason: contains not printable characters */
    public static final int f185 = 3;

    /* renamed from: ʾ  reason: contains not printable characters */
    public static final int f186 = 6;

    /* renamed from: ʻ  reason: contains not printable characters */
    public final ThreadPoolExecutor f187 = new ThreadPoolExecutor(3, 6, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(10), new RejectedExecutionHandlerC0130());

    /* renamed from: com.kuaishou.weapon.p0.ʽˆ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RejectedExecutionHandlerC0130 implements RejectedExecutionHandler {
        public RejectedExecutionHandlerC0130() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0129 m1680() {
        return f184;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1681(Runnable runnable) {
        if (runnable != null) {
            try {
                this.f187.execute(runnable);
            } catch (Exception unused) {
            }
        }
    }
}
