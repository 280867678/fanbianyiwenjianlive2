package me.jessyan.autosize.utils;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.eclipsesource.v8.Platform;

public class ScreenUtils {
    public static int[] getRawScreenSize(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: me.jessyan.autosize.utils.ScreenUtils.getRawScreenSize(android.content.Context):int[]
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
        r0 = 2;
        r0 = new int[r0];
        r1 = "window";
        r10 = r10.getSystemService(r1);
        r10 = (android.view.WindowManager) r10;
        r10 = r10.getDefaultDisplay();
        r1 = new android.util.DisplayMetrics;
        r1.<init>();
        r10.getMetrics(r1);
        r2 = r1.widthPixels;
        r1 = r1.heightPixels;
        r3 = android.os.Build.VERSION.SDK_INT;
        r4 = 17;
        r5 = 0;
        r6 = 14;
        if (r3 < r6) goto L_0x0054;
        if (r3 >= r4) goto L_0x0054;
        r3 = android.view.Display.class;
        r6 = "getRawWidth";
        r7 = new java.lang.Class[r5];
        r3 = r3.getMethod(r6, r7);
        r6 = new java.lang.Object[r5];
        r3 = r3.invoke(r10, r6);
        r3 = (java.lang.Integer) r3;
        r2 = r3.intValue();
        r3 = android.view.Display.class;
        r6 = "getRawHeight";
        r7 = new java.lang.Class[r5];
        r3 = r3.getMethod(r6, r7);
        r6 = new java.lang.Object[r5];
        r3 = r3.invoke(r10, r6);
        r3 = (java.lang.Integer) r3;
        r1 = r3.intValue();
        goto L_0x0054;
        r3 = android.os.Build.VERSION.SDK_INT;
        r6 = 1;
        if (r3 < r4) goto L_0x0077;
        r3 = new android.graphics.Point;
        r3.<init>();
        r4 = android.view.Display.class;
        r7 = "getRealSize";
        r8 = new java.lang.Class[r6];
        r9 = android.graphics.Point.class;
        r8[r5] = r9;
        r4 = r4.getMethod(r7, r8);
        r7 = new java.lang.Object[r6];
        r7[r5] = r3;
        r4.invoke(r10, r7);
        r2 = r3.x;
        r1 = r3.y;
        r0[r5] = r2;
        r0[r6] = r1;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: me.jessyan.autosize.utils.ScreenUtils.getRawScreenSize(android.content.Context):int[]");
    }

    private ScreenUtils() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static int getStatusBarHeight() {
        int i = 0;
        try {
            int identifier = Resources.getSystem().getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
            if (identifier > 0) {
                i = Resources.getSystem().getDimensionPixelSize(identifier);
            }
        } catch (NotFoundException e) {
            e.printStackTrace();
        }
        return i;
    }

    public static int[] getScreenSize(Context context) {
        int[] iArr = new int[2];
        context = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        context.getMetrics(displayMetrics);
        iArr[0] = displayMetrics.widthPixels;
        iArr[1] = displayMetrics.heightPixels;
        return iArr;
    }

    public static int getHeightOfNavigationBar(Context context) {
        if (VERSION.SDK_INT < 17 || Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0) == 0) {
            return getRawScreenSize(context)[1] - getScreenSize(context)[1];
        }
        return 0;
    }
}
