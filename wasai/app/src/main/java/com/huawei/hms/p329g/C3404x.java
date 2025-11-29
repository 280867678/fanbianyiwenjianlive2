package com.huawei.hms.p329g;

import cn.jiguang.internal.JConstants;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.hms.g.x */
/* loaded from: classes.dex */
public class C3404x {

    /* renamed from: a */
    private ThreadPoolExecutor f15999a = new ThreadPoolExecutor(0, 1, JConstants.MIN, TimeUnit.MILLISECONDS, new LinkedBlockingQueue((int) GLMapStaticValue.TMC_REFRESH_TIMELIMIT));

    /* renamed from: e */
    private static C3404x f15998e = new C3404x();

    /* renamed from: d */
    private static C3404x f15997d = new C3404x();

    /* renamed from: b */
    private static C3404x f15995b = new C3404x();

    /* renamed from: c */
    private static C3404x f15996c = new C3404x();

    /* renamed from: com.huawei.hms.g.x$a */
    /* loaded from: classes.dex */
    private static class RunnableC3405a implements Runnable {

        /* renamed from: a */
        private Runnable f16000a;

        public RunnableC3405a(Runnable runnable) {
            this.f16000a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f16000a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    C3385g.m8413c("TaskThread", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    private C3404x() {
    }

    /* renamed from: a */
    public static C3404x m8345a() {
        return f15995b;
    }

    /* renamed from: b */
    public static C3404x m8343b() {
        return f15996c;
    }

    /* renamed from: a */
    public void m8344a(AbstractRunnableC3403w wVar) {
        try {
            this.f15999a.execute(new RunnableC3405a(wVar));
        } catch (RejectedExecutionException unused) {
            C3385g.m8413c("TaskThread", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}
