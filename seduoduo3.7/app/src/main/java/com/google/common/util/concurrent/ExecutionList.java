package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class ExecutionList {

    /* renamed from: a */
    public static final Logger f26528a = Logger.getLogger(ExecutionList.class.getName());

    /* renamed from: b */
    public RunnableExecutorPair f26529b;

    /* renamed from: c */
    public boolean f26530c;

    /* loaded from: classes2.dex */
    private static final class RunnableExecutorPair {

        /* renamed from: a */
        public final Runnable f26531a;

        /* renamed from: b */
        public final Executor f26532b;

        /* renamed from: c */
        public RunnableExecutorPair f26533c;

        public RunnableExecutorPair(Runnable runnable, Executor executor, RunnableExecutorPair runnableExecutorPair) {
            this.f26531a = runnable;
            this.f26532b = executor;
            this.f26533c = runnableExecutorPair;
        }
    }

    /* renamed from: b */
    public static void m16815b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = f26528a;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* renamed from: a */
    public void m16816a(Runnable runnable, Executor executor) {
        Preconditions.m19034a(runnable, "Runnable was null.");
        Preconditions.m19034a(executor, "Executor was null.");
        synchronized (this) {
            if (!this.f26530c) {
                this.f26529b = new RunnableExecutorPair(runnable, executor, this.f26529b);
            } else {
                m16815b(runnable, executor);
            }
        }
    }

    /* renamed from: a */
    public void m16817a() {
        synchronized (this) {
            if (!this.f26530c) {
                this.f26530c = true;
                RunnableExecutorPair runnableExecutorPair = this.f26529b;
                this.f26529b = null;
                RunnableExecutorPair runnableExecutorPair2 = runnableExecutorPair;
                RunnableExecutorPair runnableExecutorPair3 = null;
                while (runnableExecutorPair2 != null) {
                    RunnableExecutorPair runnableExecutorPair4 = runnableExecutorPair2.f26533c;
                    runnableExecutorPair2.f26533c = runnableExecutorPair3;
                    runnableExecutorPair3 = runnableExecutorPair2;
                    runnableExecutorPair2 = runnableExecutorPair4;
                }
                while (runnableExecutorPair3 != null) {
                    m16815b(runnableExecutorPair3.f26531a, runnableExecutorPair3.f26532b);
                    runnableExecutorPair3 = runnableExecutorPair3.f26533c;
                }
            }
        }
    }
}
