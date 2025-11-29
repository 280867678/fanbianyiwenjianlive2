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

/* renamed from: com.tencent.smtt.sdk.u */
/* loaded from: classes2.dex */
public class C3762u {

    /* renamed from: a */
    public Context f11257a;

    /* renamed from: b */
    public Context f11258b;

    /* renamed from: c */
    public String f11259c;

    /* renamed from: d */
    public String[] f11260d;

    /* renamed from: e */
    public DexLoader f11261e;

    /* renamed from: f */
    public String f11262f;

    /* renamed from: g */
    public String f11263g = null;

    public C3762u(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        this.f11257a = null;
        this.f11258b = null;
        this.f11259c = null;
        this.f11260d = null;
        this.f11261e = null;
        this.f11262f = "TbsDexOpt";
        TbsLog.m11334i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f11257a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f11258b = context2.getApplicationContext();
        } else {
            this.f11258b = context2;
        }
        this.f11259c = str;
        this.f11260d = strArr;
        this.f11262f = str2;
        for (int i = 0; i < this.f11260d.length; i++) {
            TbsLog.m11334i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.f11260d[i]);
        }
        TbsLog.m11334i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f11257a + " dexOutPutDir is " + str2);
        this.f11261e = new DexLoader(str3, this.f11257a, this.f11260d, str2, QbSdk.f10792n);
        System.currentTimeMillis();
        m11537a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f11259c);
        if ("com.nd.android.pandahome2".equals(this.f11257a.getApplicationInfo().packageName)) {
            this.f11261e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f11257a);
        }
        if (QbSdk.f10792n != null) {
            try {
                z = TbsPVConfig.getInstance(this.f11257a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.f10792n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.f10792n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f11261e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f10792n);
        }
        int b = m11533b(context);
        if (b >= 0) {
            TbsLog.m11334i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b + "; msg: " + this.f11263g);
    }

    /* renamed from: b */
    private int m11533b(Context context) {
        Object obj;
        int i;
        String str;
        if (this.f11258b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.m11334i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f11258b + " mDexLoader is " + this.f11261e + " mtbsInstallLocation is " + this.f11259c + " mDexOptPath is " + this.f11262f);
            DexLoader dexLoader = this.f11261e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f11258b, dexLoader, this.f11259c, this.f11262f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m11984a());
        } else {
            DexLoader dexLoader2 = this.f11261e;
            obj = dexLoader2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f11258b, dexLoader2, this.f11259c, this.f11262f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m11984a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            m11532c();
            m11531d();
            DexLoader dexLoader3 = this.f11261e;
            obj = dexLoader3.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f11258b, dexLoader3, this.f11259c, this.f11262f);
        }
        if (obj == null) {
            i = -3;
        } else if (obj instanceof Integer) {
            i = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().m11957a(this.f11257a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod = this.f11261e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f11263g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i;
        }
        str = null;
        this.f11263g = str;
        return i;
    }

    /* renamed from: c */
    private void m11532c() {
        this.f11261e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    /* renamed from: d */
    private void m11531d() {
        this.f11261e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43967);
    }

    /* renamed from: a */
    public String m11538a() {
        String str = null;
        Object invokeStaticMethod = this.f11261e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f11261e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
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
    public void m11537a(android.content.Context r3) {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.tencent.smtt.sdk.QbSdk.f10792n
            if (r0 == 0) goto L_0x0015
            java.lang.String r1 = "check_tbs_validity"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L_0x0015
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L_0x0016
        L_0x0015:
            r0 = 1
        L_0x0016:
            if (r0 == 0) goto L_0x001b
            com.tencent.smtt.utils.C3818l.m11218b(r3)
        L_0x001b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3762u.m11537a(android.content.Context):void");
    }

    /* renamed from: a */
    public void m11536a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f11257a = context.getApplicationContext();
        if (this.f11258b.getApplicationContext() != null) {
            this.f11258b = this.f11258b.getApplicationContext();
        }
        this.f11259c = str;
        this.f11260d = strArr;
        this.f11262f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.f11259c);
        Map<String, Object> map = QbSdk.f10792n;
        if (map != null) {
            this.f11261e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, map);
        }
        int b = m11533b(context);
        if (b < 0) {
            throw new Exception("continueInit init error: " + b + "; msg: " + this.f11263g);
        }
    }

    /* renamed from: a */
    public boolean m11535a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f11261e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    /* renamed from: b */
    public DexLoader m11534b() {
        return this.f11261e;
    }
}
