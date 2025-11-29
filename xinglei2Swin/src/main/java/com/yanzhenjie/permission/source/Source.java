package com.yanzhenjie.permission.source;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.os.Process;

public abstract class Source {
    private static final String OPSTR_SYSTEM_ALERT_WINDOW = "android:system_alert_window";
    private static final int OP_REQUEST_INSTALL_PACKAGES = 66;
    private AppOpsManager mAppOpsManager;
    private PackageManager mPackageManager;
    private int mTargetSdkVersion;

    public abstract Context getContext();

    public abstract boolean isShowRationalePermission(String str);

    public abstract void startActivity(Intent intent);

    public abstract void startActivityForResult(Intent intent, int i);

    private int getTargetSdkVersion() {
        if (this.mTargetSdkVersion < 14) {
            this.mTargetSdkVersion = getContext().getApplicationInfo().targetSdkVersion;
        }
        return this.mTargetSdkVersion;
    }

    private PackageManager getPackageManager() {
        if (this.mPackageManager == null) {
            this.mPackageManager = getContext().getPackageManager();
        }
        return this.mPackageManager;
    }

    private AppOpsManager getAppOpsManager() {
        if (this.mAppOpsManager == null) {
            this.mAppOpsManager = (AppOpsManager) getContext().getSystemService("appops");
        }
        return this.mAppOpsManager;
    }

    public final boolean canRequestPackageInstalls() {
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
        r8 = this;
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 1;
        r2 = 23;
        if (r0 >= r2) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r2 = 26;
        if (r0 < r2) goto L_0x0065;
    L_0x000c:
        r0 = r8.getTargetSdkVersion();
        if (r0 >= r2) goto L_0x005c;
    L_0x0012:
        r0 = android.app.AppOpsManager.class;
        r2 = "checkOpNoThrow";	 Catch:{ Exception -> 0x005b }
        r3 = 3;	 Catch:{ Exception -> 0x005b }
        r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x005b }
        r5 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x005b }
        r6 = 0;	 Catch:{ Exception -> 0x005b }
        r4[r6] = r5;	 Catch:{ Exception -> 0x005b }
        r5 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x005b }
        r4[r1] = r5;	 Catch:{ Exception -> 0x005b }
        r5 = java.lang.String.class;	 Catch:{ Exception -> 0x005b }
        r7 = 2;	 Catch:{ Exception -> 0x005b }
        r4[r7] = r5;	 Catch:{ Exception -> 0x005b }
        r0 = r0.getDeclaredMethod(r2, r4);	 Catch:{ Exception -> 0x005b }
        r2 = r8.getAppOpsManager();	 Catch:{ Exception -> 0x005b }
        r3 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x005b }
        r4 = 66;	 Catch:{ Exception -> 0x005b }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x005b }
        r3[r6] = r4;	 Catch:{ Exception -> 0x005b }
        r4 = android.os.Process.myUid();	 Catch:{ Exception -> 0x005b }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x005b }
        r3[r1] = r4;	 Catch:{ Exception -> 0x005b }
        r4 = r8.getContext();	 Catch:{ Exception -> 0x005b }
        r4 = r4.getPackageName();	 Catch:{ Exception -> 0x005b }
        r3[r7] = r4;	 Catch:{ Exception -> 0x005b }
        r0 = r0.invoke(r2, r3);	 Catch:{ Exception -> 0x005b }
        r0 = (java.lang.Integer) r0;	 Catch:{ Exception -> 0x005b }
        r0 = r0.intValue();	 Catch:{ Exception -> 0x005b }
        if (r0 != 0) goto L_0x005a;
    L_0x0059:
        goto L_0x005b;
    L_0x005a:
        r1 = 0;
    L_0x005b:
        return r1;
    L_0x005c:
        r0 = r8.getPackageManager();
        r0 = r0.canRequestPackageInstalls();
        return r0;
    L_0x0065:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.source.Source.canRequestPackageInstalls():boolean");
    }

    public final boolean canDrawOverlays() {
        if (VERSION.SDK_INT < 23) {
            return true;
        }
        Context context = getContext();
        if (getAppOpsManager().checkOpNoThrow(OPSTR_SYSTEM_ALERT_WINDOW, Process.myUid(), context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }
}
