package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.libwebp;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C8656l;
import com.tencent.smtt.utils.TbsLog;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.u */
/* loaded from: classes9.dex */
public class C8600u {

    /* renamed from: a */
    private Context f3852a;

    /* renamed from: b */
    private Context f3853b;

    /* renamed from: c */
    private String f3854c;

    /* renamed from: d */
    private String[] f3855d;

    /* renamed from: e */
    private DexLoader f3856e;

    /* renamed from: f */
    private String f3857f;

    /* renamed from: g */
    private String f3858g = null;

    public C8600u(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean z;
        boolean z2;
        this.f3852a = null;
        this.f3853b = null;
        this.f3854c = null;
        this.f3855d = null;
        this.f3856e = null;
        this.f3857f = "TbsDexOpt";
        TbsLog.m394i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f3852a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f3853b = context2.getApplicationContext();
        } else {
            this.f3853b = context2;
        }
        this.f3854c = str;
        this.f3855d = strArr;
        this.f3857f = str2;
        for (int i = 0; i < this.f3855d.length; i++) {
            TbsLog.m394i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.f3855d[i]);
        }
        TbsLog.m394i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f3852a + " dexOutPutDir is " + str2);
        this.f3856e = new DexLoader(str3, this.f3852a, this.f3855d, str2, QbSdk.f3387n);
        System.currentTimeMillis();
        m597a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.f3854c);
        if ("com.nd.android.pandahome2".equals(this.f3852a.getApplicationInfo().packageName)) {
            this.f3856e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f3852a);
        }
        if (QbSdk.f3387n != null) {
            try {
                z = TbsPVConfig.getInstance(this.f3852a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                z = false;
            }
            try {
                z2 = "true".equals(String.valueOf(QbSdk.f3387n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                z2 = false;
            }
            QbSdk.f3387n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(z && z2));
            this.f3856e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.f3387n);
        }
        int b = m593b(context);
        if (b >= 0) {
            TbsLog.m394i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + b + "; msg: " + this.f3858g);
    }

    /* renamed from: b */
    private int m593b(Context context) {
        Object obj;
        int i;
        String str;
        if (this.f3853b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.m394i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f3853b + " mDexLoader is " + this.f3856e + " mtbsInstallLocation is " + this.f3854c + " mDexOptPath is " + this.f3857f);
            DexLoader dexLoader = this.f3856e;
            obj = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f3853b, dexLoader, this.f3854c, this.f3857f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m1044a());
        } else {
            DexLoader dexLoader2 = this.f3856e;
            obj = dexLoader2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f3853b, dexLoader2, this.f3854c, this.f3857f, TbsConfig.TBS_SDK_VERSIONNAME, 43967, QbSdk.m1044a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (obj == null) {
            m592c();
            m591d();
            DexLoader dexLoader3 = this.f3856e;
            obj = dexLoader3.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f3853b, dexLoader3, this.f3854c, this.f3857f);
        }
        if (obj == null) {
            i = -3;
        } else if (obj instanceof Integer) {
            i = ((Integer) obj).intValue();
        } else if (obj instanceof Throwable) {
            TbsCoreLoadStat.getInstance().m1017a(this.f3852a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) obj);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod = this.f3856e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod;
                this.f3858g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            if (invokeStaticMethod instanceof String) {
                str = (String) invokeStaticMethod;
            }
            return i;
        }
        str = null;
        this.f3858g = str;
        return i;
    }

    /* renamed from: c */
    private void m592c() {
        this.f3856e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    /* renamed from: d */
    private void m591d() {
        this.f3856e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43967);
    }

    /* renamed from: a */
    public String m598a() {
        String str = null;
        Object invokeStaticMethod = this.f3856e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.f3856e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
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
    */
    void m597a(Context context) {
        boolean z;
        Map<String, Object> map = QbSdk.f3387n;
        if (map != null) {
            Object obj = map.get(TbsCoreSettings.TBS_SETTINGS_CHECK_TBS_VALIDITY);
            if (obj instanceof Boolean) {
                z = ((Boolean) obj).booleanValue();
                if (!z) {
                    C8656l.m278b(context);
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
    public void m596a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f3852a = context.getApplicationContext();
        if (this.f3853b.getApplicationContext() != null) {
            this.f3853b = this.f3853b.getApplicationContext();
        }
        this.f3854c = str;
        this.f3855d = strArr;
        this.f3857f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.f3854c);
        Map<String, Object> map = QbSdk.f3387n;
        if (map != null) {
            this.f3856e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, map);
        }
        int b = m593b(context);
        if (b < 0) {
            throw new Exception("continueInit init error: " + b + "; msg: " + this.f3858g);
        }
    }

    /* renamed from: a */
    public boolean m595a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.f3856e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (invokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    /* renamed from: b */
    public DexLoader m594b() {
        return this.f3856e;
    }
}
