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

/* renamed from: com.tencent.smtt.sdk.s */
/* loaded from: classes2.dex */
public class C4844s {

    /* renamed from: a */
    public Context f33600a;

    /* renamed from: b */
    public Context f33601b;

    /* renamed from: c */
    public String f33602c;

    /* renamed from: d */
    public String[] f33603d;

    /* renamed from: e */
    public DexLoader f33604e;

    /* renamed from: f */
    public String f33605f;

    /* renamed from: g */
    public String f33606g = null;

    public C4844s(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        this.f33600a = null;
        this.f33601b = null;
        this.f33602c = null;
        this.f33603d = null;
        this.f33604e = null;
        this.f33605f = "TbsDexOpt";
        TbsLog.m7612i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f33600a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f33601b = context2.getApplicationContext();
        } else {
            this.f33601b = context2;
        }
        this.f33602c = str;
        this.f33603d = strArr;
        this.f33605f = str2;
        for (int i = 0; i < this.f33603d.length; i++) {
            TbsLog.m7612i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.f33603d[i]);
        }
        TbsLog.m7612i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f33600a + " dexOutPutDir is " + str2);
        this.f33604e = new DexLoader(str3, this.f33600a, this.f33603d, str2, QbSdk.f33207n);
        System.currentTimeMillis();
        m7839a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f33602c);
        if ("com.nd.android.pandahome2".equals(this.f33600a.getApplicationInfo().packageName)) {
            this.f33604e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f33600a);
        }
        if (QbSdk.f33207n != null) {
            try {
                z = TbsPVConfig.getInstance(this.f33600a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.f33207n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.f33207n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f33604e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f33207n);
        }
        int b = m7835b(context);
        if (b >= 0) {
            TbsLog.m7612i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b + "; msg: " + this.f33606g);
    }

    /* renamed from: b */
    private int m7835b(Context context) {
        Object obj;
        int i;
        String str;
        if (this.f33601b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.m7612i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f33601b + " mDexLoader is " + this.f33604e + " mtbsInstallLocation is " + this.f33602c + " mDexOptPath is " + this.f33605f);
            DexLoader dexLoader = this.f33604e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f33601b, dexLoader, this.f33602c, this.f33605f, TbsConfig.TBS_SDK_VERSIONNAME, 43939, QbSdk.m8204a());
        } else {
            DexLoader dexLoader2 = this.f33604e;
            obj = dexLoader2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f33601b, dexLoader2, this.f33602c, this.f33605f, TbsConfig.TBS_SDK_VERSIONNAME, 43939, QbSdk.m8204a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            m7834c();
            m7833d();
            DexLoader dexLoader3 = this.f33604e;
            obj = dexLoader3.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f33601b, dexLoader3, this.f33602c, this.f33605f);
        }
        if (obj == null) {
            i = -3;
        } else if (obj instanceof Integer) {
            i = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().m8178a(this.f33600a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod = this.f33604e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f33606g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i;
        }
        str = null;
        this.f33606g = str;
        return i;
    }

    /* renamed from: c */
    private void m7834c() {
        this.f33604e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    /* renamed from: d */
    private void m7833d() {
        this.f33604e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43939);
    }

    /* renamed from: a */
    public String m7840a() {
        String str = null;
        Object invokeStaticMethod = this.f33604e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f33604e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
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
    public void m7839a(android.content.Context r3) {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.tencent.smtt.sdk.QbSdk.f33207n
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
            com.tencent.smtt.utils.C4905l.m7499b(r3)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4844s.m7839a(android.content.Context):void");
    }

    /* renamed from: a */
    public void m7838a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f33600a = context.getApplicationContext();
        if (this.f33601b.getApplicationContext() != null) {
            this.f33601b = this.f33601b.getApplicationContext();
        }
        this.f33602c = str;
        this.f33603d = strArr;
        this.f33605f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.f33602c);
        Map<String, Object> map = QbSdk.f33207n;
        if (map != null) {
            this.f33604e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, map);
        }
        int b = m7835b(context);
        if (b < 0) {
            throw new Exception("continueInit init error: " + b + "; msg: " + this.f33606g);
        }
    }

    /* renamed from: a */
    public boolean m7837a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f33604e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    /* renamed from: b */
    public DexLoader m7836b() {
        return this.f33604e;
    }
}
