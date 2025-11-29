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

/* renamed from: com.tencent.smtt.sdk.v */
/* loaded from: classes4.dex */
public class C2659v {

    /* renamed from: a */
    public Context f1915a;

    /* renamed from: b */
    public Context f1916b;

    /* renamed from: c */
    public String f1917c;

    /* renamed from: d */
    public String[] f1918d;

    /* renamed from: e */
    public DexLoader f1919e;

    /* renamed from: f */
    public String f1920f;

    /* renamed from: g */
    public String f1921g = null;

    public C2659v(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        this.f1915a = null;
        this.f1916b = null;
        this.f1917c = null;
        this.f1918d = null;
        this.f1919e = null;
        this.f1920f = "TbsDexOpt";
        TbsLog.m215i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f1915a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f1916b = context2.getApplicationContext();
        } else {
            this.f1916b = context2;
        }
        this.f1917c = str;
        this.f1918d = strArr;
        this.f1920f = str2;
        for (int i = 0; i < this.f1918d.length; i++) {
            TbsLog.m215i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.f1918d[i]);
        }
        TbsLog.m215i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f1915a + " dexOutPutDir is " + str2);
        this.f1919e = new DexLoader(str3, this.f1915a, this.f1918d, str2, QbSdk.f1348o);
        System.currentTimeMillis();
        m365a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f1917c);
        if ("com.nd.android.pandahome2".equals(this.f1915a.getApplicationInfo().packageName)) {
            this.f1919e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f1915a);
        }
        if (QbSdk.f1348o != null) {
            try {
                z = TbsPVConfig.getInstance(this.f1915a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.f1348o.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.f1348o.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f1919e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f1348o);
        }
        int b = m361b(context);
        if (b >= 0) {
            TbsLog.m215i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b + "; msg: " + this.f1921g);
    }

    /* renamed from: b */
    private int m361b(Context context) {
        Object obj;
        int i;
        String str;
        if (this.f1916b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.m215i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f1916b + " mDexLoader is " + this.f1919e + " mtbsInstallLocation is " + this.f1917c + " mDexOptPath is " + this.f1920f);
            DexLoader dexLoader = this.f1919e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f1916b, dexLoader, this.f1917c, this.f1920f, TbsConfig.TBS_SDK_VERSIONNAME, 44085, QbSdk.m898a());
        } else {
            DexLoader dexLoader2 = this.f1919e;
            obj = dexLoader2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f1916b, dexLoader2, this.f1917c, this.f1920f, TbsConfig.TBS_SDK_VERSIONNAME, 44085, QbSdk.m898a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            m360c();
            m359d();
            DexLoader dexLoader3 = this.f1919e;
            obj = dexLoader3.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f1916b, dexLoader3, this.f1917c, this.f1920f);
        }
        if (obj == null) {
            i = -3;
        } else if (obj instanceof Integer) {
            i = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().m873a(this.f1915a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod = this.f1919e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f1921g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i;
        }
        str = null;
        this.f1921g = str;
        return i;
    }

    /* renamed from: c */
    private void m360c() {
        this.f1919e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    /* renamed from: d */
    private void m359d() {
        this.f1919e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 44085);
    }

    /* renamed from: a */
    public String m366a() {
        String str = null;
        Object invokeStaticMethod = this.f1919e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, Boolean.TRUE, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f1919e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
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
    public void m365a(android.content.Context r3) {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.tencent.smtt.sdk.QbSdk.f1348o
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
            com.tencent.smtt.utils.C2710m.m83b(r3)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2659v.m365a(android.content.Context):void");
    }

    /* renamed from: a */
    public void m364a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f1915a = context.getApplicationContext();
        if (this.f1916b.getApplicationContext() != null) {
            this.f1916b = this.f1916b.getApplicationContext();
        }
        this.f1917c = str;
        this.f1918d = strArr;
        this.f1920f = str2;
        libwebp.loadWepLibraryIfNeed(context2, str);
        Map<String, Object> map = QbSdk.f1348o;
        if (map != null) {
            this.f1919e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, map);
        }
        int b = m361b(context);
        if (b < 0) {
            throw new Exception("continueInit init error: " + b + "; msg: " + this.f1921g);
        }
    }

    /* renamed from: a */
    public boolean m363a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f1919e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    /* renamed from: b */
    public DexLoader m362b() {
        return this.f1919e;
    }
}
