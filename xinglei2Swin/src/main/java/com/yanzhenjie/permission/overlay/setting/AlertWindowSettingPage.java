package com.yanzhenjie.permission.overlay.setting;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.slzhibo.library.utils.ConstantUtils;
import com.yanzhenjie.permission.source.Source;

public class AlertWindowSettingPage {
    private static final String MARK = Build.MANUFACTURER.toLowerCase();
    private Source mSource;

    public AlertWindowSettingPage(Source source) {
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
        r0 = r2.huaweiApi(r0);
        goto L_0x0073;
    L_0x0015:
        r0 = MARK;
        r1 = "xiaomi";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x002a;
    L_0x001f:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = r2.xiaomiApi(r0);
        goto L_0x0073;
    L_0x002a:
        r0 = MARK;
        r1 = "oppo";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x003f;
    L_0x0034:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = r2.oppoApi(r0);
        goto L_0x0073;
    L_0x003f:
        r0 = MARK;
        r1 = "vivo";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x0054;
    L_0x0049:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = r2.vivoApi(r0);
        goto L_0x0073;
    L_0x0054:
        r0 = MARK;
        r1 = "meizu";
        r0 = r0.contains(r1);
        if (r0 == 0) goto L_0x0069;
    L_0x005e:
        r0 = r2.mSource;
        r0 = r0.getContext();
        r0 = r2.meizuApi(r0);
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
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.overlay.setting.AlertWindowSettingPage.start(int):void");
    }

    private static Intent defaultApi(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    private Intent huaweiApi(Context context) {
        Intent intent = new Intent();
        String str = "com.huawei.systemmanager";
        intent.setComponent(new ComponentName(str, "com.huawei.permissionmanager.ui.MainActivity"));
        if (hasActivity(context, intent)) {
            return intent;
        }
        intent.setComponent(new ComponentName(str, "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity"));
        if (hasActivity(context, intent) != null) {
            return intent;
        }
        intent.setComponent(new ComponentName(str, "com.huawei.notificationmanager.ui.NotificationManagmentActivity"));
        return intent;
    }

    private Intent xiaomiApi(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.putExtra("extra_pkgname", context.getPackageName());
        if (hasActivity(context, intent)) {
            return intent;
        }
        String str = "com.miui.securitycenter";
        intent.setPackage(str);
        if (hasActivity(context, intent) != null) {
            return intent;
        }
        intent.setClassName(str, "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        return intent;
    }

    private Intent oppoApi(Context context) {
        Intent intent = new Intent();
        intent.putExtra(ConstantUtils.APP_PACKAGE_NAME, context.getPackageName());
        intent.setClassName("com.color.safecenter", "com.color.safecenter.permission.floatwindow.FloatWindowListActivity");
        if (hasActivity(context, intent)) {
            return intent;
        }
        intent.setClassName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity");
        if (hasActivity(context, intent) != null) {
            return intent;
        }
        intent.setClassName("com.oppo.safe", "com.oppo.safe.permission.PermissionAppListActivity");
        return intent;
    }

    private Intent vivoApi(Context context) {
        Intent intent = new Intent();
        String str = "com.iqoo.secure";
        intent.setClassName(str, "com.iqoo.secure.ui.phoneoptimize.FloatWindowManager");
        intent.putExtra("packagename", context.getPackageName());
        if (hasActivity(context, intent) != null) {
            return intent;
        }
        intent.setComponent(new ComponentName(str, "com.iqoo.secure.safeguard.SoftPermissionDetailActivity"));
        return intent;
    }

    private Intent meizuApi(Context context) {
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.putExtra(ConstantUtils.APP_PACKAGE_NAME, context.getPackageName());
        intent.setComponent(new ComponentName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity"));
        return intent;
    }

    private static boolean hasActivity(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 65536).size() > null ? true : null;
    }
}
