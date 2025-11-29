package com.yanzhenjie.permission.overlay.setting;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.yanzhenjie.permission.source.Source;

public class OverlaySettingPage {
    private static final String MARK = Build.MANUFACTURER.toLowerCase();
    private Source mSource;

    public OverlaySettingPage(Source source) {
        this.mSource = source;
    }

    public void start(int i) {
        if (MARK.contains("meizu")) {
            if (!meiZuApi(i) && !defaultApi(i)) {
                appDetailsApi(i);
            }
        } else if (!defaultApi(i)) {
            appDetailsApi(i);
        }
    }

    private boolean meiZuApi(int r5) {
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
        r4 = this;
        r0 = new android.content.Intent;
        r1 = "com.meizu.safe.security.SHOW_APPSEC";
        r0.<init>(r1);
        r1 = r4.mSource;
        r1 = r1.getContext();
        r1 = r1.getPackageName();
        r2 = "packageName";
        r0.putExtra(r2, r1);
        r1 = new android.content.ComponentName;
        r2 = "com.meizu.safe";
        r3 = "com.meizu.safe.security.AppSecActivity";
        r1.<init>(r2, r3);
        r0.setComponent(r1);
        r1 = r4.mSource;	 Catch:{ Exception -> 0x0029 }
        r1.startActivityForResult(r0, r5);	 Catch:{ Exception -> 0x0029 }
        r5 = 1;
        return r5;
    L_0x0029:
        r5 = 0;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.overlay.setting.OverlaySettingPage.meiZuApi(int):boolean");
    }

    private boolean defaultApi(int r5) {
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
        r4 = this;
        r0 = new android.content.Intent;
        r1 = "android.settings.action.MANAGE_OVERLAY_PERMISSION";
        r0.<init>(r1);
        r1 = r4.mSource;
        r1 = r1.getContext();
        r1 = r1.getPackageName();
        r2 = "package";
        r3 = 0;
        r1 = android.net.Uri.fromParts(r2, r1, r3);
        r0.setData(r1);
        r1 = r4.mSource;	 Catch:{ Exception -> 0x0022 }
        r1.startActivityForResult(r0, r5);	 Catch:{ Exception -> 0x0022 }
        r5 = 1;
        return r5;
    L_0x0022:
        r5 = 0;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.overlay.setting.OverlaySettingPage.defaultApi(int):boolean");
    }

    private void appDetailsApi(int i) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.mSource.getContext().getPackageName(), null));
        this.mSource.startActivityForResult(intent, i);
    }
}
