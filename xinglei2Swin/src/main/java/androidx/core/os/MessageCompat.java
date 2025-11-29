package androidx.core.os;

public final class MessageCompat {
    private static boolean sTryIsAsynchronous = true;
    private static boolean sTrySetAsynchronous = true;

    @android.annotation.SuppressLint({"NewApi"})
    public static void setAsynchronous(@androidx.annotation.NonNull android.os.Message r2, boolean r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 22;
        if (r0 < r1) goto L_0x000a;
    L_0x0006:
        r2.setAsynchronous(r3);
        return;
    L_0x000a:
        r1 = sTrySetAsynchronous;
        if (r1 == 0) goto L_0x0019;
    L_0x000e:
        r1 = 16;
        if (r0 < r1) goto L_0x0019;
    L_0x0012:
        r2.setAsynchronous(r3);	 Catch:{ NoSuchMethodError -> 0x0016 }
        goto L_0x0019;
    L_0x0016:
        r2 = 0;
        sTrySetAsynchronous = r2;
    L_0x0019:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.MessageCompat.setAsynchronous(android.os.Message, boolean):void");
    }

    @android.annotation.SuppressLint({"NewApi"})
    public static boolean isAsynchronous(@androidx.annotation.NonNull android.os.Message r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 22;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r3 = r3.isAsynchronous();
        return r3;
    L_0x000b:
        r1 = sTryIsAsynchronous;
        r2 = 0;
        if (r1 == 0) goto L_0x001b;
    L_0x0010:
        r1 = 16;
        if (r0 < r1) goto L_0x001b;
    L_0x0014:
        r3 = r3.isAsynchronous();	 Catch:{ NoSuchMethodError -> 0x0019 }
        return r3;
    L_0x0019:
        sTryIsAsynchronous = r2;
    L_0x001b:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.MessageCompat.isAsynchronous(android.os.Message):boolean");
    }

    private MessageCompat() {
    }
}
