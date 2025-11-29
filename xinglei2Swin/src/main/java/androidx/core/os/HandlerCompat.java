package androidx.core.os;

import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class HandlerCompat {
    private static final String TAG = "HandlerCompat";

    @androidx.annotation.NonNull
    public static android.os.Handler createAsync(@androidx.annotation.NonNull android.os.Looper r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 28;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r7 = android.os.Handler.createAsync(r7);
        return r7;
    L_0x000b:
        r1 = 16;
        if (r0 < r1) goto L_0x005b;
    L_0x000f:
        r0 = android.os.Handler.class;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r1 = 3;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r2 = new java.lang.Class[r1];	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r3 = android.os.Looper.class;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r4 = 0;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r2[r4] = r3;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r3 = android.os.Handler.Callback.class;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r5 = 1;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r2[r5] = r3;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r3 = java.lang.Boolean.TYPE;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r6 = 2;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r2[r6] = r3;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r0 = r0.getDeclaredConstructor(r2);	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r1 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r1[r4] = r7;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r2 = 0;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r1[r5] = r2;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r2 = java.lang.Boolean.valueOf(r5);	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r1[r6] = r2;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r0 = r0.newInstance(r1);	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        r0 = (android.os.Handler) r0;	 Catch:{ IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, IllegalAccessException -> 0x0054, InvocationTargetException -> 0x003b }
        return r0;
    L_0x003b:
        r7 = move-exception;
        r7 = r7.getCause();
        r0 = r7 instanceof java.lang.RuntimeException;
        if (r0 != 0) goto L_0x0051;
    L_0x0044:
        r0 = r7 instanceof java.lang.Error;
        if (r0 == 0) goto L_0x004b;
    L_0x0048:
        r7 = (java.lang.Error) r7;
        throw r7;
    L_0x004b:
        r0 = new java.lang.RuntimeException;
        r0.<init>(r7);
        throw r0;
    L_0x0051:
        r7 = (java.lang.RuntimeException) r7;
        throw r7;
    L_0x0054:
        r0 = "HandlerCompat";
        r1 = "Unable to invoke Handler(Looper, Callback, boolean) constructor";
        android.util.Log.v(r0, r1);
    L_0x005b:
        r0 = new android.os.Handler;
        r0.<init>(r7);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.createAsync(android.os.Looper):android.os.Handler");
    }

    @androidx.annotation.NonNull
    public static android.os.Handler createAsync(@androidx.annotation.NonNull android.os.Looper r7, @androidx.annotation.NonNull android.os.Handler.Callback r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 28;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r7 = android.os.Handler.createAsync(r7, r8);
        return r7;
    L_0x000b:
        r1 = 16;
        if (r0 < r1) goto L_0x005a;
    L_0x000f:
        r0 = android.os.Handler.class;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r1 = 3;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r2 = new java.lang.Class[r1];	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r3 = android.os.Looper.class;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r4 = 0;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r2[r4] = r3;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r3 = android.os.Handler.Callback.class;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r5 = 1;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r2[r5] = r3;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r3 = java.lang.Boolean.TYPE;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r6 = 2;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r2[r6] = r3;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r0 = r0.getDeclaredConstructor(r2);	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r1 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r1[r4] = r7;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r1[r5] = r8;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r2 = java.lang.Boolean.valueOf(r5);	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r1[r6] = r2;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r0 = r0.newInstance(r1);	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        r0 = (android.os.Handler) r0;	 Catch:{ IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, IllegalAccessException -> 0x0053, InvocationTargetException -> 0x003a }
        return r0;
    L_0x003a:
        r7 = move-exception;
        r7 = r7.getCause();
        r8 = r7 instanceof java.lang.RuntimeException;
        if (r8 != 0) goto L_0x0050;
    L_0x0043:
        r8 = r7 instanceof java.lang.Error;
        if (r8 == 0) goto L_0x004a;
    L_0x0047:
        r7 = (java.lang.Error) r7;
        throw r7;
    L_0x004a:
        r8 = new java.lang.RuntimeException;
        r8.<init>(r7);
        throw r8;
    L_0x0050:
        r7 = (java.lang.RuntimeException) r7;
        throw r7;
    L_0x0053:
        r0 = "HandlerCompat";
        r1 = "Unable to invoke Handler(Looper, Callback, boolean) constructor";
        android.util.Log.v(r0, r1);
    L_0x005a:
        r0 = new android.os.Handler;
        r0.<init>(r7, r8);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.createAsync(android.os.Looper, android.os.Handler$Callback):android.os.Handler");
    }

    public static boolean postDelayed(@NonNull Handler handler, @NonNull Runnable runnable, @Nullable Object obj, long j) {
        if (VERSION.SDK_INT >= 28) {
            return handler.postDelayed(runnable, obj, j);
        }
        runnable = Message.obtain(handler, runnable);
        runnable.obj = obj;
        return handler.sendMessageDelayed(runnable, j);
    }

    private HandlerCompat() {
    }
}
