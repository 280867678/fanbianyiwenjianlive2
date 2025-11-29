package io.agora.rtc.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

public class ThreadUtils {

    public interface BlockingOperation {
        void run() throws InterruptedException;
    }

    public static class ThreadChecker {
        private Thread thread = Thread.currentThread();

        public void checkIsOnValidThread() {
            if (this.thread == null) {
                this.thread = Thread.currentThread();
            }
            if (Thread.currentThread() != this.thread) {
                throw new IllegalStateException("Wrong thread");
            }
        }

        public void detachThread() {
            this.thread = null;
        }
    }

    public static boolean awaitUninterruptibly(java.util.concurrent.CountDownLatch r1, long r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: io.agora.rtc.utils.ThreadUtils.awaitUninterruptibly(java.util.concurrent.CountDownLatch, long):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = android.os.SystemClock.elapsedRealtime();
        r2 = 0;
        r3 = r10;
        r5 = 0;
        r6 = java.util.concurrent.TimeUnit.MILLISECONDS;
        r2 = r9.await(r3, r6);
        goto L_0x001d;
        r5 = 1;
        r3 = android.os.SystemClock.elapsedRealtime();
        r3 = r3 - r0;
        r3 = r10 - r3;
        r6 = 0;
        r8 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1));
        if (r8 > 0) goto L_0x0007;
        if (r5 == 0) goto L_0x0026;
        r9 = java.lang.Thread.currentThread();
        r9.interrupt();
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.utils.ThreadUtils.awaitUninterruptibly(java.util.concurrent.CountDownLatch, long):boolean");
    }

    public static void checkIsOnMainThread() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new IllegalStateException("Not on main thread!");
        }
    }

    public static void executeUninterruptibly(io.agora.rtc.utils.ThreadUtils.BlockingOperation r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
    L_0x0001:
        r1.run();	 Catch:{ InterruptedException -> 0x000e }
        if (r0 == 0) goto L_0x000d;
    L_0x0006:
        r1 = java.lang.Thread.currentThread();
        r1.interrupt();
    L_0x000d:
        return;
    L_0x000e:
        r0 = 1;
        goto L_0x0001;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.utils.ThreadUtils.executeUninterruptibly(io.agora.rtc.utils.ThreadUtils$BlockingOperation):void");
    }

    public static boolean joinUninterruptibly(java.lang.Thread r9, long r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = android.os.SystemClock.elapsedRealtime();
        r2 = 1;
        r3 = 0;
        r3 = r10;
        r5 = 0;
    L_0x0008:
        r6 = 0;
        r8 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1));
        if (r8 <= 0) goto L_0x001b;
    L_0x000e:
        r9.join(r3);	 Catch:{ InterruptedException -> 0x0012 }
        goto L_0x001b;
    L_0x0012:
        r3 = android.os.SystemClock.elapsedRealtime();
        r3 = r3 - r0;
        r3 = r10 - r3;
        r5 = 1;
        goto L_0x0008;
    L_0x001b:
        if (r5 == 0) goto L_0x0024;
    L_0x001d:
        r10 = java.lang.Thread.currentThread();
        r10.interrupt();
    L_0x0024:
        r9 = r9.isAlive();
        r9 = r9 ^ r2;
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.utils.ThreadUtils.joinUninterruptibly(java.lang.Thread, long):boolean");
    }

    public static void joinUninterruptibly(final Thread thread) {
        executeUninterruptibly(new BlockingOperation() {
            public void run() throws InterruptedException {
                thread.join();
            }
        });
    }

    public static void awaitUninterruptibly(final CountDownLatch countDownLatch) {
        executeUninterruptibly(new BlockingOperation() {
            public void run() throws InterruptedException {
                countDownLatch.await();
            }
        });
    }

    public static void waitUninterruptibly(final Object obj) {
        executeUninterruptibly(new BlockingOperation() {
            public void run() throws InterruptedException {
                obj.wait();
            }
        });
    }

    public static <V> V invokeAtFrontUninterruptibly(Handler handler, final Callable<V> callable) {
        if (handler.getLooper().getThread() == Thread.currentThread()) {
            try {
                return callable.call();
            } catch (Handler handler2) {
                throw new RuntimeException(handler2);
            }
        }
        final AnonymousClass1Result anonymousClass1Result = new Object() {
            public V value;
        };
        final AnonymousClass1CaughtException anonymousClass1CaughtException = new Object() {
            Exception e;
        };
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        handler2.post(new Runnable() {
            public void run() {
                try {
                    anonymousClass1Result.value = callable.call();
                } catch (Exception e) {
                    anonymousClass1CaughtException.e = e;
                }
                countDownLatch.countDown();
            }
        });
        awaitUninterruptibly(countDownLatch);
        handler2 = anonymousClass1CaughtException.e;
        if (handler2 == null) {
            return anonymousClass1Result.value;
        }
        callable = new RuntimeException(handler2);
        callable.setStackTrace(concatStackTraces(anonymousClass1CaughtException.e.getStackTrace(), callable.getStackTrace()));
        throw callable;
    }

    public static void invokeAtFrontUninterruptibly(Handler handler, final Runnable runnable) {
        invokeAtFrontUninterruptibly(handler, new Callable<Void>() {
            public Void call() {
                runnable.run();
                return null;
            }
        });
    }

    public static StackTraceElement[] concatStackTraces(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        Object obj = new StackTraceElement[(stackTraceElementArr.length + stackTraceElementArr2.length)];
        System.arraycopy(stackTraceElementArr, 0, obj, 0, stackTraceElementArr.length);
        System.arraycopy(stackTraceElementArr2, 0, obj, stackTraceElementArr.length, stackTraceElementArr2.length);
        return obj;
    }
}
