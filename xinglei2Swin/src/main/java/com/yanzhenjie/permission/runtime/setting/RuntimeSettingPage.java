package com.yanzhenjie.permission.runtime.setting;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.yanzhenjie.permission.source.Source;

public class RuntimeSettingPage {
    private static final String MARK = Build.MANUFACTURER.toLowerCase();
    private static final String MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private Source mSource;

    public RuntimeSettingPage(Source source) {
        this.mSource = source;
    }

    public void start(int r3) {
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
        r2 = this;
        r0 = MARK;
        r1 = "huawei";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x0015;
    L_0x000a:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = huaweiApi(r0);
        goto L_0x0073;
    L_0x0015:
        r0 = MARK;
        r1 = "xiaomi";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x002a;
    L_0x001f:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = xiaomiApi(r0);
        goto L_0x0073;
    L_0x002a:
        r0 = MARK;
        r1 = "oppo";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x003f;
    L_0x0034:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = oppoApi(r0);
        goto L_0x0073;
    L_0x003f:
        r0 = MARK;
        r1 = "vivo";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x0054;
    L_0x0049:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = vivoApi(r0);
        goto L_0x0073;
    L_0x0054:
        r0 = MARK;
        r1 = "meizu";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x0069;
    L_0x005e:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = meizuApi(r0);
        goto L_0x0073;
    L_0x0069:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = defaultApi(r0);
    L_0x0073:
        r1 = r2.mSource;	 Catch:{ Exception -> 0x0079 }
        r1.startActivityForResult(r0, r3);	 Catch:{ Exception -> 0x0079 }
        goto L_0x0088;
    L_0x0079:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = defaultApi(r0);
        r1 = r2.mSource;
        r1.startActivityForResult(r0, r3);
    L_0x0088:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.runtime.setting.RuntimeSettingPage.start(int):void");
    }

    private static Intent defaultApi(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    private static Intent huaweiApi(Context context) {
        if (VERSION.SDK_INT >= 23) {
            return defaultApi(context);
        }
        context = new Intent();
        context.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
        return context;
    }

    private static Intent xiaomiApi(Context context) {
        String systemProperty = getSystemProperty(MIUI_VERSION_NAME);
        if (!(TextUtils.isEmpty(systemProperty) || systemProperty.contains("7"))) {
            if (!systemProperty.contains("8")) {
                return defaultApi(context);
            }
        }
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.putExtra("extra_pkgname", context.getPackageName());
        return intent;
    }

    private static Intent vivoApi(Context context) {
        Intent intent = new Intent();
        intent.putExtra("packagename", context.getPackageName());
        intent.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity"));
        if (hasActivity(context, intent) != null) {
            return intent;
        }
        intent.setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.safeguard.SoftPermissionDetailActivity"));
        return intent;
    }

    private static Intent oppoApi(Context context) {
        Intent intent = new Intent();
        intent.putExtra(ConstantUtils.APP_PACKAGE_NAME, context.getPackageName());
        intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
        return intent;
    }

    private static Intent meizuApi(Context context) {
        if (VERSION.SDK_INT >= 24) {
            return defaultApi(context);
        }
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.putExtra(ConstantUtils.APP_PACKAGE_NAME, context.getPackageName());
        intent.setComponent(new ComponentName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity"));
        return intent;
    }

    private static boolean hasActivity(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 65536).size() > null ? true : null;
    }

    public static java.lang.String getSystemProperty(java.lang.String r4) {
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
        r0 = 0;
        r1 = java.lang.Runtime.getRuntime();	 Catch:{ IOException -> 0x0039 }
        r2 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0039 }
        r2.<init>();	 Catch:{ IOException -> 0x0039 }
        r3 = "getprop ";	 Catch:{ IOException -> 0x0039 }
        r2.append(r3);	 Catch:{ IOException -> 0x0039 }
        r2.append(r4);	 Catch:{ IOException -> 0x0039 }
        r4 = r2.toString();	 Catch:{ IOException -> 0x0039 }
        r4 = r1.exec(r4);	 Catch:{ IOException -> 0x0039 }
        r1 = new java.io.BufferedReader;	 Catch:{ IOException -> 0x0039 }
        r2 = new java.io.InputStreamReader;	 Catch:{ IOException -> 0x0039 }
        r4 = r4.getInputStream();	 Catch:{ IOException -> 0x0039 }
        r2.<init>(r4);	 Catch:{ IOException -> 0x0039 }
        r4 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;	 Catch:{ IOException -> 0x0039 }
        r1.<init>(r2, r4);	 Catch:{ IOException -> 0x0039 }
        r4 = r1.readLine();	 Catch:{ IOException -> 0x0035, all -> 0x0032 }
        r1.close();	 Catch:{ IOException -> 0x0031 }
    L_0x0031:
        return r4;
    L_0x0032:
        r4 = move-exception;
        r0 = r1;
        goto L_0x0041;
    L_0x0035:
        r0 = r1;
        goto L_0x0039;
    L_0x0037:
        r4 = move-exception;
        goto L_0x0041;
    L_0x0039:
        r4 = "";	 Catch:{ all -> 0x0037 }
        if (r0 == 0) goto L_0x0040;
    L_0x003d:
        r0.close();	 Catch:{ IOException -> 0x0040 }
    L_0x0040:
        return r4;
    L_0x0041:
        if (r0 == 0) goto L_0x0046;
    L_0x0043:
        r0.close();	 Catch:{ IOException -> 0x0046 }
    L_0x0046:
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.runtime.setting.RuntimeSettingPage.getSystemProperty(java.lang.String):java.lang.String");
    }
}
