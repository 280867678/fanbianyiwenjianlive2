package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.libwebp;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.TbsLog;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.u */
/* loaded from: classes12.dex */
public class C8594u {

    /* renamed from: a */
    private Context f3854a;

    /* renamed from: b */
    private Context f3855b;

    /* renamed from: c */
    private String f3856c;

    /* renamed from: d */
    private String[] f3857d;

    /* renamed from: e */
    private DexLoader f3858e;

    /* renamed from: f */
    private String f3859f;

    /* renamed from: g */
    private String f3860g = null;

    public C8594u(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        this.f3854a = null;
        this.f3855b = null;
        this.f3856c = null;
        this.f3857d = null;
        this.f3858e = null;
        this.f3859f = "TbsDexOpt";
        TbsLog.m521i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f3854a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f3855b = context2.getApplicationContext();
        } else {
            this.f3855b = context2;
        }
        this.f3856c = str;
        this.f3857d = strArr;
        this.f3859f = str2;
        for (int i = 0; i < this.f3857d.length; i++) {
            TbsLog.m521i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.f3857d[i]);
        }
        TbsLog.m521i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f3854a + " dexOutPutDir is " + str2);
        this.f3858e = new DexLoader(str3, this.f3854a, this.f3857d, str2, QbSdk.f3389n);
        System.currentTimeMillis();
        m724a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f3856c);
        if ("com.nd.android.pandahome2".equals(this.f3854a.getApplicationInfo().packageName)) {
            this.f3858e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f3854a);
        }
        if (QbSdk.f3389n != null) {
            try {
                z = TbsPVConfig.getInstance(this.f3854a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.f3389n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.f3389n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f3858e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f3389n);
        }
        int b = m720b(context);
        if (b >= 0) {
            TbsLog.m521i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b + "; msg: " + this.f3860g);
    }

    /* renamed from: b */
    private int m720b(Context context) {
        Object obj;
        int i;
        String str;
        if (this.f3855b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.m521i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f3855b + " mDexLoader is " + this.f3858e + " mtbsInstallLocation is " + this.f3856c + " mDexOptPath is " + this.f3859f);
            DexLoader dexLoader = this.f3858e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f3855b, dexLoader, this.f3856c, this.f3859f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m1171a());
        } else {
            DexLoader dexLoader2 = this.f3858e;
            obj = dexLoader2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f3855b, dexLoader2, this.f3856c, this.f3859f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m1171a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            m719c();
            m718d();
            DexLoader dexLoader3 = this.f3858e;
            obj = dexLoader3.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f3855b, dexLoader3, this.f3856c, this.f3859f);
        }
        if (obj == null) {
            i = -3;
        } else if (obj instanceof Integer) {
            i = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().m1144a(this.f3854a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod = this.f3858e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f3860g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i;
        }
        str = null;
        this.f3860g = str;
        return i;
    }

    /* renamed from: c */
    private void m719c() {
        this.f3858e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    /* renamed from: d */
    private void m718d() {
        this.f3858e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43967);
    }

    /* renamed from: a */
    public String m725a() {
        String str = null;
        Object invokeStaticMethod = this.f3858e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f3858e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        }
        if (invokeStaticMethod != null) {
            str = String.valueOf(invokeStaticMethod) + " ReaderPackName=" + TbsReaderView.gReaderPackName + " ReaderPackVersion=" + TbsReaderView.gReaderPackVersion;
        }
        return str == null ? "X5 core get nothing..." : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m724a(android.content.Context r3) {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.tencent.smtt.sdk.QbSdk.f3389n
            if (r0 == 0) goto L15
            java.lang.String r1 = "check_tbs_validity"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L15
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L16
        L15:
            r0 = 1
        L16:
            if (r0 == 0) goto L1b
            com.tencent.smtt.utils.C8650l.m405b(r3)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C8594u.m724a(android.content.Context):void");
    }

    /* renamed from: a */
    public void m723a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f3854a = context.getApplicationContext();
        if (this.f3855b.getApplicationContext() != null) {
            this.f3855b = this.f3855b.getApplicationContext();
        }
        this.f3856c = str;
        this.f3857d = strArr;
        this.f3859f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.f3856c);
        Map<String, Object> map = QbSdk.f3389n;
        if (map != null) {
            this.f3858e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, map);
        }
        int b = m720b(context);
        if (b < 0) {
            throw new Exception("continueInit init error: " + b + "; msg: " + this.f3860g);
        }
    }

    /* renamed from: a */
    public boolean m722a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f3858e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    /* renamed from: b */
    public DexLoader m721b() {
        return this.f3858e;
    }
}
