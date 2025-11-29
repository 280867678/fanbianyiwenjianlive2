package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.libwebp;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C4755l;
import com.tencent.smtt.utils.TbsLog;
import java.util.Map;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.u */
public class C4699u {

    /* renamed from: a */
    private Context f2602a = null;

    /* renamed from: b */
    private Context f2603b = null;

    /* renamed from: c */
    private String f2604c = null;

    /* renamed from: d */
    private String[] f2605d = null;

    /* renamed from: e */
    private DexLoader f2606e = null;

    /* renamed from: f */
    private String f2607f = "TbsDexOpt";

    /* renamed from: g */
    private String f2608g = null;

    public C4699u(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        TbsLog.m2975i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f2602a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f2603b = context2.getApplicationContext();
        } else {
            this.f2603b = context2;
        }
        this.f2604c = str;
        this.f2605d = strArr;
        this.f2607f = str2;
        for (int i = 0; i < this.f2605d.length; i++) {
            TbsLog.m2975i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.f2605d[i]);
        }
        TbsLog.m2975i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f2602a + " dexOutPutDir is " + str2);
        this.f2606e = new DexLoader(str3, this.f2602a, this.f2605d, str2, QbSdk.f2137n);
        System.currentTimeMillis();
        mo52442a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f2604c);
        if ("com.nd.android.pandahome2".equals(this.f2602a.getApplicationInfo().packageName)) {
            this.f2606e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f2602a);
        }
        if (QbSdk.f2137n != null) {
            try {
                z = TbsPVConfig.getInstance(this.f2602a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.f2137n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.f2137n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f2606e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f2137n);
        }
        int b = m2767b(context);
        if (b >= 0) {
            TbsLog.m2975i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b + "; msg: " + this.f2608g);
    }

    /* renamed from: b */
    private int m2767b(Context context) {
        Object obj;
        int i;
        String str;
        if (this.f2603b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.m2975i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f2603b + " mDexLoader is " + this.f2606e + " mtbsInstallLocation is " + this.f2604c + " mDexOptPath is " + this.f2607f);
            DexLoader dexLoader = this.f2606e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f2603b, dexLoader, this.f2604c, this.f2607f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m2319a());
        } else {
            DexLoader dexLoader2 = this.f2606e;
            obj = dexLoader2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f2603b, dexLoader2, this.f2604c, this.f2607f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m2319a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            m2768c();
            m2769d();
            DexLoader dexLoader3 = this.f2606e;
            obj = dexLoader3.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f2603b, dexLoader3, this.f2604c, this.f2607f);
        }
        if (obj == null) {
            i = -3;
        } else if (obj instanceof Integer) {
            i = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().mo51751a(this.f2602a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod = this.f2606e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f2608g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i;
        }
        str = null;
        this.f2608g = str;
        return i;
    }

    /* renamed from: c */
    private void m2768c() {
        this.f2606e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    /* renamed from: d */
    private void m2769d() {
        this.f2606e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43967);
    }

    /* renamed from: a */
    public String mo52441a() {
        String str = null;
        Object invokeStaticMethod = this.f2606e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f2606e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        }
        if (invokeStaticMethod != null) {
            str = String.valueOf(invokeStaticMethod) + " ReaderPackName=" + TbsReaderView.gReaderPackName + " ReaderPackVersion=" + TbsReaderView.gReaderPackVersion;
        }
        return str == null ? "X5 core get nothing..." : str;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    public void mo52442a(Context context) {
        boolean z;
        Map<String, Object> map = QbSdk.f2137n;
        if (map != null) {
            Object obj = map.get(TbsCoreSettings.TBS_SETTINGS_CHECK_TBS_VALIDITY);
            if (obj instanceof Boolean) {
                z = ((Boolean) obj).booleanValue();
                if (!z) {
                    C4755l.m3102b(context);
                    return;
                }
                return;
            }
        }
        z = true;
        if (!z) {
        }
    }

    /* renamed from: a */
    public void mo52443a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f2602a = context.getApplicationContext();
        if (this.f2603b.getApplicationContext() != null) {
            this.f2603b = this.f2603b.getApplicationContext();
        }
        this.f2604c = str;
        this.f2605d = strArr;
        this.f2607f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.f2604c);
        Map<String, Object> map = QbSdk.f2137n;
        if (map != null) {
            this.f2606e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, map);
        }
        int b = m2767b(context);
        if (b < 0) {
            throw new Exception("continueInit init error: " + b + "; msg: " + this.f2608g);
        }
    }

    /* renamed from: a */
    public boolean mo52444a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f2606e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    /* renamed from: b */
    public DexLoader mo52445b() {
        return this.f2606e;
    }
}
