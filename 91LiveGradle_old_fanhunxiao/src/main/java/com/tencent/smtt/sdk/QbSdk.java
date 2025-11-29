package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.support.p002v4.provider.FontsContractCompat;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import android.webkit.WebIconDatabase;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import com.bumptech.glide.load.Key;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.p107ui.dialog.C4709e;
import com.tencent.smtt.sdk.p107ui.dialog.DialogC4705d;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C4726b;
import com.tencent.smtt.utils.C4752i;
import com.tencent.smtt.utils.C4755l;
import com.tencent.smtt.utils.FileProvider;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.TbsLogClient;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONObject;

@SuppressLint({"NewApi"})
public class QbSdk {

    /* renamed from: A */
    private static String f2117A = null;

    /* renamed from: B */
    private static boolean f2118B = false;

    /* renamed from: C */
    private static boolean f2119C = true;

    /* renamed from: D */
    private static TbsListener f2120D = null;

    /* renamed from: E */
    private static TbsListener f2121E = null;
    public static final int EXTENSION_INIT_FAILURE = -99999;

    /* renamed from: F */
    private static boolean f2122F = false;
    public static final String FILERADER_MENUDATA = "menuData";

    /* renamed from: G */
    private static boolean f2123G = false;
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

    /* renamed from: a */
    static boolean f2124a = false;

    /* renamed from: b */
    static boolean f2125b = false;

    /* renamed from: c */
    static boolean f2126c = true;

    /* renamed from: d */
    static String f2127d = null;

    /* renamed from: e */
    static boolean f2128e = false;

    /* renamed from: f */
    static long f2129f = 0;

    /* renamed from: g */
    static long f2130g = 0;

    /* renamed from: h */
    static Object f2131h = new Object();

    /* renamed from: i */
    static boolean f2132i = true;
    public static boolean isDefaultDialog = false;

    /* renamed from: j */
    static boolean f2133j = true;

    /* renamed from: k */
    static boolean f2134k = false;

    /* renamed from: l */
    static volatile boolean f2135l = f2124a;

    /* renamed from: m */
    static TbsListener f2136m = new TbsListener() {
        /* class com.tencent.smtt.sdk.QbSdk.C45917 */

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadFinish(int i) {
            if (TbsDownloader.needDownloadDecoupleCore()) {
                TbsLog.m2976i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is true", true);
                TbsDownloader.f2242a = true;
                return;
            }
            TbsLog.m2976i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is false", true);
            TbsDownloader.f2242a = false;
            if (QbSdk.f2120D != null) {
                QbSdk.f2120D.onDownloadFinish(i);
            }
            if (QbSdk.f2121E != null) {
                QbSdk.f2121E.onDownloadFinish(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadProgress(int i) {
            if (QbSdk.f2121E != null) {
                QbSdk.f2121E.onDownloadProgress(i);
            }
            if (QbSdk.f2120D != null) {
                QbSdk.f2120D.onDownloadProgress(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onInstallFinish(int i) {
            if (i != 200) {
            }
            boolean z = false;
            QbSdk.setTBSInstallingStatus(false);
            TbsDownloader.f2242a = false;
            if (TbsDownloader.startDecoupleCoreIfNeeded()) {
                z = true;
            }
            TbsDownloader.f2242a = z;
            if (QbSdk.f2120D != null) {
                QbSdk.f2120D.onInstallFinish(i);
            }
            if (QbSdk.f2121E != null) {
                QbSdk.f2121E.onInstallFinish(i);
            }
        }
    };
    public static boolean mDisableUseHostBackupCore = false;

    /* renamed from: n */
    static Map<String, Object> f2137n = null;

    /* renamed from: o */
    private static int f2138o = 0;

    /* renamed from: p */
    private static String f2139p = "";

    /* renamed from: q */
    private static Class<?> f2140q = null;

    /* renamed from: r */
    private static Object f2141r = null;

    /* renamed from: s */
    private static boolean f2142s = false;
    public static boolean sIsVersionPrinted = false;

    /* renamed from: t */
    private static String[] f2143t = null;

    /* renamed from: u */
    private static String f2144u = "NULL";

    /* renamed from: v */
    private static String f2145v = "UNKNOWN";

    /* renamed from: w */
    private static boolean f2146w = false;

    /* renamed from: x */
    private static int f2147x = 0;

    /* renamed from: y */
    private static int f2148y = 170;

    /* renamed from: z */
    private static String f2149z;

    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    /* renamed from: a */
    static Bundle m2316a(Context context, Bundle bundle) throws Exception {
        TbsLogReport instance;
        String str;
        if (!m2322a(context)) {
            instance = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        } else {
            Object a = C4752i.m3082a(f2141r, "incrUpdate", new Class[]{Context.class, Bundle.class}, context, bundle);
            if (a != null) {
                return (Bundle) a;
            }
            instance = TbsLogReport.getInstance(context);
            str = "incrUpdate return null!";
        }
        instance.setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_ERROR, str);
        return null;
    }

    /* renamed from: a */
    private static Bundle m2317a(Context context, Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("style", map.get("style") == null ? "0" : map.get("style"));
            try {
                bundle.putInt("topBarBgColor", Color.parseColor(map.get("topBarBgColor")));
            } catch (Exception unused) {
            }
            if (map != null && map.containsKey(FILERADER_MENUDATA)) {
                JSONObject jSONObject = new JSONObject(map.get(FILERADER_MENUDATA));
                JSONArray jSONArray = jSONObject.getJSONArray("menuItems");
                if (jSONArray != null) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    int i = 0;
                    while (i < jSONArray.length() && i < 5) {
                        try {
                            JSONObject jSONObject2 = (JSONObject) jSONArray.get(i);
                            arrayList.add(i, BitmapFactory.decodeResource(context.getResources(), jSONObject2.getInt("iconResId")));
                            jSONObject2.put("iconResId", i);
                        } catch (Exception unused2) {
                        }
                        i++;
                    }
                    bundle.putParcelableArrayList("resArray", arrayList);
                }
                bundle.putString(FILERADER_MENUDATA, jSONObject.toString());
            }
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    static Object m2318a(Context context, String str, Bundle bundle) {
        if (!m2322a(context)) {
            return Integer.valueOf((int) EXTENSION_INIT_FAILURE);
        }
        Object a = C4752i.m3082a(f2141r, "miscCall", new Class[]{String.class, Bundle.class}, str, bundle);
        if (a != null) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    static String m2319a() {
        return f2139p;
    }

    /* renamed from: a */
    static void m2320a(Context context, Integer num, Map<Integer, String> map) {
        if (m2322a(context)) {
            C4752i.m3082a(f2141r, "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        }
    }

    /* renamed from: a */
    static synchronized void m2321a(Context context, String str) {
        synchronized (QbSdk.class) {
            if (!f2124a) {
                f2124a = true;
                f2145v = "forceSysWebViewInner: " + str;
                TbsLog.m2973e("QbSdk", "QbSdk.SysWebViewForcedInner..." + f2145v);
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER, new Throwable(f2145v));
            }
        }
    }

    /* renamed from: a */
    static boolean m2322a(Context context) {
        try {
            if (f2140q != null) {
                return true;
            }
            File q = C4678o.m2633a().mo52393q(context);
            if (q == null) {
                TbsLog.m2973e("QbSdk", "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(q, "tbs_sdk_extension_dex.jar");
            if (!file.exists()) {
                TbsLog.m2974e("QbSdk", "QbSdk initExtension (false) dexFile.exists()=false", true);
                return false;
            }
            TbsLog.m2975i("QbSdk", "new DexLoader #3 dexFile is " + file.getAbsolutePath());
            C4714w.m2839a().mo52499b(context);
            C4755l.m3100a(context);
            f2140q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, q.getAbsolutePath(), getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            return true;
        } catch (Throwable th) {
            TbsLog.m2973e("QbSdk", "initExtension sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* renamed from: a */
    static boolean m2323a(Context context, int i) {
        return m2324a(context, i, 20000);
    }

    /* renamed from: a */
    static boolean m2324a(Context context, int i, int i2) {
        Class cls;
        Map<String, Object> map = f2137n;
        if (map == null || !map.containsKey(KEY_SET_SENDREQUEST_AND_UPLOAD) || !f2137n.get(KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            C4678o.m2633a().mo52369b(context, C4660f.f2474a == 0);
            if (!m2332c(context)) {
                return true;
            }
            Object obj = f2141r;
            Class cls2 = Integer.TYPE;
            Object a = C4752i.m3082a(obj, "isX5Disabled", new Class[]{cls2, cls2, cls2}, Integer.valueOf(i), 43967, Integer.valueOf(i2));
            if (a == null && (a = C4752i.m3082a(f2141r, "isX5Disabled", new Class[]{(cls = Integer.TYPE), cls}, Integer.valueOf(i), 43967)) == null) {
                return true;
            }
            return ((Boolean) a).booleanValue();
        }
        TbsLog.m2975i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
        return true;
    }

    /* renamed from: a */
    private static boolean m2325a(Context context, String str, String str2) {
        return isSuportOpenFile(str2, 2);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m2326a(Context context, boolean z) {
        int i;
        File file;
        TbsCoreLoadStat instance;
        int i2;
        Exception exc;
        TbsLog.initIfNeed(context);
        if (!sIsVersionPrinted) {
            TbsLog.m2975i("QbSdk", "svn revision: jnizz; SDK_VERSION_CODE: 43967; SDK_VERSION_NAME: 4.3.0.67");
            sIsVersionPrinted = true;
        }
        if (f2124a && !z) {
            TbsLog.m2974e("QbSdk", "QbSdk init: " + f2145v, false);
            TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED, new Throwable(f2145v));
            return false;
        } else if (f2125b) {
            TbsLog.m2974e("QbSdk", "QbSdk init mIsSysWebViewForcedByOuter = true", true);
            TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable(f2144u));
            return false;
        } else {
            if (!f2119C) {
                m2334d(context);
            }
            try {
                File q = C4678o.m2633a().mo52393q(context);
                if (q == null) {
                    TbsLog.m2973e("QbSdk", "QbSdk init (false) optDir == null");
                    TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                    return false;
                }
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (f2138o == 0 || f2138o == TbsShareManager.m2427d(context)) {
                        i = TbsShareManager.m2427d(context);
                    } else {
                        f2140q = null;
                        f2141r = null;
                        TbsLog.m2973e("QbSdk", "QbSdk init (false) ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY!");
                        TbsCoreLoadStat instance2 = TbsCoreLoadStat.getInstance();
                        instance2.mo51751a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, new Throwable("sTbsVersion: " + f2138o + "; AvailableTbsCoreVersion: " + TbsShareManager.m2427d(context)));
                        return false;
                    }
                } else if (f2138o != 0) {
                    i = C4678o.m2633a().mo52354a(true, context);
                    if (f2138o != i) {
                        f2140q = null;
                        f2141r = null;
                        TbsLog.m2974e("QbSdk", "QbSdk init (false) not isThirdPartyApp tbsCoreInstalledVer=" + i, true);
                        TbsLog.m2974e("QbSdk", "QbSdk init (false) not isThirdPartyApp sTbsVersion=" + f2138o, true);
                        TbsCoreLoadStat instance3 = TbsCoreLoadStat.getInstance();
                        instance3.mo51751a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, new Throwable("sTbsVersion: " + f2138o + "; tbsCoreInstalledVer: " + i));
                        return false;
                    }
                } else {
                    i = 0;
                }
                f2138o = i;
                if (TbsDownloader.m2353a(context, f2138o)) {
                    TbsLog.m2975i("QbSdk", "version " + f2138o + " is in blacklist,can not load! return");
                    return false;
                } else if (f2140q != null && f2141r != null) {
                    return true;
                } else {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        file = new File(C4678o.m2633a().mo52393q(context), "tbs_sdk_extension_dex.jar");
                    } else if (TbsShareManager.m2434j(context)) {
                        file = new File(TbsShareManager.m2425c(context), "tbs_sdk_extension_dex.jar");
                    } else {
                        TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, new Throwable("isShareTbsCoreAvailable false!"));
                        return false;
                    }
                    if (!file.exists()) {
                        try {
                            TbsLog.m2973e("QbSdk", "QbSdk init (false) tbs_sdk_extension_dex.jar is not exist!");
                            int i3 = C4678o.m2633a().mo52385i(context);
                            if (new File(file.getParentFile(), "tbs_jars_fusion_dex.jar").exists()) {
                                if (i3 > 0) {
                                    instance = TbsCoreLoadStat.getInstance();
                                    i2 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITH_CORE;
                                    exc = new Exception("tbs_sdk_extension_dex not exist(with fusion dex)!" + i3);
                                } else {
                                    instance = TbsCoreLoadStat.getInstance();
                                    i2 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITHOUT_CORE;
                                    exc = new Exception("tbs_sdk_extension_dex not exist(with fusion dex)!" + i3);
                                }
                            } else if (i3 > 0) {
                                instance = TbsCoreLoadStat.getInstance();
                                i2 = TbsListener.ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITH_CORE;
                                exc = new Exception("tbs_sdk_extension_dex not exist(without fusion dex)!" + i3);
                            } else {
                                instance = TbsCoreLoadStat.getInstance();
                                i2 = TbsListener.ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITHOUT_CORE;
                                exc = new Exception("tbs_sdk_extension_dex not exist(without fusion dex)!" + i3);
                            }
                            instance.mo51751a(context, i2, exc);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        return false;
                    }
                    String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                    TbsLog.m2975i("QbSdk", "QbSdk init optDirExtension #1 is " + hostCorePathAppDefined);
                    TbsLog.m2975i("QbSdk", "new DexLoader #1 dexFile is " + file.getAbsolutePath());
                    C4714w.m2839a().mo52499b(context);
                    C4755l.m3100a(context);
                    f2140q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    loadTBSSDKExtension(context, file.getParent());
                    C4752i.m3082a(f2141r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
                    return true;
                }
            } catch (Throwable th2) {
                TbsLog.m2973e("QbSdk", "QbSdk init Throwable: " + Log.getStackTraceString(th2));
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, th2);
                return false;
            }
        }
    }

    /* renamed from: a */
    static boolean m2327a(Context context, boolean z, boolean z2) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        Throwable th;
        int i2;
        int disabledCoreVersion = TbsPVConfig.getInstance(context).getDisabledCoreVersion();
        boolean z3 = false;
        if (disabledCoreVersion != 0 && disabledCoreVersion == C4678o.m2633a().mo52385i(context)) {
            TbsLog.m2973e("QbSdk", "force use sys by remote switch");
            return false;
        } else if (TbsShareManager.isThirdPartyApp(context) && !TbsShareManager.m2433i(context)) {
            TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY);
            return false;
        } else if (!m2326a(context, z)) {
            TbsLog.m2973e("QbSdk", "QbSdk.init failure!");
            return false;
        } else {
            boolean z4 = true;
            Object a = C4752i.m3082a(f2141r, "canLoadX5Core", new Class[]{Integer.TYPE}, 43967);
            if (a == null) {
                Object a2 = C4752i.m3082a(f2141r, "canLoadX5", new Class[]{Integer.TYPE}, Integer.valueOf(C4643a.m2481a()));
                if (a2 == null) {
                    TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL);
                } else if ((a2 instanceof String) && ((String) a2).equalsIgnoreCase("AuthenticationFail")) {
                    return false;
                } else {
                    if (a2 instanceof Boolean) {
                        f2138o = C4660f.m2542d();
                        boolean a3 = m2323a(context, C4660f.m2542d());
                        Boolean bool = (Boolean) a2;
                        if (!bool.booleanValue() || a3) {
                            z4 = false;
                        }
                        if (!z4) {
                            TbsLog.m2973e(TbsListener.tag_load_error, "318");
                            TbsLog.m2980w(TbsListener.tag_load_error, "isX5Disable:" + a3);
                            TbsLog.m2980w(TbsListener.tag_load_error, "(Boolean) ret:" + bool);
                        }
                        return z4;
                    }
                }
            } else if ((a instanceof String) && ((String) a).equalsIgnoreCase("AuthenticationFail")) {
                return false;
            } else {
                if (!(a instanceof Bundle)) {
                    TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
                    instance.mo51751a(context, 330, new Throwable("" + a));
                    TbsLog.m2973e(TbsListener.tag_load_error, "ret not instance of bundle");
                    return false;
                }
                Bundle bundle = (Bundle) a;
                if (bundle.isEmpty()) {
                    TbsCoreLoadStat instance2 = TbsCoreLoadStat.getInstance();
                    instance2.mo51751a(context, 331, new Throwable("" + a));
                    TbsLog.m2973e(TbsListener.tag_load_error, "empty bundle");
                    return false;
                }
                try {
                    i = bundle.getInt(FontsContractCompat.Columns.RESULT_CODE, -1);
                } catch (Exception e) {
                    TbsLog.m2973e("QbSdk", "bundle.getInt(KEY_RESULT_CODE) error : " + e.toString());
                    i = -1;
                }
                boolean z5 = i == 0;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    C4660f.m2540a(TbsShareManager.m2427d(context));
                    f2139p = String.valueOf(TbsShareManager.m2427d(context));
                    if (f2139p.length() == 5) {
                        f2139p = "0" + f2139p;
                    }
                    if (f2139p.length() != 6) {
                        f2139p = "";
                    }
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 12) {
                            f2139p = bundle.getString("tbs_core_version", "0");
                        } else {
                            f2139p = bundle.getString("tbs_core_version");
                            if (f2139p == null) {
                                f2139p = "0";
                            }
                        }
                    } catch (Exception unused) {
                        f2139p = "0";
                    }
                    try {
                        f2138o = Integer.parseInt(f2139p);
                    } catch (NumberFormatException unused2) {
                        f2138o = 0;
                    }
                    C4660f.m2540a(f2138o);
                    int i3 = f2138o;
                    if (i3 == 0) {
                        TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("sTbsVersion is 0"));
                        return false;
                    }
                    if ((i3 <= 0 || i3 > 25442) && f2138o != 25472) {
                        z4 = false;
                    }
                    if (z4) {
                        TbsLog.m2973e(TbsDownloader.LOGTAG, "is_obsolete --> delete old core:" + f2138o);
                        FileUtil.m2954b(C4678o.m2633a().mo52393q(context));
                        TbsCoreLoadStat instance3 = TbsCoreLoadStat.getInstance();
                        instance3.mo51751a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("is_obsolete --> delete old core:" + f2138o));
                        return false;
                    }
                }
                try {
                    f2143t = bundle.getStringArray("tbs_jarfiles");
                    if (!(f2143t instanceof String[])) {
                        TbsCoreLoadStat instance4 = TbsCoreLoadStat.getInstance();
                        instance4.mo51751a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("sJarFiles not instanceof String[]: " + f2143t));
                        return false;
                    }
                    try {
                        f2127d = bundle.getString("tbs_librarypath");
                        Object obj = null;
                        if (i != 0) {
                            try {
                                obj = C4752i.m3082a(f2141r, "getErrorCodeForLogReport", new Class[0], new Object[0]);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (i != -2) {
                            if (i != -1) {
                                if (i != 0) {
                                    TbsCoreLoadStat instance5 = TbsCoreLoadStat.getInstance();
                                    instance5.mo51751a(context, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, new Throwable("detail: " + obj + "errcode" + i));
                                }
                            } else if (obj instanceof Integer) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = ((Integer) obj).intValue();
                                th = new Throwable("detail: " + obj);
                            } else {
                                TbsCoreLoadStat instance6 = TbsCoreLoadStat.getInstance();
                                instance6.mo51751a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("detail: " + obj));
                            }
                            z3 = z5;
                        } else if (obj instanceof Integer) {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = ((Integer) obj).intValue();
                            th = new Throwable("detail: " + obj);
                        } else {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = TbsListener.ErrorCode.INFO_DISABLE_X5;
                            th = new Throwable("detail: " + obj);
                        }
                        tbsCoreLoadStat.mo51751a(context, i2, th);
                        z3 = z5;
                    } catch (Exception unused3) {
                        return false;
                    }
                } catch (Throwable th2) {
                    TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, th2);
                    return false;
                }
            }
            if (!z3) {
                TbsLog.m2973e(TbsListener.tag_load_error, "319");
            }
            return z3;
        }
    }

    /* renamed from: b */
    protected static String m2329b() {
        Object invokeStaticMethod;
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b() || (invokeStaticMethod = a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0])) == null || !(invokeStaticMethod instanceof String)) {
            return null;
        }
        return (String) invokeStaticMethod;
    }

    /* renamed from: b */
    static boolean m2330b(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (!context.getApplicationInfo().packageName.contains("com.tencent.portfolio")) {
                return true;
            }
            TbsLog.m2975i("QbSdk", "clearPluginConfigFile #1");
            String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            String str = context.getPackageManager().getPackageInfo("com.tencent.portfolio", 0).versionName;
            TbsLog.m2975i("QbSdk", "clearPluginConfigFile oldAppVersionName is " + string + " newAppVersionName is " + str);
            if (string == null) {
                return true;
            }
            if (string.contains(str)) {
                return true;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("plugin_setting", 0);
            if (sharedPreferences == null) {
                return true;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            TbsLog.m2975i("QbSdk", "clearPluginConfigFile done");
            return true;
        } catch (Throwable th) {
            TbsLog.m2975i("QbSdk", "clearPluginConfigFile error is " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m2332c(Context context) {
        File file;
        try {
            if (f2140q != null) {
                return true;
            }
            File q = C4678o.m2633a().mo52393q(context);
            if (q == null) {
                TbsLog.m2973e("QbSdk", "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(C4678o.m2633a().mo52393q(context), "tbs_sdk_extension_dex.jar");
            } else if (TbsShareManager.m2434j(context)) {
                file = new File(TbsShareManager.m2425c(context), "tbs_sdk_extension_dex.jar");
            } else {
                TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE);
                return false;
            }
            if (!file.exists()) {
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
                return false;
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
            TbsLog.m2975i("QbSdk", "QbSdk init optDirExtension #3 is " + hostCorePathAppDefined);
            TbsLog.m2975i("QbSdk", "new DexLoader #4 dexFile is " + file.getAbsolutePath());
            C4714w.m2839a().mo52499b(context);
            C4755l.m3100a(context);
            f2140q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            C4752i.m3082a(f2141r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
            return true;
        } catch (Throwable th) {
            TbsLog.m2973e("QbSdk", "initForX5DisableConfig sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0037  */
    public static boolean canLoadVideo(Context context) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        Object a = C4752i.m3082a(f2141r, "canLoadVideo", new Class[]{Integer.TYPE}, 0);
        if (a != null) {
            if (!((Boolean) a).booleanValue()) {
                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                i = TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE;
            }
            if (a != null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        }
        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
        i = TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL;
        tbsCoreLoadStat.mo51750a(context, i);
        if (a != null) {
        }
    }

    public static boolean canLoadX5(Context context) {
        return m2327a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && Build.VERSION.SDK_INT == 19) {
                return true;
            }
            if (f2140q == null) {
                File q = C4678o.m2633a().mo52393q(context);
                if (q == null) {
                    TbsLog.m2973e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.m2425c(context), "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    TbsLog.m2974e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                TbsLog.m2975i("QbSdk", "QbSdk init optDirExtension #2 is " + hostCorePathAppDefined);
                TbsLog.m2975i("QbSdk", "new DexLoader #2 dexFile is " + file.getAbsolutePath());
                C4714w.m2839a().mo52499b(context);
                C4755l.m3100a(context);
                f2140q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                if (f2141r == null) {
                    if (TbsShareManager.m2429e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                        return false;
                    }
                    loadTBSSDKExtension(context, file.getParent());
                }
            }
            Object a = C4752i.m3082a(f2141r, "canLoadX5CoreForThirdApp", new Class[0], new Object[0]);
            if (a == null || !(a instanceof Boolean)) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable th) {
            TbsLog.m2973e("QbSdk", "canLoadX5FirstTimeThirdApp sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    public static void canOpenFile(final Context context, final String str, final ValueCallback<Boolean> valueCallback) {
        new Thread() {
            /* class com.tencent.smtt.sdk.QbSdk.C45831 */

            public void run() {
                C4714w a = C4714w.m2839a();
                a.mo52498a(context);
                final boolean a2 = a.mo52500b() ? a.mo52501c().mo52515a(context, str) : false;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    /* class com.tencent.smtt.sdk.QbSdk.C45831.RunnableC45841 */

                    public void run() {
                        valueCallback.onReceiveValue(Boolean.valueOf(a2));
                    }
                });
            }
        }.start();
    }

    public static boolean canOpenMimeFileType(Context context, String str) {
        m2326a(context, false);
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x00fc A[SYNTHETIC, Splitter:B:50:0x00fc] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0132 A[SYNTHETIC, Splitter:B:74:0x0132] */
    public static boolean canOpenWebPlus(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream;
        if (f2147x == 0) {
            f2147x = C4643a.m2481a();
        }
        TbsLog.m2975i("QbSdk", "canOpenWebPlus - totalRAM: " + f2147x);
        boolean z = false;
        if (Build.VERSION.SDK_INT < 7 || f2147x < f2148y || context == null) {
            return false;
        }
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(C4678o.m2633a().mo52393q(context), "tbs.conf")));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("android_sdk_max_supported");
                String property2 = properties.getProperty("android_sdk_min_supported");
                int parseInt = Integer.parseInt(property);
                int parseInt2 = Integer.parseInt(property2);
                int parseInt3 = Integer.parseInt(Build.VERSION.SDK);
                if (parseInt3 <= parseInt) {
                    if (parseInt3 >= parseInt2) {
                        int parseInt4 = Integer.parseInt(properties.getProperty("tbs_core_version"));
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused) {
                        }
                        try {
                            fileInputStream = new FileInputStream(new File(C4678o.m2656s(context), "tbs_extension.conf"));
                            try {
                                Properties properties2 = new Properties();
                                properties2.load(fileInputStream);
                                int parseInt5 = Integer.parseInt(properties2.getProperty("tbs_local_version"));
                                int parseInt6 = Integer.parseInt(properties2.getProperty(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE_FOR_SWITCH));
                                if (parseInt4 != 88888888) {
                                    if (parseInt5 != 88888888) {
                                        if (parseInt4 <= parseInt5) {
                                            if (parseInt4 == parseInt5) {
                                                if (parseInt6 <= 0 || parseInt6 == C4726b.m3009d(context)) {
                                                    if (Boolean.parseBoolean(properties2.getProperty("x5_disabled")) && !TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_SWITCH_BACKUPCORE_ENABLE, false)) {
                                                        z = true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused2) {
                                }
                            } catch (Throwable unused3) {
                                try {
                                    TbsLog.m2975i("QbSdk", "canOpenWebPlus - isX5Disabled Exception");
                                    z = true;
                                    return !z;
                                } finally {
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused5) {
                            fileInputStream = null;
                            TbsLog.m2975i("QbSdk", "canOpenWebPlus - isX5Disabled Exception");
                            z = true;
                            return !z;
                        }
                        return !z;
                    }
                }
                TbsLog.m2975i("QbSdk", "canOpenWebPlus - sdkVersion: " + parseInt3);
                try {
                    bufferedInputStream.close();
                } catch (Exception unused6) {
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    TbsLog.m2975i("QbSdk", "canOpenWebPlus - canLoadX5 Exception");
                    return false;
                } finally {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused7) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
            th.printStackTrace();
            TbsLog.m2975i("QbSdk", "canOpenWebPlus - canLoadX5 Exception");
            return false;
        }
    }

    public static boolean canUseVideoFeatrue(Context context, int i) {
        Object a = C4752i.m3082a(f2141r, "canUseVideoFeatrue", new Class[]{Integer.TYPE}, Integer.valueOf(i));
        if (a == null || !(a instanceof Boolean)) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public static boolean checkApkExist(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static boolean checkContentProviderPrivilage(Context context) {
        if (context == null || context.getApplicationInfo().targetSdkVersion < 24 || Build.VERSION.SDK_INT < 24 || TbsConfig.APP_QQ.equals(context.getApplicationInfo().packageName)) {
            return true;
        }
        try {
            if (!TextUtils.isEmpty(context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), "android.support.v4.content.FileProvider"), 0).authority)) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        PackageManager packageManager = context.getPackageManager();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(context.getApplicationInfo().packageName + ".provider", 128);
        if (resolveContentProvider == null) {
            Log.e("QbSdk", "Must declare com.tencent.smtt.utils.FileProvider in AndroidManifest above Android 7.0,please view document in x5.tencent.com");
        }
        return resolveContentProvider != null;
    }

    public static void checkTbsValidity(Context context) {
        if (context != null && !C4755l.m3102b(context)) {
            TbsLog.m2973e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
            TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
            forceSysWebView();
        }
    }

    public static void clear(Context context) {
    }

    public static void clearAllDefaultBrowser(Context context) {
        context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0).edit().clear().commit();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0072 A[SYNTHETIC, Splitter:B:19:0x0072] */
    public static void clearAllWebViewCache(Context context, boolean z) {
        boolean z2;
        Throwable th;
        TbsLog.m2975i("QbSdk", "clearAllWebViewCache(" + context + ", " + z + ")");
        boolean z3 = false;
        try {
            if (new WebView(context).getWebViewClientExtension() != null) {
                try {
                    C4714w a = C4714w.m2839a();
                    if (a != null && a.mo52500b()) {
                        a.mo52501c().mo52508a(context, z);
                    }
                    z3 = true;
                } catch (Throwable th2) {
                    th = th2;
                    z2 = true;
                    TbsLog.m2973e("QbSdk", "clearAllWebViewCache exception 2 -- " + Log.getStackTraceString(th));
                    z3 = z2;
                    if (z3) {
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
            TbsLog.m2973e("QbSdk", "clearAllWebViewCache exception 2 -- " + Log.getStackTraceString(th));
            z3 = z2;
            if (z3) {
            }
        }
        if (z3) {
            TbsLog.m2975i("QbSdk", "is_in_x5_mode --> no need to clear system webview!");
            return;
        }
        try {
            WebView webView = new WebView(context);
            if (Build.VERSION.SDK_INT >= 11) {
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
        } catch (Throwable th4) {
            TbsLog.m2973e("QbSdk", "clearAllWebViewCache exception 1 -- " + Log.getStackTraceString(th4));
        }
    }

    public static void clearDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        String e = C4709e.m2826e(str);
        if (TextUtils.isEmpty(e)) {
            e = "*/*";
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.remove("key_tbs_picked_default_browser_" + e).commit();
    }

    public static void closeFileReader(Context context) {
        C4714w a = C4714w.m2839a();
        a.mo52498a(context);
        if (a.mo52500b()) {
            a.mo52501c().mo52559p();
        }
    }

    public static String closeNetLogAndSavaToLocal() {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            try {
                Object invokeStaticMethod = a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "closeNetLogAndSavaToLocal", new Class[0], new Object[0]);
                if (invokeStaticMethod != null && (invokeStaticMethod instanceof String)) {
                    return (String) invokeStaticMethod;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static void continueLoadSo(Context context) {
        if (TbsConfig.APP_WX.equals(getCurrentProcessName(context)) && WebView.mWebViewCreated) {
            C4752i.m3082a(f2141r, "continueLoadSo", new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        C4714w a;
        if (!(context == null || TbsDownloader.getOverSea(context) || isMiniQBShortCutExist(context, str, str2) || (a = C4714w.m2839a()) == null || !a.mo52500b())) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            }
            DexLoader b = a.mo52501c().mo52519b();
            TbsLog.m2973e("QbSdk", "qbsdk createMiniQBShortCut");
            Object invokeStaticMethod = b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            TbsLog.m2973e("QbSdk", "qbsdk after createMiniQBShortCut ret: " + invokeStaticMethod);
            if (invokeStaticMethod != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0102  */
    /* renamed from: d */
    private static void m2334d(Context context) {
        int i;
        int i2;
        int i3;
        String str;
        Throwable th;
        f2119C = true;
        int i4 = 0;
        SharedPreferences sharedPreferences = null;
        try {
            sharedPreferences = Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
            int i5 = sharedPreferences.getInt("tbs_preload_x5_recorder", -1);
            if (i5 >= 0) {
                i5++;
                if (i5 <= 4) {
                    i2 = i5;
                } else {
                    return;
                }
            } else {
                i2 = -1;
            }
            try {
                i = C4678o.m2633a().mo52385i(context);
                if (i > 0) {
                    if (i5 <= 4) {
                        try {
                            sharedPreferences.edit().putInt("tbs_preload_x5_recorder", i5).commit();
                        } catch (Throwable th2) {
                            th = th2;
                            TbsLog.m2973e("QbSdk", "tbs_preload_x5_counter Inc exception:" + Log.getStackTraceString(th));
                            i3 = -1;
                            if (i3 > 3) {
                            }
                        }
                    }
                    int i6 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
                    if (i6 >= 0) {
                        i3 = i6 + 1;
                        sharedPreferences.edit().putInt("tbs_preload_x5_counter", i3).commit();
                        if (i3 > 3) {
                            try {
                                int i7 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                                SharedPreferences.Editor edit = sharedPreferences.edit();
                                if (i7 == i) {
                                    FileUtil.m2939a(C4678o.m2633a().mo52393q(context), false);
                                    File a = C4676m.m2608a(context).mo52335a();
                                    if (a != null) {
                                        FileUtil.m2939a(a, false);
                                    }
                                    str = "QbSdk - preload_x5_check: tbs core " + i + " is deleted!";
                                } else {
                                    str = "QbSdk - preload_x5_check -- reset exception core_ver:" + i + "; value:" + i7;
                                }
                                TbsLog.m2973e("QbSdk", str);
                                edit.putInt("tbs_precheck_disable_version", i7);
                                edit.commit();
                                return;
                            } catch (Throwable th3) {
                                TbsLog.m2973e("QbSdk", "tbs_preload_x5_counter disable version exception:" + Log.getStackTraceString(th3));
                                return;
                            }
                        } else {
                            if (i2 <= 0 || i2 > 3) {
                                i4 = -1;
                            } else {
                                TbsLog.m2975i("QbSdk", "QbSdk - preload_x5_check -- before creation!");
                                C4714w.m2839a().mo52498a(context);
                                TbsLog.m2975i("QbSdk", "QbSdk - preload_x5_check -- after creation!");
                            }
                            try {
                                int i8 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
                                if (i8 > 0) {
                                    sharedPreferences.edit().putInt("tbs_preload_x5_counter", i8 - 1).commit();
                                }
                            } catch (Throwable th4) {
                                TbsLog.m2973e("QbSdk", "tbs_preload_x5_counter Dec exception:" + Log.getStackTraceString(th4));
                            }
                            TbsLog.m2975i("QbSdk", "QbSdk -- preload_x5_check result:" + i4);
                            return;
                        }
                    }
                    i3 = -1;
                    if (i3 > 3) {
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                i = -1;
                TbsLog.m2973e("QbSdk", "tbs_preload_x5_counter Inc exception:" + Log.getStackTraceString(th));
                i3 = -1;
                if (i3 > 3) {
                }
            }
        } catch (Throwable th6) {
            th = th6;
            i2 = -1;
            i = -1;
            TbsLog.m2973e("QbSdk", "tbs_preload_x5_counter Inc exception:" + Log.getStackTraceString(th));
            i3 = -1;
            if (i3 > 3) {
            }
        }
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        C4714w a;
        if (context != null && !TbsDownloader.getOverSea(context) && (a = C4714w.m2839a()) != null && a.mo52500b()) {
            if (a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) != null) {
                return true;
            }
        }
        return false;
    }

    public static void disAllowThirdAppDownload() {
        f2126c = false;
    }

    public static void disableAutoCreateX5Webview() {
        f2133j = false;
    }

    public static void fileInfoDetect(Context context, String str, ValueCallback<String> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            try {
                a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, ValueCallback.class}, context, str, valueCallback);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void forceSysWebView() {
        f2125b = true;
        f2144u = "SysWebViewForcedByOuter: " + Log.getStackTraceString(new Throwable());
        TbsLog.m2973e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
    }

    public static long getApkFileSize(Context context) {
        if (context != null) {
            return TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0);
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0021 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0032 A[SYNTHETIC, Splitter:B:18:0x0032] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x003f  */
    public static String getCurrentProcessName(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        try {
            fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                byte[] bArr = new byte[256];
                int i = 0;
                while (true) {
                    int read = fileInputStream.read();
                    if (read > 0 && i < bArr.length) {
                        bArr[i] = (byte) read;
                        i++;
                    } else if (i <= 0) {
                        String str = new String(bArr, 0, i, Key.STRING_CHARSET_NAME);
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
                }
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
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
            th.printStackTrace();
            if (fileInputStream != null) {
            }
            return null;
        }
    }

    public static String[] getDexLoaderFileList(Context context, Context context2, String str) {
        String[] strArr = f2143t;
        if (strArr instanceof String[]) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                strArr2[i] = str + f2143t[i];
            }
            return strArr2;
        }
        Object a = C4752i.m3082a(f2141r, "getJarFiles", new Class[]{Context.class, Context.class, String.class}, context, context2, str);
        if (!(a instanceof String[])) {
            a = new String[]{""};
        }
        return (String[]) a;
    }

    public static boolean getDownloadWithoutWifi() {
        return f2122F;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return f2125b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        String str;
        Object obj = f2141r;
        if (obj == null) {
            str = "getJarFilesAndLibraryPath sExtensionObj is null";
        } else {
            Bundle bundle = (Bundle) C4752i.m3082a(obj, "canLoadX5CoreAndNotLoadSo", new Class[]{Integer.TYPE}, 43967);
            if (bundle == null) {
                str = "getJarFilesAndLibraryPath bundle is null and coreverison is " + C4678o.m2633a().mo52354a(true, context);
            } else {
                f2143t = bundle.getStringArray("tbs_jarfiles");
                f2127d = bundle.getString("tbs_librarypath");
                return true;
            }
        }
        TbsLog.m2975i("QbSdk", str);
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        C4714w a = C4714w.m2839a();
        a.mo52498a(context);
        if (a == null || !a.mo52500b()) {
            return null;
        }
        return a.mo52501c().mo52535f();
    }

    public static boolean getOnlyDownload() {
        return f2134k;
    }

    public static String getQQBuildNumber() {
        return f2117A;
    }

    public static Map<String, Object> getSettings() {
        return f2137n;
    }

    public static boolean getTBSInstalling() {
        return f2123G;
    }

    public static String getTID() {
        return f2149z;
    }

    public static File getTbsFolderDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (C4726b.m3010d()) {
                return context.getDir("tbs_64", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context.getDir("tbs", 0);
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.m2431g(context);
    }

    public static int getTbsSdkVersion() {
        return 43967;
    }

    public static int getTbsVersion(Context context) {
        return TbsShareManager.isThirdPartyApp(context) ? TbsShareManager.m2418a(context, false) : C4678o.m2633a().mo52385i(context);
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.m2418a(context, false);
        }
        int j = C4678o.m2633a().mo52386j(context);
        if (j == 0 && C4676m.m2608a(context).mo52345c() == 3) {
            reset(context);
        }
        return j;
    }

    public static int getTmpDirTbsVersion(Context context) {
        if (C4676m.m2608a(context).mo52345c() == 2) {
            return C4678o.m2633a().mo52378e(context, 0);
        }
        if (C4676m.m2608a(context).mo52342b("copy_status") == 1) {
            return C4678o.m2633a().mo52378e(context, 1);
        }
        return 0;
    }

    public static void initBuglyAsync(boolean z) {
        f2132i = z;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        String str;
        if (f2140q == null) {
            File q = C4678o.m2633a().mo52393q(context);
            if (q == null) {
                str = "QbSdk initForinitAndNotLoadSo optDir == null";
            } else {
                File file = new File(q, "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    str = "QbSdk initForinitAndNotLoadSo dexFile.exists()=false";
                } else {
                    String absolutePath = q.getAbsolutePath();
                    C4714w.m2839a().mo52499b(context);
                    C4755l.m3100a(context);
                    f2140q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, absolutePath, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    return;
                }
            }
            Log.e("QbSdk", str);
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map<String, Object> map2 = f2137n;
        if (map2 == null) {
            f2137n = map;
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
            TbsLog.m2973e("QbSdk", "initX5Environment,context=null");
            return;
        }
        m2330b(context);
        f2121E = new TbsListener() {
            /* class com.tencent.smtt.sdk.QbSdk.C45895 */

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadFinish(int i) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadProgress(int i) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onInstallFinish(int i) {
                QbSdk.preInit(context, preInitCallback);
            }
        };
        if (TbsShareManager.isThirdPartyApp(context)) {
            C4678o.m2633a().mo52369b(context, C4660f.f2474a == 0);
        }
        TbsDownloader.needDownload(context, false, false, true, new TbsDownloader.TbsDownloaderCallback() {
            /* class com.tencent.smtt.sdk.QbSdk.C45906 */

            @Override // com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback
            public void onNeedDownloadFinish(boolean z, int i) {
                if (TbsShareManager.findCoreForThirdPartyApp(context) == 0 && !TbsShareManager.getCoreDisabled()) {
                    TbsShareManager.forceToLoadX5ForThirdApp(context, false);
                }
                if (QbSdk.f2132i && TbsShareManager.isThirdPartyApp(context)) {
                    TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
                }
                QbSdk.preInit(context, preInitCallback);
            }
        });
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        C4660f a = C4660f.m2539a(true);
        a.mo52303a(context, false, false);
        if (a == null || !a.mo52305b()) {
            return false;
        }
        return a.mo52302a().mo52444a(context, str, str2, bundle);
    }

    public static boolean intentDispatch(WebView webView, Intent intent, String str, String str2) {
        String str3;
        if (webView == null) {
            return false;
        }
        if (str.startsWith("mttbrowser://miniqb/ch=icon?")) {
            Context context = webView.getContext();
            int indexOf = str.indexOf("url=");
            str = indexOf > 0 ? str.substring(indexOf + 4) : null;
            HashMap hashMap = new HashMap();
            try {
                str3 = context.getApplicationInfo().packageName;
            } catch (Exception e) {
                e.printStackTrace();
                str3 = "unknown";
            }
            hashMap.put("ChannelID", str3);
            hashMap.put("PosID", "14004");
            if (MttLoader.loadUrl(context, "miniqb://home".equals(str) ? "qb://navicard/addCard?cardId=168&cardName=168" : str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
                C4714w a = C4714w.m2839a();
                if (a != null && a.mo52500b() && a.mo52501c().mo52503a(context, str, null, str2, null) == 0) {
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
        String e = C4709e.m2826e(str);
        if (TextUtils.isEmpty(e)) {
            e = "*/*";
        }
        return sharedPreferences.contains("key_tbs_picked_default_browser_" + e);
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        C4714w a;
        Object invokeStaticMethod;
        if (context == null || TbsDownloader.getOverSea(context) || (a = C4714w.m2839a()) == null || !a.mo52500b() || (invokeStaticMethod = a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str)) == null) {
            return false;
        }
        Boolean bool = false;
        if (invokeStaticMethod instanceof Boolean) {
            bool = (Boolean) invokeStaticMethod;
        }
        return bool.booleanValue();
    }

    public static boolean isNeedInitX5FirstTime() {
        return f2146w;
    }

    public static boolean isSuportOpenFile(String str, int i) {
        List asList;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {"rar", "zip", "tar", "bz2", "gz", "7z", "doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub", "chm", "html", "htm", "xml", "mht", "url", "ini", "log", "bat", "php", "js", "lrc", "jpg", "jpeg", "png", "gif", "bmp", "tiff", "webp", "mp3", "m4a", "aac", "amr", "wav", "ogg", "mid", "ra", "wma", "mpga", "ape", "flac", "RTSP", "RTP", "SDP", "RTMP", "mp4", "flv", "avi", "3gp", "3gpp", "webm", "ts", "ogv", "m3u8", "asf", "wmv", "rmvb", "rm", "f4v", "dat", "mov", "mpg", "mkv", "mpeg", "mpeg1", "mpeg2", "xvid", "dvd", "vcd", "vob", "divx"};
        String[] strArr2 = {"doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub"};
        if (i == 1) {
            asList = Arrays.asList(strArr2);
        } else if (i != 2) {
            return false;
        } else {
            asList = Arrays.asList(strArr);
        }
        return asList.contains(str.toLowerCase());
    }

    public static boolean isTbsCoreInited() {
        C4660f a = C4660f.m2539a(false);
        return a != null && a.mo52310g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if (C4676m.m2608a(context).mo52345c() == 2) {
            return false;
        }
        if (!m2332c(context)) {
            return true;
        }
        int i = C4678o.m2633a().mo52385i(context);
        Object obj = f2141r;
        Class cls = Integer.TYPE;
        Object a = C4752i.m3082a(obj, "isX5DisabledSync", new Class[]{cls, cls}, Integer.valueOf(i), 43967);
        if (a != null) {
            return ((Boolean) a).booleanValue();
        }
        return true;
    }

    public static void loadTBSSDKExtension(Context context, String str) {
        Constructor<?> constructor;
        boolean z;
        Object newInstance;
        if (f2141r == null) {
            synchronized (QbSdk.class) {
                if (f2141r == null) {
                    if (f2140q == null) {
                        TbsLog.m2975i("QbSdk", "QbSdk loadTBSSDKExtension sExtensionClass is null");
                    }
                    try {
                        constructor = f2140q.getConstructor(Context.class, Context.class, String.class, String.class, String.class);
                        z = true;
                    } catch (Throwable unused) {
                        constructor = null;
                        z = false;
                    }
                    try {
                        if (TbsShareManager.isThirdPartyApp(context)) {
                            Context e = TbsShareManager.m2429e(context);
                            if (e == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                                TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                                return;
                            }
                            if (context.getApplicationContext() != null) {
                                context = context.getApplicationContext();
                            }
                            newInstance = !z ? e == null ? f2140q.getConstructor(Context.class, Context.class, String.class).newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null) : f2140q.getConstructor(Context.class, Context.class).newInstance(context, e) : constructor.newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null);
                        } else if (!z) {
                            Constructor<?> constructor2 = f2140q.getConstructor(Context.class, Context.class);
                            if (context.getApplicationContext() != null) {
                                context = context.getApplicationContext();
                            }
                            newInstance = constructor2.newInstance(context, context);
                        } else {
                            String str2 = (!TbsConfig.APP_WX.equals(getCurrentProcessName(context)) || WebView.mWebViewCreated) ? null : "notLoadSo";
                            if (context.getApplicationContext() != null) {
                                context = context.getApplicationContext();
                            }
                            newInstance = constructor.newInstance(context, context, null, str, str2);
                        }
                        f2141r = newInstance;
                    } catch (Throwable th) {
                        TbsLog.m2973e("QbSdk", "throwable" + Log.getStackTraceString(th));
                    }
                }
            }
        }
    }

    public static void openBrowserList(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        String str2;
        if (context != null) {
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse(str));
            String e = C4709e.m2826e(str);
            isDefaultDialog = false;
            DialogC4705d dVar = new DialogC4705d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a = dVar.mo52471a();
            if (a != null && !TextUtils.isEmpty(a)) {
                if (TbsConfig.APP_QB.equals(a)) {
                    intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                    intent.putExtra("PosID", "4");
                }
                intent.setPackage(a);
                intent.putExtra("big_brother_source_key", string);
                context.startActivity(intent);
                if (valueCallback != null) {
                    str2 = "default browser:" + a;
                } else {
                    return;
                }
            } else if (isDefaultDialog) {
                new AlertDialog.Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    /* class com.tencent.smtt.sdk.QbSdk.DialogInterface$OnClickListenerC458510 */

                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }).show();
                if (valueCallback != null) {
                    str2 = "can not open";
                } else {
                    return;
                }
            } else {
                dVar.show();
                dVar.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    /* class com.tencent.smtt.sdk.QbSdk.DialogInterface$OnDismissListenerC45862 */

                    public void onDismiss(DialogInterface dialogInterface) {
                        ValueCallback valueCallback = valueCallback;
                        if (valueCallback != null) {
                            valueCallback.onReceiveValue("TbsReaderDialogClosed");
                        }
                    }
                });
                return;
            }
            valueCallback.onReceiveValue(str2);
        }
    }

    public static void openBrowserList(Context context, String str, ValueCallback<String> valueCallback) {
        openBrowserList(context, str, null, valueCallback);
    }

    public static int openFileReader(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        String str2;
        TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS);
        if (!checkContentProviderPrivilage(context)) {
            return -5;
        }
        if (str != null) {
            String substring = str.substring(str.lastIndexOf(".") + 1, str.length());
            if (substring != null) {
                substring = substring.toLowerCase();
            }
            if ("apk".equalsIgnoreCase(substring)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                Uri a = FileProvider.m2920a(context, str);
                if (a == null) {
                    valueCallback.onReceiveValue("uri failed");
                    return -6;
                }
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                context.startActivity(intent);
                TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
                Log.e("QbSdk", "open openFileReader ret = 4");
                return 4;
            }
            if (!MttLoader.isBrowserInstalled(context)) {
                str2 = "openFileReader QQ browser not installed";
            } else if (!m2325a(context, str, substring)) {
                Log.e("QbSdk", "openFileReader open in QB isQBSupport: false  ret = 3");
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                return 3;
            } else if (startQBForDoc(context, str, 4, 0, substring, m2317a(context, hashMap))) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue("open QB");
                }
                TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                Log.e("QbSdk", "open openFileReader open QB ret = 1");
                return 1;
            } else {
                str2 = "openFileReader startQBForDoc return false";
            }
            Log.d("QbSdk", str2);
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            hashMap.put("local", "true");
            TbsLog.setWriteLogJIT(true);
            int startMiniQBToLoadUrl = startMiniQBToLoadUrl(context, str, hashMap, valueCallback);
            if (startMiniQBToLoadUrl != 0) {
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsLogReport instance = TbsLogReport.getInstance(context);
                instance.setLoadErrorCode(511, "" + startMiniQBToLoadUrl);
                return 3;
            }
            TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue("filepath error");
        }
        TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
        Log.e("QbSdk", "open openFileReader filepath error ret -1");
        return -1;
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        String str2;
        if (context != null && !context.getApplicationInfo().packageName.equals("com.tencent.qim") && !context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            String e = C4709e.m2826e(str);
            if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            Uri a = FileProvider.m2920a(context, str);
            if (a == null) {
                TbsLog.m2975i("QbSdk", "openFileReaderListWithQBDownload,uri failed");
                valueCallback.onReceiveValue("uri failed");
                return;
            }
            TbsLog.m2975i("QbSdk", "openFileReaderListWithQBDownload,fileUri:" + str + ",mimeType:" + e);
            intent.setDataAndType(a, e);
            isDefaultDialog = false;
            DialogC4705d dVar = new DialogC4705d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a2 = dVar.mo52471a();
            TbsLog.m2975i("QbSdk", "openFileReaderListWithQBDownload,defaultBrowser:" + a2);
            if (a2 != null && !TextUtils.isEmpty(a2) && a2.startsWith("extraMenuEvent:")) {
                TbsLog.m2975i("QbSdk", "openFileReaderListWithQBDownload, is default extra menu action");
                valueCallback.onReceiveValue(a2);
            } else if (a2 != null && !TextUtils.isEmpty(a2) && checkApkExist(context, a2)) {
                TbsLog.m2975i("QbSdk", "openFileReaderListWithQBDownload, is default normal menu action");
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
                    valueCallback.onReceiveValue("default browser:" + a2);
                }
            } else if (!"com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || !isDefaultDialog) {
                if (isDefaultDialog) {
                    TbsLog.m2975i("QbSdk", "isDefaultDialog=true");
                    if (valueCallback != null) {
                        TbsLog.m2975i("QbSdk", "isDefaultDialog=true, can not open");
                        str2 = "can not open";
                    }
                    TbsLog.m2975i("QbSdk", "unexpected return, dialogBuilder not show!");
                }
                try {
                    TbsLog.m2975i("QbSdk", "isDefaultDialog=false,try to open dialog");
                    dVar.show();
                    dVar.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        /* class com.tencent.smtt.sdk.QbSdk.DialogInterface$OnDismissListenerC45939 */

                        public void onDismiss(DialogInterface dialogInterface) {
                            ValueCallback valueCallback = valueCallback;
                            if (valueCallback != null) {
                                valueCallback.onReceiveValue("TbsReaderDialogClosed");
                            }
                        }
                    });
                } catch (Exception e2) {
                    e2.printStackTrace();
                    TbsLog.m2975i("QbSdk", "isDefaultDialog=false,try to open dialog, but failed");
                    str2 = "TbsReaderDialogClosed";
                }
                TbsLog.m2975i("QbSdk", "unexpected return, dialogBuilder not show!");
                valueCallback.onReceiveValue(str2);
                TbsLog.m2975i("QbSdk", "unexpected return, dialogBuilder not show!");
            } else {
                new AlertDialog.Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    /* class com.tencent.smtt.sdk.QbSdk.DialogInterface$OnClickListenerC45928 */

                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }).show();
            }
        }
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, ValueCallback<String> valueCallback) {
        openFileReaderListWithQBDownload(context, str, null, valueCallback);
    }

    public static int openFileWithQB(Context context, String str, String str2) {
        TbsLog.m2975i("QbSdk", "open openFileReader startMiniQBToLoadUrl filepath = " + str);
        if (!checkContentProviderPrivilage(context)) {
            return -1;
        }
        if (str != null) {
            String lowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            if (!MttLoader.isBrowserInstalled(context)) {
                TbsLog.m2975i("QbSdk", "openFileReader QQ browser not installed");
                return -4;
            } else if (!m2325a(context, str, lowerCase)) {
                TbsLog.m2975i("QbSdk", "openFileReader open in QB isQBSupport: false");
                return -2;
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
                hashMap.put("PosID", Integer.toString(4));
                if (MttLoader.openDocWithQb(context, str, 0, lowerCase, str2, hashMap, null)) {
                    return 0;
                }
                TbsLog.m2975i("QbSdk", "openFileReader startQBForDoc return false");
                return -3;
            }
        } else {
            TbsLog.m2975i("QbSdk", "open openFileReader filepath error");
            return -5;
        }
    }

    public static void openNetLog(String str) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            try {
                a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "openNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static synchronized void preInit(Context context) {
        synchronized (QbSdk.class) {
            preInit(context, null);
        }
    }

    public static synchronized void preInit(final Context context, final PreInitCallback preInitCallback) {
        synchronized (QbSdk.class) {
            TbsLog.initIfNeed(context);
            TbsLog.m2975i("QbSdk", "preInit -- processName: " + getCurrentProcessName(context));
            TbsLog.m2975i("QbSdk", "preInit -- stack: " + Log.getStackTraceString(new Throwable("#")));
            f2135l = f2124a;
            if (!f2142s) {
                final HandlerC45873 r1 = new Handler(Looper.getMainLooper()) {
                    /* class com.tencent.smtt.sdk.QbSdk.HandlerC45873 */

                    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0045, code lost:
                        if (r4 != null) goto L_0x0019;
                     */
                    public void handleMessage(Message message) {
                        PreInitCallback preInitCallback;
                        C4715x c;
                        PreInitCallback preInitCallback2;
                        int i = message.what;
                        boolean z = true;
                        if (i == 1) {
                            boolean unused = QbSdk.f2118B = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.DISABLE_UNPREINIT);
                            if (QbSdk.f2133j && (c = C4714w.m2839a().mo52501c()) != null) {
                                c.mo52504a(context);
                            }
                            preInitCallback = preInitCallback;
                        } else if (i == 2) {
                            preInitCallback = preInitCallback;
                            if (preInitCallback != null) {
                                z = false;
                            }
                            TbsLog.writeLogToDisk();
                        } else if (i == 3 && (preInitCallback2 = preInitCallback) != null) {
                            preInitCallback2.onCoreInitFinished();
                            return;
                        } else {
                            return;
                        }
                        preInitCallback.onViewInitFinished(z);
                        TbsLog.writeLogToDisk();
                    }
                };
                C45884 r6 = new Thread() {
                    /* class com.tencent.smtt.sdk.QbSdk.C45884 */

                    public void run() {
                        int a = C4678o.m2633a().mo52354a(true, context);
                        TbsDownloader.setAppContext(context);
                        TbsLog.m2975i("QbSdk", "QbSdk preinit ver is " + a);
                        if (a == 0) {
                            C4678o.m2633a().mo52369b(context, true);
                        }
                        TbsLog.m2975i("QbSdk", "preInit -- prepare initAndLoadSo");
                        C4660f.m2539a(true).mo52303a(context, false, false);
                        C4714w a2 = C4714w.m2839a();
                        a2.mo52498a(context);
                        boolean b = a2.mo52500b();
                        r1.sendEmptyMessage(3);
                        if (!b) {
                            r1.sendEmptyMessage(2);
                        } else {
                            r1.sendEmptyMessage(1);
                        }
                    }
                };
                r6.setName("tbs_preinit");
                r6.setPriority(10);
                r6.start();
                f2142s = true;
            }
        }
    }

    public static void reset(Context context) {
        reset(context, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x005e A[Catch:{ all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0063 A[Catch:{ all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    public static void reset(Context context, boolean z) {
        boolean z2;
        File file;
        TbsLog.m2974e("QbSdk", "QbSdk reset!", true);
        try {
            TbsDownloader.stopDownload();
            if (z && !TbsShareManager.isThirdPartyApp(context)) {
                int h = C4678o.m2633a().mo52384h(context);
                int i = C4678o.m2633a().mo52385i(context);
                if (h > 43300 && h != i) {
                    z2 = true;
                    TbsDownloader.m2363c(context);
                    FileUtil.m2940a(getTbsFolderDir(context), false, "core_share_decouple");
                    TbsLog.m2976i("QbSdk", "delete downloaded apk success", true);
                    C4678o.f2542a.set(0);
                    file = new File(context.getFilesDir(), TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (!z2) {
                        FileUtil.m2956b(C4678o.m2633a().mo52392p(context), C4678o.m2633a().mo52380f(context, 0));
                        C4678o.m2633a().mo52366b(context);
                        return;
                    }
                    return;
                }
            }
            z2 = false;
            TbsDownloader.m2363c(context);
            FileUtil.m2940a(getTbsFolderDir(context), false, "core_share_decouple");
            TbsLog.m2976i("QbSdk", "delete downloaded apk success", true);
            C4678o.f2542a.set(0);
            file = new File(context.getFilesDir(), TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME);
            if (file.exists()) {
            }
            if (!z2) {
            }
        } catch (Throwable th) {
            TbsLog.m2973e("QbSdk", "QbSdk reset exception:" + Log.getStackTraceString(th));
        }
    }

    public static void resetDecoupleCore(Context context) {
        TbsLog.m2974e("QbSdk", "QbSdk resetDecoupleCore!", true);
        try {
            FileUtil.m2954b(C4678o.m2633a().mo52392p(context));
        } catch (Throwable th) {
            TbsLog.m2973e("QbSdk", "QbSdk resetDecoupleCore exception:" + Log.getStackTraceString(th));
        }
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            String substring = str.substring(3);
            f2149z = "0000000000000000".substring(substring.length()) + substring;
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z) {
        f2118B = z;
        TbsLog.m2975i("QbSdk", "setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is " + f2118B);
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z) {
        mDisableUseHostBackupCore = z;
        TbsLog.m2975i("QbSdk", "setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is " + mDisableUseHostBackupCore);
    }

    public static void setDownloadWithoutWifi(boolean z) {
        f2122F = z;
    }

    public static void setNeedInitX5FirstTime(boolean z) {
        f2146w = z;
    }

    public static void setNetLogEncryptionKey(String str) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            try {
                a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "setNetLogEncryptionKey", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setNewDnsHostList(String str) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            try {
                a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "setNewDnsHostList", new Class[0], str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setOnlyDownload(boolean z) {
        f2134k = z;
    }

    public static void setQQBuildNumber(String str) {
        f2117A = str;
    }

    public static void setTBSInstallingStatus(boolean z) {
        f2123G = z;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        f2120D = tbsListener;
    }

    public static void setTbsLogClient(TbsLogClient tbsLogClient) {
        TbsLog.setTbsLogClient(tbsLogClient);
    }

    public static void setUploadCode(Context context, int i) {
        TbsDownloadUpload instance;
        Map<String, Object> map;
        Integer valueOf;
        String str;
        if (i >= 130 && i <= 139) {
            instance = TbsDownloadUpload.getInstance(context);
            map = instance.f2234a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else if (i >= 150 && i <= 159) {
            instance = TbsDownloadUpload.getInstance(context);
            map = instance.f2234a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        } else {
            return;
        }
        map.put(str, valueOf);
        instance.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS);
        if (context == null) {
            return -100;
        }
        C4714w a = C4714w.m2839a();
        a.mo52498a(context);
        if (!a.mo52500b()) {
            TbsCoreLoadStat.getInstance().mo51750a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE);
            Log.e("QbSdk", "startMiniQBToLoadUrl  ret = -102");
            return -102;
        } else if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") && getTbsVersion(context) < 25487) {
            return -101;
        } else {
            int a2 = a.mo52501c().mo52503a(context, str, hashMap, null, valueCallback);
            if (a2 == 0) {
                TbsCoreLoadStat.getInstance().mo51750a(context, 503);
            } else {
                TbsLogReport instance = TbsLogReport.getInstance(context);
                instance.setLoadErrorCode(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "" + a2);
            }
            Log.e("QbSdk", "startMiniQBToLoadUrl  ret = " + a2);
            return a2;
        }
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

    public static boolean startQBToLoadurl(Context context, String str, int i, WebView webView) {
        C4714w a;
        Object invokeStaticMethod;
        IX5WebViewBase iX5WebViewBase;
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        if (webView == null) {
            try {
                String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                if (!((str2 != TbsConfig.APP_WX && str2 != TbsConfig.APP_QQ) || (a = C4714w.m2839a()) == null || !a.mo52500b() || (invokeStaticMethod = a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.smtt.webkit.WebViewList", "getCurrentMainWebviewJustForQQandWechat", new Class[0], new Object[0])) == null || (iX5WebViewBase = (IX5WebViewBase) invokeStaticMethod) == null)) {
                    webView = (WebView) iX5WebViewBase.getView().getParent();
                }
            } catch (Exception unused) {
            }
        }
        return MttLoader.loadUrl(context, str, hashMap, "QbSdk.startQBToLoadurl", webView) == 0;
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
        C4714w a = C4714w.m2839a();
        a.mo52498a(context);
        if (hashMap != null && "5".equals(hashMap.get("PosID")) && a.mo52500b()) {
            Bundle bundle = (Bundle) a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getAdWebViewInfoFromX5Core", new Class[0], new Object[0]);
        }
        if (MttLoader.loadUrl(context, str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
            return a.mo52500b() && (context == null || !context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") || getTbsVersion(context) >= 25487) && a.mo52501c().mo52503a(context, str, hashMap, null, valueCallback) == 0;
        }
        return true;
    }

    public static void unForceSysWebView() {
        f2125b = false;
        TbsLog.m2973e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        synchronized (QbSdk.class) {
        }
        return true;
    }

    public static void uploadNetLog(String str) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            try {
                a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "uploadNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean useSoftWare() {
        Object obj = f2141r;
        if (obj == null) {
            return false;
        }
        Object a = C4752i.m3082a(obj, "useSoftWare", new Class[0], new Object[0]);
        if (a == null) {
            a = C4752i.m3082a(f2141r, "useSoftWare", new Class[]{Integer.TYPE}, Integer.valueOf(C4643a.m2481a()));
        }
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }
}
