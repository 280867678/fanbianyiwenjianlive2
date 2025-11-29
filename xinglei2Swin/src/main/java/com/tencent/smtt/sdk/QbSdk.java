package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.app.AlertDialog.Builder;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import android.webkit.WebIconDatabase;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import cn.droidlover.xrichtext.BaseImageLoader;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey;
import com.tencent.smtt.sdk.TbsDownloadUpload.TbsUploadKey;
import com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.sdk.ui.dialog.d;
import com.tencent.smtt.sdk.ui.dialog.e;
import com.tencent.smtt.utils.FileProvider;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.TbsLogClient;
import com.tencent.smtt.utils.b;
import com.tencent.smtt.utils.i;
import com.tencent.smtt.utils.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

@SuppressLint({"NewApi"})
public class QbSdk {
    private static String A = null;
    private static boolean B = false;
    private static boolean C = true;
    private static TbsListener D = null;
    private static TbsListener E = null;
    public static final int EXTENSION_INIT_FAILURE = -99999;
    private static boolean F = false;
    public static final String FILERADER_MENUDATA = "menuData";
    private static boolean G = false;
    public static final String KEY_SET_SENDREQUEST_AND_UPLOAD = "SET_SENDREQUEST_AND_UPLOAD";
    public static final String LOGIN_TYPE_KEY_PARTNER_CALL_POS = "PosID";
    public static final String LOGIN_TYPE_KEY_PARTNER_ID = "ChannelID";
    public static final String PARAM_KEY_FEATUREID = "param_key_featureid";
    public static final String PARAM_KEY_FUNCTIONID = "param_key_functionid";
    public static final String PARAM_KEY_POSITIONID = "param_key_positionid";
    public static final int QBMODE = 2;
    public static final String SHARE_PREFERENCES_NAME = "tbs_file_open_dialog_config";
    public static final String SVNVERSION = "jnizz";
    public static final int TBSMODE = 1;
    public static final String TID_QQNumber_Prefix = "QQ:";
    public static final int VERSION = 1;
    static boolean a = false;
    static boolean b = false;
    static boolean c = true;
    static String d = null;
    static boolean e = false;
    static long f = 0;
    static long g = 0;
    static Object h = new Object();
    static boolean i = true;
    public static boolean isDefaultDialog = false;
    static boolean j = true;
    static boolean k = false;
    static volatile boolean l = a;
    static TbsListener m = new TbsListener() {
        public void onDownloadFinish(int i) {
            String str = "QbSdk";
            if (TbsDownloader.needDownloadDecoupleCore()) {
                TbsLog.i(str, "onDownloadFinish needDownloadDecoupleCore is true", true);
                TbsDownloader.a = true;
                return;
            }
            TbsLog.i(str, "onDownloadFinish needDownloadDecoupleCore is false", true);
            TbsDownloader.a = false;
            if (QbSdk.D != null) {
                QbSdk.D.onDownloadFinish(i);
            }
            if (QbSdk.E != null) {
                QbSdk.E.onDownloadFinish(i);
            }
        }

        public void onDownloadProgress(int i) {
            if (QbSdk.E != null) {
                QbSdk.E.onDownloadProgress(i);
            }
            if (QbSdk.D != null) {
                QbSdk.D.onDownloadProgress(i);
            }
        }

        public void onInstallFinish(int i) {
            if (i != 200) {
            }
            boolean z = false;
            QbSdk.setTBSInstallingStatus(false);
            TbsDownloader.a = false;
            if (TbsDownloader.startDecoupleCoreIfNeeded()) {
                z = true;
            }
            TbsDownloader.a = z;
            if (QbSdk.D != null) {
                QbSdk.D.onInstallFinish(i);
            }
            if (QbSdk.E != null) {
                QbSdk.E.onInstallFinish(i);
            }
        }
    };
    public static boolean mDisableUseHostBackupCore = false;
    static Map<String, Object> n = null;
    private static int o = 0;
    private static String p = "";
    private static Class<?> q = null;
    private static Object r = null;
    private static boolean s = false;
    public static boolean sIsVersionPrinted = false;
    private static String[] t = null;
    private static String u = "NULL";
    private static String v = "UNKNOWN";
    private static boolean w = false;
    private static int x = 0;
    private static int y = 170;
    private static String z;

    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    static Bundle a(Context context, Bundle bundle) throws Exception {
        TbsLogReport instance;
        String str;
        if (a(context)) {
            Object a = i.a(r, "incrUpdate", new Class[]{Context.class, Bundle.class}, context, bundle);
            if (a != null) {
                return (Bundle) a;
            }
            instance = TbsLogReport.getInstance(context);
            str = "incrUpdate return null!";
        } else {
            instance = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        }
        instance.setInstallErrorCode(216, str);
        return null;
    }

    private static android.os.Bundle a(android.content.Context r1, java.util.Map<java.lang.String, java.lang.String> r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.QbSdk.a(android.content.Context, java.util.Map):android.os.Bundle
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "iconResId";
        r1 = "topBarBgColor";
        r2 = "menuData";
        r3 = "style";
        r4 = 0;
        if (r11 != 0) goto L_0x000c;
        return r4;
        r5 = new android.os.Bundle;
        r5.<init>();
        r6 = r11.get(r3);
        if (r6 != 0) goto L_0x001a;
        r6 = "0";
        goto L_0x0020;
        r6 = r11.get(r3);
        r6 = (java.lang.String) r6;
        r5.putString(r3, r6);
        r3 = r11.get(r1);
        r3 = (java.lang.String) r3;
        r3 = android.graphics.Color.parseColor(r3);
        r5.putInt(r1, r3);
        goto L_0x0032;
        if (r11 == 0) goto L_0x0083;
        r1 = r11.containsKey(r2);
        if (r1 == 0) goto L_0x0083;
        r11 = r11.get(r2);
        r11 = (java.lang.String) r11;
        r1 = new org.json.JSONObject;
        r1.<init>(r11);
        r11 = "menuItems";
        r11 = r1.getJSONArray(r11);
        if (r11 == 0) goto L_0x007c;
        r3 = new java.util.ArrayList;
        r3.<init>();
        r6 = 0;
        r7 = r11.length();
        if (r6 >= r7) goto L_0x0077;
        r7 = 5;
        if (r6 >= r7) goto L_0x0077;
        r7 = r11.get(r6);
        r7 = (org.json.JSONObject) r7;
        r8 = r7.getInt(r0);
        r9 = r10.getResources();
        r8 = android.graphics.BitmapFactory.decodeResource(r9, r8);
        r3.add(r6, r8);
        r7.put(r0, r6);
        r6 = r6 + 1;
        goto L_0x0053;
        r10 = "resArray";
        r5.putParcelableArrayList(r10, r3);
        r10 = r1.toString();
        r5.putString(r2, r10);
        return r5;
    L_0x0084:
        r10 = move-exception;
        r10.printStackTrace();
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.a(android.content.Context, java.util.Map):android.os.Bundle");
    }

    static Object a(Context context, String str, Bundle bundle) {
        if (!a(context)) {
            return Integer.valueOf(EXTENSION_INIT_FAILURE);
        }
        Object a = i.a(r, "miscCall", new Class[]{String.class, Bundle.class}, str, bundle);
        return a != null ? a : null;
    }

    static String a() {
        return p;
    }

    static void a(Context context, Integer num, Map<Integer, String> map) {
        if (a(context)) {
            i.a(r, "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        }
    }

    static synchronized void a(Context context, String str) {
        synchronized (QbSdk.class) {
            if (a) {
                return;
            }
            a = true;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("forceSysWebViewInner: ");
            stringBuilder.append(str);
            v = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append("QbSdk.SysWebViewForcedInner...");
            stringBuilder.append(v);
            TbsLog.e("QbSdk", stringBuilder.toString());
            TbsCoreLoadStat.getInstance().a(context, 401, new Throwable(v));
        }
    }

    static boolean a(Context context) {
        String str = "QbSdk";
        try {
            if (q != null) {
                return true;
            }
            File q = o.a().q(context);
            if (q == null) {
                TbsLog.e(str, "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(q, "tbs_sdk_extension_dex.jar");
            if (file.exists()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("new DexLoader #3 dexFile is ");
                stringBuilder.append(file.getAbsolutePath());
                TbsLog.i(str, stringBuilder.toString());
                w.a().b(context);
                l.a(context);
                Context context2 = context;
                q = new DexLoader(file.getParent(), context2, new String[]{file.getAbsolutePath()}, q.getAbsolutePath(), getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                loadTBSSDKExtension(context, file.getParent());
                return true;
            }
            TbsLog.e(str, "QbSdk initExtension (false) dexFile.exists()=false", true);
            return false;
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("initExtension sys WebView: ");
            stringBuilder2.append(Log.getStackTraceString(th));
            TbsLog.e(str, stringBuilder2.toString());
            return false;
        }
    }

    static boolean a(Context context, int i) {
        return a(context, i, (int) BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT);
    }

    static boolean a(Context context, int i, int i2) {
        Map map = n;
        if (map != null) {
            String str = KEY_SET_SENDREQUEST_AND_UPLOAD;
            if (map.containsKey(str) && n.get(str).equals("false")) {
                TbsLog.i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
                return true;
            }
        }
        o.a().b(context, f.a == 0);
        if (!c(context)) {
            return true;
        }
        Object obj = r;
        r2 = new Class[3];
        Class cls = Integer.TYPE;
        r2[0] = cls;
        r2[1] = cls;
        r2[2] = cls;
        Object[] objArr = new Object[]{Integer.valueOf(i), Integer.valueOf(43967), Integer.valueOf(i2)};
        String str2 = "isX5Disabled";
        obj = i.a(obj, str2, r2, objArr);
        if (obj == null) {
            obj = r;
            r0 = new Class[2];
            Class cls2 = Integer.TYPE;
            r0[0] = cls2;
            r0[1] = cls2;
            obj = i.a(obj, str2, r0, Integer.valueOf(i), Integer.valueOf(43967));
            if (obj == null) {
                return true;
            }
        }
        return ((Boolean) obj).booleanValue();
    }

    private static boolean a(Context context, String str, String str2) {
        return isSuportOpenFile(str2, 2);
    }

    @SuppressLint({"NewApi"})
    private static boolean a(Context context, boolean z) {
        TbsLog.initIfNeed(context);
        String str = "QbSdk";
        if (!sIsVersionPrinted) {
            TbsLog.i(str, "svn revision: jnizz; SDK_VERSION_CODE: 43967; SDK_VERSION_NAME: 4.3.0.67");
            sIsVersionPrinted = true;
        }
        StringBuilder stringBuilder;
        if (a && !z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("QbSdk init: ");
            stringBuilder.append(v);
            TbsLog.e(str, stringBuilder.toString(), false);
            TbsCoreLoadStat.getInstance().a(context, 414, new Throwable(v));
            return false;
        } else if (b) {
            TbsLog.e(str, "QbSdk init mIsSysWebViewForcedByOuter = true", true);
            TbsCoreLoadStat.getInstance().a(context, 402, new Throwable(u));
            return false;
        } else {
            if (!C) {
                d(context);
            }
            try {
                File q = o.a().q(context);
                if (q == null) {
                    TbsLog.e(str, "QbSdk init (false) optDir == null");
                    TbsCoreLoadStat.getInstance().a(context, ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                    return false;
                }
                int d;
                StringBuilder stringBuilder2;
                String str2 = "sTbsVersion: ";
                TbsCoreLoadStat instance;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (o == 0 || o == TbsShareManager.d(context)) {
                        d = TbsShareManager.d(context);
                    } else {
                        q = null;
                        r = null;
                        TbsLog.e(str, "QbSdk init (false) ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY!");
                        instance = TbsCoreLoadStat.getInstance();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str2);
                        stringBuilder3.append(o);
                        stringBuilder3.append("; AvailableTbsCoreVersion: ");
                        stringBuilder3.append(TbsShareManager.d(context));
                        instance.a(context, 302, new Throwable(stringBuilder3.toString()));
                        return false;
                    }
                } else if (o != 0) {
                    d = o.a().a(true, context);
                    if (o != d) {
                        q = null;
                        r = null;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("QbSdk init (false) not isThirdPartyApp tbsCoreInstalledVer=");
                        stringBuilder.append(d);
                        TbsLog.e(str, stringBuilder.toString(), true);
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("QbSdk init (false) not isThirdPartyApp sTbsVersion=");
                        stringBuilder.append(o);
                        TbsLog.e(str, stringBuilder.toString(), true);
                        instance = TbsCoreLoadStat.getInstance();
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str2);
                        stringBuilder2.append(o);
                        stringBuilder2.append("; tbsCoreInstalledVer: ");
                        stringBuilder2.append(d);
                        instance.a(context, 303, new Throwable(stringBuilder2.toString()));
                        return false;
                    }
                } else {
                    d = 0;
                }
                o = d;
                if (TbsDownloader.a(context, o)) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("version ");
                    stringBuilder.append(o);
                    stringBuilder.append(" is in blacklist,can not load! return");
                    TbsLog.i(str, stringBuilder.toString());
                    return false;
                } else if (q != null && r != null) {
                    return true;
                } else {
                    File file;
                    str2 = "tbs_sdk_extension_dex.jar";
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        file = new File(o.a().q(context), str2);
                    } else if (TbsShareManager.j(context)) {
                        file = new File(TbsShareManager.c(context), str2);
                    } else {
                        TbsCoreLoadStat.getInstance().a(context, 304, new Throwable("isShareTbsCoreAvailable false!"));
                        return false;
                    }
                    if (file.exists()) {
                        String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("QbSdk init optDirExtension #1 is ");
                        stringBuilder.append(hostCorePathAppDefined);
                        TbsLog.i(str, stringBuilder.toString());
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("new DexLoader #1 dexFile is ");
                        stringBuilder.append(file.getAbsolutePath());
                        TbsLog.i(str, stringBuilder.toString());
                        w.a().b(context);
                        l.a(context);
                        q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                        loadTBSSDKExtension(context, file.getParent());
                        i.a(r, "setClientVersion", new Class[]{Integer.TYPE}, Integer.valueOf(1));
                        return true;
                    }
                    TbsCoreLoadStat instance2;
                    int i;
                    Throwable exception;
                    TbsLog.e(str, "QbSdk init (false) tbs_sdk_extension_dex.jar is not exist!");
                    int i2 = o.a().i(context);
                    String str3;
                    if (new File(file.getParentFile(), "tbs_jars_fusion_dex.jar").exists()) {
                        str3 = "tbs_sdk_extension_dex not exist(with fusion dex)!";
                        if (i2 > 0) {
                            instance2 = TbsCoreLoadStat.getInstance();
                            i = ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITH_CORE;
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(i2);
                            exception = new Exception(stringBuilder2.toString());
                        } else {
                            instance2 = TbsCoreLoadStat.getInstance();
                            i = ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITHOUT_CORE;
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(i2);
                            exception = new Exception(stringBuilder2.toString());
                        }
                    } else {
                        str3 = "tbs_sdk_extension_dex not exist(without fusion dex)!";
                        if (i2 > 0) {
                            instance2 = TbsCoreLoadStat.getInstance();
                            i = ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITH_CORE;
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(i2);
                            exception = new Exception(stringBuilder2.toString());
                        } else {
                            instance2 = TbsCoreLoadStat.getInstance();
                            i = ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITHOUT_CORE;
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(i2);
                            exception = new Exception(stringBuilder2.toString());
                        }
                    }
                    instance2.a(context, i, exception);
                    return false;
                }
            } catch (Throwable th) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("QbSdk init Throwable: ");
                stringBuilder4.append(Log.getStackTraceString(th));
                TbsLog.e(str, stringBuilder4.toString());
                TbsCoreLoadStat.getInstance().a(context, 306, th);
                return false;
            }
        }
    }

    static boolean a(android.content.Context r10, boolean r11, boolean r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r12 = com.tencent.smtt.sdk.TbsPVConfig.getInstance(r10);
        r12 = r12.getDisabledCoreVersion();
        r0 = "QbSdk";
        r1 = 0;
        if (r12 == 0) goto L_0x001d;
    L_0x000d:
        r2 = com.tencent.smtt.sdk.o.a();
        r2 = r2.i(r10);
        if (r12 != r2) goto L_0x001d;
    L_0x0017:
        r10 = "force use sys by remote switch";
        com.tencent.smtt.utils.TbsLog.e(r0, r10);
        return r1;
    L_0x001d:
        r12 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r10);
        if (r12 == 0) goto L_0x0033;
    L_0x0023:
        r12 = com.tencent.smtt.sdk.TbsShareManager.i(r10);
        if (r12 != 0) goto L_0x0033;
    L_0x0029:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r12 = 302; // 0x12e float:4.23E-43 double:1.49E-321;
        r11.a(r10, r12);
        return r1;
    L_0x0033:
        r11 = a(r10, r11);
        if (r11 != 0) goto L_0x003f;
    L_0x0039:
        r10 = "QbSdk.init failure!";
        com.tencent.smtt.utils.TbsLog.e(r0, r10);
        return r1;
    L_0x003f:
        r11 = r;
        r12 = 1;
        r2 = new java.lang.Class[r12];
        r3 = java.lang.Integer.TYPE;
        r2[r1] = r3;
        r3 = new java.lang.Object[r12];
        r4 = 43967; // 0xabbf float:6.1611E-41 double:2.17226E-319;
        r4 = java.lang.Integer.valueOf(r4);
        r3[r1] = r4;
        r4 = "canLoadX5Core";
        r11 = com.tencent.smtt.utils.i.a(r11, r4, r2, r3);
        r2 = "AuthenticationFail";
        r3 = "loaderror";
        if (r11 == 0) goto L_0x02c9;
    L_0x005f:
        r4 = r11 instanceof java.lang.String;
        if (r4 == 0) goto L_0x006d;
    L_0x0063:
        r4 = r11;
        r4 = (java.lang.String) r4;
        r2 = r4.equalsIgnoreCase(r2);
        if (r2 == 0) goto L_0x006d;
    L_0x006c:
        return r1;
    L_0x006d:
        r2 = r11 instanceof android.os.Bundle;
        r4 = "";
        if (r2 != 0) goto L_0x0096;
    L_0x0073:
        r12 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = 330; // 0x14a float:4.62E-43 double:1.63E-321;
        r2 = new java.lang.Throwable;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r4);
        r5.append(r11);
        r11 = r5.toString();
        r2.<init>(r11);
        r12.a(r10, r0, r2);
        r10 = "ret not instance of bundle";
        com.tencent.smtt.utils.TbsLog.e(r3, r10);
        return r1;
    L_0x0096:
        r2 = r11;
        r2 = (android.os.Bundle) r2;
        r5 = r2.isEmpty();
        if (r5 == 0) goto L_0x00c2;
    L_0x009f:
        r12 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = 331; // 0x14b float:4.64E-43 double:1.635E-321;
        r2 = new java.lang.Throwable;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r4);
        r5.append(r11);
        r11 = r5.toString();
        r2.<init>(r11);
        r12.a(r10, r0, r2);
        r10 = "empty bundle";
        com.tencent.smtt.utils.TbsLog.e(r3, r10);
        return r1;
    L_0x00c2:
        r11 = -1;
        r5 = "result_code";	 Catch:{ Exception -> 0x00ca }
        r0 = r2.getInt(r5, r11);	 Catch:{ Exception -> 0x00ca }
        goto L_0x00e4;
    L_0x00ca:
        r5 = move-exception;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = "bundle.getInt(KEY_RESULT_CODE) error : ";
        r6.append(r7);
        r5 = r5.toString();
        r6.append(r5);
        r5 = r6.toString();
        com.tencent.smtt.utils.TbsLog.e(r0, r5);
        r0 = -1;
    L_0x00e4:
        if (r0 != 0) goto L_0x00e8;
    L_0x00e6:
        r5 = 1;
        goto L_0x00e9;
    L_0x00e8:
        r5 = 0;
    L_0x00e9:
        r6 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r10);
        r7 = 307; // 0x133 float:4.3E-43 double:1.517E-321;
        r8 = "0";
        if (r6 == 0) goto L_0x012d;
    L_0x00f3:
        r12 = com.tencent.smtt.sdk.TbsShareManager.d(r10);
        com.tencent.smtt.sdk.f.a(r12);
        r12 = com.tencent.smtt.sdk.TbsShareManager.d(r10);
        r12 = java.lang.String.valueOf(r12);
        p = r12;
        r12 = p;
        r12 = r12.length();
        r6 = 5;
        if (r12 != r6) goto L_0x0120;
    L_0x010d:
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r12.append(r8);
        r6 = p;
        r12.append(r6);
        r12 = r12.toString();
        p = r12;
    L_0x0120:
        r12 = p;
        r12 = r12.length();
        r6 = 6;
        if (r12 == r6) goto L_0x01bf;
    L_0x0129:
        p = r4;
        goto L_0x01bf;
    L_0x012d:
        r4 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0149 }
        r6 = 12;
        r9 = "tbs_core_version";
        if (r4 < r6) goto L_0x013c;
    L_0x0135:
        r4 = r2.getString(r9, r8);	 Catch:{ Exception -> 0x0149 }
        p = r4;	 Catch:{ Exception -> 0x0149 }
        goto L_0x014b;	 Catch:{ Exception -> 0x0149 }
    L_0x013c:
        r4 = r2.getString(r9);	 Catch:{ Exception -> 0x0149 }
        p = r4;	 Catch:{ Exception -> 0x0149 }
        r4 = p;	 Catch:{ Exception -> 0x0149 }
        if (r4 != 0) goto L_0x014b;	 Catch:{ Exception -> 0x0149 }
    L_0x0146:
        p = r8;	 Catch:{ Exception -> 0x0149 }
        goto L_0x014b;
    L_0x0149:
        p = r8;
    L_0x014b:
        r4 = p;	 Catch:{ NumberFormatException -> 0x0154 }
        r4 = java.lang.Integer.parseInt(r4);	 Catch:{ NumberFormatException -> 0x0154 }
        o = r4;	 Catch:{ NumberFormatException -> 0x0154 }
        goto L_0x0156;
    L_0x0154:
        o = r1;
    L_0x0156:
        r4 = o;
        com.tencent.smtt.sdk.f.a(r4);
        r4 = o;
        if (r4 != 0) goto L_0x016e;
    L_0x015f:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r12 = new java.lang.Throwable;
        r0 = "sTbsVersion is 0";
        r12.<init>(r0);
        r11.a(r10, r7, r12);
        return r1;
    L_0x016e:
        if (r4 <= 0) goto L_0x0174;
    L_0x0170:
        r6 = 25442; // 0x6362 float:3.5652E-41 double:1.257E-319;
        if (r4 <= r6) goto L_0x017c;
    L_0x0174:
        r4 = o;
        r6 = 25472; // 0x6380 float:3.5694E-41 double:1.2585E-319;
        if (r4 != r6) goto L_0x017b;
    L_0x017a:
        goto L_0x017c;
    L_0x017b:
        r12 = 0;
    L_0x017c:
        if (r12 == 0) goto L_0x01bf;
    L_0x017e:
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r12 = "is_obsolete --> delete old core:";
        r11.append(r12);
        r0 = o;
        r11.append(r0);
        r11 = r11.toString();
        r0 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.e(r0, r11);
        r11 = com.tencent.smtt.sdk.o.a();
        r11 = r11.q(r10);
        com.tencent.smtt.utils.FileUtil.b(r11);
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = new java.lang.Throwable;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r12);
        r12 = o;
        r2.append(r12);
        r12 = r2.toString();
        r0.<init>(r12);
        r11.a(r10, r7, r0);
        return r1;
    L_0x01bf:
        r12 = "tbs_jarfiles";	 Catch:{ all -> 0x02be }
        r12 = r2.getStringArray(r12);	 Catch:{ all -> 0x02be }
        t = r12;	 Catch:{ all -> 0x02be }
        r12 = t;
        r12 = r12 instanceof java.lang.String[];
        if (r12 != 0) goto L_0x01ed;
    L_0x01cd:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r12 = new java.lang.Throwable;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "sJarFiles not instanceof String[]: ";
        r0.append(r2);
        r2 = t;
        r0.append(r2);
        r0 = r0.toString();
        r12.<init>(r0);
        r11.a(r10, r7, r12);
        return r1;
    L_0x01ed:
        r12 = "tbs_librarypath";	 Catch:{ Exception -> 0x02bd }
        r12 = r2.getString(r12);	 Catch:{ Exception -> 0x02bd }
        d = r12;	 Catch:{ Exception -> 0x02bd }
        r12 = 0;
        if (r0 == 0) goto L_0x0209;
    L_0x01f8:
        r2 = r;	 Catch:{ Exception -> 0x0205 }
        r4 = "getErrorCodeForLogReport";	 Catch:{ Exception -> 0x0205 }
        r6 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x0205 }
        r1 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x0205 }
        r12 = com.tencent.smtt.utils.i.a(r2, r4, r6, r1);	 Catch:{ Exception -> 0x0205 }
        goto L_0x0209;
    L_0x0205:
        r1 = move-exception;
        r1.printStackTrace();
    L_0x0209:
        r1 = -2;
        r2 = "detail: ";
        if (r0 == r1) goto L_0x0279;
    L_0x020e:
        if (r0 == r11) goto L_0x0239;
    L_0x0210:
        if (r0 == 0) goto L_0x02ba;
    L_0x0212:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r1 = 415; // 0x19f float:5.82E-43 double:2.05E-321;
        r4 = new java.lang.Throwable;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r2);
        r6.append(r12);
        r12 = "errcode";
        r6.append(r12);
        r6.append(r0);
        r12 = r6.toString();
        r4.<init>(r12);
        r11.a(r10, r1, r4);
        goto L_0x02ba;
    L_0x0239:
        r11 = r12 instanceof java.lang.Integer;
        if (r11 == 0) goto L_0x025d;
    L_0x023d:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = r12;
        r0 = (java.lang.Integer) r0;
        r0 = r0.intValue();
        r1 = new java.lang.Throwable;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r2);
        r4.append(r12);
        r12 = r4.toString();
        r1.<init>(r12);
        goto L_0x02b7;
    L_0x025d:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = new java.lang.Throwable;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r2);
        r1.append(r12);
        r12 = r1.toString();
        r0.<init>(r12);
        r11.a(r10, r7, r0);
        goto L_0x02ba;
    L_0x0279:
        r11 = r12 instanceof java.lang.Integer;
        if (r11 == 0) goto L_0x029d;
    L_0x027d:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = r12;
        r0 = (java.lang.Integer) r0;
        r0 = r0.intValue();
        r1 = new java.lang.Throwable;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r2);
        r4.append(r12);
        r12 = r4.toString();
        r1.<init>(r12);
        goto L_0x02b7;
    L_0x029d:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = 404; // 0x194 float:5.66E-43 double:1.996E-321;
        r1 = new java.lang.Throwable;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r2);
        r4.append(r12);
        r12 = r4.toString();
        r1.<init>(r12);
    L_0x02b7:
        r11.a(r10, r0, r1);
    L_0x02ba:
        r1 = r5;
        goto L_0x034a;
    L_0x02bd:
        return r1;
    L_0x02be:
        r11 = move-exception;
        r12 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r0 = 329; // 0x149 float:4.61E-43 double:1.625E-321;
        r12.a(r10, r0, r11);
        return r1;
    L_0x02c9:
        r11 = r;
        r0 = new java.lang.Class[r12];
        r4 = java.lang.Integer.TYPE;
        r0[r1] = r4;
        r4 = new java.lang.Object[r12];
        r5 = com.tencent.smtt.sdk.a.a();
        r5 = java.lang.Integer.valueOf(r5);
        r4[r1] = r5;
        r5 = "canLoadX5";
        r11 = com.tencent.smtt.utils.i.a(r11, r5, r0, r4);
        if (r11 == 0) goto L_0x0341;
    L_0x02e5:
        r0 = r11 instanceof java.lang.String;
        if (r0 == 0) goto L_0x02f3;
    L_0x02e9:
        r0 = r11;
        r0 = (java.lang.String) r0;
        r0 = r0.equalsIgnoreCase(r2);
        if (r0 == 0) goto L_0x02f3;
    L_0x02f2:
        return r1;
    L_0x02f3:
        r0 = r11 instanceof java.lang.Boolean;
        if (r0 == 0) goto L_0x034a;
    L_0x02f7:
        r0 = com.tencent.smtt.sdk.f.d();
        o = r0;
        r0 = com.tencent.smtt.sdk.f.d();
        r10 = a(r10, r0);
        r11 = (java.lang.Boolean) r11;
        r0 = r11.booleanValue();
        if (r0 == 0) goto L_0x0310;
    L_0x030d:
        if (r10 != 0) goto L_0x0310;
    L_0x030f:
        goto L_0x0311;
    L_0x0310:
        r12 = 0;
    L_0x0311:
        if (r12 != 0) goto L_0x0340;
    L_0x0313:
        r0 = "318";
        com.tencent.smtt.utils.TbsLog.e(r3, r0);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "isX5Disable:";
        r0.append(r1);
        r0.append(r10);
        r10 = r0.toString();
        com.tencent.smtt.utils.TbsLog.w(r3, r10);
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r0 = "(Boolean) ret:";
        r10.append(r0);
        r10.append(r11);
        r10 = r10.toString();
        com.tencent.smtt.utils.TbsLog.w(r3, r10);
    L_0x0340:
        return r12;
    L_0x0341:
        r11 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r12 = 308; // 0x134 float:4.32E-43 double:1.52E-321;
        r11.a(r10, r12);
    L_0x034a:
        if (r1 != 0) goto L_0x0351;
    L_0x034c:
        r10 = "319";
        com.tencent.smtt.utils.TbsLog.e(r3, r10);
    L_0x0351:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.a(android.content.Context, boolean, boolean):boolean");
    }

    protected static String b() {
        w a = w.a();
        if (a != null && a.b()) {
            Object invokeStaticMethod = a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0]);
            if (invokeStaticMethod != null && (invokeStaticMethod instanceof String)) {
                return (String) invokeStaticMethod;
            }
        }
        return null;
    }

    static boolean b(Context context) {
        Object obj = "com.tencent.portfolio";
        String str = "QbSdk";
        if (context == null) {
            return false;
        }
        try {
            if (context.getApplicationInfo().packageName.contains(obj)) {
                TbsLog.i(str, "clearPluginConfigFile #1");
                String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsConfigKey.KEY_APP_VERSIONNAME, null);
                CharSequence charSequence = context.getPackageManager().getPackageInfo(obj, 0).versionName;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("clearPluginConfigFile oldAppVersionName is ");
                stringBuilder.append(string);
                stringBuilder.append(" newAppVersionName is ");
                stringBuilder.append(charSequence);
                TbsLog.i(str, stringBuilder.toString());
                if (string != null) {
                    if (!string.contains(charSequence)) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("plugin_setting", 0);
                        if (sharedPreferences != null) {
                            Editor edit = sharedPreferences.edit();
                            edit.clear();
                            edit.commit();
                            TbsLog.i(str, "clearPluginConfigFile done");
                        }
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("clearPluginConfigFile error is ");
            stringBuilder2.append(th.getMessage());
            TbsLog.i(str, stringBuilder2.toString());
            return false;
        }
    }

    private static boolean c(Context context) {
        StringBuilder stringBuilder;
        String str = "QbSdk";
        try {
            if (q != null) {
                return true;
            }
            File q = o.a().q(context);
            if (q == null) {
                TbsLog.e(str, "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            File file;
            String str2 = "tbs_sdk_extension_dex.jar";
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(o.a().q(context), str2);
            } else if (TbsShareManager.j(context)) {
                file = new File(TbsShareManager.c(context), str2);
            } else {
                TbsCoreLoadStat.getInstance().a(context, 304);
                return false;
            }
            if (file.exists()) {
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                stringBuilder = new StringBuilder();
                stringBuilder.append("QbSdk init optDirExtension #3 is ");
                stringBuilder.append(hostCorePathAppDefined);
                TbsLog.i(str, stringBuilder.toString());
                stringBuilder = new StringBuilder();
                stringBuilder.append("new DexLoader #4 dexFile is ");
                stringBuilder.append(file.getAbsolutePath());
                TbsLog.i(str, stringBuilder.toString());
                w.a().b(context);
                l.a(context);
                q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                loadTBSSDKExtension(context, file.getParent());
                i.a(r, "setClientVersion", new Class[]{Integer.TYPE}, Integer.valueOf(1));
                return true;
            }
            TbsCoreLoadStat.getInstance().a(context, 406, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
            return false;
        } catch (Throwable th) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("initForX5DisableConfig sys WebView: ");
            stringBuilder.append(Log.getStackTraceString(th));
            TbsLog.e(str, stringBuilder.toString());
            return false;
        }
    }

    public static boolean canLoadVideo(Context context) {
        TbsCoreLoadStat instance;
        int i;
        Object a = i.a(r, "canLoadVideo", new Class[]{Integer.TYPE}, Integer.valueOf(0));
        if (a != null) {
            if (!((Boolean) a).booleanValue()) {
                instance = TbsCoreLoadStat.getInstance();
                i = ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE;
            }
            return a != null ? false : ((Boolean) a).booleanValue();
        } else {
            instance = TbsCoreLoadStat.getInstance();
            i = ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL;
        }
        instance.a(context, i);
        if (a != null) {
        }
    }

    public static boolean canLoadX5(Context context) {
        return a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        String str = "QbSdk";
        StringBuilder stringBuilder;
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && VERSION.SDK_INT == 19) {
                return true;
            }
            if (q == null) {
                File q = o.a().q(context);
                if (q == null) {
                    TbsLog.e(str, "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.c(context), "tbs_sdk_extension_dex.jar");
                if (file.exists()) {
                    String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("QbSdk init optDirExtension #2 is ");
                    stringBuilder.append(hostCorePathAppDefined);
                    TbsLog.i(str, stringBuilder.toString());
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("new DexLoader #2 dexFile is ");
                    stringBuilder.append(file.getAbsolutePath());
                    TbsLog.i(str, stringBuilder.toString());
                    w.a().b(context);
                    l.a(context);
                    q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    if (r == null) {
                        if (TbsShareManager.e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                            TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode((int) ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                            return false;
                        }
                        loadTBSSDKExtension(context, file.getParent());
                    }
                } else {
                    TbsLog.e(str, "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
            }
            Object a = i.a(r, "canLoadX5CoreForThirdApp", new Class[0], new Object[0]);
            return (a == null || !(a instanceof Boolean)) ? false : ((Boolean) a).booleanValue();
        } catch (Throwable th) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("canLoadX5FirstTimeThirdApp sys WebView: ");
            stringBuilder.append(Log.getStackTraceString(th));
            TbsLog.e(str, stringBuilder.toString());
            return false;
        }
    }

    public static void canOpenFile(final Context context, final String str, final ValueCallback<Boolean> valueCallback) {
        new Thread() {
            public void run() {
                w a = w.a();
                a.a(context);
                final boolean a2 = a.b() ? a.c().a(context, str) : false;
                new Handler(Looper.getMainLooper()).post(new Runnable(this) {
                    final /* synthetic */ AnonymousClass1 b;

                    public void run() {
                        valueCallback.onReceiveValue(Boolean.valueOf(a2));
                    }
                });
            }
        }.start();
    }

    public static boolean canOpenMimeFileType(Context context, String str) {
        boolean a = a(context, false);
        return false;
    }

    public static boolean canOpenWebPlus(android.content.Context r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = x;
        if (r0 != 0) goto L_0x000a;
    L_0x0004:
        r0 = com.tencent.smtt.sdk.a.a();
        x = r0;
    L_0x000a:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "canOpenWebPlus - totalRAM: ";
        r0.append(r1);
        r1 = x;
        r0.append(r1);
        r0 = r0.toString();
        r1 = "QbSdk";
        com.tencent.smtt.utils.TbsLog.i(r1, r0);
        r0 = android.os.Build.VERSION.SDK_INT;
        r2 = 7;
        r3 = 0;
        if (r0 < r2) goto L_0x012f;
    L_0x0028:
        r0 = x;
        r2 = y;
        if (r0 >= r2) goto L_0x0030;
    L_0x002e:
        goto L_0x012f;
    L_0x0030:
        if (r9 != 0) goto L_0x0033;
    L_0x0032:
        return r3;
    L_0x0033:
        r0 = 0;
        r2 = new java.io.File;	 Catch:{ all -> 0x0118 }
        r4 = com.tencent.smtt.sdk.o.a();	 Catch:{ all -> 0x0118 }
        r4 = r4.q(r9);	 Catch:{ all -> 0x0118 }
        r5 = "tbs.conf";	 Catch:{ all -> 0x0118 }
        r2.<init>(r4, r5);	 Catch:{ all -> 0x0118 }
        r4 = new java.io.FileInputStream;	 Catch:{ all -> 0x0118 }
        r4.<init>(r2);	 Catch:{ all -> 0x0118 }
        r2 = new java.io.BufferedInputStream;	 Catch:{ all -> 0x0118 }
        r2.<init>(r4);	 Catch:{ all -> 0x0118 }
        r4 = new java.util.Properties;	 Catch:{ all -> 0x0116 }
        r4.<init>();	 Catch:{ all -> 0x0116 }
        r4.load(r2);	 Catch:{ all -> 0x0116 }
        r5 = "android_sdk_max_supported";	 Catch:{ all -> 0x0116 }
        r5 = r4.getProperty(r5);	 Catch:{ all -> 0x0116 }
        r6 = "android_sdk_min_supported";	 Catch:{ all -> 0x0116 }
        r6 = r4.getProperty(r6);	 Catch:{ all -> 0x0116 }
        r5 = java.lang.Integer.parseInt(r5);	 Catch:{ all -> 0x0116 }
        r6 = java.lang.Integer.parseInt(r6);	 Catch:{ all -> 0x0116 }
        r7 = android.os.Build.VERSION.SDK;	 Catch:{ all -> 0x0116 }
        r7 = java.lang.Integer.parseInt(r7);	 Catch:{ all -> 0x0116 }
        if (r7 > r5) goto L_0x00fe;	 Catch:{ all -> 0x0116 }
    L_0x0071:
        if (r7 >= r6) goto L_0x0075;	 Catch:{ all -> 0x0116 }
    L_0x0073:
        goto L_0x00fe;	 Catch:{ all -> 0x0116 }
    L_0x0075:
        r5 = "tbs_core_version";	 Catch:{ all -> 0x0116 }
        r4 = r4.getProperty(r5);	 Catch:{ all -> 0x0116 }
        r4 = java.lang.Integer.parseInt(r4);	 Catch:{ all -> 0x0116 }
        r2.close();	 Catch:{ Exception -> 0x0082 }
    L_0x0082:
        r2 = 1;
        r5 = new java.io.File;	 Catch:{ all -> 0x00e8 }
        r6 = com.tencent.smtt.sdk.o.s(r9);	 Catch:{ all -> 0x00e8 }
        r7 = "tbs_extension.conf";	 Catch:{ all -> 0x00e8 }
        r5.<init>(r6, r7);	 Catch:{ all -> 0x00e8 }
        r6 = new java.io.FileInputStream;	 Catch:{ all -> 0x00e8 }
        r6.<init>(r5);	 Catch:{ all -> 0x00e8 }
        r0 = new java.util.Properties;	 Catch:{ all -> 0x00e9 }
        r0.<init>();	 Catch:{ all -> 0x00e9 }
        r0.load(r6);	 Catch:{ all -> 0x00e9 }
        r5 = "tbs_local_version";	 Catch:{ all -> 0x00e9 }
        r5 = r0.getProperty(r5);	 Catch:{ all -> 0x00e9 }
        r5 = java.lang.Integer.parseInt(r5);	 Catch:{ all -> 0x00e9 }
        r7 = "app_versioncode_for_switch";	 Catch:{ all -> 0x00e9 }
        r7 = r0.getProperty(r7);	 Catch:{ all -> 0x00e9 }
        r7 = java.lang.Integer.parseInt(r7);	 Catch:{ all -> 0x00e9 }
        r8 = 88888888; // 0x54c5638 float:9.60787E-36 double:4.3916946E-316;	 Catch:{ all -> 0x00e9 }
        if (r4 == r8) goto L_0x00e4;	 Catch:{ all -> 0x00e9 }
    L_0x00b4:
        if (r5 != r8) goto L_0x00b7;	 Catch:{ all -> 0x00e9 }
    L_0x00b6:
        goto L_0x00e4;	 Catch:{ all -> 0x00e9 }
    L_0x00b7:
        if (r4 <= r5) goto L_0x00ba;	 Catch:{ all -> 0x00e9 }
    L_0x00b9:
        goto L_0x00e4;	 Catch:{ all -> 0x00e9 }
    L_0x00ba:
        if (r4 != r5) goto L_0x00e4;	 Catch:{ all -> 0x00e9 }
    L_0x00bc:
        if (r7 <= 0) goto L_0x00c5;	 Catch:{ all -> 0x00e9 }
    L_0x00be:
        r4 = com.tencent.smtt.utils.b.d(r9);	 Catch:{ all -> 0x00e9 }
        if (r7 == r4) goto L_0x00c5;	 Catch:{ all -> 0x00e9 }
    L_0x00c4:
        goto L_0x00e4;	 Catch:{ all -> 0x00e9 }
    L_0x00c5:
        r4 = "x5_disabled";	 Catch:{ all -> 0x00e9 }
        r0 = r0.getProperty(r4);	 Catch:{ all -> 0x00e9 }
        r0 = java.lang.Boolean.parseBoolean(r0);	 Catch:{ all -> 0x00e9 }
        if (r0 == 0) goto L_0x00e4;	 Catch:{ all -> 0x00e9 }
    L_0x00d1:
        r9 = r9.getApplicationContext();	 Catch:{ all -> 0x00e9 }
        r9 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r9);	 Catch:{ all -> 0x00e9 }
        r9 = r9.mPreferences;	 Catch:{ all -> 0x00e9 }
        r0 = "switch_backupcore_enable";	 Catch:{ all -> 0x00e9 }
        r9 = r9.getBoolean(r0, r3);	 Catch:{ all -> 0x00e9 }
        if (r9 != 0) goto L_0x00e4;
    L_0x00e3:
        r3 = 1;
    L_0x00e4:
        r6.close();	 Catch:{ Exception -> 0x00f4 }
        goto L_0x00f4;
    L_0x00e8:
        r6 = r0;
    L_0x00e9:
        r9 = "canOpenWebPlus - isX5Disabled Exception";	 Catch:{ all -> 0x00f7 }
        com.tencent.smtt.utils.TbsLog.i(r1, r9);	 Catch:{ all -> 0x00f7 }
        if (r6 == 0) goto L_0x00f3;
    L_0x00f0:
        r6.close();	 Catch:{ Exception -> 0x00f3 }
    L_0x00f3:
        r3 = 1;
    L_0x00f4:
        r9 = r3 ^ 1;
        return r9;
    L_0x00f7:
        r9 = move-exception;
        if (r6 == 0) goto L_0x00fd;
    L_0x00fa:
        r6.close();	 Catch:{ Exception -> 0x00fd }
    L_0x00fd:
        throw r9;
    L_0x00fe:
        r9 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0116 }
        r9.<init>();	 Catch:{ all -> 0x0116 }
        r0 = "canOpenWebPlus - sdkVersion: ";	 Catch:{ all -> 0x0116 }
        r9.append(r0);	 Catch:{ all -> 0x0116 }
        r9.append(r7);	 Catch:{ all -> 0x0116 }
        r9 = r9.toString();	 Catch:{ all -> 0x0116 }
        com.tencent.smtt.utils.TbsLog.i(r1, r9);	 Catch:{ all -> 0x0116 }
        r2.close();	 Catch:{ Exception -> 0x0115 }
    L_0x0115:
        return r3;
    L_0x0116:
        r9 = move-exception;
        goto L_0x011a;
    L_0x0118:
        r9 = move-exception;
        r2 = r0;
    L_0x011a:
        r9.printStackTrace();	 Catch:{ all -> 0x0128 }
        r9 = "canOpenWebPlus - canLoadX5 Exception";	 Catch:{ all -> 0x0128 }
        com.tencent.smtt.utils.TbsLog.i(r1, r9);	 Catch:{ all -> 0x0128 }
        if (r2 == 0) goto L_0x0127;
    L_0x0124:
        r2.close();	 Catch:{ Exception -> 0x0127 }
    L_0x0127:
        return r3;
    L_0x0128:
        r9 = move-exception;
        if (r2 == 0) goto L_0x012e;
    L_0x012b:
        r2.close();	 Catch:{ Exception -> 0x012e }
    L_0x012e:
        throw r9;
    L_0x012f:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.canOpenWebPlus(android.content.Context):boolean");
    }

    public static boolean canUseVideoFeatrue(Context context, int i) {
        Object a = i.a(r, "canUseVideoFeatrue", new Class[]{Integer.TYPE}, Integer.valueOf(i));
        return (a == null || !(a instanceof Boolean)) ? false : ((Boolean) a).booleanValue();
    }

    public static boolean checkApkExist(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r3 == 0) goto L_0x0017;
    L_0x0003:
        r1 = "";
        r1 = r1.equals(r3);
        if (r1 == 0) goto L_0x000c;
    L_0x000b:
        goto L_0x0017;
    L_0x000c:
        r2 = r2.getPackageManager();	 Catch:{ NameNotFoundException -> 0x0017 }
        r1 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;	 Catch:{ NameNotFoundException -> 0x0017 }
        r2.getApplicationInfo(r3, r1);	 Catch:{ NameNotFoundException -> 0x0017 }
        r2 = 1;
        return r2;
    L_0x0017:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.checkApkExist(android.content.Context, java.lang.String):boolean");
    }

    public static boolean checkContentProviderPrivilage(Context context) {
        boolean z = true;
        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && VERSION.SDK_INT >= 24) {
            if (!TbsConfig.APP_QQ.equals(context.getApplicationInfo().packageName)) {
                try {
                    if (!TextUtils.isEmpty(context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), "androidx.core.content.FileProvider"), 0).authority)) {
                        return true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                PackageManager packageManager = context.getPackageManager();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(context.getApplicationInfo().packageName);
                stringBuilder.append(".provider");
                ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(stringBuilder.toString(), 128);
                if (resolveContentProvider == null) {
                    Log.e("QbSdk", "Must declare com.tencent.smtt.utils.FileProvider in AndroidManifest above Android 7.0,please view document in x5.tencent.com");
                }
                if (resolveContentProvider == null) {
                    z = false;
                }
            }
        }
        return z;
    }

    public static void checkTbsValidity(Context context) {
        if (!(context == null || l.b(context))) {
            TbsLog.e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
            TbsCoreLoadStat.getInstance().a(context, ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
            forceSysWebView();
        }
    }

    public static void clear(Context context) {
    }

    public static void clearAllDefaultBrowser(Context context) {
        context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0).edit().clear().commit();
    }

    public static void clearAllWebViewCache(Context context, boolean z) {
        Throwable th;
        Object obj;
        StringBuilder stringBuilder;
        WebView webView;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("clearAllWebViewCache(");
        stringBuilder2.append(context);
        stringBuilder2.append(", ");
        stringBuilder2.append(z);
        stringBuilder2.append(")");
        String str = "QbSdk";
        TbsLog.i(str, stringBuilder2.toString());
        Object obj2 = null;
        try {
            if (new WebView(context).getWebViewClientExtension() != null) {
                try {
                    w a = w.a();
                    if (a != null && a.b()) {
                        a.c().a(context, z);
                    }
                    obj2 = 1;
                } catch (Throwable th2) {
                    th = th2;
                    obj = 1;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("clearAllWebViewCache exception 2 -- ");
                    stringBuilder.append(Log.getStackTraceString(th));
                    TbsLog.e(str, stringBuilder.toString());
                    obj2 = obj;
                    if (obj2 != null) {
                        try {
                            webView = new WebView(context);
                            if (VERSION.SDK_INT >= 11) {
                                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                                webView.removeJavascriptInterface("accessibility");
                                webView.removeJavascriptInterface("accessibilityTraversal");
                            }
                            webView.clearCache(true);
                            if (z) {
                                CookieSyncManager.createInstance(context);
                                CookieManager.getInstance().removeAllCookie();
                            }
                            WebViewDatabase.getInstance(context).clearUsernamePassword();
                            WebViewDatabase.getInstance(context).clearHttpAuthUsernamePassword();
                            WebViewDatabase.getInstance(context).clearFormData();
                            WebStorage.getInstance().deleteAllData();
                            WebIconDatabase.getInstance().removeAllIcons();
                        } catch (Throwable th3) {
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("clearAllWebViewCache exception 1 -- ");
                            stringBuilder3.append(Log.getStackTraceString(th3));
                            TbsLog.e(str, stringBuilder3.toString());
                        }
                    }
                    TbsLog.i(str, "is_in_x5_mode --> no need to clear system webview!");
                    return;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            obj = null;
            stringBuilder = new StringBuilder();
            stringBuilder.append("clearAllWebViewCache exception 2 -- ");
            stringBuilder.append(Log.getStackTraceString(th));
            TbsLog.e(str, stringBuilder.toString());
            obj2 = obj;
            if (obj2 != null) {
                TbsLog.i(str, "is_in_x5_mode --> no need to clear system webview!");
                return;
            }
            webView = new WebView(context);
            if (VERSION.SDK_INT >= 11) {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
            }
            webView.clearCache(true);
            if (z) {
                CookieSyncManager.createInstance(context);
                CookieManager.getInstance().removeAllCookie();
            }
            WebViewDatabase.getInstance(context).clearUsernamePassword();
            WebViewDatabase.getInstance(context).clearHttpAuthUsernamePassword();
            WebViewDatabase.getInstance(context).clearFormData();
            WebStorage.getInstance().deleteAllData();
            WebIconDatabase.getInstance().removeAllIcons();
        }
        if (obj2 != null) {
            TbsLog.i(str, "is_in_x5_mode --> no need to clear system webview!");
            return;
        }
        webView = new WebView(context);
        if (VERSION.SDK_INT >= 11) {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        }
        webView.clearCache(true);
        if (z) {
            CookieSyncManager.createInstance(context);
            CookieManager.getInstance().removeAllCookie();
        }
        WebViewDatabase.getInstance(context).clearUsernamePassword();
        WebViewDatabase.getInstance(context).clearHttpAuthUsernamePassword();
        WebViewDatabase.getInstance(context).clearFormData();
        WebStorage.getInstance().deleteAllData();
        WebIconDatabase.getInstance().removeAllIcons();
    }

    public static void clearDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        str = e.e(str);
        if (TextUtils.isEmpty(str)) {
            str = "*/*";
        }
        Editor edit = sharedPreferences.edit();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("key_tbs_picked_default_browser_");
        stringBuilder.append(str);
        edit.remove(stringBuilder.toString()).commit();
    }

    public static void closeFileReader(Context context) {
        w a = w.a();
        a.a(context);
        if (a.b()) {
            a.c().p();
        }
    }

    public static java.lang.String closeNetLogAndSavaToLocal() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.w.a();
        r1 = "";
        if (r0 == 0) goto L_0x002c;
    L_0x0008:
        r2 = r0.b();
        if (r2 == 0) goto L_0x002c;
    L_0x000e:
        r0 = r0.c();
        r0 = r0.b();
        r2 = "com.tencent.smtt.livelog.NetLogManager";	 Catch:{ Exception -> 0x002c }
        r3 = "closeNetLogAndSavaToLocal";	 Catch:{ Exception -> 0x002c }
        r4 = 0;	 Catch:{ Exception -> 0x002c }
        r5 = new java.lang.Class[r4];	 Catch:{ Exception -> 0x002c }
        r4 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x002c }
        r0 = r0.invokeStaticMethod(r2, r3, r5, r4);	 Catch:{ Exception -> 0x002c }
        if (r0 == 0) goto L_0x002c;	 Catch:{ Exception -> 0x002c }
    L_0x0025:
        r2 = r0 instanceof java.lang.String;	 Catch:{ Exception -> 0x002c }
        if (r2 == 0) goto L_0x002c;	 Catch:{ Exception -> 0x002c }
    L_0x0029:
        r0 = (java.lang.String) r0;	 Catch:{ Exception -> 0x002c }
        return r0;
    L_0x002c:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.closeNetLogAndSavaToLocal():java.lang.String");
    }

    public static void continueLoadSo(Context context) {
        if (TbsConfig.APP_WX.equals(getCurrentProcessName(context)) && WebView.mWebViewCreated) {
            i.a(r, "continueLoadSo", new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        if (context == null || TbsDownloader.getOverSea(context) || isMiniQBShortCutExist(context, str, str2)) {
            return false;
        }
        w a = w.a();
        if (a != null && a.b()) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            }
            DexLoader b = a.c().b();
            String str3 = "QbSdk";
            TbsLog.e(str3, "qbsdk createMiniQBShortCut");
            Object invokeStaticMethod = b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("qbsdk after createMiniQBShortCut ret: ");
            stringBuilder.append(invokeStaticMethod);
            TbsLog.e(str3, stringBuilder.toString());
            if (invokeStaticMethod != null) {
                return true;
            }
        }
        return false;
    }

    private static void d(Context context) {
        int i;
        int i2;
        Throwable th;
        StringBuilder stringBuilder;
        int i3;
        Editor edit;
        File a;
        StringBuilder stringBuilder2;
        String stringBuilder3;
        StringBuilder stringBuilder4;
        String str = "tbs_preload_x5_recorder";
        String str2 = "tbs_preload_x5_counter";
        String str3 = "QbSdk";
        C = true;
        int i4 = 0;
        SharedPreferences sharedPreferences = null;
        int i5;
        try {
            String str4 = "tbs_preloadx5_check_cfg_file";
            sharedPreferences = VERSION.SDK_INT >= 11 ? context.getSharedPreferences(str4, 4) : context.getSharedPreferences(str4, 0);
            int i6 = sharedPreferences.getInt(str, -1);
            if (i6 >= 0) {
                i6++;
                if (i6 <= 4) {
                    i = i6;
                } else {
                    return;
                }
            }
            i = -1;
            try {
                i2 = o.a().i(context);
                if (i2 > 0) {
                    if (i6 <= 4) {
                        try {
                            sharedPreferences.edit().putInt(str, i6).commit();
                        } catch (Throwable th2) {
                            th = th2;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("tbs_preload_x5_counter Inc exception:");
                            stringBuilder.append(Log.getStackTraceString(th));
                            TbsLog.e(str3, stringBuilder.toString());
                            i3 = -1;
                            if (i3 > 3) {
                                try {
                                    i3 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                                    edit = sharedPreferences.edit();
                                    if (i3 == i2) {
                                        FileUtil.a(o.a().q(context), false);
                                        a = m.a(context).a();
                                        if (a != null) {
                                            FileUtil.a(a, false);
                                        }
                                        stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append("QbSdk - preload_x5_check: tbs core ");
                                        stringBuilder2.append(i2);
                                        stringBuilder2.append(" is deleted!");
                                        stringBuilder3 = stringBuilder2.toString();
                                    } else {
                                        stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append("QbSdk - preload_x5_check -- reset exception core_ver:");
                                        stringBuilder2.append(i2);
                                        stringBuilder2.append("; value:");
                                        stringBuilder2.append(i3);
                                        stringBuilder3 = stringBuilder2.toString();
                                    }
                                    TbsLog.e(str3, stringBuilder3);
                                    edit.putInt("tbs_precheck_disable_version", i3);
                                    edit.commit();
                                } catch (Throwable th3) {
                                    stringBuilder4 = new StringBuilder();
                                    stringBuilder4.append("tbs_preload_x5_counter disable version exception:");
                                    stringBuilder4.append(Log.getStackTraceString(th3));
                                    TbsLog.e(str3, stringBuilder4.toString());
                                }
                            }
                            if (i > 0) {
                            }
                            i4 = -1;
                            try {
                                i5 = sharedPreferences.getInt(str2, -1);
                                if (i5 > 0) {
                                    sharedPreferences.edit().putInt(str2, i5 - 1).commit();
                                }
                            } catch (Throwable th32) {
                                stringBuilder4 = new StringBuilder();
                                stringBuilder4.append("tbs_preload_x5_counter Dec exception:");
                                stringBuilder4.append(Log.getStackTraceString(th32));
                                TbsLog.e(str3, stringBuilder4.toString());
                            }
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("QbSdk -- preload_x5_check result:");
                            stringBuilder2.append(i4);
                            TbsLog.i(str3, stringBuilder2.toString());
                        }
                    }
                    i3 = sharedPreferences.getInt(str2, -1);
                    if (i3 >= 0) {
                        i3++;
                        sharedPreferences.edit().putInt(str2, i3).commit();
                        if (i3 > 3) {
                            i3 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                            edit = sharedPreferences.edit();
                            if (i3 == i2) {
                                FileUtil.a(o.a().q(context), false);
                                a = m.a(context).a();
                                if (a != null) {
                                    FileUtil.a(a, false);
                                }
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("QbSdk - preload_x5_check: tbs core ");
                                stringBuilder2.append(i2);
                                stringBuilder2.append(" is deleted!");
                                stringBuilder3 = stringBuilder2.toString();
                            } else {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("QbSdk - preload_x5_check -- reset exception core_ver:");
                                stringBuilder2.append(i2);
                                stringBuilder2.append("; value:");
                                stringBuilder2.append(i3);
                                stringBuilder3 = stringBuilder2.toString();
                            }
                            TbsLog.e(str3, stringBuilder3);
                            edit.putInt("tbs_precheck_disable_version", i3);
                            edit.commit();
                        }
                        if (i > 0 || i > 3) {
                            i4 = -1;
                        } else {
                            TbsLog.i(str3, "QbSdk - preload_x5_check -- before creation!");
                            w.a().a(context);
                            TbsLog.i(str3, "QbSdk - preload_x5_check -- after creation!");
                        }
                        i5 = sharedPreferences.getInt(str2, -1);
                        if (i5 > 0) {
                            sharedPreferences.edit().putInt(str2, i5 - 1).commit();
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("QbSdk -- preload_x5_check result:");
                        stringBuilder2.append(i4);
                        TbsLog.i(str3, stringBuilder2.toString());
                    }
                    i3 = -1;
                    if (i3 > 3) {
                        if (i > 0) {
                        }
                        i4 = -1;
                        i5 = sharedPreferences.getInt(str2, -1);
                        if (i5 > 0) {
                            sharedPreferences.edit().putInt(str2, i5 - 1).commit();
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("QbSdk -- preload_x5_check result:");
                        stringBuilder2.append(i4);
                        TbsLog.i(str3, stringBuilder2.toString());
                    }
                    i3 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                    edit = sharedPreferences.edit();
                    if (i3 == i2) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("QbSdk - preload_x5_check -- reset exception core_ver:");
                        stringBuilder2.append(i2);
                        stringBuilder2.append("; value:");
                        stringBuilder2.append(i3);
                        stringBuilder3 = stringBuilder2.toString();
                    } else {
                        FileUtil.a(o.a().q(context), false);
                        a = m.a(context).a();
                        if (a != null) {
                            FileUtil.a(a, false);
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("QbSdk - preload_x5_check: tbs core ");
                        stringBuilder2.append(i2);
                        stringBuilder2.append(" is deleted!");
                        stringBuilder3 = stringBuilder2.toString();
                    }
                    TbsLog.e(str3, stringBuilder3);
                    edit.putInt("tbs_precheck_disable_version", i3);
                    edit.commit();
                }
            } catch (Throwable th4) {
                th = th4;
                i2 = -1;
                stringBuilder = new StringBuilder();
                stringBuilder.append("tbs_preload_x5_counter Inc exception:");
                stringBuilder.append(Log.getStackTraceString(th));
                TbsLog.e(str3, stringBuilder.toString());
                i3 = -1;
                if (i3 > 3) {
                    if (i > 0) {
                    }
                    i4 = -1;
                    i5 = sharedPreferences.getInt(str2, -1);
                    if (i5 > 0) {
                        sharedPreferences.edit().putInt(str2, i5 - 1).commit();
                    }
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("QbSdk -- preload_x5_check result:");
                    stringBuilder2.append(i4);
                    TbsLog.i(str3, stringBuilder2.toString());
                }
                i3 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                edit = sharedPreferences.edit();
                if (i3 == i2) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("QbSdk - preload_x5_check -- reset exception core_ver:");
                    stringBuilder2.append(i2);
                    stringBuilder2.append("; value:");
                    stringBuilder2.append(i3);
                    stringBuilder3 = stringBuilder2.toString();
                } else {
                    FileUtil.a(o.a().q(context), false);
                    a = m.a(context).a();
                    if (a != null) {
                        FileUtil.a(a, false);
                    }
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("QbSdk - preload_x5_check: tbs core ");
                    stringBuilder2.append(i2);
                    stringBuilder2.append(" is deleted!");
                    stringBuilder3 = stringBuilder2.toString();
                }
                TbsLog.e(str3, stringBuilder3);
                edit.putInt("tbs_precheck_disable_version", i3);
                edit.commit();
            }
        } catch (Throwable th5) {
            th = th5;
            i = -1;
            i2 = -1;
            stringBuilder = new StringBuilder();
            stringBuilder.append("tbs_preload_x5_counter Inc exception:");
            stringBuilder.append(Log.getStackTraceString(th));
            TbsLog.e(str3, stringBuilder.toString());
            i3 = -1;
            if (i3 > 3) {
                i3 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                edit = sharedPreferences.edit();
                if (i3 == i2) {
                    FileUtil.a(o.a().q(context), false);
                    a = m.a(context).a();
                    if (a != null) {
                        FileUtil.a(a, false);
                    }
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("QbSdk - preload_x5_check: tbs core ");
                    stringBuilder2.append(i2);
                    stringBuilder2.append(" is deleted!");
                    stringBuilder3 = stringBuilder2.toString();
                } else {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("QbSdk - preload_x5_check -- reset exception core_ver:");
                    stringBuilder2.append(i2);
                    stringBuilder2.append("; value:");
                    stringBuilder2.append(i3);
                    stringBuilder3 = stringBuilder2.toString();
                }
                TbsLog.e(str3, stringBuilder3);
                edit.putInt("tbs_precheck_disable_version", i3);
                edit.commit();
            }
            if (i > 0) {
            }
            i4 = -1;
            i5 = sharedPreferences.getInt(str2, -1);
            if (i5 > 0) {
                sharedPreferences.edit().putInt(str2, i5 - 1).commit();
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("QbSdk -- preload_x5_check result:");
            stringBuilder2.append(i4);
            TbsLog.i(str3, stringBuilder2.toString());
        }
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        if (context == null || TbsDownloader.getOverSea(context)) {
            return false;
        }
        w a = w.a();
        if (a != null && a.b()) {
            if (a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) != null) {
                return true;
            }
        }
        return false;
    }

    public static void disAllowThirdAppDownload() {
        c = false;
    }

    public static void disableAutoCreateX5Webview() {
        j = false;
    }

    public static void fileInfoDetect(Context context, String str, ValueCallback<String> valueCallback) {
        w a = w.a();
        if (a != null && a.b()) {
            try {
                a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, ValueCallback.class}, context, str, valueCallback);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void forceSysWebView() {
        b = true;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SysWebViewForcedByOuter: ");
        stringBuilder.append(Log.getStackTraceString(new Throwable()));
        u = stringBuilder.toString();
        TbsLog.e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
    }

    public static long getApkFileSize(Context context) {
        return context != null ? TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getLong(TbsConfigKey.KEY_TBSAPKFILESIZE, 0) : 0;
    }

    public static String getCurrentProcessName(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        try {
            fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                String str;
                byte[] bArr = new byte[256];
                int i = 0;
                while (true) {
                    int read = fileInputStream.read();
                    if (read > 0 && i < bArr.length) {
                        int i2 = i + 1;
                        bArr[i] = (byte) read;
                        i = i2;
                    } else if (i <= 0) {
                        str = new String(bArr, 0, i, "UTF-8");
                        try {
                            fileInputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        return str;
                    } else {
                        try {
                            fileInputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return null;
                    }
                }
                if (i <= 0) {
                    fileInputStream.close();
                    return null;
                }
                str = new String(bArr, 0, i, "UTF-8");
                fileInputStream.close();
                return str;
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e22) {
                            e22.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
            th.printStackTrace();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return null;
        }
    }

    public static String[] getDexLoaderFileList(Context context, Context context2, String str) {
        String[] strArr = t;
        int i = 0;
        if (strArr instanceof String[]) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            while (i < length) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(t[i]);
                strArr2[i] = stringBuilder.toString();
                i++;
            }
            return strArr2;
        }
        Object a = i.a(r, "getJarFiles", new Class[]{Context.class, Context.class, String.class}, context, context2, str);
        if (!(a instanceof String[])) {
            a = new String[]{""};
        }
        return (String[]) a;
    }

    public static boolean getDownloadWithoutWifi() {
        return F;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        String str;
        Object obj = r;
        String str2 = "QbSdk";
        if (obj == null) {
            str = "getJarFilesAndLibraryPath sExtensionObj is null";
        } else {
            Bundle bundle = (Bundle) i.a(obj, "canLoadX5CoreAndNotLoadSo", new Class[]{Integer.TYPE}, Integer.valueOf(43967));
            if (bundle == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getJarFilesAndLibraryPath bundle is null and coreverison is ");
                stringBuilder.append(o.a().a(true, context));
                str = stringBuilder.toString();
            } else {
                t = bundle.getStringArray("tbs_jarfiles");
                d = bundle.getString("tbs_librarypath");
                return true;
            }
        }
        TbsLog.i(str2, str);
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        w a = w.a();
        a.a(context);
        return (a == null || !a.b()) ? null : a.c().f();
    }

    public static boolean getOnlyDownload() {
        return k;
    }

    public static String getQQBuildNumber() {
        return A;
    }

    public static Map<String, Object> getSettings() {
        return n;
    }

    public static boolean getTBSInstalling() {
        return G;
    }

    public static String getTID() {
        return z;
    }

    public static File getTbsFolderDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (b.d()) {
                return context.getDir("tbs_64", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context.getDir("tbs", 0);
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.g(context);
    }

    public static int getTbsSdkVersion() {
        return 43967;
    }

    public static int getTbsVersion(Context context) {
        return TbsShareManager.isThirdPartyApp(context) ? TbsShareManager.a(context, false) : o.a().i(context);
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.a(context, false);
        }
        int j = o.a().j(context);
        if (j == 0 && m.a(context).c() == 3) {
            reset(context);
        }
        return j;
    }

    public static int getTmpDirTbsVersion(Context context) {
        return m.a(context).c() == 2 ? o.a().e(context, 0) : m.a(context).b("copy_status") == 1 ? o.a().e(context, 1) : 0;
    }

    public static void initBuglyAsync(boolean z) {
        i = z;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        if (q == null) {
            String str;
            File q = o.a().q(context);
            String str2 = "QbSdk";
            if (q == null) {
                str = "QbSdk initForinitAndNotLoadSo optDir == null";
            } else {
                File file = new File(q, "tbs_sdk_extension_dex.jar");
                if (file.exists()) {
                    String absolutePath = q.getAbsolutePath();
                    w.a().b(context);
                    l.a(context);
                    Context context2 = context;
                    q = new DexLoader(file.getParent(), context2, new String[]{file.getAbsolutePath()}, absolutePath, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                } else {
                    str = "QbSdk initForinitAndNotLoadSo dexFile.exists()=false";
                }
            }
            Log.e(str2, str);
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map map2 = n;
        if (map2 == null) {
            n = map;
            return;
        }
        try {
            map2.putAll(map);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void initX5Environment(final Context context, final PreInitCallback preInitCallback) {
        TbsLog.initIfNeed(context);
        if (context == null) {
            TbsLog.e("QbSdk", "initX5Environment,context=null");
            return;
        }
        b(context);
        E = new TbsListener() {
            public void onDownloadFinish(int i) {
            }

            public void onDownloadProgress(int i) {
            }

            public void onInstallFinish(int i) {
                QbSdk.preInit(context, preInitCallback);
            }
        };
        if (TbsShareManager.isThirdPartyApp(context)) {
            o.a().b(context, f.a == 0);
        }
        TbsDownloader.needDownload(context, false, false, true, new TbsDownloaderCallback() {
            public void onNeedDownloadFinish(boolean z, int i) {
                if (TbsShareManager.findCoreForThirdPartyApp(context) == 0 && !TbsShareManager.getCoreDisabled()) {
                    TbsShareManager.forceToLoadX5ForThirdApp(context, false);
                }
                if (QbSdk.i && TbsShareManager.isThirdPartyApp(context)) {
                    TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
                }
                QbSdk.preInit(context, preInitCallback);
            }
        });
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        f a = f.a(true);
        a.a(context, false, false);
        return (a == null || !a.b()) ? false : a.a().a(context, str, str2, bundle);
    }

    public static boolean intentDispatch(WebView webView, Intent intent, String str, String str2) {
        if (webView == null) {
            return false;
        }
        if (str.startsWith("mttbrowser://miniqb/ch=icon?")) {
            Object obj;
            Context context = webView.getContext();
            int indexOf = str.indexOf("url=");
            str = indexOf > 0 ? str.substring(indexOf + 4) : null;
            HashMap hashMap = new HashMap();
            try {
                obj = context.getApplicationInfo().packageName;
            } catch (Exception e) {
                e.printStackTrace();
                obj = "unknown";
            }
            hashMap.put("ChannelID", obj);
            hashMap.put("PosID", "14004");
            if (MttLoader.loadUrl(context, "miniqb://home".equals(str) ? "qb://navicard/addCard?cardId=168&cardName=168" : str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
                w a = w.a();
                if (a != null && a.b() && a.c().a(context, str, null, str2, null) == 0) {
                    return true;
                }
            }
            return false;
        }
        webView.loadUrl(str);
        return false;
    }

    public static boolean isInDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        str = e.e(str);
        if (TextUtils.isEmpty(str)) {
            str = "*/*";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("key_tbs_picked_default_browser_");
        stringBuilder.append(str);
        return sharedPreferences.contains(stringBuilder.toString());
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        if (context == null || TbsDownloader.getOverSea(context)) {
            return false;
        }
        w a = w.a();
        if (a != null && a.b()) {
            Object invokeStaticMethod = a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str);
            if (invokeStaticMethod != null) {
                Boolean valueOf = Boolean.valueOf(false);
                if (invokeStaticMethod instanceof Boolean) {
                    valueOf = (Boolean) invokeStaticMethod;
                }
                return valueOf.booleanValue();
            }
        }
        return false;
    }

    public static boolean isNeedInitX5FirstTime() {
        return w;
    }

    public static boolean isSuportOpenFile(String str, int i) {
        int i2 = i;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        List asList;
        String[] strArr = new String[]{"rar", ArchiveStreamFactory.ZIP, ArchiveStreamFactory.TAR, "bz2", CompressorStreamFactory.GZIP, ArchiveStreamFactory.SEVEN_Z, "doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub", "chm", PayResultp.HTML, "htm", "xml", "mht", "url", "ini", "log", "bat", "php", "js", "lrc", "jpg", "jpeg", "png", "gif", "bmp", "tiff", "webp", "mp3", "m4a", "aac", "amr", "wav", "ogg", "mid", "ra", "wma", "mpga", "ape", "flac", "RTSP", "RTP", "SDP", "RTMP", "mp4", "flv", "avi", "3gp", "3gpp", "webm", "ts", "ogv", "m3u8", "asf", "wmv", "rmvb", "rm", "f4v", "dat", "mov", "mpg", "mkv", "mpeg", "mpeg1", "mpeg2", "xvid", "dvd", "vcd", "vob", "divx"};
        String[] strArr2 = new String[]{"doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub"};
        if (i2 == 1) {
            asList = Arrays.asList(strArr2);
        } else if (i2 != 2) {
            return false;
        } else {
            asList = Arrays.asList(strArr);
        }
        return asList.contains(str.toLowerCase());
    }

    public static boolean isTbsCoreInited() {
        f a = f.a(false);
        return a != null && a.g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if ((m.a(context).c() == 2 ? 1 : null) != null) {
            return false;
        }
        if (!c(context)) {
            return true;
        }
        int i = o.a().i(context);
        Object obj = r;
        r4 = new Class[2];
        Class cls = Integer.TYPE;
        r4[0] = cls;
        r4[1] = cls;
        Object a = i.a(obj, "isX5DisabledSync", r4, Integer.valueOf(i), Integer.valueOf(43967));
        return a != null ? ((Boolean) a).booleanValue() : true;
    }

    public static void loadTBSSDKExtension(android.content.Context r12, java.lang.String r13) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r;
        if (r0 == 0) goto L_0x0005;
    L_0x0004:
        return;
    L_0x0005:
        r0 = com.tencent.smtt.sdk.QbSdk.class;
        monitor-enter(r0);
        r1 = r;	 Catch:{ all -> 0x0142 }
        if (r1 == 0) goto L_0x000e;	 Catch:{ all -> 0x0142 }
    L_0x000c:
        monitor-exit(r0);	 Catch:{ all -> 0x0142 }
        return;	 Catch:{ all -> 0x0142 }
    L_0x000e:
        r1 = q;	 Catch:{ all -> 0x0142 }
        if (r1 != 0) goto L_0x0019;	 Catch:{ all -> 0x0142 }
    L_0x0012:
        r1 = "QbSdk";	 Catch:{ all -> 0x0142 }
        r2 = "QbSdk loadTBSSDKExtension sExtensionClass is null";	 Catch:{ all -> 0x0142 }
        com.tencent.smtt.utils.TbsLog.i(r1, r2);	 Catch:{ all -> 0x0142 }
    L_0x0019:
        r1 = 4;
        r2 = 5;
        r3 = 3;
        r4 = 0;
        r5 = 2;
        r6 = 1;
        r7 = 0;
        r8 = q;	 Catch:{ all -> 0x003f }
        r9 = new java.lang.Class[r2];	 Catch:{ all -> 0x003f }
        r10 = android.content.Context.class;	 Catch:{ all -> 0x003f }
        r9[r7] = r10;	 Catch:{ all -> 0x003f }
        r10 = android.content.Context.class;	 Catch:{ all -> 0x003f }
        r9[r6] = r10;	 Catch:{ all -> 0x003f }
        r10 = java.lang.String.class;	 Catch:{ all -> 0x003f }
        r9[r5] = r10;	 Catch:{ all -> 0x003f }
        r10 = java.lang.String.class;	 Catch:{ all -> 0x003f }
        r9[r3] = r10;	 Catch:{ all -> 0x003f }
        r10 = java.lang.String.class;	 Catch:{ all -> 0x003f }
        r9[r1] = r10;	 Catch:{ all -> 0x003f }
        r8 = r8.getConstructor(r9);	 Catch:{ all -> 0x003f }
        r9 = r8;
        r8 = 1;
        goto L_0x0041;
    L_0x003f:
        r9 = r4;
        r8 = 0;
    L_0x0041:
        r10 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r12);	 Catch:{ all -> 0x0125 }
        if (r10 == 0) goto L_0x00ce;	 Catch:{ all -> 0x0125 }
    L_0x0047:
        r10 = com.tencent.smtt.sdk.TbsShareManager.e(r12);	 Catch:{ all -> 0x0125 }
        if (r10 != 0) goto L_0x0064;	 Catch:{ all -> 0x0125 }
    L_0x004d:
        r11 = com.tencent.smtt.sdk.TbsShareManager.getHostCorePathAppDefined();	 Catch:{ all -> 0x0125 }
        if (r11 != 0) goto L_0x0064;	 Catch:{ all -> 0x0125 }
    L_0x0053:
        r12 = r12.getApplicationContext();	 Catch:{ all -> 0x0125 }
        r12 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r12);	 Catch:{ all -> 0x0125 }
        r13 = 227; // 0xe3 float:3.18E-43 double:1.12E-321;	 Catch:{ all -> 0x0125 }
        r1 = "host context is null!";	 Catch:{ all -> 0x0125 }
        r12.setLoadErrorCode(r13, r1);	 Catch:{ all -> 0x0125 }
        monitor-exit(r0);	 Catch:{ all -> 0x0142 }
        return;
    L_0x0064:
        r11 = r12.getApplicationContext();	 Catch:{ all -> 0x0125 }
        if (r11 == 0) goto L_0x006e;	 Catch:{ all -> 0x0125 }
    L_0x006a:
        r12 = r12.getApplicationContext();	 Catch:{ all -> 0x0125 }
    L_0x006e:
        if (r8 != 0) goto L_0x00b9;	 Catch:{ all -> 0x0125 }
    L_0x0070:
        if (r10 != 0) goto L_0x009e;	 Catch:{ all -> 0x0125 }
    L_0x0072:
        r8 = q;	 Catch:{ all -> 0x0125 }
        r9 = new java.lang.Class[r3];	 Catch:{ all -> 0x0125 }
        r11 = android.content.Context.class;	 Catch:{ all -> 0x0125 }
        r9[r7] = r11;	 Catch:{ all -> 0x0125 }
        r11 = android.content.Context.class;	 Catch:{ all -> 0x0125 }
        r9[r6] = r11;	 Catch:{ all -> 0x0125 }
        r11 = java.lang.String.class;	 Catch:{ all -> 0x0125 }
        r9[r5] = r11;	 Catch:{ all -> 0x0125 }
        r8 = r8.getConstructor(r9);	 Catch:{ all -> 0x0125 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0125 }
        r2[r7] = r12;	 Catch:{ all -> 0x0125 }
        r2[r6] = r10;	 Catch:{ all -> 0x0125 }
        r12 = com.tencent.smtt.sdk.TbsShareManager.getHostCorePathAppDefined();	 Catch:{ all -> 0x0125 }
        r2[r5] = r12;	 Catch:{ all -> 0x0125 }
        r2[r3] = r13;	 Catch:{ all -> 0x0125 }
        r2[r1] = r4;	 Catch:{ all -> 0x0125 }
        r12 = r8.newInstance(r2);	 Catch:{ all -> 0x0125 }
    L_0x009a:
        r = r12;	 Catch:{ all -> 0x0125 }
        goto L_0x0140;	 Catch:{ all -> 0x0125 }
    L_0x009e:
        r13 = q;	 Catch:{ all -> 0x0125 }
        r1 = new java.lang.Class[r5];	 Catch:{ all -> 0x0125 }
        r2 = android.content.Context.class;	 Catch:{ all -> 0x0125 }
        r1[r7] = r2;	 Catch:{ all -> 0x0125 }
        r2 = android.content.Context.class;	 Catch:{ all -> 0x0125 }
        r1[r6] = r2;	 Catch:{ all -> 0x0125 }
        r13 = r13.getConstructor(r1);	 Catch:{ all -> 0x0125 }
        r1 = new java.lang.Object[r5];	 Catch:{ all -> 0x0125 }
        r1[r7] = r12;	 Catch:{ all -> 0x0125 }
        r1[r6] = r10;	 Catch:{ all -> 0x0125 }
        r12 = r13.newInstance(r1);	 Catch:{ all -> 0x0125 }
        goto L_0x009a;	 Catch:{ all -> 0x0125 }
    L_0x00b9:
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0125 }
        r2[r7] = r12;	 Catch:{ all -> 0x0125 }
        r2[r6] = r10;	 Catch:{ all -> 0x0125 }
        r12 = com.tencent.smtt.sdk.TbsShareManager.getHostCorePathAppDefined();	 Catch:{ all -> 0x0125 }
        r2[r5] = r12;	 Catch:{ all -> 0x0125 }
        r2[r3] = r13;	 Catch:{ all -> 0x0125 }
        r2[r1] = r4;	 Catch:{ all -> 0x0125 }
        r12 = r9.newInstance(r2);	 Catch:{ all -> 0x0125 }
        goto L_0x009a;	 Catch:{ all -> 0x0125 }
    L_0x00ce:
        if (r8 != 0) goto L_0x00f5;	 Catch:{ all -> 0x0125 }
    L_0x00d0:
        r13 = q;	 Catch:{ all -> 0x0125 }
        r1 = new java.lang.Class[r5];	 Catch:{ all -> 0x0125 }
        r2 = android.content.Context.class;	 Catch:{ all -> 0x0125 }
        r1[r7] = r2;	 Catch:{ all -> 0x0125 }
        r2 = android.content.Context.class;	 Catch:{ all -> 0x0125 }
        r1[r6] = r2;	 Catch:{ all -> 0x0125 }
        r13 = r13.getConstructor(r1);	 Catch:{ all -> 0x0125 }
        r1 = r12.getApplicationContext();	 Catch:{ all -> 0x0125 }
        if (r1 == 0) goto L_0x00ea;	 Catch:{ all -> 0x0125 }
    L_0x00e6:
        r12 = r12.getApplicationContext();	 Catch:{ all -> 0x0125 }
    L_0x00ea:
        r1 = new java.lang.Object[r5];	 Catch:{ all -> 0x0125 }
        r1[r7] = r12;	 Catch:{ all -> 0x0125 }
        r1[r6] = r12;	 Catch:{ all -> 0x0125 }
        r12 = r13.newInstance(r1);	 Catch:{ all -> 0x0125 }
        goto L_0x009a;	 Catch:{ all -> 0x0125 }
    L_0x00f5:
        r8 = "com.tencent.mm";	 Catch:{ all -> 0x0125 }
        r10 = getCurrentProcessName(r12);	 Catch:{ all -> 0x0125 }
        r8 = r8.equals(r10);	 Catch:{ all -> 0x0125 }
        if (r8 == 0) goto L_0x0108;	 Catch:{ all -> 0x0125 }
    L_0x0101:
        r8 = com.tencent.smtt.sdk.WebView.mWebViewCreated;	 Catch:{ all -> 0x0125 }
        if (r8 != 0) goto L_0x0108;	 Catch:{ all -> 0x0125 }
    L_0x0105:
        r8 = "notLoadSo";	 Catch:{ all -> 0x0125 }
        goto L_0x0109;	 Catch:{ all -> 0x0125 }
    L_0x0108:
        r8 = r4;	 Catch:{ all -> 0x0125 }
    L_0x0109:
        r10 = r12.getApplicationContext();	 Catch:{ all -> 0x0125 }
        if (r10 == 0) goto L_0x0113;	 Catch:{ all -> 0x0125 }
    L_0x010f:
        r12 = r12.getApplicationContext();	 Catch:{ all -> 0x0125 }
    L_0x0113:
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0125 }
        r2[r7] = r12;	 Catch:{ all -> 0x0125 }
        r2[r6] = r12;	 Catch:{ all -> 0x0125 }
        r2[r5] = r4;	 Catch:{ all -> 0x0125 }
        r2[r3] = r13;	 Catch:{ all -> 0x0125 }
        r2[r1] = r8;	 Catch:{ all -> 0x0125 }
        r12 = r9.newInstance(r2);	 Catch:{ all -> 0x0125 }
        goto L_0x009a;
    L_0x0125:
        r12 = move-exception;
        r13 = "QbSdk";	 Catch:{ all -> 0x0142 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0142 }
        r1.<init>();	 Catch:{ all -> 0x0142 }
        r2 = "throwable";	 Catch:{ all -> 0x0142 }
        r1.append(r2);	 Catch:{ all -> 0x0142 }
        r12 = android.util.Log.getStackTraceString(r12);	 Catch:{ all -> 0x0142 }
        r1.append(r12);	 Catch:{ all -> 0x0142 }
        r12 = r1.toString();	 Catch:{ all -> 0x0142 }
        com.tencent.smtt.utils.TbsLog.e(r13, r12);	 Catch:{ all -> 0x0142 }
    L_0x0140:
        monitor-exit(r0);	 Catch:{ all -> 0x0142 }
        return;	 Catch:{ all -> 0x0142 }
    L_0x0142:
        r12 = move-exception;	 Catch:{ all -> 0x0142 }
        monitor-exit(r0);	 Catch:{ all -> 0x0142 }
        goto L_0x0146;
    L_0x0145:
        throw r12;
    L_0x0146:
        goto L_0x0145;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.loadTBSSDKExtension(android.content.Context, java.lang.String):void");
    }

    public static void openBrowserList(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        if (context != null) {
            Object obj;
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse(str));
            String e = e.e(str);
            isDefaultDialog = false;
            Dialog dVar = new d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a = dVar.a();
            if (a == null || TextUtils.isEmpty(a)) {
                if (isDefaultDialog) {
                    new Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new OnClickListener() {
                        public void onClick(DialogInterface dialogInterface, int i) {
                        }
                    }).show();
                    if (valueCallback != null) {
                        obj = "can not open";
                    }
                } else {
                    dVar.show();
                    dVar.setOnDismissListener(new OnDismissListener() {
                        public void onDismiss(DialogInterface dialogInterface) {
                            ValueCallback valueCallback = valueCallback;
                            if (valueCallback != null) {
                                valueCallback.onReceiveValue("TbsReaderDialogClosed");
                            }
                        }
                    });
                }
            }
            if (TbsConfig.APP_QB.equals(a)) {
                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                intent.putExtra("PosID", "4");
            }
            intent.setPackage(a);
            intent.putExtra("big_brother_source_key", string);
            context.startActivity(intent);
            if (valueCallback != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("default browser:");
                stringBuilder.append(a);
                obj = stringBuilder.toString();
            }
            valueCallback.onReceiveValue(obj);
        }
    }

    public static void openBrowserList(Context context, String str, ValueCallback<String> valueCallback) {
        openBrowserList(context, str, null, valueCallback);
    }

    public static int openFileReader(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().a(context, 505);
        if (!checkContentProviderPrivilage(context)) {
            return -5;
        }
        String str2 = "QbSdk";
        if (str != null) {
            String substring = str.substring(str.lastIndexOf(".") + 1, str.length());
            if (substring != null) {
                substring = substring.toLowerCase();
            }
            String str3 = substring;
            if ("apk".equalsIgnoreCase(str3)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                Uri a = FileProvider.a(context, str);
                if (a == null) {
                    valueCallback.onReceiveValue("uri failed");
                    return -6;
                }
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                context.startActivity(intent);
                TbsCoreLoadStat.getInstance().a(context, ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
                Log.e(str2, "open openFileReader ret = 4");
                return 4;
            }
            HashMap hashMap2;
            if (!MttLoader.isBrowserInstalled(context)) {
                substring = "openFileReader QQ browser not installed";
            } else if (a(context, str, str3)) {
                if (startQBForDoc(context, str, 4, 0, str3, a(context, (Map) hashMap))) {
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue("open QB");
                    }
                    TbsCoreLoadStat.getInstance().a(context, 507);
                    Log.e(str2, "open openFileReader open QB ret = 1");
                    return 1;
                }
                substring = "openFileReader startQBForDoc return false";
            } else {
                Log.e(str2, "openFileReader open in QB isQBSupport: false  ret = 3");
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsCoreLoadStat.getInstance().a(context, 507);
                return 3;
            }
            Log.d(str2, substring);
            if (hashMap == null) {
                hashMap2 = new HashMap();
            }
            hashMap2.put("local", "true");
            TbsLog.setWriteLogJIT(true);
            int startMiniQBToLoadUrl = startMiniQBToLoadUrl(context, str, hashMap2, valueCallback);
            if (startMiniQBToLoadUrl != 0) {
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsLogReport instance = TbsLogReport.getInstance(context);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(startMiniQBToLoadUrl);
                instance.setLoadErrorCode(511, stringBuilder.toString());
                return 3;
            }
            TbsCoreLoadStat.getInstance().a(context, ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue("filepath error");
        }
        TbsCoreLoadStat.getInstance().a(context, ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
        Log.e(str2, "open openFileReader filepath error ret -1");
        return -1;
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        if (!(context == null || context.getApplicationInfo().packageName.equals("com.tencent.qim"))) {
            if (!context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
                String string = bundle != null ? bundle.getString("ChannelId") : "";
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addCategory("android.intent.category.DEFAULT");
                String e = e.e(str);
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                Uri a = FileProvider.a(context, str);
                String str2 = "QbSdk";
                if (a == null) {
                    TbsLog.i(str2, "openFileReaderListWithQBDownload,uri failed");
                    valueCallback.onReceiveValue("uri failed");
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("openFileReaderListWithQBDownload,fileUri:");
                stringBuilder.append(str);
                stringBuilder.append(",mimeType:");
                stringBuilder.append(e);
                TbsLog.i(str2, stringBuilder.toString());
                intent.setDataAndType(a, e);
                isDefaultDialog = false;
                Dialog dVar = new d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
                String a2 = dVar.a();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("openFileReaderListWithQBDownload,defaultBrowser:");
                stringBuilder2.append(a2);
                TbsLog.i(str2, stringBuilder2.toString());
                if (a2 != null && !TextUtils.isEmpty(a2) && a2.startsWith("extraMenuEvent:")) {
                    TbsLog.i(str2, "openFileReaderListWithQBDownload, is default extra menu action");
                    valueCallback.onReceiveValue(a2);
                } else if (a2 == null || TextUtils.isEmpty(a2) || !checkApkExist(context, a2)) {
                    if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && isDefaultDialog) {
                        new Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new OnClickListener() {
                            public void onClick(DialogInterface dialogInterface, int i) {
                            }
                        }).show();
                        return;
                    }
                    Object obj;
                    if (isDefaultDialog) {
                        TbsLog.i(str2, "isDefaultDialog=true");
                        if (valueCallback != null) {
                            TbsLog.i(str2, "isDefaultDialog=true, can not open");
                            obj = "can not open";
                        }
                        TbsLog.i(str2, "unexpected return, dialogBuilder not show!");
                    } else {
                        try {
                            TbsLog.i(str2, "isDefaultDialog=false,try to open dialog");
                            dVar.show();
                            dVar.setOnDismissListener(new OnDismissListener() {
                                public void onDismiss(DialogInterface dialogInterface) {
                                    ValueCallback valueCallback = valueCallback;
                                    if (valueCallback != null) {
                                        valueCallback.onReceiveValue("TbsReaderDialogClosed");
                                    }
                                }
                            });
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            TbsLog.i(str2, "isDefaultDialog=false,try to open dialog, but failed");
                            obj = "TbsReaderDialogClosed";
                        }
                        TbsLog.i(str2, "unexpected return, dialogBuilder not show!");
                    }
                    valueCallback.onReceiveValue(obj);
                    TbsLog.i(str2, "unexpected return, dialogBuilder not show!");
                } else {
                    TbsLog.i(str2, "openFileReaderListWithQBDownload, is default normal menu action");
                    if (TbsConfig.APP_QB.equals(a2)) {
                        intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                        intent.putExtra("PosID", "4");
                    }
                    if (!TextUtils.isEmpty(string)) {
                        intent.putExtra("big_brother_source_key", string);
                    }
                    intent.setPackage(a2);
                    context.startActivity(intent);
                    if (valueCallback != null) {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("default browser:");
                        stringBuilder3.append(a2);
                        valueCallback.onReceiveValue(stringBuilder3.toString());
                    }
                }
            }
        }
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, ValueCallback<String> valueCallback) {
        openFileReaderListWithQBDownload(context, str, null, valueCallback);
    }

    public static int openFileWithQB(Context context, String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("open openFileReader startMiniQBToLoadUrl filepath = ");
        stringBuilder.append(str);
        String str3 = "QbSdk";
        TbsLog.i(str3, stringBuilder.toString());
        if (!checkContentProviderPrivilage(context)) {
            return -1;
        }
        if (str != null) {
            String toLowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            if (!MttLoader.isBrowserInstalled(context)) {
                TbsLog.i(str3, "openFileReader QQ browser not installed");
                return -4;
            } else if (a(context, str, toLowerCase)) {
                HashMap hashMap = new HashMap();
                hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
                hashMap.put("PosID", Integer.toString(4));
                if (MttLoader.openDocWithQb(context, str, 0, toLowerCase, str2, hashMap, null)) {
                    return 0;
                }
                TbsLog.i(str3, "openFileReader startQBForDoc return false");
                return -3;
            } else {
                TbsLog.i(str3, "openFileReader open in QB isQBSupport: false");
                return -2;
            }
        }
        TbsLog.i(str3, "open openFileReader filepath error");
        return -5;
    }

    public static void openNetLog(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.w.a();
        if (r0 == 0) goto L_0x0028;
    L_0x0006:
        r1 = r0.b();
        if (r1 == 0) goto L_0x0028;
    L_0x000c:
        r0 = r0.c();
        r0 = r0.b();
        r1 = "com.tencent.smtt.livelog.NetLogManager";	 Catch:{ Exception -> 0x0028 }
        r2 = "openNetLog";	 Catch:{ Exception -> 0x0028 }
        r3 = 1;	 Catch:{ Exception -> 0x0028 }
        r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x0028 }
        r5 = java.lang.String.class;	 Catch:{ Exception -> 0x0028 }
        r6 = 0;	 Catch:{ Exception -> 0x0028 }
        r4[r6] = r5;	 Catch:{ Exception -> 0x0028 }
        r3 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x0028 }
        r3[r6] = r7;	 Catch:{ Exception -> 0x0028 }
        r0.invokeStaticMethod(r1, r2, r4, r3);	 Catch:{ Exception -> 0x0028 }
    L_0x0028:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.openNetLog(java.lang.String):void");
    }

    public static synchronized void preInit(Context context) {
        synchronized (QbSdk.class) {
            preInit(context, null);
        }
    }

    public static synchronized void preInit(final Context context, final PreInitCallback preInitCallback) {
        synchronized (QbSdk.class) {
            TbsLog.initIfNeed(context);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("preInit -- processName: ");
            stringBuilder.append(getCurrentProcessName(context));
            TbsLog.i("QbSdk", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("preInit -- stack: ");
            stringBuilder.append(Log.getStackTraceString(new Throwable("#")));
            TbsLog.i("QbSdk", stringBuilder.toString());
            l = a;
            if (!s) {
                final Handler anonymousClass3 = new Handler(Looper.getMainLooper()) {
                    public void handleMessage(Message message) {
                        PreInitCallback preInitCallback;
                        int i = message.what;
                        boolean z = true;
                        if (i == 1) {
                            QbSdk.B = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.DISABLE_UNPREINIT);
                            if (QbSdk.j) {
                                x c = w.a().c();
                                if (c != null) {
                                    c.a(context);
                                }
                            }
                            preInitCallback = preInitCallback;
                            if (preInitCallback != null) {
                            }
                            TbsLog.writeLogToDisk();
                        } else if (i == 2) {
                            preInitCallback = preInitCallback;
                            if (preInitCallback != null) {
                                z = false;
                            }
                            TbsLog.writeLogToDisk();
                        } else if (i == 3) {
                            preInitCallback = preInitCallback;
                            if (preInitCallback != null) {
                                preInitCallback.onCoreInitFinished();
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                        preInitCallback.onViewInitFinished(z);
                        TbsLog.writeLogToDisk();
                    }
                };
                Thread anonymousClass4 = new Thread() {
                    public void run() {
                        int a = o.a().a(true, context);
                        TbsDownloader.setAppContext(context);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("QbSdk preinit ver is ");
                        stringBuilder.append(a);
                        String str = "QbSdk";
                        TbsLog.i(str, stringBuilder.toString());
                        if (a == 0) {
                            o.a().b(context, true);
                        }
                        TbsLog.i(str, "preInit -- prepare initAndLoadSo");
                        f.a(true).a(context, false, false);
                        w a2 = w.a();
                        a2.a(context);
                        boolean b = a2.b();
                        anonymousClass3.sendEmptyMessage(3);
                        if (b) {
                            anonymousClass3.sendEmptyMessage(1);
                        } else {
                            anonymousClass3.sendEmptyMessage(2);
                        }
                    }
                };
                anonymousClass4.setName("tbs_preinit");
                anonymousClass4.setPriority(10);
                anonymousClass4.start();
                s = true;
            }
        }
    }

    public static void reset(Context context) {
        reset(context, false);
    }

    public static void reset(Context context, boolean z) {
        String str = "QbSdk";
        TbsLog.e(str, "QbSdk reset!", true);
        try {
            Object obj;
            File file;
            TbsDownloader.stopDownload();
            if (z && !TbsShareManager.isThirdPartyApp(context)) {
                int h = o.a().h(context);
                int i = o.a().i(context);
                if (h > 43300 && h != i) {
                    obj = 1;
                    TbsDownloader.c(context);
                    FileUtil.a(getTbsFolderDir(context), false, "core_share_decouple");
                    TbsLog.i(str, "delete downloaded apk success", true);
                    o.a.set(Integer.valueOf(0));
                    file = new File(context.getFilesDir(), TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (obj != null) {
                        FileUtil.b(o.a().p(context), o.a().f(context, 0));
                        o.a().b(context);
                    }
                }
            }
            obj = null;
            TbsDownloader.c(context);
            FileUtil.a(getTbsFolderDir(context), false, "core_share_decouple");
            TbsLog.i(str, "delete downloaded apk success", true);
            o.a.set(Integer.valueOf(0));
            file = new File(context.getFilesDir(), TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME);
            if (file.exists()) {
                file.delete();
            }
            if (obj != null) {
                FileUtil.b(o.a().p(context), o.a().f(context, 0));
                o.a().b(context);
            }
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("QbSdk reset exception:");
            stringBuilder.append(Log.getStackTraceString(th));
            TbsLog.e(str, stringBuilder.toString());
        }
    }

    public static void resetDecoupleCore(Context context) {
        String str = "QbSdk";
        TbsLog.e(str, "QbSdk resetDecoupleCore!", true);
        try {
            FileUtil.b(o.a().p(context));
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("QbSdk resetDecoupleCore exception:");
            stringBuilder.append(Log.getStackTraceString(th));
            TbsLog.e(str, stringBuilder.toString());
        }
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            str = str.substring(3);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0000000000000000".substring(str.length()));
            stringBuilder.append(str);
            z = stringBuilder.toString();
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z) {
        B = z;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is ");
        stringBuilder.append(B);
        TbsLog.i("QbSdk", stringBuilder.toString());
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z) {
        mDisableUseHostBackupCore = z;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is ");
        stringBuilder.append(mDisableUseHostBackupCore);
        TbsLog.i("QbSdk", stringBuilder.toString());
    }

    public static void setDownloadWithoutWifi(boolean z) {
        F = z;
    }

    public static void setNeedInitX5FirstTime(boolean z) {
        w = z;
    }

    public static void setNetLogEncryptionKey(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.w.a();
        if (r0 == 0) goto L_0x0028;
    L_0x0006:
        r1 = r0.b();
        if (r1 == 0) goto L_0x0028;
    L_0x000c:
        r0 = r0.c();
        r0 = r0.b();
        r1 = "com.tencent.smtt.livelog.NetLogManager";	 Catch:{ Exception -> 0x0028 }
        r2 = "setNetLogEncryptionKey";	 Catch:{ Exception -> 0x0028 }
        r3 = 1;	 Catch:{ Exception -> 0x0028 }
        r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x0028 }
        r5 = java.lang.String.class;	 Catch:{ Exception -> 0x0028 }
        r6 = 0;	 Catch:{ Exception -> 0x0028 }
        r4[r6] = r5;	 Catch:{ Exception -> 0x0028 }
        r3 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x0028 }
        r3[r6] = r7;	 Catch:{ Exception -> 0x0028 }
        r0.invokeStaticMethod(r1, r2, r4, r3);	 Catch:{ Exception -> 0x0028 }
    L_0x0028:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.setNetLogEncryptionKey(java.lang.String):void");
    }

    public static void setNewDnsHostList(java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.w.a();
        if (r0 == 0) goto L_0x0024;
    L_0x0006:
        r1 = r0.b();
        if (r1 == 0) goto L_0x0024;
    L_0x000c:
        r0 = r0.c();
        r0 = r0.b();
        r1 = "com.tencent.tbs.tbsshell.WebCoreProxy";	 Catch:{ Exception -> 0x0024 }
        r2 = "setNewDnsHostList";	 Catch:{ Exception -> 0x0024 }
        r3 = 0;	 Catch:{ Exception -> 0x0024 }
        r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x0024 }
        r5 = 1;	 Catch:{ Exception -> 0x0024 }
        r5 = new java.lang.Object[r5];	 Catch:{ Exception -> 0x0024 }
        r5[r3] = r6;	 Catch:{ Exception -> 0x0024 }
        r0.invokeStaticMethod(r1, r2, r4, r5);	 Catch:{ Exception -> 0x0024 }
    L_0x0024:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.setNewDnsHostList(java.lang.String):void");
    }

    public static void setOnlyDownload(boolean z) {
        k = z;
    }

    public static void setQQBuildNumber(String str) {
        A = str;
    }

    public static void setTBSInstallingStatus(boolean z) {
        G = z;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        D = tbsListener;
    }

    public static void setTbsLogClient(TbsLogClient tbsLogClient) {
        TbsLog.setTbsLogClient(tbsLogClient);
    }

    public static void setUploadCode(Context context, int i) {
        TbsDownloadUpload instance;
        Map map;
        Object valueOf;
        Object obj;
        if (i >= 130 && i <= 139) {
            instance = TbsDownloadUpload.getInstance(context);
            map = instance.a;
            valueOf = Integer.valueOf(i);
            obj = TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else if (i >= 150 && i <= 159) {
            instance = TbsDownloadUpload.getInstance(context);
            map = instance.a;
            valueOf = Integer.valueOf(i);
            obj = TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        } else {
            return;
        }
        map.put(obj, valueOf);
        instance.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().a(context, 501);
        if (context == null) {
            return -100;
        }
        w a = w.a();
        a.a(context);
        String str2 = "QbSdk";
        if (a.b()) {
            if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2")) {
                if (getTbsVersion(context) < 25487) {
                    return -101;
                }
            }
            int a2 = a.c().a(context, str, hashMap, null, valueCallback);
            if (a2 == 0) {
                TbsCoreLoadStat.getInstance().a(context, 503);
            } else {
                TbsLogReport instance = TbsLogReport.getInstance(context);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(a2);
                instance.setLoadErrorCode(504, stringBuilder.toString());
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("startMiniQBToLoadUrl  ret = ");
            stringBuilder2.append(a2);
            Log.e(str2, stringBuilder2.toString());
            return a2;
        }
        TbsCoreLoadStat.getInstance().a(context, 502);
        Log.e(str2, "startMiniQBToLoadUrl  ret = -102");
        return -102;
    }

    public static boolean startQBForDoc(Context context, String str, int i, int i2, String str2, Bundle bundle) {
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        return MttLoader.openDocWithQb(context, str, i2, str2, hashMap, bundle);
    }

    public static boolean startQBForVideo(Context context, String str, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        return MttLoader.openVideoWithQb(context, str, hashMap);
    }

    public static boolean startQBToLoadurl(android.content.Context r1, java.lang.String r2, int r3, com.tencent.smtt.sdk.WebView r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.QbSdk.startQBToLoadurl(android.content.Context, java.lang.String, int, com.tencent.smtt.sdk.WebView):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = new java.util.HashMap;
        r0.<init>();
        r1 = r6.getApplicationInfo();
        r1 = r1.processName;
        r2 = "ChannelID";
        r0.put(r2, r1);
        r8 = java.lang.Integer.toString(r8);
        r1 = "PosID";
        r0.put(r1, r8);
        r8 = 0;
        if (r9 != 0) goto L_0x0065;
        r1 = r6.getPackageManager();
        r2 = r6.getPackageName();
        r1 = r1.getPackageInfo(r2, r8);
        r1 = r1.packageName;
        r2 = "com.tencent.mm";
        if (r1 == r2) goto L_0x0032;
        r2 = "com.tencent.mobileqq";
        if (r1 != r2) goto L_0x0065;
        r1 = com.tencent.smtt.sdk.w.a();
        if (r1 == 0) goto L_0x0065;
        r2 = r1.b();
        if (r2 == 0) goto L_0x0065;
        r1 = r1.c();
        r1 = r1.b();
        r2 = "com.tencent.smtt.webkit.WebViewList";
        r3 = "getCurrentMainWebviewJustForQQandWechat";
        r4 = new java.lang.Class[r8];
        r5 = new java.lang.Object[r8];
        r1 = r1.invokeStaticMethod(r2, r3, r4, r5);
        if (r1 == 0) goto L_0x0065;
        r1 = (com.tencent.smtt.export.external.interfaces.IX5WebViewBase) r1;
        if (r1 == 0) goto L_0x0065;
        r1 = r1.getView();
        r1 = r1.getParent();
        r1 = (com.tencent.smtt.sdk.WebView) r1;
        r9 = r1;
        goto L_0x0065;
        r1 = "QbSdk.startQBToLoadurl";
        r6 = com.tencent.smtt.sdk.stat.MttLoader.loadUrl(r6, r7, r0, r1, r9);
        if (r6 != 0) goto L_0x006e;
        r8 = 1;
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.startQBToLoadurl(android.content.Context, java.lang.String, int, com.tencent.smtt.sdk.WebView):boolean");
    }

    public static boolean startQBWithBrowserlist(Context context, String str, int i) {
        boolean startQBToLoadurl = startQBToLoadurl(context, str, i, null);
        if (!startQBToLoadurl) {
            openBrowserList(context, str, null);
        }
        return startQBToLoadurl;
    }

    public static boolean startQbOrMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        if (context == null) {
            return false;
        }
        w a = w.a();
        a.a(context);
        if (hashMap != null) {
            if ("5".equals(hashMap.get("PosID")) && a.b()) {
                Bundle bundle = (Bundle) a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getAdWebViewInfoFromX5Core", new Class[0], new Object[0]);
            }
        }
        if (MttLoader.loadUrl(context, str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) == 0) {
            return true;
        }
        if (a.b()) {
            if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2")) {
                if (getTbsVersion(context) < 25487) {
                    return false;
                }
            }
            if (a.c().a(context, str, hashMap, null, valueCallback) == 0) {
                return true;
            }
        }
        return false;
    }

    public static void unForceSysWebView() {
        b = false;
        TbsLog.e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        synchronized (QbSdk.class) {
        }
        return true;
    }

    public static void uploadNetLog(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.w.a();
        if (r0 == 0) goto L_0x0028;
    L_0x0006:
        r1 = r0.b();
        if (r1 == 0) goto L_0x0028;
    L_0x000c:
        r0 = r0.c();
        r0 = r0.b();
        r1 = "com.tencent.smtt.livelog.NetLogManager";	 Catch:{ Exception -> 0x0028 }
        r2 = "uploadNetLog";	 Catch:{ Exception -> 0x0028 }
        r3 = 1;	 Catch:{ Exception -> 0x0028 }
        r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x0028 }
        r5 = java.lang.String.class;	 Catch:{ Exception -> 0x0028 }
        r6 = 0;	 Catch:{ Exception -> 0x0028 }
        r4[r6] = r5;	 Catch:{ Exception -> 0x0028 }
        r3 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x0028 }
        r3[r6] = r7;	 Catch:{ Exception -> 0x0028 }
        r0.invokeStaticMethod(r1, r2, r4, r3);	 Catch:{ Exception -> 0x0028 }
    L_0x0028:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.uploadNetLog(java.lang.String):void");
    }

    public static boolean useSoftWare() {
        Object obj = r;
        boolean z = false;
        if (obj == null) {
            return false;
        }
        String str = "useSoftWare";
        obj = i.a(obj, str, new Class[0], new Object[0]);
        if (obj == null) {
            obj = i.a(r, str, new Class[]{Integer.TYPE}, Integer.valueOf(a.a()));
        }
        if (obj != null) {
            z = ((Boolean) obj).booleanValue();
        }
        return z;
    }
}
