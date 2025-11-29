package com.blankj.utilcode.util;

import android.view.View;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import android.widget.Toast;
import com.blankj.utilcode.util.ToastUtils.AbsToast;
import com.blankj.utilcode.util.Utils.OnActivityDestroyedListener;

class ToastUtils$ToastWithoutNotification extends AbsToast {
    private static final OnActivityDestroyedListener LISTENER = new ToastUtils$ToastWithoutNotification$1();
    private LayoutParams mParams = new LayoutParams();
    private View mView;
    private WindowManager mWM;

    private void realShow() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.blankj.utilcode.util.ToastUtils$ToastWithoutNotification.realShow():void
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
        r0 = r4.mToast;
        if (r0 != 0) goto L_0x0005;
        return;
        r0 = r0.getView();
        r4.mView = r0;
        r0 = r4.mView;
        if (r0 != 0) goto L_0x0010;
        return;
        r0 = r4.mToast;
        r0 = r0.getView();
        r0 = r0.getContext();
        r1 = android.os.Build.VERSION.SDK_INT;
        r2 = 25;
        if (r1 >= r2) goto L_0x0032;
        r1 = "window";
        r0 = r0.getSystemService(r1);
        r0 = (android.view.WindowManager) r0;
        r4.mWM = r0;
        r0 = r4.mParams;
        r1 = 2005; // 0x7d5 float:2.81E-42 double:9.906E-321;
        r0.type = r1;
        goto L_0x0067;
        r0 = com.blankj.utilcode.util.Utils.getTopActivityOrApp();
        r1 = r0 instanceof android.app.Activity;
        r2 = "ToastUtils";
        if (r1 != 0) goto L_0x0042;
        r0 = "Couldn't get top Activity.";
        android.util.Log.e(r2, r0);
        return;
        r0 = (android.app.Activity) r0;
        r1 = r0.isFinishing();
        if (r1 != 0) goto L_0x00f9;
        r1 = r0.isDestroyed();
        if (r1 == 0) goto L_0x0052;
        goto L_0x00f9;
        r1 = r0.getWindowManager();
        r4.mWM = r1;
        r1 = r4.mParams;
        r2 = 99;
        r1.type = r2;
        r1 = com.blankj.utilcode.util.Utils.getActivityLifecycle();
        r2 = LISTENER;
        r1.addOnActivityDestroyedListener(r0, r2);
        r0 = r4.mParams;
        r1 = -2;
        r0.height = r1;
        r0.width = r1;
        r1 = -3;
        r0.format = r1;
        r1 = 16973828; // 0x1030004 float:2.406091E-38 double:8.3861853E-317;
        r0.windowAnimations = r1;
        r1 = "ToastWithoutNotification";
        r0.setTitle(r1);
        r0 = r4.mParams;
        r1 = 152; // 0x98 float:2.13E-43 double:7.5E-322;
        r0.flags = r1;
        r1 = com.blankj.utilcode.util.Utils.getApp();
        r1 = r1.getPackageName();
        r0.packageName = r1;
        r0 = r4.mParams;
        r1 = r4.mToast;
        r1 = r1.getGravity();
        r0.gravity = r1;
        r0 = r4.mParams;
        r1 = r0.gravity;
        r2 = 7;
        r1 = r1 & r2;
        r3 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        if (r1 != r2) goto L_0x00a1;
        r0.horizontalWeight = r3;
        r0 = r4.mParams;
        r1 = r0.gravity;
        r2 = 112; // 0x70 float:1.57E-43 double:5.53E-322;
        r1 = r1 & r2;
        if (r1 != r2) goto L_0x00ac;
        r0.verticalWeight = r3;
        r0 = r4.mParams;
        r1 = r4.mToast;
        r1 = r1.getXOffset();
        r0.x = r1;
        r0 = r4.mParams;
        r1 = r4.mToast;
        r1 = r1.getYOffset();
        r0.y = r1;
        r0 = r4.mParams;
        r1 = r4.mToast;
        r1 = r1.getHorizontalMargin();
        r0.horizontalMargin = r1;
        r0 = r4.mParams;
        r1 = r4.mToast;
        r1 = r1.getVerticalMargin();
        r0.verticalMargin = r1;
        r0 = r4.mWM;
        if (r0 == 0) goto L_0x00e3;
        r0 = r4.mWM;
        r1 = r4.mView;
        r2 = r4.mParams;
        r0.addView(r1, r2);
        goto L_0x00e3;
        r0 = new com.blankj.utilcode.util.ToastUtils$ToastWithoutNotification$3;
        r0.<init>(r4);
        r1 = r4.mToast;
        r1 = r1.getDuration();
        if (r1 != 0) goto L_0x00f3;
        r1 = 2000; // 0x7d0 float:2.803E-42 double:9.88E-321;
        goto L_0x00f5;
        r1 = 3500; // 0xdac float:4.905E-42 double:1.729E-320;
        com.blankj.utilcode.util.Utils.runOnUiThreadDelayed(r0, r1);
        return;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r0);
        r0 = " is useless";
        r1.append(r0);
        r0 = r1.toString();
        android.util.Log.e(r2, r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ToastUtils$ToastWithoutNotification.realShow():void");
    }

    ToastUtils$ToastWithoutNotification(Toast toast) {
        super(toast);
    }

    public void show() {
        Utils.runOnUiThreadDelayed(new ToastUtils$ToastWithoutNotification$2(this), 300);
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
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ToastUtils$ToastWithoutNotification.cancel():void");
    }
}
