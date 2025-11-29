package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable {

    /* renamed from: a */
    public static final Runnable f26583a = new DoNothingRunnable();

    /* renamed from: b */
    public static final Runnable f26584b = new DoNothingRunnable();

    /* renamed from: c */
    public static final Runnable f26585c = new DoNothingRunnable();

    /* loaded from: classes2.dex */
    private static final class DoNothingRunnable implements Runnable {
        public DoNothingRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* renamed from: a */
    public abstract void mo16708a(T t, Throwable th);

    /* renamed from: b */
    public final void m16796b() {
        Runnable runnable = get();
        if ((runnable instanceof Thread) && compareAndSet(runnable, f26584b)) {
            try {
                ((Thread) runnable).interrupt();
            } finally {
                if (getAndSet(f26583a) == f26585c) {
                    LockSupport.unpark((Thread) runnable);
                }
            }
        }
    }

    /* renamed from: c */
    public abstract boolean mo16707c();

    /* renamed from: d */
    public abstract T mo16706d() throws Exception;

    /* renamed from: e */
    public abstract String mo16705e();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to lock block: B:8:0x002e
        	at jadx.core.dex.nodes.BlockNode.lock(BlockNode.java:79)
        	at jadx.core.utils.ImmutableList.forEach(ImmutableList.java:113)
        	at jadx.core.dex.nodes.MethodNode.finishBasicBlocks(MethodNode.java:312)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Dominance frontier not set for block: B:8:0x002e
        	at jadx.core.dex.nodes.BlockNode.lock(BlockNode.java:76)
        	... 4 more
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.InterruptibleTask.run():void");
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = get();
        if (runnable == f26583a) {
            str = "running=[DONE]";
        } else if (runnable == f26584b) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + mo16705e();
    }
}
