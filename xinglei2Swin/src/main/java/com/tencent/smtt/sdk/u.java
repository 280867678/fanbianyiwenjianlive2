package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.libwebp;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.l;
import java.util.Map;

class u {
    private Context a = null;
    private Context b = null;
    private String c = null;
    private String[] d = null;
    private DexLoader e = null;
    private String f = "TbsDexOpt";
    private String g = null;

    public u(android.content.Context r9, android.content.Context r10, java.lang.String r11, java.lang.String r12, java.lang.String[] r13, java.lang.String r14) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = "use_sandbox";
        r8.<init>();
        r1 = 0;
        r8.a = r1;
        r8.b = r1;
        r8.c = r1;
        r8.d = r1;
        r8.e = r1;
        r2 = "TbsDexOpt";
        r8.f = r2;
        r8.g = r1;
        r1 = "TbsWizard";
        r2 = "construction start...";
        com.tencent.smtt.utils.TbsLog.i(r1, r2);
        if (r9 == 0) goto L_0x0156;
    L_0x001f:
        if (r10 != 0) goto L_0x0027;
    L_0x0021:
        r2 = com.tencent.smtt.sdk.TbsShareManager.getHostCorePathAppDefined();
        if (r2 == 0) goto L_0x0156;
    L_0x0027:
        r2 = android.text.TextUtils.isEmpty(r11);
        if (r2 != 0) goto L_0x0156;
    L_0x002d:
        if (r13 == 0) goto L_0x0156;
    L_0x002f:
        r2 = r13.length;
        if (r2 == 0) goto L_0x0156;
    L_0x0032:
        r2 = r9.getApplicationContext();
        r8.a = r2;
        r2 = r10.getApplicationContext();
        if (r2 == 0) goto L_0x0045;
    L_0x003e:
        r2 = r10.getApplicationContext();
        r8.b = r2;
        goto L_0x0047;
    L_0x0045:
        r8.b = r10;
    L_0x0047:
        r8.c = r11;
        r8.d = r13;
        r8.f = r12;
        r11 = 0;
        r13 = 0;
    L_0x004f:
        r2 = r8.d;
        r2 = r2.length;
        if (r13 >= r2) goto L_0x0077;
    L_0x0054:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "#2 mDexFileList[";
        r2.append(r3);
        r2.append(r13);
        r3 = "]: ";
        r2.append(r3);
        r3 = r8.d;
        r3 = r3[r13];
        r2.append(r3);
        r2 = r2.toString();
        com.tencent.smtt.utils.TbsLog.i(r1, r2);
        r13 = r13 + 1;
        goto L_0x004f;
    L_0x0077:
        r13 = new java.lang.StringBuilder;
        r13.<init>();
        r2 = "new DexLoader #2 libraryPath is ";
        r13.append(r2);
        r13.append(r14);
        r2 = " mCallerAppContext is ";
        r13.append(r2);
        r2 = r8.a;
        r13.append(r2);
        r2 = " dexOutPutDir is ";
        r13.append(r2);
        r13.append(r12);
        r13 = r13.toString();
        com.tencent.smtt.utils.TbsLog.i(r1, r13);
        r13 = new com.tencent.smtt.export.external.DexLoader;
        r4 = r8.a;
        r5 = r8.d;
        r7 = com.tencent.smtt.sdk.QbSdk.n;
        r2 = r13;
        r3 = r14;
        r6 = r12;
        r2.<init>(r3, r4, r5, r6, r7);
        r8.e = r13;
        java.lang.System.currentTimeMillis();
        r8.a(r9);
        r12 = r8.c;
        com.tencent.smtt.export.external.libwebp.loadWepLibraryIfNeed(r10, r12);
        r10 = r8.a;
        r10 = r10.getApplicationInfo();
        r10 = r10.packageName;
        r12 = "com.nd.android.pandahome2";
        r10 = r12.equals(r10);
        r12 = 1;
        if (r10 == 0) goto L_0x00de;
    L_0x00c9:
        r10 = r8.e;
        r13 = new java.lang.Class[r12];
        r14 = android.content.Context.class;
        r13[r11] = r14;
        r14 = new java.lang.Object[r12];
        r2 = r8.a;
        r14[r11] = r2;
        r2 = "com.tencent.tbs.common.beacon.X5CoreBeaconUploader";
        r3 = "getInstance";
        r10.invokeStaticMethod(r2, r3, r13, r14);
    L_0x00de:
        r10 = com.tencent.smtt.sdk.QbSdk.n;
        if (r10 == 0) goto L_0x0129;
    L_0x00e2:
        r10 = r8.a;	 Catch:{ all -> 0x00ed }
        r10 = com.tencent.smtt.sdk.TbsPVConfig.getInstance(r10);	 Catch:{ all -> 0x00ed }
        r10 = r10.getTbsCoreSandboxModeEnable();	 Catch:{ all -> 0x00ed }
        goto L_0x00ee;
    L_0x00ed:
        r10 = 0;
    L_0x00ee:
        r13 = com.tencent.smtt.sdk.QbSdk.n;	 Catch:{ all -> 0x00ff }
        r13 = r13.get(r0);	 Catch:{ all -> 0x00ff }
        r14 = "true";	 Catch:{ all -> 0x00ff }
        r13 = java.lang.String.valueOf(r13);	 Catch:{ all -> 0x00ff }
        r13 = r14.equals(r13);	 Catch:{ all -> 0x00ff }
        goto L_0x0104;
    L_0x00ff:
        r13 = move-exception;
        r13.printStackTrace();
        r13 = 0;
    L_0x0104:
        r14 = com.tencent.smtt.sdk.QbSdk.n;
        if (r10 == 0) goto L_0x010c;
    L_0x0108:
        if (r13 == 0) goto L_0x010c;
    L_0x010a:
        r10 = 1;
        goto L_0x010d;
    L_0x010c:
        r10 = 0;
    L_0x010d:
        r10 = java.lang.Boolean.valueOf(r10);
        r14.put(r0, r10);
        r10 = r8.e;
        r13 = new java.lang.Class[r12];
        r14 = java.util.Map.class;
        r13[r11] = r14;
        r12 = new java.lang.Object[r12];
        r14 = com.tencent.smtt.sdk.QbSdk.n;
        r12[r11] = r14;
        r11 = "com.tencent.tbs.tbsshell.TBSShell";
        r14 = "initTbsSettings";
        r10.invokeStaticMethod(r11, r14, r13, r12);
    L_0x0129:
        r9 = r8.b(r9);
        if (r9 < 0) goto L_0x0135;
    L_0x012f:
        r9 = "construction end...";
        com.tencent.smtt.utils.TbsLog.i(r1, r9);
        return;
    L_0x0135:
        r10 = new java.lang.Exception;
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r12 = "TbsWizard init error: ";
        r11.append(r12);
        r11.append(r9);
        r9 = "; msg: ";
        r11.append(r9);
        r9 = r8.g;
        r11.append(r9);
        r9 = r11.toString();
        r10.<init>(r9);
        throw r10;
    L_0x0156:
        r12 = new java.lang.Exception;
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r0 = "TbsWizard paramter error:-1callerContext:";
        r14.append(r0);
        r14.append(r9);
        r9 = "hostcontext";
        r14.append(r9);
        r14.append(r10);
        r9 = "isEmpty";
        r14.append(r9);
        r9 = android.text.TextUtils.isEmpty(r11);
        r14.append(r9);
        r9 = "dexfileList";
        r14.append(r9);
        r14.append(r13);
        r9 = r14.toString();
        r12.<init>(r9);
        goto L_0x018a;
    L_0x0189:
        throw r12;
    L_0x018a:
        goto L_0x0189;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.u.<init>(android.content.Context, android.content.Context, java.lang.String, java.lang.String, java.lang.String[], java.lang.String):void");
    }

    private int b(Context context) {
        Object invokeStaticMethod;
        int i;
        String str;
        Context context2 = context;
        Class cls = DexLoader.class;
        Context context3 = this.b;
        Integer valueOf = Integer.valueOf(43967);
        String str2 = TbsConfig.TBS_SDK_VERSIONNAME;
        String str3 = "initTesRuntimeEnvironment";
        String str4 = "com.tencent.tbs.tbsshell.TBSShell";
        if (context3 != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("initTesRuntimeEnvironment callerContext is ");
            stringBuilder.append(context2);
            stringBuilder.append(" mHostContext is ");
            stringBuilder.append(r0.b);
            stringBuilder.append(" mDexLoader is ");
            stringBuilder.append(r0.e);
            stringBuilder.append(" mtbsInstallLocation is ");
            stringBuilder.append(r0.c);
            stringBuilder.append(" mDexOptPath is ");
            stringBuilder.append(r0.f);
            TbsLog.i("TbsWizard", stringBuilder.toString());
            invokeStaticMethod = r0.e.invokeStaticMethod(str4, str3, new Class[]{Context.class, Context.class, cls, String.class, String.class, String.class, Integer.TYPE, String.class}, context2, r0.b, r0.e, r0.c, r0.f, str2, valueOf, QbSdk.a());
        } else {
            invokeStaticMethod = r0.e.invokeStaticMethod(str4, str3, new Class[]{Context.class, Context.class, cls, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context2, r0.b, r0.e, r0.c, r0.f, str2, valueOf, QbSdk.a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (invokeStaticMethod == null) {
            c();
            d();
            invokeStaticMethod = r0.e.invokeStaticMethod(str4, str3, new Class[]{Context.class, Context.class, cls, String.class, String.class}, context2, r0.b, r0.e, r0.c, r0.f);
        }
        if (invokeStaticMethod == null) {
            i = -3;
        } else if (invokeStaticMethod instanceof Integer) {
            i = ((Integer) invokeStaticMethod).intValue();
        } else if (invokeStaticMethod instanceof Throwable) {
            TbsCoreLoadStat.getInstance().a(r0.a, ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) invokeStaticMethod);
            i = -5;
        } else {
            i = -4;
        }
        if (i < 0) {
            Object invokeStaticMethod2 = r0.e.invokeStaticMethod(str4, "getLoadFailureDetails", new Class[0], new Object[0]);
            if (invokeStaticMethod2 instanceof Throwable) {
                Throwable th = (Throwable) invokeStaticMethod2;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("#");
                stringBuilder2.append(th.getMessage());
                stringBuilder2.append("; cause: ");
                stringBuilder2.append(th.getCause());
                stringBuilder2.append("; th: ");
                stringBuilder2.append(th);
                r0.g = stringBuilder2.toString();
            }
            if (invokeStaticMethod2 instanceof String) {
                str = (String) invokeStaticMethod2;
            }
            return i;
        }
        str = null;
        r0.g = str;
        return i;
    }

    private void c() {
        this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    private void d() {
        this.e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", Integer.valueOf(43967));
    }

    public String a() {
        DexLoader dexLoader = this.e;
        Class[] clsArr = new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class};
        r1 = new Object[5];
        String str = "com.tencent.smtt.util.CrashTracker";
        r1[1] = str;
        String str2 = "getCrashExtraInfo";
        r1[2] = str2;
        String str3 = null;
        r1[3] = null;
        r1[4] = new Object[0];
        Object invokeStaticMethod = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", clsArr, r1);
        if (invokeStaticMethod == null) {
            invokeStaticMethod = this.e.invokeStaticMethod(str, str2, null, new Object[0]);
        }
        if (invokeStaticMethod != null) {
            String valueOf = String.valueOf(invokeStaticMethod);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(valueOf);
            stringBuilder.append(" ReaderPackName=");
            stringBuilder.append(TbsReaderView.gReaderPackName);
            stringBuilder.append(" ReaderPackVersion=");
            stringBuilder.append(TbsReaderView.gReaderPackVersion);
            str3 = stringBuilder.toString();
        }
        return str3 == null ? "X5 core get nothing..." : str3;
    }

    void a(Context context) {
        boolean booleanValue;
        Map map = QbSdk.n;
        if (map != null) {
            Object obj = map.get(TbsCoreSettings.TBS_SETTINGS_CHECK_TBS_VALIDITY);
            if (obj instanceof Boolean) {
                booleanValue = ((Boolean) obj).booleanValue();
                if (booleanValue) {
                    l.b(context);
                }
            }
        }
        booleanValue = true;
        if (booleanValue) {
            l.b(context);
        }
    }

    public void a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.a = context.getApplicationContext();
        if (this.b.getApplicationContext() != null) {
            this.b = this.b.getApplicationContext();
        }
        this.c = str;
        this.d = strArr;
        this.f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.c);
        if (QbSdk.n != null) {
            this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, r3);
        }
        int b = b(context);
        if (b < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("continueInit init error: ");
            stringBuilder.append(b);
            stringBuilder.append("; msg: ");
            stringBuilder.append(this.g);
            throw new Exception(stringBuilder.toString());
        }
    }

    public boolean a(Context context, String str, String str2, Bundle bundle) {
        Object invokeStaticMethod = this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        return invokeStaticMethod == null ? false : ((Boolean) invokeStaticMethod).booleanValue();
    }

    public DexLoader b() {
        return this.e;
    }
}
