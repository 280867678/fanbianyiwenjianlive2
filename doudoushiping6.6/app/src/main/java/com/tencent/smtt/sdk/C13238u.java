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
/* loaded from: classes3.dex */
public class C13238u {

    /* renamed from: a */
    private Context f46309a;

    /* renamed from: b */
    private Context f46310b;

    /* renamed from: c */
    private String f46311c;

    /* renamed from: d */
    private String[] f46312d;

    /* renamed from: e */
    private DexLoader f46313e;

    /* renamed from: f */
    private String f46314f;

    /* renamed from: g */
    private String f46315g = null;

    public C13238u(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        this.f46309a = null;
        this.f46310b = null;
        this.f46311c = null;
        this.f46312d = null;
        this.f46313e = null;
        this.f46314f = "TbsDexOpt";
        TbsLog.m26595i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f46309a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f46310b = context2.getApplicationContext();
        } else {
            this.f46310b = context2;
        }
        this.f46311c = str;
        this.f46312d = strArr;
        this.f46314f = str2;
        for (int i = 0; i < this.f46312d.length; i++) {
            TbsLog.m26595i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.f46312d[i]);
        }
        TbsLog.m26595i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f46309a + " dexOutPutDir is " + str2);
        this.f46313e = new DexLoader(str3, this.f46309a, this.f46312d, str2, QbSdk.f45844n);
        System.currentTimeMillis();
        m26798a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f46311c);
        if ("com.nd.android.pandahome2".equals(this.f46309a.getApplicationInfo().packageName)) {
            this.f46313e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f46309a);
        }
        if (QbSdk.f45844n != null) {
            try {
                z = TbsPVConfig.getInstance(this.f46309a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.f45844n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.f45844n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f45844n);
        }
        int b = m26794b(context);
        if (b >= 0) {
            TbsLog.m26595i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b + "; msg: " + this.f46315g);
    }

    /* renamed from: b */
    private int m26794b(Context context) {
        Object obj;
        int i;
        String str;
        if (this.f46310b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.m26595i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f46310b + " mDexLoader is " + this.f46313e + " mtbsInstallLocation is " + this.f46311c + " mDexOptPath is " + this.f46314f);
            obj = this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f46310b, this.f46313e, this.f46311c, this.f46314f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m27245a());
        } else {
            obj = this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f46310b, this.f46313e, this.f46311c, this.f46314f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m27245a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            m26793c();
            m26792d();
            DexLoader dexLoader = this.f46313e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f46310b, dexLoader, this.f46311c, this.f46314f);
        }
        if (obj == null) {
            i = -3;
        } else if (obj instanceof Integer) {
            i = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().m27218a(this.f46309a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod = this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f46315g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i;
        }
        str = null;
        this.f46315g = str;
        return i;
    }

    /* renamed from: c */
    private void m26793c() {
        this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    /* renamed from: d */
    private void m26792d() {
        this.f46313e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43967);
    }

    /* renamed from: a */
    public String m26799a() {
        String str = null;
        Object invokeStaticMethod = this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f46313e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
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
    void m26798a(android.content.Context r3) {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.tencent.smtt.sdk.QbSdk.f45844n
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
            com.tencent.smtt.utils.C13294l.m26479b(r3)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13238u.m26798a(android.content.Context):void");
    }

    /* renamed from: a */
    public void m26797a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f46309a = context.getApplicationContext();
        if (this.f46310b.getApplicationContext() != null) {
            this.f46310b = this.f46310b.getApplicationContext();
        }
        this.f46311c = str;
        this.f46312d = strArr;
        this.f46314f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.f46311c);
        if (QbSdk.f45844n != null) {
            this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f45844n);
        }
        int b = m26794b(context);
        if (b < 0) {
            throw new Exception("continueInit init error: " + b + "; msg: " + this.f46315g);
        }
    }

    /* renamed from: a */
    public boolean m26796a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f46313e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    /* renamed from: b */
    public DexLoader m26795b() {
        return this.f46313e;
    }
}
