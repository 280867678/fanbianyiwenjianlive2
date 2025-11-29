package com.yalantis1.ucrop1.immersion;

import android.app.Activity;
import android.os.Build.VERSION;

public class CropLightStatusBarUtils {
    public static void setLightStatusBarAboveAPI23(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        if (VERSION.SDK_INT >= 23) {
            setLightStatusBar(activity, z, z2, z3, z4);
        }
    }

    public static void setLightStatusBar(Activity activity, boolean z) {
        setLightStatusBar(activity, false, false, false, z);
    }

    public static void setLightStatusBar(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        int lightStatausBarAvailableRomType = CropRomUtils.getLightStatausBarAvailableRomType();
        if (lightStatausBarAvailableRomType != 1) {
            if (lightStatausBarAvailableRomType == 2) {
                setFlymeLightStatusBar(activity, z, z2, z3, z4);
            } else if (lightStatausBarAvailableRomType == 3) {
                setAndroidNativeLightStatusBar(activity, z, z2, z3, z4);
            }
        } else if (CropRomUtils.getMIUIVersionCode() >= 7) {
            setAndroidNativeLightStatusBar(activity, z, z2, z3, z4);
        } else {
            setMIUILightStatusBar(activity, z, z2, z3, z4);
        }
    }

    private static boolean setMIUILightStatusBar(android.app.Activity r8, boolean r9, boolean r10, boolean r11, boolean r12) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        initStatusBarStyle(r8, r9, r10);
        r0 = r8.getWindow();
        r0 = r0.getClass();
        r1 = 0;
        r2 = "android.view.MiuiWindowManager$LayoutParams";	 Catch:{ Exception -> 0x0049 }
        r2 = java.lang.Class.forName(r2);	 Catch:{ Exception -> 0x0049 }
        r3 = "EXTRA_FLAG_STATUS_BAR_DARK_MODE";	 Catch:{ Exception -> 0x0049 }
        r3 = r2.getField(r3);	 Catch:{ Exception -> 0x0049 }
        r2 = r3.getInt(r2);	 Catch:{ Exception -> 0x0049 }
        r3 = "setExtraFlags";	 Catch:{ Exception -> 0x0049 }
        r4 = 2;	 Catch:{ Exception -> 0x0049 }
        r5 = new java.lang.Class[r4];	 Catch:{ Exception -> 0x0049 }
        r6 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x0049 }
        r5[r1] = r6;	 Catch:{ Exception -> 0x0049 }
        r6 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x0049 }
        r7 = 1;	 Catch:{ Exception -> 0x0049 }
        r5[r7] = r6;	 Catch:{ Exception -> 0x0049 }
        r0 = r0.getMethod(r3, r5);	 Catch:{ Exception -> 0x0049 }
        r3 = r8.getWindow();	 Catch:{ Exception -> 0x0049 }
        r4 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x0049 }
        if (r12 == 0) goto L_0x0038;	 Catch:{ Exception -> 0x0049 }
    L_0x0036:
        r5 = r2;	 Catch:{ Exception -> 0x0049 }
        goto L_0x0039;	 Catch:{ Exception -> 0x0049 }
    L_0x0038:
        r5 = 0;	 Catch:{ Exception -> 0x0049 }
    L_0x0039:
        r5 = java.lang.Integer.valueOf(r5);	 Catch:{ Exception -> 0x0049 }
        r4[r1] = r5;	 Catch:{ Exception -> 0x0049 }
        r2 = java.lang.Integer.valueOf(r2);	 Catch:{ Exception -> 0x0049 }
        r4[r7] = r2;	 Catch:{ Exception -> 0x0049 }
        r0.invoke(r3, r4);	 Catch:{ Exception -> 0x0049 }
        return r7;
    L_0x0049:
        setAndroidNativeLightStatusBar(r8, r9, r10, r11, r12);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.immersion.CropLightStatusBarUtils.setMIUILightStatusBar(android.app.Activity, boolean, boolean, boolean, boolean):boolean");
    }

    private static boolean setFlymeLightStatusBar(android.app.Activity r6, boolean r7, boolean r8, boolean r9, boolean r10) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 1;
        r1 = 0;
        if (r6 == 0) goto L_0x004f;
    L_0x0004:
        initStatusBarStyle(r6, r7, r8);
        r2 = r6.getWindow();	 Catch:{ Exception -> 0x004a }
        r2 = r2.getAttributes();	 Catch:{ Exception -> 0x004a }
        r3 = android.view.WindowManager.LayoutParams.class;	 Catch:{ Exception -> 0x004a }
        r4 = "MEIZU_FLAG_DARK_STATUS_BAR_ICON";	 Catch:{ Exception -> 0x004a }
        r3 = r3.getDeclaredField(r4);	 Catch:{ Exception -> 0x004a }
        r4 = android.view.WindowManager.LayoutParams.class;	 Catch:{ Exception -> 0x004a }
        r5 = "meizuFlags";	 Catch:{ Exception -> 0x004a }
        r4 = r4.getDeclaredField(r5);	 Catch:{ Exception -> 0x004a }
        r3.setAccessible(r0);	 Catch:{ Exception -> 0x004a }
        r4.setAccessible(r0);	 Catch:{ Exception -> 0x004a }
        r5 = 0;	 Catch:{ Exception -> 0x004a }
        r3 = r3.getInt(r5);	 Catch:{ Exception -> 0x004a }
        r5 = r4.getInt(r2);	 Catch:{ Exception -> 0x004a }
        if (r10 == 0) goto L_0x0032;	 Catch:{ Exception -> 0x004a }
    L_0x0030:
        r3 = r3 | r5;	 Catch:{ Exception -> 0x004a }
        goto L_0x0035;	 Catch:{ Exception -> 0x004a }
    L_0x0032:
        r3 = r3 ^ -1;	 Catch:{ Exception -> 0x004a }
        r3 = r3 & r5;	 Catch:{ Exception -> 0x004a }
    L_0x0035:
        r4.setInt(r2, r3);	 Catch:{ Exception -> 0x004a }
        r3 = r6.getWindow();	 Catch:{ Exception -> 0x004a }
        r3.setAttributes(r2);	 Catch:{ Exception -> 0x004a }
        r1 = com.yalantis1.ucrop1.immersion.CropRomUtils.getFlymeVersion();	 Catch:{ Exception -> 0x004b }
        r2 = 7;	 Catch:{ Exception -> 0x004b }
        if (r1 < r2) goto L_0x0050;	 Catch:{ Exception -> 0x004b }
    L_0x0046:
        setAndroidNativeLightStatusBar(r6, r7, r8, r9, r10);	 Catch:{ Exception -> 0x004b }
        goto L_0x0050;
    L_0x004a:
        r0 = 0;
    L_0x004b:
        setAndroidNativeLightStatusBar(r6, r7, r8, r9, r10);
        goto L_0x0050;
    L_0x004f:
        r0 = 0;
    L_0x0050:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.immersion.CropLightStatusBarUtils.setFlymeLightStatusBar(android.app.Activity, boolean, boolean, boolean, boolean):boolean");
    }

    @android.annotation.TargetApi(11)
    private static void setAndroidNativeLightStatusBar(android.app.Activity r2, boolean r3, boolean r4, boolean r5, boolean r6) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 23;
        if (r5 == 0) goto L_0x0065;
    L_0x0004:
        r2 = r2.getWindow();	 Catch:{ Exception -> 0x007d }
        r5 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x007d }
        r1 = 21;	 Catch:{ Exception -> 0x007d }
        if (r5 < r1) goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x000e:
        if (r3 == 0) goto L_0x002c;	 Catch:{ Exception -> 0x007d }
    L_0x0010:
        if (r4 == 0) goto L_0x002c;	 Catch:{ Exception -> 0x007d }
    L_0x0012:
        if (r6 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x007d }
    L_0x0014:
        r3 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x007d }
        if (r3 < r0) goto L_0x0022;	 Catch:{ Exception -> 0x007d }
    L_0x0018:
        r2 = r2.getDecorView();	 Catch:{ Exception -> 0x007d }
        r3 = 8448; // 0x2100 float:1.1838E-41 double:4.174E-320;	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r3);	 Catch:{ Exception -> 0x007d }
        goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x0022:
        r2 = r2.getDecorView();	 Catch:{ Exception -> 0x007d }
        r3 = 256; // 0x100 float:3.59E-43 double:1.265E-321;	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r3);	 Catch:{ Exception -> 0x007d }
        goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x002c:
        r5 = 9472; // 0x2500 float:1.3273E-41 double:4.68E-320;	 Catch:{ Exception -> 0x007d }
        r1 = 1280; // 0x500 float:1.794E-42 double:6.324E-321;	 Catch:{ Exception -> 0x007d }
        if (r3 != 0) goto L_0x004a;	 Catch:{ Exception -> 0x007d }
    L_0x0032:
        if (r4 != 0) goto L_0x004a;	 Catch:{ Exception -> 0x007d }
    L_0x0034:
        if (r6 == 0) goto L_0x0042;	 Catch:{ Exception -> 0x007d }
    L_0x0036:
        r3 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x007d }
        if (r3 < r0) goto L_0x0042;	 Catch:{ Exception -> 0x007d }
    L_0x003a:
        r2 = r2.getDecorView();	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r5);	 Catch:{ Exception -> 0x007d }
        goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x0042:
        r2 = r2.getDecorView();	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r1);	 Catch:{ Exception -> 0x007d }
        goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x004a:
        if (r3 != 0) goto L_0x0064;	 Catch:{ Exception -> 0x007d }
    L_0x004c:
        if (r4 == 0) goto L_0x0064;	 Catch:{ Exception -> 0x007d }
    L_0x004e:
        if (r6 == 0) goto L_0x005c;	 Catch:{ Exception -> 0x007d }
    L_0x0050:
        r3 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x007d }
        if (r3 < r0) goto L_0x005c;	 Catch:{ Exception -> 0x007d }
    L_0x0054:
        r2 = r2.getDecorView();	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r5);	 Catch:{ Exception -> 0x007d }
        goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x005c:
        r2 = r2.getDecorView();	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r1);	 Catch:{ Exception -> 0x007d }
        goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x0064:
        return;	 Catch:{ Exception -> 0x007d }
    L_0x0065:
        r2 = r2.getWindow();	 Catch:{ Exception -> 0x007d }
        r2 = r2.getDecorView();	 Catch:{ Exception -> 0x007d }
        if (r6 == 0) goto L_0x0079;	 Catch:{ Exception -> 0x007d }
    L_0x006f:
        r3 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x007d }
        if (r3 < r0) goto L_0x0079;	 Catch:{ Exception -> 0x007d }
    L_0x0073:
        r3 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r3);	 Catch:{ Exception -> 0x007d }
        goto L_0x007d;	 Catch:{ Exception -> 0x007d }
    L_0x0079:
        r3 = 0;	 Catch:{ Exception -> 0x007d }
        r2.setSystemUiVisibility(r3);	 Catch:{ Exception -> 0x007d }
    L_0x007d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.immersion.CropLightStatusBarUtils.setAndroidNativeLightStatusBar(android.app.Activity, boolean, boolean, boolean, boolean):void");
    }

    private static void initStatusBarStyle(Activity activity, boolean z, boolean z2) {
        if (VERSION.SDK_INT < 16) {
            return;
        }
        if (z && z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(true);
        } else if (!z && !z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else if (!z && z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        }
    }
}
