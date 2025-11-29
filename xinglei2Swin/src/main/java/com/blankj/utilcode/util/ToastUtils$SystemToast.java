package com.blankj.utilcode.util;

import com.blankj.utilcode.util.ToastUtils.AbsToast;

class ToastUtils$SystemToast extends AbsToast {
    ToastUtils$SystemToast(android.widget.Toast r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>(r4);
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 25;
        if (r0 != r1) goto L_0x0034;
    L_0x0009:
        r0 = android.widget.Toast.class;	 Catch:{ Exception -> 0x0034 }
        r1 = "mTN";	 Catch:{ Exception -> 0x0034 }
        r0 = r0.getDeclaredField(r1);	 Catch:{ Exception -> 0x0034 }
        r1 = 1;	 Catch:{ Exception -> 0x0034 }
        r0.setAccessible(r1);	 Catch:{ Exception -> 0x0034 }
        r4 = r0.get(r4);	 Catch:{ Exception -> 0x0034 }
        r0 = r0.getType();	 Catch:{ Exception -> 0x0034 }
        r2 = "mHandler";	 Catch:{ Exception -> 0x0034 }
        r0 = r0.getDeclaredField(r2);	 Catch:{ Exception -> 0x0034 }
        r0.setAccessible(r1);	 Catch:{ Exception -> 0x0034 }
        r1 = r0.get(r4);	 Catch:{ Exception -> 0x0034 }
        r1 = (android.os.Handler) r1;	 Catch:{ Exception -> 0x0034 }
        r2 = new com.blankj.utilcode.util.ToastUtils$SystemToast$SafeHandler;	 Catch:{ Exception -> 0x0034 }
        r2.<init>(r1);	 Catch:{ Exception -> 0x0034 }
        r0.set(r4, r2);	 Catch:{ Exception -> 0x0034 }
    L_0x0034:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ToastUtils$SystemToast.<init>(android.widget.Toast):void");
    }

    public void show() {
        this.mToast.show();
    }

    public void cancel() {
        this.mToast.cancel();
    }
}
