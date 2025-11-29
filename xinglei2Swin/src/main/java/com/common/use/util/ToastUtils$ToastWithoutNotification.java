package com.common.use.util;

import android.view.View;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import android.widget.Toast;
import com.common.use.util.ToastUtils.AbsToast;
import com.common.use.util.Utils.OnActivityDestroyedListener;

class ToastUtils$ToastWithoutNotification extends AbsToast {
    private static final OnActivityDestroyedListener LISTENER = new ToastUtils$ToastWithoutNotification$1();
    private LayoutParams mParams = new LayoutParams();
    private View mView;
    private WindowManager mWM;

    public void show() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.common.use.util.ToastUtils$ToastWithoutNotification.show():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r5.mToast;
        r0 = r0.getView();
        r5.mView = r0;
        r0 = r5.mView;
        if (r0 != 0) goto L_0x000d;
        return;
        r0 = r5.mToast;
        r0 = r0.getView();
        r0 = r0.getContext();
        r1 = android.os.Build.VERSION.SDK_INT;
        r2 = "window";
        r3 = 25;
        if (r1 >= r3) goto L_0x002f;
        r1 = r0.getSystemService(r2);
        r1 = (android.view.WindowManager) r1;
        r5.mWM = r1;
        r1 = r5.mParams;
        r2 = 2005; // 0x7d5 float:2.81E-42 double:9.906E-321;
        r1.type = r2;
        goto L_0x0080;
        if (r1 != r3) goto L_0x0072;
        r1 = com.common.use.util.Utils.getTopActivityOrApp();
        r2 = r1 instanceof android.app.Activity;
        r3 = "ToastUtils";
        if (r2 != 0) goto L_0x0041;
        r0 = "Couldn't get top Activity.";
        android.util.Log.e(r3, r0);
        return;
        r1 = (android.app.Activity) r1;
        r2 = r1.isFinishing();
        if (r2 != 0) goto L_0x005d;
        r2 = r1.isDestroyed();
        if (r2 == 0) goto L_0x0050;
        goto L_0x005d;
        r1 = r1.getWindowManager();
        r5.mWM = r1;
        r1 = r5.mParams;
        r2 = 99;
        r1.type = r2;
        goto L_0x0080;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r1);
        r1 = " is useless";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.e(r3, r0);
        return;
        r1 = r0.getSystemService(r2);
        r1 = (android.view.WindowManager) r1;
        r5.mWM = r1;
        r1 = r5.mParams;
        r2 = 2037; // 0x7f5 float:2.854E-42 double:1.0064E-320;
        r1.type = r2;
        r0 = r0.getResources();
        r0 = r0.getConfiguration();
        r1 = android.os.Build.VERSION.SDK_INT;
        r2 = 17;
        if (r1 < r2) goto L_0x009d;
        r1 = r5.mToast;
        r1 = r1.getGravity();
        r0 = r0.getLayoutDirection();
        r0 = android.view.Gravity.getAbsoluteGravity(r1, r0);
        goto L_0x00a3;
        r0 = r5.mToast;
        r0 = r0.getGravity();
        r1 = r5.mParams;
        r2 = r5.mToast;
        r2 = r2.getYOffset();
        r1.y = r2;
        r1 = r5.mParams;
        r2 = -2;
        r1.height = r2;
        r1.width = r2;
        r2 = -3;
        r1.format = r2;
        r2 = 16973828; // 0x1030004 float:2.406091E-38 double:8.3861853E-317;
        r1.windowAnimations = r2;
        r2 = "ToastWithoutNotification";
        r1.setTitle(r2);
        r1 = r5.mParams;
        r2 = 152; // 0x98 float:2.13E-43 double:7.5E-322;
        r1.flags = r2;
        r1.gravity = r0;
        r2 = r0 & 7;
        r3 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r4 = 7;
        if (r2 != r4) goto L_0x00d2;
        r1.horizontalWeight = r3;
        r1 = 112; // 0x70 float:1.57E-43 double:5.53E-322;
        r0 = r0 & r1;
        if (r0 != r1) goto L_0x00db;
        r0 = r5.mParams;
        r0.verticalWeight = r3;
        r0 = r5.mParams;
        r1 = r5.mToast;
        r1 = r1.getXOffset();
        r0.x = r1;
        r0 = r5.mParams;
        r1 = com.common.use.util.Utils.getApp();
        r1 = r1.getPackageName();
        r0.packageName = r1;
        r0 = r5.mWM;
        if (r0 == 0) goto L_0x0100;
        r0 = r5.mWM;
        r1 = r5.mView;
        r2 = r5.mParams;
        r0.addView(r1, r2);
        goto L_0x0100;
        r0 = com.common.use.util.ToastUtils.access$1100();
        r1 = new com.common.use.util.ToastUtils$ToastWithoutNotification$2;
        r1.<init>(r5);
        r2 = r5.mToast;
        r2 = r2.getDuration();
        if (r2 != 0) goto L_0x0114;
        r2 = 2000; // 0x7d0 float:2.803E-42 double:9.88E-321;
        goto L_0x0116;
        r2 = 3500; // 0xdac float:4.905E-42 double:1.729E-320;
        r0.postDelayed(r1, r2);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.common.use.util.ToastUtils$ToastWithoutNotification.show():void");
    }

    ToastUtils$ToastWithoutNotification(Toast toast) {
        super(toast);
    }

    public void cancel() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mWM;	 Catch:{ Exception -> 0x000b }
        if (r0 == 0) goto L_0x000b;	 Catch:{ Exception -> 0x000b }
    L_0x0004:
        r0 = r2.mWM;	 Catch:{ Exception -> 0x000b }
        r1 = r2.mView;	 Catch:{ Exception -> 0x000b }
        r0.removeViewImmediate(r1);	 Catch:{ Exception -> 0x000b }
    L_0x000b:
        r0 = 0;
        r2.mView = r0;
        r2.mWM = r0;
        r2.mToast = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.common.use.util.ToastUtils$ToastWithoutNotification.cancel():void");
    }
}
