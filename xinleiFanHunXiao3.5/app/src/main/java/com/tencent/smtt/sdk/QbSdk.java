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
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import android.webkit.WebIconDatabase;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import androidx.core.provider.FontsContractCompat;
import cn.droidlover.xrichtext.BaseImageLoader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.p129ui.dialog.C8610e;
import com.tencent.smtt.sdk.p129ui.dialog.DialogC8606d;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C8627b;
import com.tencent.smtt.utils.C8653i;
import com.tencent.smtt.utils.C8656l;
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
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.json.JSONArray;
import org.json.JSONObject;

@SuppressLint({"NewApi"})
/* loaded from: classes9.dex */
public class QbSdk {

    /* renamed from: A */
    private static String f3367A = null;

    /* renamed from: B */
    private static boolean f3368B = false;

    /* renamed from: C */
    private static boolean f3369C = true;

    /* renamed from: D */
    private static TbsListener f3370D = null;

    /* renamed from: E */
    private static TbsListener f3371E = null;
    public static final int EXTENSION_INIT_FAILURE = -99999;

    /* renamed from: F */
    private static boolean f3372F = false;
    public static final String FILERADER_MENUDATA = "menuData";

    /* renamed from: G */
    private static boolean f3373G = false;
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

    /* renamed from: b */
    static boolean f3375b = false;

    /* renamed from: c */
    static boolean f3376c = true;

    /* renamed from: d */
    static String f3377d = null;

    /* renamed from: e */
    static boolean f3378e = false;

    /* renamed from: f */
    static long f3379f = 0;

    /* renamed from: g */
    static long f3380g = 0;

    /* renamed from: i */
    static boolean f3382i = true;
    public static boolean isDefaultDialog = false;

    /* renamed from: j */
    static boolean f3383j = true;

    /* renamed from: k */
    static boolean f3384k = false;
    public static boolean mDisableUseHostBackupCore = false;

    /* renamed from: o */
    private static int f3388o = 0;

    /* renamed from: p */
    private static String f3389p = "";

    /* renamed from: q */
    private static Class<?> f3390q = null;

    /* renamed from: r */
    private static Object f3391r = null;

    /* renamed from: s */
    private static boolean f3392s = false;
    public static boolean sIsVersionPrinted = false;

    /* renamed from: t */
    private static String[] f3393t = null;

    /* renamed from: u */
    private static String f3394u = "NULL";

    /* renamed from: v */
    private static String f3395v = "UNKNOWN";

    /* renamed from: w */
    private static boolean f3396w = false;

    /* renamed from: x */
    private static int f3397x = 0;

    /* renamed from: y */
    private static int f3398y = 170;

    /* renamed from: z */
    private static String f3399z;

    /* renamed from: h */
    static Object f3381h = new Object();

    /* renamed from: a */
    static boolean f3374a = false;

    /* renamed from: l */
    static volatile boolean f3385l = f3374a;

    /* renamed from: m */
    static TbsListener f3386m = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.7
        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadFinish(int i) {
            if (TbsDownloader.needDownloadDecoupleCore()) {
                TbsLog.m393i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is true", true);
                TbsDownloader.f3492a = true;
                return;
            }
            TbsLog.m393i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is false", true);
            TbsDownloader.f3492a = false;
            if (QbSdk.f3370D != null) {
                QbSdk.f3370D.onDownloadFinish(i);
            }
            if (QbSdk.f3371E != null) {
                QbSdk.f3371E.onDownloadFinish(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadProgress(int i) {
            if (QbSdk.f3371E != null) {
                QbSdk.f3371E.onDownloadProgress(i);
            }
            if (QbSdk.f3370D != null) {
                QbSdk.f3370D.onDownloadProgress(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onInstallFinish(int i) {
            if (i != 200) {
            }
            boolean z = false;
            QbSdk.setTBSInstallingStatus(false);
            TbsDownloader.f3492a = false;
            if (TbsDownloader.startDecoupleCoreIfNeeded()) {
                z = true;
            }
            TbsDownloader.f3492a = z;
            if (QbSdk.f3370D != null) {
                QbSdk.f3370D.onInstallFinish(i);
            }
            if (QbSdk.f3371E != null) {
                QbSdk.f3371E.onInstallFinish(i);
            }
        }
    };

    /* renamed from: n */
    static Map<String, Object> f3387n = null;

    /* loaded from: classes9.dex */
    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bundle m1040a(Context context, Bundle bundle) throws Exception {
        TbsLogReport instance;
        String str;
        if (!m1043a(context)) {
            instance = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        } else {
            Object a = C8653i.m297a(f3391r, "incrUpdate", new Class[]{Context.class, Bundle.class}, context, bundle);
            if (a != null) {
                return (Bundle) a;
            }
            instance = TbsLogReport.getInstance(context);
            str = "incrUpdate return null!";
        }
        instance.setInstallErrorCode(216, str);
        return null;
    }

    /* renamed from: a */
    private static Bundle m1035a(Context context, Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(TtmlNode.TAG_STYLE, map.get(TtmlNode.TAG_STYLE) == null ? "0" : map.get(TtmlNode.TAG_STYLE));
            try {
                bundle.putInt("topBarBgColor", Color.parseColor(map.get("topBarBgColor")));
            } catch (Exception unused) {
            }
            if (map != null && map.containsKey(FILERADER_MENUDATA)) {
                JSONObject jSONObject = new JSONObject(map.get(FILERADER_MENUDATA));
                JSONArray jSONArray = jSONObject.getJSONArray("menuItems");
                if (jSONArray != null) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    for (int i = 0; i < jSONArray.length() && i < 5; i++) {
                        try {
                            JSONObject jSONObject2 = (JSONObject) jSONArray.get(i);
                            arrayList.add(i, BitmapFactory.decodeResource(context.getResources(), jSONObject2.getInt("iconResId")));
                            jSONObject2.put("iconResId", i);
                        } catch (Exception unused2) {
                        }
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m1037a(Context context, String str, Bundle bundle) {
        if (!m1043a(context)) {
            return Integer.valueOf((int) EXTENSION_INIT_FAILURE);
        }
        Object a = C8653i.m297a(f3391r, "miscCall", new Class[]{String.class, Bundle.class}, str, bundle);
        if (a != null) {
            return a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m1044a() {
        return f3389p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m1039a(Context context, Integer num, Map<Integer, String> map) {
        if (m1043a(context)) {
            C8653i.m297a(f3391r, "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m1038a(Context context, String str) {
        synchronized (QbSdk.class) {
            if (!f3374a) {
                f3374a = true;
                f3395v = "forceSysWebViewInner: " + str;
                TbsLog.m396e("QbSdk", "QbSdk.SysWebViewForcedInner..." + f3395v);
                TbsCoreLoadStat.getInstance().m1017a(context, 401, new Throwable(f3395v));
            }
        }
    }

    /* renamed from: a */
    static boolean m1043a(Context context) {
        try {
            if (f3390q != null) {
                return true;
            }
            File q = C8579o.m732a().m668q(context);
            if (q == null) {
                TbsLog.m396e("QbSdk", "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(q, "tbs_sdk_extension_dex.jar");
            if (!file.exists()) {
                TbsLog.m395e("QbSdk", "QbSdk initExtension (false) dexFile.exists()=false", true);
                return false;
            }
            TbsLog.m394i("QbSdk", "new DexLoader #3 dexFile is " + file.getAbsolutePath());
            C8615w.m526a().m522b(context);
            C8656l.m280a(context);
            f3390q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, q.getAbsolutePath(), getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            return true;
        } catch (Throwable th) {
            TbsLog.m396e("QbSdk", "initExtension sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m1042a(Context context, int i) {
        return m1041a(context, i, (int) BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT);
    }

    /* renamed from: a */
    static boolean m1041a(Context context, int i, int i2) {
        Map<String, Object> map = f3387n;
        if (map == null || !map.containsKey(KEY_SET_SENDREQUEST_AND_UPLOAD) || !f3387n.get(KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            C8579o.m732a().m702b(context, C8561f.f3724a == 0);
            if (!m1028c(context)) {
                return true;
            }
            Object obj = f3391r;
            Class cls = Integer.TYPE;
            Object a = C8653i.m297a(obj, "isX5Disabled", new Class[]{cls, cls, cls}, Integer.valueOf(i), 43967, Integer.valueOf(i2));
            if (a == null) {
                Object obj2 = f3391r;
                Class cls2 = Integer.TYPE;
                a = C8653i.m297a(obj2, "isX5Disabled", new Class[]{cls2, cls2}, Integer.valueOf(i), 43967);
                if (a == null) {
                    return true;
                }
            }
            return ((Boolean) a).booleanValue();
        }
        TbsLog.m394i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
        return true;
    }

    /* renamed from: a */
    private static boolean m1036a(Context context, String str, String str2) {
        return isSuportOpenFile(str2, 2);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m1034a(Context context, boolean z) {
        int i;
        File file;
        TbsCoreLoadStat instance;
        int i2;
        Exception exc;
        TbsLog.initIfNeed(context);
        if (!sIsVersionPrinted) {
            TbsLog.m394i("QbSdk", "svn revision: jnizz; SDK_VERSION_CODE: 43967; SDK_VERSION_NAME: 4.3.0.67");
            sIsVersionPrinted = true;
        }
        if (f3374a && !z) {
            TbsLog.m395e("QbSdk", "QbSdk init: " + f3395v, false);
            TbsCoreLoadStat.getInstance().m1017a(context, 414, new Throwable(f3395v));
            return false;
        } else if (f3375b) {
            TbsLog.m395e("QbSdk", "QbSdk init mIsSysWebViewForcedByOuter = true", true);
            TbsCoreLoadStat.getInstance().m1017a(context, 402, new Throwable(f3394u));
            return false;
        } else {
            if (!f3369C) {
                m1026d(context);
            }
            try {
                File q = C8579o.m732a().m668q(context);
                if (q == null) {
                    TbsLog.m396e("QbSdk", "QbSdk init (false) optDir == null");
                    TbsCoreLoadStat.getInstance().m1017a(context, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                    return false;
                }
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (f3388o == 0 || f3388o == TbsShareManager.m937d(context)) {
                        i = TbsShareManager.m937d(context);
                    } else {
                        f3390q = null;
                        f3391r = null;
                        TbsLog.m396e("QbSdk", "QbSdk init (false) ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY!");
                        TbsCoreLoadStat instance2 = TbsCoreLoadStat.getInstance();
                        instance2.m1017a(context, 302, new Throwable("sTbsVersion: " + f3388o + "; AvailableTbsCoreVersion: " + TbsShareManager.m937d(context)));
                        return false;
                    }
                } else if (f3388o != 0) {
                    i = C8579o.m732a().m712a(true, context);
                    if (f3388o != i) {
                        f3390q = null;
                        f3391r = null;
                        TbsLog.m395e("QbSdk", "QbSdk init (false) not isThirdPartyApp tbsCoreInstalledVer=" + i, true);
                        TbsLog.m395e("QbSdk", "QbSdk init (false) not isThirdPartyApp sTbsVersion=" + f3388o, true);
                        TbsCoreLoadStat instance3 = TbsCoreLoadStat.getInstance();
                        instance3.m1017a(context, 303, new Throwable("sTbsVersion: " + f3388o + "; tbsCoreInstalledVer: " + i));
                        return false;
                    }
                } else {
                    i = 0;
                }
                f3388o = i;
                if (TbsDownloader.m1012a(context, f3388o)) {
                    TbsLog.m394i("QbSdk", "version " + f3388o + " is in blacklist,can not load! return");
                    return false;
                } else if (f3390q != null && f3391r != null) {
                    return true;
                } else {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        file = new File(C8579o.m732a().m668q(context), "tbs_sdk_extension_dex.jar");
                    } else if (TbsShareManager.m930j(context)) {
                        file = new File(TbsShareManager.m939c(context), "tbs_sdk_extension_dex.jar");
                    } else {
                        TbsCoreLoadStat.getInstance().m1017a(context, 304, new Throwable("isShareTbsCoreAvailable false!"));
                        return false;
                    }
                    if (!file.exists()) {
                        TbsLog.m396e("QbSdk", "QbSdk init (false) tbs_sdk_extension_dex.jar is not exist!");
                        int i3 = C8579o.m732a().m678i(context);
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
                        instance.m1017a(context, i2, exc);
                        return false;
                    }
                    String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                    TbsLog.m394i("QbSdk", "QbSdk init optDirExtension #1 is " + hostCorePathAppDefined);
                    TbsLog.m394i("QbSdk", "new DexLoader #1 dexFile is " + file.getAbsolutePath());
                    C8615w.m526a().m522b(context);
                    C8656l.m280a(context);
                    f3390q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    loadTBSSDKExtension(context, file.getParent());
                    C8653i.m297a(f3391r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
                    return true;
                }
            } catch (Throwable th) {
                TbsLog.m396e("QbSdk", "QbSdk init Throwable: " + Log.getStackTraceString(th));
                TbsCoreLoadStat.getInstance().m1017a(context, 306, th);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0149 -> B:125:0x014b). Please submit an issue!!! */
    /* renamed from: a */
    public static boolean m1033a(Context context, boolean z, boolean z2) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        Throwable th;
        int i2;
        int disabledCoreVersion = TbsPVConfig.getInstance(context).getDisabledCoreVersion();
        boolean z3 = false;
        if (disabledCoreVersion != 0 && disabledCoreVersion == C8579o.m732a().m678i(context)) {
            TbsLog.m396e("QbSdk", "force use sys by remote switch");
            return false;
        } else if (TbsShareManager.isThirdPartyApp(context) && !TbsShareManager.m931i(context)) {
            TbsCoreLoadStat.getInstance().m1018a(context, 302);
            return false;
        } else if (!m1034a(context, z)) {
            TbsLog.m396e("QbSdk", "QbSdk.init failure!");
            return false;
        } else {
            boolean z4 = true;
            Object a = C8653i.m297a(f3391r, "canLoadX5Core", new Class[]{Integer.TYPE}, 43967);
            if (a == null) {
                Object a2 = C8653i.m297a(f3391r, "canLoadX5", new Class[]{Integer.TYPE}, Integer.valueOf(C8544a.m883a()));
                if (a2 == null) {
                    TbsCoreLoadStat.getInstance().m1018a(context, 308);
                } else if ((a2 instanceof String) && ((String) a2).equalsIgnoreCase("AuthenticationFail")) {
                    return false;
                } else {
                    if (a2 instanceof Boolean) {
                        f3388o = C8561f.m817d();
                        boolean a3 = m1042a(context, C8561f.m817d());
                        Boolean bool = (Boolean) a2;
                        if (!bool.booleanValue() || a3) {
                            z4 = false;
                        }
                        if (!z4) {
                            TbsLog.m396e(TbsListener.tag_load_error, "318");
                            TbsLog.m389w(TbsListener.tag_load_error, "isX5Disable:" + a3);
                            TbsLog.m389w(TbsListener.tag_load_error, "(Boolean) ret:" + bool);
                        }
                        return z4;
                    }
                }
            } else if ((a instanceof String) && ((String) a).equalsIgnoreCase("AuthenticationFail")) {
                return false;
            } else {
                if (!(a instanceof Bundle)) {
                    TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
                    instance.m1017a(context, 330, new Throwable("" + a));
                    TbsLog.m396e(TbsListener.tag_load_error, "ret not instance of bundle");
                    return false;
                }
                Bundle bundle = (Bundle) a;
                if (bundle.isEmpty()) {
                    TbsCoreLoadStat instance2 = TbsCoreLoadStat.getInstance();
                    instance2.m1017a(context, 331, new Throwable("" + a));
                    TbsLog.m396e(TbsListener.tag_load_error, "empty bundle");
                    return false;
                }
                try {
                    i = bundle.getInt(FontsContractCompat.Columns.RESULT_CODE, -1);
                } catch (Exception e) {
                    TbsLog.m396e("QbSdk", "bundle.getInt(KEY_RESULT_CODE) error : " + e.toString());
                    i = -1;
                }
                z3 = i == 0;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    C8561f.m825a(TbsShareManager.m937d(context));
                    f3389p = String.valueOf(TbsShareManager.m937d(context));
                    if (f3389p.length() == 5) {
                        f3389p = "0" + f3389p;
                    }
                    if (f3389p.length() != 6) {
                        f3389p = "";
                    }
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 12) {
                            f3389p = bundle.getString("tbs_core_version", "0");
                        } else {
                            f3389p = bundle.getString("tbs_core_version");
                            if (f3389p == null) {
                                f3389p = "0";
                            }
                        }
                    } catch (Exception unused) {
                        f3389p = "0";
                    }
                    try {
                        f3388o = Integer.parseInt(f3389p);
                    } catch (NumberFormatException unused2) {
                        f3388o = 0;
                    }
                    C8561f.m825a(f3388o);
                    int i3 = f3388o;
                    if (i3 == 0) {
                        TbsCoreLoadStat.getInstance().m1017a(context, 307, new Throwable("sTbsVersion is 0"));
                        return false;
                    }
                    if ((i3 <= 0 || i3 > 25442) && f3388o != 25472) {
                        z4 = false;
                    }
                    if (z4) {
                        TbsLog.m396e(TbsDownloader.LOGTAG, "is_obsolete --> delete old core:" + f3388o);
                        FileUtil.m412b(C8579o.m732a().m668q(context));
                        TbsCoreLoadStat instance3 = TbsCoreLoadStat.getInstance();
                        instance3.m1017a(context, 307, new Throwable("is_obsolete --> delete old core:" + f3388o));
                        return false;
                    }
                }
                try {
                    f3393t = bundle.getStringArray("tbs_jarfiles");
                    if (!(f3393t instanceof String[])) {
                        TbsCoreLoadStat instance4 = TbsCoreLoadStat.getInstance();
                        instance4.m1017a(context, 307, new Throwable("sJarFiles not instanceof String[]: " + f3393t));
                        return false;
                    }
                    try {
                        f3377d = bundle.getString("tbs_librarypath");
                        Object obj = null;
                        if (i != 0) {
                            try {
                                obj = C8653i.m297a(f3391r, "getErrorCodeForLogReport", new Class[0], new Object[0]);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (i != -2) {
                            if (i != -1) {
                                if (i != 0) {
                                    TbsCoreLoadStat instance5 = TbsCoreLoadStat.getInstance();
                                    instance5.m1017a(context, 415, new Throwable("detail: " + obj + "errcode" + i));
                                }
                            } else if (obj instanceof Integer) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = ((Integer) obj).intValue();
                                th = new Throwable("detail: " + obj);
                            } else {
                                TbsCoreLoadStat instance6 = TbsCoreLoadStat.getInstance();
                                instance6.m1017a(context, 307, new Throwable("detail: " + obj));
                            }
                        } else if (obj instanceof Integer) {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = ((Integer) obj).intValue();
                            th = new Throwable("detail: " + obj);
                        } else {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = 404;
                            th = new Throwable("detail: " + obj);
                        }
                        tbsCoreLoadStat.m1017a(context, i2, th);
                    } catch (Exception unused3) {
                        return false;
                    }
                } catch (Throwable th2) {
                    TbsCoreLoadStat.getInstance().m1017a(context, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, th2);
                    return false;
                }
            }
            if (!z3) {
                TbsLog.m396e(TbsListener.tag_load_error, "319");
            }
            return z3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static String m1031b() {
        Object invokeStaticMethod;
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b() || (invokeStaticMethod = a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0])) == null || !(invokeStaticMethod instanceof String)) {
            return null;
        }
        return (String) invokeStaticMethod;
    }

    /* renamed from: b */
    static boolean m1030b(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return false;
        }
        try {
            if (!context.getApplicationInfo().packageName.contains("com.tencent.portfolio")) {
                return true;
            }
            TbsLog.m394i("QbSdk", "clearPluginConfigFile #1");
            String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            String str = context.getPackageManager().getPackageInfo("com.tencent.portfolio", 0).versionName;
            TbsLog.m394i("QbSdk", "clearPluginConfigFile oldAppVersionName is " + string + " newAppVersionName is " + str);
            if (string == null || string.contains(str) || (sharedPreferences = context.getSharedPreferences("plugin_setting", 0)) == null) {
                return true;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            TbsLog.m394i("QbSdk", "clearPluginConfigFile done");
            return true;
        } catch (Throwable th) {
            TbsLog.m394i("QbSdk", "clearPluginConfigFile error is " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m1028c(Context context) {
        File file;
        try {
            if (f3390q != null) {
                return true;
            }
            File q = C8579o.m732a().m668q(context);
            if (q == null) {
                TbsLog.m396e("QbSdk", "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(C8579o.m732a().m668q(context), "tbs_sdk_extension_dex.jar");
            } else if (TbsShareManager.m930j(context)) {
                file = new File(TbsShareManager.m939c(context), "tbs_sdk_extension_dex.jar");
            } else {
                TbsCoreLoadStat.getInstance().m1018a(context, 304);
                return false;
            }
            if (!file.exists()) {
                TbsCoreLoadStat.getInstance().m1017a(context, 406, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
                return false;
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
            TbsLog.m394i("QbSdk", "QbSdk init optDirExtension #3 is " + hostCorePathAppDefined);
            TbsLog.m394i("QbSdk", "new DexLoader #4 dexFile is " + file.getAbsolutePath());
            C8615w.m526a().m522b(context);
            C8656l.m280a(context);
            f3390q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            C8653i.m297a(f3391r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
            return true;
        } catch (Throwable th) {
            TbsLog.m396e("QbSdk", "initForX5DisableConfig sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean canLoadVideo(Context context) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        Object a = C8653i.m297a(f3391r, "canLoadVideo", new Class[]{Integer.TYPE}, 0);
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
        tbsCoreLoadStat.m1018a(context, i);
        if (a != null) {
        }
    }

    public static boolean canLoadX5(Context context) {
        return m1033a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && Build.VERSION.SDK_INT == 19) {
                return true;
            }
            if (f3390q == null) {
                File q = C8579o.m732a().m668q(context);
                if (q == null) {
                    TbsLog.m396e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.m939c(context), "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    TbsLog.m395e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                TbsLog.m394i("QbSdk", "QbSdk init optDirExtension #2 is " + hostCorePathAppDefined);
                TbsLog.m394i("QbSdk", "new DexLoader #2 dexFile is " + file.getAbsolutePath());
                C8615w.m526a().m522b(context);
                C8656l.m280a(context);
                f3390q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                if (f3391r == null) {
                    if (TbsShareManager.m935e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                        return false;
                    }
                    loadTBSSDKExtension(context, file.getParent());
                }
            }
            Object a = C8653i.m297a(f3391r, "canLoadX5CoreForThirdApp", new Class[0], new Object[0]);
            if (a == null || !(a instanceof Boolean)) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable th) {
            TbsLog.m396e("QbSdk", "canLoadX5FirstTimeThirdApp sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    public static void canOpenFile(final Context context, final String str, final ValueCallback<Boolean> valueCallback) {
        new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C8615w a = C8615w.m526a();
                a.m525a(context);
                final boolean a2 = a.m523b() ? a.m521c().m516a(context, str) : false;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.smtt.sdk.QbSdk.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        valueCallback.onReceiveValue(Boolean.valueOf(a2));
                    }
                });
            }
        }.start();
    }

    public static boolean canOpenMimeFileType(Context context, String str) {
        m1034a(context, false);
        return false;
    }

    public static boolean canOpenWebPlus(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream;
        if (f3397x == 0) {
            f3397x = C8544a.m883a();
        }
        TbsLog.m394i("QbSdk", "canOpenWebPlus - totalRAM: " + f3397x);
        boolean z = false;
        if (Build.VERSION.SDK_INT < 7 || f3397x < f3398y || context == null) {
            return false;
        }
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(C8579o.m732a().m668q(context), "tbs.conf")));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("android_sdk_max_supported");
                String property2 = properties.getProperty("android_sdk_min_supported");
                int parseInt = Integer.parseInt(property);
                int parseInt2 = Integer.parseInt(property2);
                int parseInt3 = Integer.parseInt(Build.VERSION.SDK);
                if (parseInt3 <= parseInt && parseInt3 >= parseInt2) {
                    int parseInt4 = Integer.parseInt(properties.getProperty("tbs_core_version"));
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused) {
                    }
                    try {
                        fileInputStream = new FileInputStream(new File(C8579o.m666s(context), "tbs_extension.conf"));
                    } catch (Throwable unused2) {
                        fileInputStream = null;
                    }
                    try {
                        Properties properties2 = new Properties();
                        properties2.load(fileInputStream);
                        int parseInt5 = Integer.parseInt(properties2.getProperty("tbs_local_version"));
                        int parseInt6 = Integer.parseInt(properties2.getProperty(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE_FOR_SWITCH));
                        if (parseInt4 != 88888888 && parseInt5 != 88888888 && parseInt4 <= parseInt5 && parseInt4 == parseInt5 && ((parseInt6 <= 0 || parseInt6 == C8627b.m359d(context)) && Boolean.parseBoolean(properties2.getProperty("x5_disabled")))) {
                            if (!TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_SWITCH_BACKUPCORE_ENABLE, false)) {
                                z = true;
                            }
                        }
                    } catch (Throwable unused3) {
                        try {
                            TbsLog.m394i("QbSdk", "canOpenWebPlus - isX5Disabled Exception");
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
                    try {
                        fileInputStream.close();
                    } catch (Exception unused5) {
                        return !z;
                    }
                }
                TbsLog.m394i("QbSdk", "canOpenWebPlus - sdkVersion: " + parseInt3);
                try {
                    bufferedInputStream.close();
                } catch (Exception unused6) {
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    TbsLog.m394i("QbSdk", "canOpenWebPlus - canLoadX5 Exception");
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
        }
    }

    public static boolean canUseVideoFeatrue(Context context, int i) {
        Object a = C8653i.m297a(f3391r, "canUseVideoFeatrue", new Class[]{Integer.TYPE}, Integer.valueOf(i));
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
            if (!TextUtils.isEmpty(context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), "androidx.core.content.FileProvider"), 0).authority)) {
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
        if (context != null && !C8656l.m278b(context)) {
            TbsLog.m396e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
            TbsCoreLoadStat.getInstance().m1018a(context, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
            forceSysWebView();
        }
    }

    public static void clear(Context context) {
    }

    public static void clearAllDefaultBrowser(Context context) {
        context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0).edit().clear().commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void clearAllWebViewCache(Context context, boolean z) {
        Throwable th;
        TbsLog.m394i("QbSdk", "clearAllWebViewCache(" + context + ", " + z + ")");
        boolean z2 = false;
        try {
            if (new WebView(context).getWebViewClientExtension() != null) {
                try {
                    C8615w a = C8615w.m526a();
                    if (a != null && a.m523b()) {
                        a.m521c().m514a(context, z);
                    }
                    z2 = true;
                } catch (Throwable th2) {
                    th = th2;
                    z2 = true;
                    TbsLog.m396e("QbSdk", "clearAllWebViewCache exception 2 -- " + Log.getStackTraceString(th));
                    if (!z2) {
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
        }
        if (!z2) {
            TbsLog.m394i("QbSdk", "is_in_x5_mode --> no need to clear system webview!");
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
            TbsLog.m396e("QbSdk", "clearAllWebViewCache exception 1 -- " + Log.getStackTraceString(th4));
        }
    }

    public static void clearDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        String e = C8610e.m539e(str);
        if (TextUtils.isEmpty(e)) {
            e = "*/*";
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.remove("key_tbs_picked_default_browser_" + e).commit();
    }

    public static void closeFileReader(Context context) {
        C8615w a = C8615w.m526a();
        a.m525a(context);
        if (a.m523b()) {
            a.m521c().m463p();
        }
    }

    public static String closeNetLogAndSavaToLocal() {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            try {
                Object invokeStaticMethod = a.m521c().m503b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "closeNetLogAndSavaToLocal", new Class[0], new Object[0]);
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
            C8653i.m297a(f3391r, "continueLoadSo", new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        C8615w a;
        if (!(context == null || TbsDownloader.getOverSea(context) || isMiniQBShortCutExist(context, str, str2) || (a = C8615w.m526a()) == null || !a.m523b())) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            }
            DexLoader b = a.m521c().m503b();
            TbsLog.m396e("QbSdk", "qbsdk createMiniQBShortCut");
            Object invokeStaticMethod = b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            TbsLog.m396e("QbSdk", "qbsdk after createMiniQBShortCut ret: " + invokeStaticMethod);
            if (invokeStaticMethod != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m1026d(Context context) {
        int i;
        int i2;
        int i3;
        String str;
        Throwable th;
        int i4;
        f3369C = true;
        int i5 = 0;
        SharedPreferences sharedPreferences = null;
        try {
            sharedPreferences = Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
            i4 = sharedPreferences.getInt("tbs_preload_x5_recorder", -1);
            if (i4 >= 0) {
                i4++;
                if (i4 <= 4) {
                    i2 = i4;
                } else {
                    return;
                }
            } else {
                i2 = -1;
            }
            try {
                i = C8579o.m732a().m678i(context);
            } catch (Throwable th2) {
                th = th2;
                i = -1;
                TbsLog.m396e("QbSdk", "tbs_preload_x5_counter Inc exception:" + Log.getStackTraceString(th));
                i3 = -1;
                if (i3 <= 3) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            i2 = -1;
        }
        if (i > 0) {
            if (i4 <= 4) {
                try {
                    sharedPreferences.edit().putInt("tbs_preload_x5_recorder", i4).commit();
                } catch (Throwable th4) {
                    th = th4;
                    TbsLog.m396e("QbSdk", "tbs_preload_x5_counter Inc exception:" + Log.getStackTraceString(th));
                    i3 = -1;
                    if (i3 <= 3) {
                    }
                }
            }
            int i6 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
            if (i6 >= 0) {
                i3 = i6 + 1;
                sharedPreferences.edit().putInt("tbs_preload_x5_counter", i3).commit();
                if (i3 <= 3) {
                    try {
                        int i7 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (i7 == i) {
                            FileUtil.m424a(C8579o.m732a().m668q(context), false);
                            File a = C8577m.m754a(context).m757a();
                            if (a != null) {
                                FileUtil.m424a(a, false);
                            }
                            str = "QbSdk - preload_x5_check: tbs core " + i + " is deleted!";
                        } else {
                            str = "QbSdk - preload_x5_check -- reset exception core_ver:" + i + "; value:" + i7;
                        }
                        TbsLog.m396e("QbSdk", str);
                        edit.putInt("tbs_precheck_disable_version", i7);
                        edit.commit();
                        return;
                    } catch (Throwable th5) {
                        TbsLog.m396e("QbSdk", "tbs_preload_x5_counter disable version exception:" + Log.getStackTraceString(th5));
                        return;
                    }
                } else {
                    if (i2 <= 0 || i2 > 3) {
                        i5 = -1;
                    } else {
                        TbsLog.m394i("QbSdk", "QbSdk - preload_x5_check -- before creation!");
                        C8615w.m526a().m525a(context);
                        TbsLog.m394i("QbSdk", "QbSdk - preload_x5_check -- after creation!");
                    }
                    try {
                        int i8 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
                        if (i8 > 0) {
                            sharedPreferences.edit().putInt("tbs_preload_x5_counter", i8 - 1).commit();
                        }
                    } catch (Throwable th6) {
                        TbsLog.m396e("QbSdk", "tbs_preload_x5_counter Dec exception:" + Log.getStackTraceString(th6));
                    }
                    TbsLog.m394i("QbSdk", "QbSdk -- preload_x5_check result:" + i5);
                    return;
                }
            }
            i3 = -1;
            if (i3 <= 3) {
            }
        }
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        C8615w a;
        return (context == null || TbsDownloader.getOverSea(context) || (a = C8615w.m526a()) == null || !a.m523b() || a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) == null) ? false : true;
    }

    public static void disAllowThirdAppDownload() {
        f3376c = false;
    }

    public static void disableAutoCreateX5Webview() {
        f3383j = false;
    }

    public static void fileInfoDetect(Context context, String str, ValueCallback<String> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            try {
                a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, ValueCallback.class}, context, str, valueCallback);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void forceSysWebView() {
        f3375b = true;
        f3394u = "SysWebViewForcedByOuter: " + Log.getStackTraceString(new Throwable());
        TbsLog.m396e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
    }

    public static long getApkFileSize(Context context) {
        if (context != null) {
            return TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
        }
        return 0L;
    }

    public static String getCurrentProcessName(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        byte[] bArr;
        int i;
        try {
            try {
                fileInputStream = new FileInputStream("/proc/self/cmdline");
                try {
                    bArr = new byte[256];
                    i = 0;
                    while (true) {
                        int read = fileInputStream.read();
                        if (read <= 0 || i >= bArr.length) {
                            break;
                        }
                        i++;
                        bArr[i] = (byte) read;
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
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (i > 0) {
            String str = new String(bArr, 0, i, "UTF-8");
            try {
                fileInputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            return str;
        }
        fileInputStream.close();
        return null;
    }

    public static String[] getDexLoaderFileList(Context context, Context context2, String str) {
        String[] strArr = f3393t;
        if (strArr instanceof String[]) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                strArr2[i] = str + f3393t[i];
            }
            return strArr2;
        }
        Object a = C8653i.m297a(f3391r, "getJarFiles", new Class[]{Context.class, Context.class, String.class}, context, context2, str);
        if (!(a instanceof String[])) {
            a = new String[]{""};
        }
        return (String[]) a;
    }

    public static boolean getDownloadWithoutWifi() {
        return f3372F;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return f3375b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        String str;
        Object obj = f3391r;
        if (obj == null) {
            str = "getJarFilesAndLibraryPath sExtensionObj is null";
        } else {
            Bundle bundle = (Bundle) C8653i.m297a(obj, "canLoadX5CoreAndNotLoadSo", new Class[]{Integer.TYPE}, 43967);
            if (bundle == null) {
                str = "getJarFilesAndLibraryPath bundle is null and coreverison is " + C8579o.m732a().m712a(true, context);
            } else {
                f3393t = bundle.getStringArray("tbs_jarfiles");
                f3377d = bundle.getString("tbs_librarypath");
                return true;
            }
        }
        TbsLog.m394i("QbSdk", str);
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        C8615w a = C8615w.m526a();
        a.m525a(context);
        if (a == null || !a.m523b()) {
            return null;
        }
        return a.m521c().m487f();
    }

    public static boolean getOnlyDownload() {
        return f3384k;
    }

    public static String getQQBuildNumber() {
        return f3367A;
    }

    public static Map<String, Object> getSettings() {
        return f3387n;
    }

    public static boolean getTBSInstalling() {
        return f3373G;
    }

    public static String getTID() {
        return f3399z;
    }

    public static File getTbsFolderDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (C8627b.m360d()) {
                return context.getDir("tbs_64", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context.getDir("tbs", 0);
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.m933g(context);
    }

    public static int getTbsSdkVersion() {
        return 43967;
    }

    public static int getTbsVersion(Context context) {
        return TbsShareManager.isThirdPartyApp(context) ? TbsShareManager.m942a(context, false) : C8579o.m732a().m678i(context);
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.m942a(context, false);
        }
        int j = C8579o.m732a().m676j(context);
        if (j == 0 && C8577m.m754a(context).m746c() == 3) {
            reset(context);
        }
        return j;
    }

    public static int getTmpDirTbsVersion(Context context) {
        if (C8577m.m754a(context).m746c() == 2) {
            return C8579o.m732a().m689e(context, 0);
        }
        if (C8577m.m754a(context).m747b("copy_status") == 1) {
            return C8579o.m732a().m689e(context, 1);
        }
        return 0;
    }

    public static void initBuglyAsync(boolean z) {
        f3382i = z;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        String str;
        if (f3390q == null) {
            File q = C8579o.m732a().m668q(context);
            if (q == null) {
                str = "QbSdk initForinitAndNotLoadSo optDir == null";
            } else {
                File file = new File(q, "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    str = "QbSdk initForinitAndNotLoadSo dexFile.exists()=false";
                } else {
                    String absolutePath = q.getAbsolutePath();
                    C8615w.m526a().m522b(context);
                    C8656l.m280a(context);
                    f3390q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, absolutePath, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    return;
                }
            }
            Log.e("QbSdk", str);
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map<String, Object> map2 = f3387n;
        if (map2 == null) {
            f3387n = map;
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
            TbsLog.m396e("QbSdk", "initX5Environment,context=null");
            return;
        }
        m1030b(context);
        f3371E = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.5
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
            C8579o.m732a().m702b(context, C8561f.f3724a == 0);
        }
        TbsDownloader.needDownload(context, false, false, true, new TbsDownloader.TbsDownloaderCallback() { // from class: com.tencent.smtt.sdk.QbSdk.6
            @Override // com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback
            public void onNeedDownloadFinish(boolean z, int i) {
                if (TbsShareManager.findCoreForThirdPartyApp(context) == 0 && !TbsShareManager.getCoreDisabled()) {
                    TbsShareManager.forceToLoadX5ForThirdApp(context, false);
                }
                if (QbSdk.f3382i && TbsShareManager.isThirdPartyApp(context)) {
                    TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
                }
                QbSdk.preInit(context, preInitCallback);
            }
        });
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        C8561f a = C8561f.m822a(true);
        a.m824a(context, false, false);
        if (a == null || !a.m821b()) {
            return false;
        }
        return a.m826a().m595a(context, str, str2, bundle);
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
                C8615w a = C8615w.m526a();
                if (a != null && a.m523b() && a.m521c().m515a(context, str, null, str2, null) == 0) {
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
        String e = C8610e.m539e(str);
        if (TextUtils.isEmpty(e)) {
            e = "*/*";
        }
        return sharedPreferences.contains("key_tbs_picked_default_browser_" + e);
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        C8615w a;
        Object invokeStaticMethod;
        if (context == null || TbsDownloader.getOverSea(context) || (a = C8615w.m526a()) == null || !a.m523b() || (invokeStaticMethod = a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str)) == null) {
            return false;
        }
        Boolean bool = false;
        if (invokeStaticMethod instanceof Boolean) {
            bool = (Boolean) invokeStaticMethod;
        }
        return bool.booleanValue();
    }

    public static boolean isNeedInitX5FirstTime() {
        return f3396w;
    }

    public static boolean isSuportOpenFile(String str, int i) {
        List asList;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {"rar", ArchiveStreamFactory.ZIP, ArchiveStreamFactory.TAR, "bz2", CompressorStreamFactory.GZIP, ArchiveStreamFactory.SEVEN_Z, "doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub", "chm", PayResultp.HTML, "htm", "xml", "mht", "url", "ini", "log", "bat", "php", "js", "lrc", "jpg", "jpeg", "png", "gif", "bmp", "tiff", "webp", "mp3", "m4a", "aac", "amr", "wav", "ogg", "mid", "ra", "wma", "mpga", "ape", "flac", "RTSP", "RTP", "SDP", "RTMP", "mp4", "flv", "avi", "3gp", "3gpp", "webm", "ts", "ogv", "m3u8", "asf", "wmv", "rmvb", "rm", "f4v", "dat", "mov", "mpg", "mkv", "mpeg", "mpeg1", "mpeg2", "xvid", "dvd", "vcd", "vob", "divx"};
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
        C8561f a = C8561f.m822a(false);
        return a != null && a.m814g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if (C8577m.m754a(context).m746c() == 2) {
            return false;
        }
        if (!m1028c(context)) {
            return true;
        }
        int i = C8579o.m732a().m678i(context);
        Object obj = f3391r;
        Class cls = Integer.TYPE;
        Object a = C8653i.m297a(obj, "isX5DisabledSync", new Class[]{cls, cls}, Integer.valueOf(i), 43967);
        if (a != null) {
            return ((Boolean) a).booleanValue();
        }
        return true;
    }

    public static void loadTBSSDKExtension(Context context, String str) {
        Constructor<?> constructor;
        boolean z;
        Object newInstance;
        if (f3391r == null) {
            synchronized (QbSdk.class) {
                if (f3391r == null) {
                    if (f3390q == null) {
                        TbsLog.m394i("QbSdk", "QbSdk loadTBSSDKExtension sExtensionClass is null");
                    }
                    try {
                        constructor = f3390q.getConstructor(Context.class, Context.class, String.class, String.class, String.class);
                        z = true;
                    } catch (Throwable unused) {
                        constructor = null;
                        z = false;
                    }
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        Context e = TbsShareManager.m935e(context);
                        if (e == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                            TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                            return;
                        }
                        if (context.getApplicationContext() != null) {
                            context = context.getApplicationContext();
                        }
                        newInstance = !z ? e == null ? f3390q.getConstructor(Context.class, Context.class, String.class).newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null) : f3390q.getConstructor(Context.class, Context.class).newInstance(context, e) : constructor.newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null);
                    } else if (!z) {
                        Constructor<?> constructor2 = f3390q.getConstructor(Context.class, Context.class);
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
                    f3391r = newInstance;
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
            String e = C8610e.m539e(str);
            isDefaultDialog = false;
            DialogC8606d dVar = new DialogC8606d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a = dVar.m560a();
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
                new AlertDialog.Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.tencent.smtt.sdk.QbSdk.10
                    @Override // android.content.DialogInterface.OnClickListener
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
                dVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tencent.smtt.sdk.QbSdk.2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        ValueCallback valueCallback2 = ValueCallback.this;
                        if (valueCallback2 != null) {
                            valueCallback2.onReceiveValue("TbsReaderDialogClosed");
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
        TbsCoreLoadStat.getInstance().m1018a(context, 505);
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
                Uri a = FileProvider.m446a(context, str);
                if (a == null) {
                    valueCallback.onReceiveValue("uri failed");
                    return -6;
                }
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                context.startActivity(intent);
                TbsCoreLoadStat.getInstance().m1018a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
                Log.e("QbSdk", "open openFileReader ret = 4");
                return 4;
            }
            if (!MttLoader.isBrowserInstalled(context)) {
                str2 = "openFileReader QQ browser not installed";
            } else if (!m1036a(context, str, substring)) {
                Log.e("QbSdk", "openFileReader open in QB isQBSupport: false  ret = 3");
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsCoreLoadStat.getInstance().m1018a(context, 507);
                return 3;
            } else if (startQBForDoc(context, str, 4, 0, substring, m1035a(context, hashMap))) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue("open QB");
                }
                TbsCoreLoadStat.getInstance().m1018a(context, 507);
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
            TbsCoreLoadStat.getInstance().m1018a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue("filepath error");
        }
        TbsCoreLoadStat.getInstance().m1018a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
        Log.e("QbSdk", "open openFileReader filepath error ret -1");
        return -1;
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        String str2;
        if (context != null && !context.getApplicationInfo().packageName.equals("com.tencent.qim") && !context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            String e = C8610e.m539e(str);
            if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            Uri a = FileProvider.m446a(context, str);
            if (a == null) {
                TbsLog.m394i("QbSdk", "openFileReaderListWithQBDownload,uri failed");
                valueCallback.onReceiveValue("uri failed");
                return;
            }
            TbsLog.m394i("QbSdk", "openFileReaderListWithQBDownload,fileUri:" + str + ",mimeType:" + e);
            intent.setDataAndType(a, e);
            isDefaultDialog = false;
            DialogC8606d dVar = new DialogC8606d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a2 = dVar.m560a();
            TbsLog.m394i("QbSdk", "openFileReaderListWithQBDownload,defaultBrowser:" + a2);
            if (a2 != null && !TextUtils.isEmpty(a2) && a2.startsWith("extraMenuEvent:")) {
                TbsLog.m394i("QbSdk", "openFileReaderListWithQBDownload, is default extra menu action");
                valueCallback.onReceiveValue(a2);
            } else if (a2 != null && !TextUtils.isEmpty(a2) && checkApkExist(context, a2)) {
                TbsLog.m394i("QbSdk", "openFileReaderListWithQBDownload, is default normal menu action");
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
                    TbsLog.m394i("QbSdk", "isDefaultDialog=true");
                    if (valueCallback != null) {
                        TbsLog.m394i("QbSdk", "isDefaultDialog=true, can not open");
                        str2 = "can not open";
                        valueCallback.onReceiveValue(str2);
                    }
                } else {
                    try {
                        TbsLog.m394i("QbSdk", "isDefaultDialog=false,try to open dialog");
                        dVar.show();
                        dVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tencent.smtt.sdk.QbSdk.9
                            @Override // android.content.DialogInterface.OnDismissListener
                            public void onDismiss(DialogInterface dialogInterface) {
                                ValueCallback valueCallback2 = ValueCallback.this;
                                if (valueCallback2 != null) {
                                    valueCallback2.onReceiveValue("TbsReaderDialogClosed");
                                }
                            }
                        });
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        TbsLog.m394i("QbSdk", "isDefaultDialog=false,try to open dialog, but failed");
                        str2 = "TbsReaderDialogClosed";
                    }
                }
                TbsLog.m394i("QbSdk", "unexpected return, dialogBuilder not show!");
            } else {
                new AlertDialog.Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.tencent.smtt.sdk.QbSdk.8
                    @Override // android.content.DialogInterface.OnClickListener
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
        TbsLog.m394i("QbSdk", "open openFileReader startMiniQBToLoadUrl filepath = " + str);
        if (!checkContentProviderPrivilage(context)) {
            return -1;
        }
        if (str != null) {
            String lowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            if (!MttLoader.isBrowserInstalled(context)) {
                TbsLog.m394i("QbSdk", "openFileReader QQ browser not installed");
                return -4;
            } else if (!m1036a(context, str, lowerCase)) {
                TbsLog.m394i("QbSdk", "openFileReader open in QB isQBSupport: false");
                return -2;
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
                hashMap.put("PosID", Integer.toString(4));
                if (MttLoader.openDocWithQb(context, str, 0, lowerCase, str2, hashMap, null)) {
                    return 0;
                }
                TbsLog.m394i("QbSdk", "openFileReader startQBForDoc return false");
                return -3;
            }
        } else {
            TbsLog.m394i("QbSdk", "open openFileReader filepath error");
            return -5;
        }
    }

    public static void openNetLog(String str) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            try {
                a.m521c().m503b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "openNetLog", new Class[]{String.class}, str);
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
            TbsLog.m394i("QbSdk", "preInit -- processName: " + getCurrentProcessName(context));
            TbsLog.m394i("QbSdk", "preInit -- stack: " + Log.getStackTraceString(new Throwable("#")));
            f3385l = f3374a;
            if (!f3392s) {
                final Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.QbSdk.3
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
                        if (r4 != null) goto L_0x0019;
                     */
                    @Override // android.os.Handler
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void handleMessage(Message message) {
                        PreInitCallback preInitCallback2;
                        C8616x c;
                        PreInitCallback preInitCallback3;
                        int i = message.what;
                        boolean z = true;
                        if (i == 1) {
                            boolean unused = QbSdk.f3368B = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.DISABLE_UNPREINIT);
                            if (QbSdk.f3383j && (c = C8615w.m526a().m521c()) != null) {
                                c.m517a(context);
                            }
                            preInitCallback2 = preInitCallback;
                        } else if (i == 2) {
                            preInitCallback2 = preInitCallback;
                            if (preInitCallback2 != null) {
                                z = false;
                                preInitCallback2.onViewInitFinished(z);
                            }
                            TbsLog.writeLogToDisk();
                        } else if (i == 3 && (preInitCallback3 = preInitCallback) != null) {
                            preInitCallback3.onCoreInitFinished();
                        }
                    }
                };
                Thread thread = new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.4
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        int a = C8579o.m732a().m712a(true, context);
                        TbsDownloader.setAppContext(context);
                        TbsLog.m394i("QbSdk", "QbSdk preinit ver is " + a);
                        if (a == 0) {
                            C8579o.m732a().m702b(context, true);
                        }
                        TbsLog.m394i("QbSdk", "preInit -- prepare initAndLoadSo");
                        C8561f.m822a(true).m824a(context, false, false);
                        C8615w a2 = C8615w.m526a();
                        a2.m525a(context);
                        boolean b = a2.m523b();
                        handler.sendEmptyMessage(3);
                        if (!b) {
                            handler.sendEmptyMessage(2);
                        } else {
                            handler.sendEmptyMessage(1);
                        }
                    }
                };
                thread.setName("tbs_preinit");
                thread.setPriority(10);
                thread.start();
                f3392s = true;
            }
        }
    }

    public static void reset(Context context) {
        reset(context, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0014, B:12:0x002e, B:14:0x0059, B:16:0x005e), top: B:20:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #0 {all -> 0x0079, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0014, B:12:0x002e, B:14:0x0059, B:16:0x005e), top: B:20:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void reset(Context context, boolean z) {
        boolean z2;
        File file;
        TbsLog.m395e("QbSdk", "QbSdk reset!", true);
        try {
            TbsDownloader.stopDownload();
            if (z && !TbsShareManager.isThirdPartyApp(context)) {
                int h = C8579o.m732a().m680h(context);
                int i = C8579o.m732a().m678i(context);
                if (h > 43300 && h != i) {
                    z2 = true;
                    TbsDownloader.m996c(context);
                    FileUtil.m423a(getTbsFolderDir(context), false, "core_share_decouple");
                    TbsLog.m393i("QbSdk", "delete downloaded apk success", true);
                    C8579o.f3792a.set(0);
                    file = new File(context.getFilesDir(), TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (!z2) {
                        FileUtil.m411b(C8579o.m732a().m669p(context), C8579o.m732a().m685f(context, 0));
                        C8579o.m732a().m710b(context);
                        return;
                    }
                    return;
                }
            }
            z2 = false;
            TbsDownloader.m996c(context);
            FileUtil.m423a(getTbsFolderDir(context), false, "core_share_decouple");
            TbsLog.m393i("QbSdk", "delete downloaded apk success", true);
            C8579o.f3792a.set(0);
            file = new File(context.getFilesDir(), TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME);
            if (file.exists()) {
            }
            if (!z2) {
            }
        } catch (Throwable th) {
            TbsLog.m396e("QbSdk", "QbSdk reset exception:" + Log.getStackTraceString(th));
        }
    }

    public static void resetDecoupleCore(Context context) {
        TbsLog.m395e("QbSdk", "QbSdk resetDecoupleCore!", true);
        try {
            FileUtil.m412b(C8579o.m732a().m669p(context));
        } catch (Throwable th) {
            TbsLog.m396e("QbSdk", "QbSdk resetDecoupleCore exception:" + Log.getStackTraceString(th));
        }
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            String substring = str.substring(3);
            f3399z = "0000000000000000".substring(substring.length()) + substring;
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z) {
        f3368B = z;
        TbsLog.m394i("QbSdk", "setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is " + f3368B);
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z) {
        mDisableUseHostBackupCore = z;
        TbsLog.m394i("QbSdk", "setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is " + mDisableUseHostBackupCore);
    }

    public static void setDownloadWithoutWifi(boolean z) {
        f3372F = z;
    }

    public static void setNeedInitX5FirstTime(boolean z) {
        f3396w = z;
    }

    public static void setNetLogEncryptionKey(String str) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            try {
                a.m521c().m503b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "setNetLogEncryptionKey", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setNewDnsHostList(String str) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            try {
                a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "setNewDnsHostList", new Class[0], str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setOnlyDownload(boolean z) {
        f3384k = z;
    }

    public static void setQQBuildNumber(String str) {
        f3367A = str;
    }

    public static void setTBSInstallingStatus(boolean z) {
        f3373G = z;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        f3370D = tbsListener;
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
            map = instance.f3484a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else if (i >= 150 && i <= 159) {
            instance = TbsDownloadUpload.getInstance(context);
            map = instance.f3484a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        } else {
            return;
        }
        map.put(str, valueOf);
        instance.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().m1018a(context, 501);
        if (context == null) {
            return -100;
        }
        C8615w a = C8615w.m526a();
        a.m525a(context);
        if (!a.m523b()) {
            TbsCoreLoadStat.getInstance().m1018a(context, 502);
            Log.e("QbSdk", "startMiniQBToLoadUrl  ret = -102");
            return -102;
        } else if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") && getTbsVersion(context) < 25487) {
            return -101;
        } else {
            int a2 = a.m521c().m515a(context, str, hashMap, null, valueCallback);
            if (a2 == 0) {
                TbsCoreLoadStat.getInstance().m1018a(context, 503);
            } else {
                TbsLogReport instance = TbsLogReport.getInstance(context);
                instance.setLoadErrorCode(504, "" + a2);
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
        C8615w a;
        Object invokeStaticMethod;
        IX5WebViewBase iX5WebViewBase;
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        if (webView == null) {
            try {
                String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                if (!((str2 != TbsConfig.APP_WX && str2 != TbsConfig.APP_QQ) || (a = C8615w.m526a()) == null || !a.m523b() || (invokeStaticMethod = a.m521c().m503b().invokeStaticMethod("com.tencent.smtt.webkit.WebViewList", "getCurrentMainWebviewJustForQQandWechat", new Class[0], new Object[0])) == null || (iX5WebViewBase = (IX5WebViewBase) invokeStaticMethod) == null)) {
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
        C8615w a = C8615w.m526a();
        a.m525a(context);
        if (hashMap != null && "5".equals(hashMap.get("PosID")) && a.m523b()) {
            Bundle bundle = (Bundle) a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getAdWebViewInfoFromX5Core", new Class[0], new Object[0]);
        }
        if (MttLoader.loadUrl(context, str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
            return a.m523b() && (context == null || !context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") || getTbsVersion(context) >= 25487) && a.m521c().m515a(context, str, hashMap, null, valueCallback) == 0;
        }
        return true;
    }

    public static void unForceSysWebView() {
        f3375b = false;
        TbsLog.m396e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        synchronized (QbSdk.class) {
        }
        return true;
    }

    public static void uploadNetLog(String str) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            try {
                a.m521c().m503b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "uploadNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean useSoftWare() {
        Object obj = f3391r;
        if (obj == null) {
            return false;
        }
        Object a = C8653i.m297a(obj, "useSoftWare", new Class[0], new Object[0]);
        if (a == null) {
            a = C8653i.m297a(f3391r, "useSoftWare", new Class[]{Integer.TYPE}, Integer.valueOf(C8544a.m883a()));
        }
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }
}
