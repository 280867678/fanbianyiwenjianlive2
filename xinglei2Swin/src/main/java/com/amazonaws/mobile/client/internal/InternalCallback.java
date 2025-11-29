package com.amazonaws.mobile.client.internal;

import android.util.Log;
import com.amazonaws.mobile.client.Callback;
import java.util.concurrent.CountDownLatch;

public class InternalCallback<R> implements Callback<R> {
    private static final String TAG = "InternalCallback";
    private Exception e;
    private CountDownLatch lock;
    private Mode mode;
    private R result;
    private Runnable runnable;
    private Callback<R> userCallback;

    /* renamed from: com.amazonaws.mobile.client.internal.InternalCallback$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobile$client$internal$InternalCallback$Mode = new int[Mode.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.amazonaws.mobile.client.internal.InternalCallback.Mode.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$amazonaws$mobile$client$internal$InternalCallback$Mode = r0;
            r0 = $SwitchMap$com$amazonaws$mobile$client$internal$InternalCallback$Mode;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.amazonaws.mobile.client.internal.InternalCallback.Mode.Callback;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$amazonaws$mobile$client$internal$InternalCallback$Mode;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.amazonaws.mobile.client.internal.InternalCallback.Mode.Async;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$amazonaws$mobile$client$internal$InternalCallback$Mode;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.amazonaws.mobile.client.internal.InternalCallback.Mode.Sync;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$amazonaws$mobile$client$internal$InternalCallback$Mode;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.amazonaws.mobile.client.internal.InternalCallback.Mode.Done;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.internal.InternalCallback.2.<clinit>():void");
        }
    }

    private enum Mode {
        Callback,
        Async,
        Sync,
        Done
    }

    public InternalCallback() {
        this(null);
    }

    public InternalCallback(Callback<R> callback) {
        this.userCallback = callback;
        this.mode = Mode.Callback;
        this.lock = new CountDownLatch(1);
    }

    public void onResult(R r) {
        call(r, null);
    }

    public void onError(Exception exception) {
        call(null, exception);
    }

    private void call(R r, Exception exception) {
        int i = AnonymousClass2.$SwitchMap$com$amazonaws$mobile$client$internal$InternalCallback$Mode[this.mode.ordinal()];
        if (i == 1 || i == 2) {
            if (exception == null) {
                this.userCallback.onResult(r);
            } else {
                this.userCallback.onError(exception);
            }
        } else if (i == 3) {
            this.result = r;
            this.e = exception;
            this.lock.countDown();
        } else if (i == 4) {
            Log.w(TAG, "Library attempted to call user callback twice, expected only once");
        }
        this.mode = Mode.Done;
        this.userCallback = null;
    }

    public void async(final Runnable runnable) {
        if (this.mode == Mode.Done) {
            Log.e(TAG, "Duplicate call to execute code.", new RuntimeException("Internal error, duplicate call"));
        }
        this.mode = Mode.Async;
        this.lock = null;
        new Thread(new Runnable() {
            public void run() {
                try {
                    runnable.run();
                } catch (Exception e) {
                    InternalCallback.this.call(null, e);
                }
            }
        }).start();
    }

    public R await(Runnable runnable) throws Exception {
        if (this.mode == Mode.Done) {
            Log.e(TAG, "Duplicate call to execute code.", new RuntimeException("Internal error, duplicate call"));
        }
        this.mode = Mode.Sync;
        try {
            runnable.run();
            this.lock.await();
        } catch (Runnable runnable2) {
            this.e = runnable2;
        }
        runnable2 = this.e;
        R r = this.result;
        this.e = null;
        this.result = null;
        if (runnable2 == null) {
            return r;
        }
        throw runnable2;
    }
}
