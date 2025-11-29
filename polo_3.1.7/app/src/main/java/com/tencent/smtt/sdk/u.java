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

/* loaded from: classes2.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    public Context f7142a;

    /* renamed from: b  reason: collision with root package name */
    public Context f7143b;

    /* renamed from: c  reason: collision with root package name */
    public String f7144c;

    /* renamed from: d  reason: collision with root package name */
    public String[] f7145d;

    /* renamed from: e  reason: collision with root package name */
    public DexLoader f7146e;

    /* renamed from: f  reason: collision with root package name */
    public String f7147f;

    /* renamed from: g  reason: collision with root package name */
    public String f7148g = null;

    public u(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        this.f7142a = null;
        this.f7143b = null;
        this.f7144c = null;
        this.f7145d = null;
        this.f7146e = null;
        this.f7147f = "TbsDexOpt";
        TbsLog.i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f7142a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f7143b = context2.getApplicationContext();
        } else {
            this.f7143b = context2;
        }
        this.f7144c = str;
        this.f7145d = strArr;
        this.f7147f = str2;
        for (int i2 = 0; i2 < this.f7145d.length; i2++) {
            TbsLog.i("TbsWizard", "#2 mDexFileList[" + i2 + "]: " + this.f7145d[i2]);
        }
        TbsLog.i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f7142a + " dexOutPutDir is " + str2);
        this.f7146e = new DexLoader(str3, this.f7142a, this.f7145d, str2, QbSdk.n);
        System.currentTimeMillis();
        a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f7144c);
        if ("com.nd.android.pandahome2".equals(this.f7142a.getApplicationInfo().packageName)) {
            this.f7146e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f7142a);
        }
        if (QbSdk.n != null) {
            try {
                z = TbsPVConfig.getInstance(this.f7142a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f7146e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.n);
        }
        int b2 = b(context);
        if (b2 >= 0) {
            TbsLog.i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b2 + "; msg: " + this.f7148g);
    }

    private int b(Context context) {
        Object obj;
        int i2;
        String str;
        if (this.f7143b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f7143b + " mDexLoader is " + this.f7146e + " mtbsInstallLocation is " + this.f7144c + " mDexOptPath is " + this.f7147f);
            DexLoader dexLoader = this.f7146e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f7143b, dexLoader, this.f7144c, this.f7147f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.a());
        } else {
            DexLoader dexLoader2 = this.f7146e;
            obj = dexLoader2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f7143b, dexLoader2, this.f7144c, this.f7147f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            c();
            d();
            DexLoader dexLoader3 = this.f7146e;
            obj = dexLoader3.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f7143b, dexLoader3, this.f7144c, this.f7147f);
        }
        if (obj == null) {
            i2 = -3;
        } else if (obj instanceof Integer) {
            i2 = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().a(this.f7142a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i2 = -5;
        } else {
            i2 = -4;
        }
        if (i2 < 0) {
            Object invokeStaticMethod = this.f7146e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f7148g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i2;
        }
        str = null;
        this.f7148g = str;
        return i2;
    }

    private void c() {
        this.f7146e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    private void d() {
        this.f7146e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43967);
    }

    public String a() {
        String str = null;
        Object invokeStaticMethod = this.f7146e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f7146e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        }
        if (invokeStaticMethod != null) {
            str = String.valueOf(invokeStaticMethod) + " ReaderPackName=" + TbsReaderView.gReaderPackName + " ReaderPackVersion=" + TbsReaderView.gReaderPackVersion;
        }
        return str == null ? "X5 core get nothing..." : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r3) {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.tencent.smtt.sdk.QbSdk.n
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
            com.tencent.smtt.utils.l.b(r3)
        L_0x001b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.u.a(android.content.Context):void");
    }

    public void a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f7142a = context.getApplicationContext();
        if (this.f7143b.getApplicationContext() != null) {
            this.f7143b = this.f7143b.getApplicationContext();
        }
        this.f7144c = str;
        this.f7145d = strArr;
        this.f7147f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.f7144c);
        Map<String, Object> map = QbSdk.n;
        if (map != null) {
            this.f7146e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, map);
        }
        int b2 = b(context);
        if (b2 < 0) {
            throw new Exception("continueInit init error: " + b2 + "; msg: " + this.f7148g);
        }
    }

    public boolean a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f7146e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    public DexLoader b() {
        return this.f7146e;
    }
}
