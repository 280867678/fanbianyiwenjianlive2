package androidx.transition;

import java.lang.reflect.Method;

class CanvasUtils {
    private static Method sInorderBarrierMethod;
    private static boolean sOrderMethodsFetched;
    private static Method sReorderBarrierMethod;

    @android.annotation.SuppressLint({"SoonBlockedPrivateApi"})
    static void enableZ(@androidx.annotation.NonNull android.graphics.Canvas r5, boolean r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 21;
        if (r0 >= r1) goto L_0x0007;
    L_0x0006:
        goto L_0x006b;
    L_0x0007:
        r1 = 29;
        if (r0 < r1) goto L_0x0015;
    L_0x000b:
        if (r6 == 0) goto L_0x0011;
    L_0x000d:
        r5.enableZ();
        goto L_0x006b;
    L_0x0011:
        r5.disableZ();
        goto L_0x006b;
    L_0x0015:
        r1 = 28;
        if (r0 == r1) goto L_0x006c;
    L_0x0019:
        r0 = sOrderMethodsFetched;
        r1 = 0;
        if (r0 != 0) goto L_0x0043;
    L_0x001e:
        r0 = 1;
        r2 = android.graphics.Canvas.class;	 Catch:{ NoSuchMethodException -> 0x0041 }
        r3 = "insertReorderBarrier";	 Catch:{ NoSuchMethodException -> 0x0041 }
        r4 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x0041 }
        r2 = r2.getDeclaredMethod(r3, r4);	 Catch:{ NoSuchMethodException -> 0x0041 }
        sReorderBarrierMethod = r2;	 Catch:{ NoSuchMethodException -> 0x0041 }
        r2 = sReorderBarrierMethod;	 Catch:{ NoSuchMethodException -> 0x0041 }
        r2.setAccessible(r0);	 Catch:{ NoSuchMethodException -> 0x0041 }
        r2 = android.graphics.Canvas.class;	 Catch:{ NoSuchMethodException -> 0x0041 }
        r3 = "insertInorderBarrier";	 Catch:{ NoSuchMethodException -> 0x0041 }
        r4 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x0041 }
        r2 = r2.getDeclaredMethod(r3, r4);	 Catch:{ NoSuchMethodException -> 0x0041 }
        sInorderBarrierMethod = r2;	 Catch:{ NoSuchMethodException -> 0x0041 }
        r2 = sInorderBarrierMethod;	 Catch:{ NoSuchMethodException -> 0x0041 }
        r2.setAccessible(r0);	 Catch:{ NoSuchMethodException -> 0x0041 }
    L_0x0041:
        sOrderMethodsFetched = r0;
    L_0x0043:
        if (r6 == 0) goto L_0x0053;
    L_0x0045:
        r0 = sReorderBarrierMethod;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        if (r0 == 0) goto L_0x0053;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
    L_0x0049:
        r0 = sReorderBarrierMethod;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        r2 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        r0.invoke(r5, r2);	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        goto L_0x0053;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
    L_0x0051:
        r5 = move-exception;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        goto L_0x0061;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
    L_0x0053:
        if (r6 != 0) goto L_0x006b;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
    L_0x0055:
        r6 = sInorderBarrierMethod;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        if (r6 == 0) goto L_0x006b;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
    L_0x0059:
        r6 = sInorderBarrierMethod;	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        r0 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        r6.invoke(r5, r0);	 Catch:{ IllegalAccessException -> 0x006b, InvocationTargetException -> 0x0051 }
        goto L_0x006b;
    L_0x0061:
        r6 = new java.lang.RuntimeException;
        r5 = r5.getCause();
        r6.<init>(r5);
        throw r6;
    L_0x006b:
        return;
    L_0x006c:
        r5 = new java.lang.IllegalStateException;
        r6 = "This method doesn't work on Pie!";
        r5.<init>(r6);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.CanvasUtils.enableZ(android.graphics.Canvas, boolean):void");
    }

    private CanvasUtils() {
    }
}
