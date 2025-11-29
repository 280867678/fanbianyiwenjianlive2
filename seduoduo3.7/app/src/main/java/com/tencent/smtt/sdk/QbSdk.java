package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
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
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.server.p371pm.installer.PackageHelper;
import com.tencent.smtt.export.external.DexClassLoaderProvider;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.p378ui.dialog.C4861e;
import com.tencent.smtt.sdk.p378ui.dialog.DialogC4857d;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C4876b;
import com.tencent.smtt.utils.C4902i;
import com.tencent.smtt.utils.C4905l;
import com.tencent.smtt.utils.FileProvider;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.TbsLogClient;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@SuppressLint({"NewApi"})
/* loaded from: classes2.dex */
public class QbSdk {
    public static final int EXTENSION_INIT_FAILURE = -99999;
    public static final String FILERADER_MENUDATA = "menuData";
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
    public static boolean f33195b = false;

    /* renamed from: c */
    public static boolean f33196c = true;

    /* renamed from: d */
    public static String f33197d = null;

    /* renamed from: e */
    public static boolean f33198e = false;

    /* renamed from: f */
    public static long f33199f = 0;

    /* renamed from: g */
    public static long f33200g = 0;

    /* renamed from: o */
    public static int f33208o = 0;

    /* renamed from: p */
    public static String f33209p = "";

    /* renamed from: q */
    public static Class<?> f33210q = null;

    /* renamed from: r */
    public static Object f33211r = null;

    /* renamed from: s */
    public static boolean f33212s = false;
    public static boolean sIsVersionPrinted = false;

    /* renamed from: t */
    public static String[] f33213t = null;

    /* renamed from: u */
    public static String f33214u = "NULL";

    /* renamed from: v */
    public static String f33215v = "UNKNOWN";

    /* renamed from: h */
    public static Object f33201h = new Object();
    public static boolean isDefaultDialog = false;

    /* renamed from: w */
    public static boolean f33216w = false;

    /* renamed from: i */
    public static boolean f33202i = true;

    /* renamed from: j */
    public static boolean f33203j = true;

    /* renamed from: k */
    public static boolean f33204k = false;

    /* renamed from: x */
    public static int f33217x = 0;

    /* renamed from: y */
    public static int f33218y = TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE;

    /* renamed from: z */
    public static String f33219z = null;

    /* renamed from: A */
    public static String f33187A = null;

    /* renamed from: a */
    public static boolean f33194a = false;

    /* renamed from: l */
    public static volatile boolean f33205l = f33194a;
    public static boolean mDisableUseHostBackupCore = false;

    /* renamed from: B */
    public static boolean f33188B = false;

    /* renamed from: C */
    public static boolean f33189C = true;

    /* renamed from: D */
    public static TbsListener f33190D = null;

    /* renamed from: E */
    public static TbsListener f33191E = null;

    /* renamed from: F */
    public static boolean f33192F = false;

    /* renamed from: G */
    public static boolean f33193G = false;

    /* renamed from: m */
    public static TbsListener f33206m = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.7
        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadFinish(int i) {
            if (TbsDownloader.needDownloadDecoupleCore()) {
                TbsLog.m7611i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is true", true);
                TbsDownloader.f33313a = true;
                return;
            }
            TbsLog.m7611i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is false", true);
            TbsDownloader.f33313a = false;
            if (QbSdk.f33190D != null) {
                QbSdk.f33190D.onDownloadFinish(i);
            }
            if (QbSdk.f33191E != null) {
                QbSdk.f33191E.onDownloadFinish(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadProgress(int i) {
            if (QbSdk.f33191E != null) {
                QbSdk.f33191E.onDownloadProgress(i);
            }
            if (QbSdk.f33190D != null) {
                QbSdk.f33190D.onDownloadProgress(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onInstallFinish(int i) {
            if (i != 200) {
            }
            boolean z = false;
            QbSdk.setTBSInstallingStatus(false);
            TbsDownloader.f33313a = false;
            if (TbsDownloader.startDecoupleCoreIfNeeded()) {
                z = true;
            }
            TbsDownloader.f33313a = z;
            if (QbSdk.f33190D != null) {
                QbSdk.f33190D.onInstallFinish(i);
            }
            if (QbSdk.f33191E != null) {
                QbSdk.f33191E.onInstallFinish(i);
            }
        }
    };
    public static String KEY_SET_SENDREQUEST_AND_UPLOAD = "SET_SENDREQUEST_AND_UPLOAD";

    /* renamed from: n */
    public static Map<String, Object> f33207n = null;

    /* loaded from: classes2.dex */
    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    /* renamed from: a */
    public static Bundle m8200a(Context context, Bundle bundle) throws Exception {
        TbsLogReport tbsLogReport;
        String str;
        if (!m8203a(context)) {
            tbsLogReport = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        } else {
            Object a = C4902i.m7518a(f33211r, "incrUpdate", new Class[]{Context.class, Bundle.class}, context, bundle);
            if (a != null) {
                return (Bundle) a;
            }
            tbsLogReport = TbsLogReport.getInstance(context);
            str = "incrUpdate return null!";
        }
        tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_ERROR, str);
        return null;
    }

    /* renamed from: a */
    public static Bundle m8196a(Context context, Map<String, String> map) {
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

    /* renamed from: a */
    public static Object m8198a(Context context, String str, Bundle bundle) {
        if (!m8203a(context)) {
            return Integer.valueOf((int) EXTENSION_INIT_FAILURE);
        }
        Object a = C4902i.m7518a(f33211r, "miscCall", new Class[]{String.class, Bundle.class}, str, bundle);
        if (a != null) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public static String m8204a() {
        return f33209p;
    }

    /* renamed from: a */
    public static synchronized void m8199a(Context context, String str) {
        synchronized (QbSdk.class) {
            if (!f33194a) {
                f33194a = true;
                f33215v = "forceSysWebViewInner: " + str;
                TbsLog.m7614e("QbSdk", "QbSdk.SysWebViewForcedInner..." + f33215v);
                TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER, new Throwable(f33215v));
            }
        }
    }

    /* renamed from: a */
    public static boolean m8203a(Context context) {
        try {
            if (f33210q != null) {
                return true;
            }
            File q = C4828m.m7949a().m7885q(context);
            if (q == null) {
                TbsLog.m7614e("QbSdk", "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(q, "tbs_sdk_extension_dex.jar");
            if (!file.exists()) {
                TbsLog.m7613e("QbSdk", "QbSdk initExtension (false) dexFile.exists()=false", true);
                return false;
            }
            TbsLog.m7612i("QbSdk", "new DexLoader #3 dexFile is " + file.getAbsolutePath());
            C4851u.m7803a().m7799b(context);
            C4905l.m7501a(context);
            f33210q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, q.getAbsolutePath(), getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            return true;
        } catch (Throwable th) {
            TbsLog.m7614e("QbSdk", "initExtension sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m8202a(Context context, int i) {
        return m8201a(context, i, 20000);
    }

    /* renamed from: a */
    public static boolean m8201a(Context context, int i, int i2) {
        Map<String, Object> map = f33207n;
        if (map == null || !map.containsKey(KEY_SET_SENDREQUEST_AND_UPLOAD) || !f33207n.get(KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            C4828m.m7949a().m7919b(context, C4810d.f33492a == 0);
            if (!m8189c(context)) {
                return true;
            }
            Object obj = f33211r;
            Class cls = Integer.TYPE;
            Object a = C4902i.m7518a(obj, "isX5Disabled", new Class[]{cls, cls, cls}, Integer.valueOf(i), 43939, Integer.valueOf(i2));
            if (a == null) {
                Object obj2 = f33211r;
                Class cls2 = Integer.TYPE;
                a = C4902i.m7518a(obj2, "isX5Disabled", new Class[]{cls2, cls2}, Integer.valueOf(i), 43939);
                if (a == null) {
                    return true;
                }
            }
            return ((Boolean) a).booleanValue();
        }
        TbsLog.m7612i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
        return true;
    }

    /* renamed from: a */
    public static boolean m8197a(Context context, String str, String str2) {
        return isSuportOpenFile(str2, 2);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static boolean m8195a(Context context, boolean z) {
        int i;
        File file;
        TbsCoreLoadStat tbsCoreLoadStat;
        int i2;
        Exception exc;
        TbsLog.initIfNeed(context);
        if (!sIsVersionPrinted) {
            TbsLog.m7612i("QbSdk", "svn revision: jnizz; SDK_VERSION_CODE: 43939; SDK_VERSION_NAME: 4.3.0.39");
            sIsVersionPrinted = true;
        }
        if (f33194a && !z) {
            TbsLog.m7613e("QbSdk", "QbSdk init: " + f33215v, false);
            TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED, new Throwable(f33215v));
            return false;
        } else if (f33195b) {
            TbsLog.m7613e("QbSdk", "QbSdk init mIsSysWebViewForcedByOuter = true", true);
            TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable(f33214u));
            return false;
        } else {
            if (!f33189C) {
                m8187d(context);
            }
            try {
                File q = C4828m.m7949a().m7885q(context);
                if (q == null) {
                    TbsLog.m7614e("QbSdk", "QbSdk init (false) optDir == null");
                    TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                    return false;
                }
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (f33208o == 0 || f33208o == TbsShareManager.m8098d(context)) {
                        i = TbsShareManager.m8098d(context);
                    } else {
                        f33210q = null;
                        f33211r = null;
                        TbsLog.m7614e("QbSdk", "QbSdk init (false) ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY!");
                        TbsCoreLoadStat tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat2.m8178a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, new Throwable("sTbsVersion: " + f33208o + "; AvailableTbsCoreVersion: " + TbsShareManager.m8098d(context)));
                        return false;
                    }
                } else if (f33208o != 0) {
                    i = C4828m.m7949a().m7929a(true, context);
                    if (f33208o != i) {
                        f33210q = null;
                        f33211r = null;
                        TbsLog.m7613e("QbSdk", "QbSdk init (false) not isThirdPartyApp tbsCoreInstalledVer=" + i, true);
                        TbsLog.m7613e("QbSdk", "QbSdk init (false) not isThirdPartyApp sTbsVersion=" + f33208o, true);
                        TbsCoreLoadStat tbsCoreLoadStat3 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat3.m8178a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, new Throwable("sTbsVersion: " + f33208o + "; tbsCoreInstalledVer: " + i));
                        return false;
                    }
                } else {
                    i = 0;
                }
                f33208o = i;
                if (TbsDownloader.m8173a(context, f33208o)) {
                    TbsLog.m7612i("QbSdk", "version " + f33208o + " is in blacklist,can not load! return");
                    return false;
                } else if (f33210q != null && f33211r != null) {
                    return true;
                } else {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        file = new File(C4828m.m7949a().m7885q(context), "tbs_sdk_extension_dex.jar");
                    } else if (TbsShareManager.m8091j(context)) {
                        file = new File(TbsShareManager.m8100c(context), "tbs_sdk_extension_dex.jar");
                    } else {
                        TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, new Throwable("isShareTbsCoreAvailable false!"));
                        return false;
                    }
                    if (!file.exists()) {
                        TbsLog.m7614e("QbSdk", "QbSdk init (false) tbs_sdk_extension_dex.jar is not exist!");
                        int i3 = C4828m.m7949a().m7895i(context);
                        if (new File(file.getParentFile(), DexClassLoaderProvider.LAST_DEX_NAME).exists()) {
                            if (i3 > 0) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITH_CORE;
                                exc = new Exception("tbs_sdk_extension_dex not exist(with fusion dex)!" + i3);
                            } else {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITHOUT_CORE;
                                exc = new Exception("tbs_sdk_extension_dex not exist(with fusion dex)!" + i3);
                            }
                        } else if (i3 > 0) {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = TbsListener.ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITH_CORE;
                            exc = new Exception("tbs_sdk_extension_dex not exist(without fusion dex)!" + i3);
                        } else {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = TbsListener.ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITHOUT_CORE;
                            exc = new Exception("tbs_sdk_extension_dex not exist(without fusion dex)!" + i3);
                        }
                        tbsCoreLoadStat.m8178a(context, i2, exc);
                        return false;
                    }
                    String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                    TbsLog.m7612i("QbSdk", "QbSdk init optDirExtension #1 is " + hostCorePathAppDefined);
                    TbsLog.m7612i("QbSdk", "new DexLoader #1 dexFile is " + file.getAbsolutePath());
                    C4851u.m7803a().m7799b(context);
                    C4905l.m7501a(context);
                    f33210q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    loadTBSSDKExtension(context, file.getParent());
                    C4902i.m7518a(f33211r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
                    return true;
                }
            } catch (Throwable th) {
                TbsLog.m7614e("QbSdk", "QbSdk init Throwable: " + Log.getStackTraceString(th));
                TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, th);
                return false;
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0149 -> B:127:0x014b). Please submit an issue!!! */
    /* renamed from: a */
    public static boolean m8194a(Context context, boolean z, boolean z2) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        Throwable th;
        int i2;
        int disabledCoreVersion = TbsPVConfig.getInstance(context).getDisabledCoreVersion();
        boolean z3 = false;
        if (disabledCoreVersion != 0 && disabledCoreVersion == C4828m.m7949a().m7895i(context)) {
            TbsLog.m7614e("QbSdk", "force use sys by remote switch");
            return false;
        } else if (TbsShareManager.isThirdPartyApp(context) && !TbsShareManager.m8092i(context)) {
            TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY);
            return false;
        } else if (!m8195a(context, z)) {
            TbsLog.m7614e("QbSdk", "QbSdk.init failure!");
            return false;
        } else {
            boolean z4 = true;
            Object a = C4902i.m7518a(f33211r, "canLoadX5Core", new Class[]{Integer.TYPE}, 43939);
            if (a == null) {
                Object a2 = C4902i.m7518a(f33211r, "canLoadX5", new Class[]{Integer.TYPE}, Integer.valueOf(C4807a.m8044a()));
                if (a2 == null) {
                    TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL);
                } else if ((a2 instanceof String) && ((String) a2).equalsIgnoreCase("AuthenticationFail")) {
                    return false;
                } else {
                    if (a2 instanceof Boolean) {
                        f33208o = C4810d.m8031d();
                        boolean a3 = m8202a(context, C4810d.m8031d());
                        Boolean bool = (Boolean) a2;
                        if (!bool.booleanValue() || a3) {
                            z4 = false;
                        }
                        if (!z4) {
                            TbsLog.m7614e(TbsListener.tag_load_error, "318");
                            TbsLog.m7608w(TbsListener.tag_load_error, "isX5Disable:" + a3);
                            TbsLog.m7608w(TbsListener.tag_load_error, "(Boolean) ret:" + bool);
                        }
                        return z4;
                    }
                }
            } else if ((a instanceof String) && ((String) a).equalsIgnoreCase("AuthenticationFail")) {
                return false;
            } else {
                if (!(a instanceof Bundle)) {
                    TbsCoreLoadStat tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                    tbsCoreLoadStat2.m8178a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, new Throwable("" + a));
                    TbsLog.m7614e(TbsListener.tag_load_error, "ret not instance of bundle");
                    return false;
                }
                Bundle bundle = (Bundle) a;
                if (bundle.isEmpty()) {
                    TbsCoreLoadStat tbsCoreLoadStat3 = TbsCoreLoadStat.getInstance();
                    tbsCoreLoadStat3.m8178a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_EMPTY_BUNDLE, new Throwable("" + a));
                    TbsLog.m7614e(TbsListener.tag_load_error, "empty bundle");
                    return false;
                }
                try {
                    i = bundle.getInt("result_code", -1);
                } catch (Exception e) {
                    TbsLog.m7614e("QbSdk", "bundle.getInt(KEY_RESULT_CODE) error : " + e.toString());
                    i = -1;
                }
                boolean z5 = i == 0;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    C4810d.m8039a(TbsShareManager.m8098d(context));
                    f33209p = String.valueOf(TbsShareManager.m8098d(context));
                    if (f33209p.length() == 5) {
                        f33209p = "0" + f33209p;
                    }
                    if (f33209p.length() != 6) {
                        f33209p = "";
                    }
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 12) {
                            f33209p = bundle.getString("tbs_core_version", "0");
                        } else {
                            f33209p = bundle.getString("tbs_core_version");
                            if (f33209p == null) {
                                f33209p = "0";
                            }
                        }
                    } catch (Exception unused) {
                        f33209p = "0";
                    }
                    try {
                        f33208o = Integer.parseInt(f33209p);
                    } catch (NumberFormatException unused2) {
                        f33208o = 0;
                    }
                    C4810d.m8039a(f33208o);
                    int i3 = f33208o;
                    if (i3 == 0) {
                        TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("sTbsVersion is 0"));
                        return false;
                    }
                    if ((i3 <= 0 || i3 > 25442) && f33208o != 25472) {
                        z4 = false;
                    }
                    if (z4) {
                        TbsLog.m7614e(TbsDownloader.LOGTAG, "is_obsolete --> delete old core:" + f33208o);
                        FileUtil.m7630b(C4828m.m7949a().m7885q(context));
                        TbsCoreLoadStat tbsCoreLoadStat4 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat4.m8178a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("is_obsolete --> delete old core:" + f33208o));
                        return false;
                    }
                }
                try {
                    f33213t = bundle.getStringArray("tbs_jarfiles");
                    if (!(f33213t instanceof String[])) {
                        TbsCoreLoadStat tbsCoreLoadStat5 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat5.m8178a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("sJarFiles not instanceof String[]: " + f33213t));
                        return false;
                    }
                    try {
                        f33197d = bundle.getString("tbs_librarypath");
                        Object obj = null;
                        if (i != 0) {
                            try {
                                obj = C4902i.m7518a(f33211r, "getErrorCodeForLogReport", new Class[0], new Object[0]);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (i != -2) {
                            if (i != -1) {
                                if (i != 0) {
                                    TbsCoreLoadStat tbsCoreLoadStat6 = TbsCoreLoadStat.getInstance();
                                    tbsCoreLoadStat6.m8178a(context, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, new Throwable("detail: " + obj + "errcode" + i));
                                }
                            } else if (obj instanceof Integer) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = ((Integer) obj).intValue();
                                th = new Throwable("detail: " + obj);
                            } else {
                                TbsCoreLoadStat tbsCoreLoadStat7 = TbsCoreLoadStat.getInstance();
                                tbsCoreLoadStat7.m8178a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("detail: " + obj));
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
                        tbsCoreLoadStat.m8178a(context, i2, th);
                        z3 = z5;
                    } catch (Exception unused3) {
                        return false;
                    }
                } catch (Throwable th2) {
                    TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, th2);
                    return false;
                }
            }
            if (!z3) {
                TbsLog.m7614e(TbsListener.tag_load_error, "319");
            }
            return z3;
        }
    }

    /* renamed from: b */
    public static String m8192b() {
        Object invokeStaticMethod;
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b() || (invokeStaticMethod = a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0])) == null || !(invokeStaticMethod instanceof String)) {
            return null;
        }
        return (String) invokeStaticMethod;
    }

    /* renamed from: b */
    public static boolean m8191b(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return false;
        }
        try {
            if (!context.getApplicationInfo().packageName.contains("com.tencent.portfolio")) {
                return true;
            }
            TbsLog.m7612i("QbSdk", "clearPluginConfigFile #1");
            String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            String str = context.getPackageManager().getPackageInfo("com.tencent.portfolio", 0).versionName;
            TbsLog.m7612i("QbSdk", "clearPluginConfigFile oldAppVersionName is " + string + " newAppVersionName is " + str);
            if (string == null || string.contains(str) || (sharedPreferences = context.getSharedPreferences("plugin_setting", 0)) == null) {
                return true;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            TbsLog.m7612i("QbSdk", "clearPluginConfigFile done");
            return true;
        } catch (Throwable th) {
            TbsLog.m7612i("QbSdk", "clearPluginConfigFile error is " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m8189c(Context context) {
        File file;
        try {
            if (f33210q != null) {
                return true;
            }
            File q = C4828m.m7949a().m7885q(context);
            if (q == null) {
                TbsLog.m7614e("QbSdk", "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(C4828m.m7949a().m7885q(context), "tbs_sdk_extension_dex.jar");
            } else if (TbsShareManager.m8091j(context)) {
                file = new File(TbsShareManager.m8100c(context), "tbs_sdk_extension_dex.jar");
            } else {
                TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE);
                return false;
            }
            if (!file.exists()) {
                TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
                return false;
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
            TbsLog.m7612i("QbSdk", "QbSdk init optDirExtension #3 is " + hostCorePathAppDefined);
            TbsLog.m7612i("QbSdk", "new DexLoader #4 dexFile is " + file.getAbsolutePath());
            C4851u.m7803a().m7799b(context);
            C4905l.m7501a(context);
            f33210q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            C4902i.m7518a(f33211r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
            return true;
        } catch (Throwable th) {
            TbsLog.m7614e("QbSdk", "initForX5DisableConfig sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean canLoadVideo(android.content.Context r5) {
        /*
            java.lang.Object r0 = com.tencent.smtt.sdk.QbSdk.f33211r
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]
            java.lang.Class r3 = java.lang.Integer.TYPE
            r4 = 0
            r2[r4] = r3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r1[r4] = r3
            java.lang.String r3 = "canLoadVideo"
            java.lang.Object r0 = com.tencent.smtt.utils.C4902i.m7518a(r0, r3, r2, r1)
            if (r0 == 0) goto L2a
            r1 = r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L33
            com.tencent.smtt.sdk.TbsCoreLoadStat r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance()
            r2 = 313(0x139, float:4.39E-43)
            goto L30
        L2a:
            com.tencent.smtt.sdk.TbsCoreLoadStat r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance()
            r2 = 314(0x13a, float:4.4E-43)
        L30:
            r1.m8179a(r5, r2)
        L33:
            if (r0 != 0) goto L36
            goto L3c
        L36:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
        L3c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.canLoadVideo(android.content.Context):boolean");
    }

    public static boolean canLoadX5(Context context) {
        return m8194a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && Build.VERSION.SDK_INT == 19) {
                return true;
            }
            if (f33210q == null) {
                File q = C4828m.m7949a().m7885q(context);
                if (q == null) {
                    TbsLog.m7614e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.m8100c(context), "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    TbsLog.m7613e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                TbsLog.m7612i("QbSdk", "QbSdk init optDirExtension #2 is " + hostCorePathAppDefined);
                TbsLog.m7612i("QbSdk", "new DexLoader #2 dexFile is " + file.getAbsolutePath());
                C4851u.m7803a().m7799b(context);
                C4905l.m7501a(context);
                f33210q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                if (f33211r == null) {
                    if (TbsShareManager.m8096e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                        return false;
                    }
                    loadTBSSDKExtension(context, file.getParent());
                }
            }
            Object a = C4902i.m7518a(f33211r, "canLoadX5CoreForThirdApp", new Class[0], new Object[0]);
            if (a == null || !(a instanceof Boolean)) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable th) {
            TbsLog.m7614e("QbSdk", "canLoadX5FirstTimeThirdApp sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    public static void canOpenFile(final Context context, final String str, final ValueCallback<Boolean> valueCallback) {
        new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C4851u a = C4851u.m7803a();
                a.m7802a(context);
                final boolean a2 = a.m7800b() ? a.m7798c().m7734a(context, str) : false;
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
        if (!m8195a(context, false)) {
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:38:0x00e8 in {1, 4, 10, 16, 18, 24, 26, 31, 36, 37, 39, 44, 45, 47, 49, 50, 52, 53, 55, 58, 61, 62, 64, 65, 66} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:281)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:233)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static boolean canOpenWebPlus(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.canOpenWebPlus(android.content.Context):boolean");
    }

    public static boolean canUseVideoFeatrue(Context context, int i) {
        Object a = C4902i.m7518a(f33211r, "canUseVideoFeatrue", new Class[]{Integer.TYPE}, Integer.valueOf(i));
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
        if (context != null && !C4905l.m7499b(context)) {
            TbsLog.m7614e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
            TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
            forceSysWebView();
        }
    }

    public static void clear(Context context) {
    }

    public static void clearAllDefaultBrowser(Context context) {
        context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0).edit().clear().commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void clearAllWebViewCache(android.content.Context r6, boolean r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "clearAllWebViewCache("
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "QbSdk"
            com.tencent.smtt.utils.TbsLog.m7612i(r1, r0)
            r0 = 1
            r2 = 0
            com.tencent.smtt.sdk.WebView r3 = new com.tencent.smtt.sdk.WebView     // Catch: java.lang.Throwable -> L48
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L48
            com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension r3 = r3.getWebViewClientExtension()     // Catch: java.lang.Throwable -> L48
            if (r3 == 0) goto L64
            com.tencent.smtt.sdk.u r2 = com.tencent.smtt.sdk.C4851u.m7803a()     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L43
            boolean r3 = r2.m7800b()     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L43
            com.tencent.smtt.sdk.v r2 = r2.m7798c()     // Catch: java.lang.Throwable -> L45
            r2.m7732a(r6, r7)     // Catch: java.lang.Throwable -> L45
        L43:
            r2 = 1
            goto L64
        L45:
            r2 = move-exception
            r3 = 1
            goto L4b
        L48:
            r3 = move-exception
            r2 = r3
            r3 = 0
        L4b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "clearAllWebViewCache exception 2 -- "
            r4.append(r5)
            java.lang.String r2 = android.util.Log.getStackTraceString(r2)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.tencent.smtt.utils.TbsLog.m7614e(r1, r2)
            r2 = r3
        L64:
            if (r2 == 0) goto L6c
            java.lang.String r6 = "is_in_x5_mode --> no need to clear system webview!"
            com.tencent.smtt.utils.TbsLog.m7612i(r1, r6)
            return
        L6c:
            android.webkit.WebView r2 = new android.webkit.WebView     // Catch: java.lang.Throwable -> Lb9
            r2.<init>(r6)     // Catch: java.lang.Throwable -> Lb9
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lb9
            r4 = 11
            if (r3 < r4) goto L86
            java.lang.String r3 = "searchBoxJavaBridge_"
            r2.removeJavascriptInterface(r3)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r3 = "accessibility"
            r2.removeJavascriptInterface(r3)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r3 = "accessibilityTraversal"
            r2.removeJavascriptInterface(r3)     // Catch: java.lang.Throwable -> Lb9
        L86:
            r2.clearCache(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r7 == 0) goto L95
            android.webkit.CookieSyncManager.createInstance(r6)     // Catch: java.lang.Throwable -> Lb9
            android.webkit.CookieManager r7 = android.webkit.CookieManager.getInstance()     // Catch: java.lang.Throwable -> Lb9
            r7.removeAllCookie()     // Catch: java.lang.Throwable -> Lb9
        L95:
            android.webkit.WebViewDatabase r7 = android.webkit.WebViewDatabase.getInstance(r6)     // Catch: java.lang.Throwable -> Lb9
            r7.clearUsernamePassword()     // Catch: java.lang.Throwable -> Lb9
            android.webkit.WebViewDatabase r7 = android.webkit.WebViewDatabase.getInstance(r6)     // Catch: java.lang.Throwable -> Lb9
            r7.clearHttpAuthUsernamePassword()     // Catch: java.lang.Throwable -> Lb9
            android.webkit.WebViewDatabase r6 = android.webkit.WebViewDatabase.getInstance(r6)     // Catch: java.lang.Throwable -> Lb9
            r6.clearFormData()     // Catch: java.lang.Throwable -> Lb9
            android.webkit.WebStorage r6 = android.webkit.WebStorage.getInstance()     // Catch: java.lang.Throwable -> Lb9
            r6.deleteAllData()     // Catch: java.lang.Throwable -> Lb9
            android.webkit.WebIconDatabase r6 = android.webkit.WebIconDatabase.getInstance()     // Catch: java.lang.Throwable -> Lb9
            r6.removeAllIcons()     // Catch: java.lang.Throwable -> Lb9
            goto Ld2
        Lb9:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "clearAllWebViewCache exception 1 -- "
            r7.append(r0)
            java.lang.String r6 = android.util.Log.getStackTraceString(r6)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.tencent.smtt.utils.TbsLog.m7614e(r1, r6)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.clearAllWebViewCache(android.content.Context, boolean):void");
    }

    public static void clearDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        String d = C4861e.m7746d(str);
        if (TextUtils.isEmpty(d)) {
            d = "*/*";
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.remove("key_tbs_picked_default_browser_" + d).commit();
    }

    public static void closeFileReader(Context context) {
        C4851u a = C4851u.m7803a();
        a.m7802a(context);
        if (a.m7800b()) {
            a.m7798c().m7681p();
        }
    }

    public static String closeNetLogAndSavaToLocal() {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            try {
                Object invokeStaticMethod = a.m7798c().m7721b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "closeNetLogAndSavaToLocal", new Class[0], new Object[0]);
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
            C4902i.m7518a(f33211r, "continueLoadSo", new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        C4851u a;
        if (!(context == null || TbsDownloader.getOverSea(context) || isMiniQBShortCutExist(context, str, str2) || (a = C4851u.m7803a()) == null || !a.m7800b())) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            }
            DexLoader b = a.m7798c().m7721b();
            TbsLog.m7614e("QbSdk", "qbsdk createMiniQBShortCut");
            Object invokeStaticMethod = b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            TbsLog.m7614e("QbSdk", "qbsdk after createMiniQBShortCut ret: " + invokeStaticMethod);
            if (invokeStaticMethod != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8187d(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.m8187d(android.content.Context):void");
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        C4851u a;
        return (context == null || TbsDownloader.getOverSea(context) || (a = C4851u.m7803a()) == null || !a.m7800b() || a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) == null) ? false : true;
    }

    public static void disAllowThirdAppDownload() {
        f33196c = false;
    }

    public static void disableAutoCreateX5Webview() {
        f33203j = false;
    }

    public static void fileInfoDetect(Context context, String str, ValueCallback<String> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            try {
                a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, ValueCallback.class}, context, str, valueCallback);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void forceSysWebView() {
        f33195b = true;
        f33214u = "SysWebViewForcedByOuter: " + Log.getStackTraceString(new Throwable());
        TbsLog.m7614e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
    }

    public static long getApkFileSize(Context context) {
        if (context != null) {
            return TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
        }
        return 0L;
    }

    public static String getCurrentProcessName(Context context) {
        try {
            int myPid = Process.myPid();
            String str = "";
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService(ServiceManagerNative.ACTIVITY)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == myPid) {
                    str = runningAppProcessInfo.processName;
                }
            }
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String[] getDexLoaderFileList(Context context, Context context2, String str) {
        String[] strArr = f33213t;
        if (strArr instanceof String[]) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                strArr2[i] = str + f33213t[i];
            }
            return strArr2;
        }
        Object a = C4902i.m7518a(f33211r, "getJarFiles", new Class[]{Context.class, Context.class, String.class}, context, context2, str);
        if (!(a instanceof String[])) {
            a = new String[]{""};
        }
        return (String[]) a;
    }

    public static boolean getDownloadWithoutWifi() {
        return f33192F;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return f33195b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        String str;
        Object obj = f33211r;
        if (obj == null) {
            str = "getJarFilesAndLibraryPath sExtensionObj is null";
        } else {
            Bundle bundle = (Bundle) C4902i.m7518a(obj, "canLoadX5CoreAndNotLoadSo", new Class[]{Integer.TYPE}, 43939);
            if (bundle == null) {
                str = "getJarFilesAndLibraryPath bundle is null and coreverison is " + C4828m.m7949a().m7929a(true, context);
            } else {
                f33213t = bundle.getStringArray("tbs_jarfiles");
                f33197d = bundle.getString("tbs_librarypath");
                return true;
            }
        }
        TbsLog.m7612i("QbSdk", str);
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        C4851u a = C4851u.m7803a();
        a.m7802a(context);
        if (a == null || !a.m7800b()) {
            return null;
        }
        return a.m7798c().m7705f();
    }

    public static boolean getOnlyDownload() {
        return f33204k;
    }

    public static String getQQBuildNumber() {
        return f33187A;
    }

    public static Map<String, Object> getSettings() {
        return f33207n;
    }

    public static boolean getTBSInstalling() {
        return f33193G;
    }

    public static String getTID() {
        return f33219z;
    }

    public static File getTbsFolderDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (C4876b.m7580c()) {
                return context.getDir("tbs_64", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context.getDir("tbs", 0);
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.m8094g(context);
    }

    public static int getTbsSdkVersion() {
        return 43939;
    }

    public static int getTbsVersion(Context context) {
        return TbsShareManager.isThirdPartyApp(context) ? TbsShareManager.m8103a(context, false) : C4828m.m7949a().m7895i(context);
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.m8103a(context, false);
        }
        int j = C4828m.m7949a().m7893j(context);
        if (j == 0 && C4826k.m7971a(context).m7963c() == 3) {
            reset(context);
        }
        return j;
    }

    public static int getTmpDirTbsVersion(Context context) {
        if (C4826k.m7971a(context).m7963c() == 2) {
            return C4828m.m7949a().m7906e(context, 0);
        }
        if (C4826k.m7971a(context).m7964b("copy_status") == 1) {
            return C4828m.m7949a().m7906e(context, 1);
        }
        return 0;
    }

    public static void initBuglyAsync(boolean z) {
        f33202i = z;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        String str;
        if (f33210q == null) {
            File q = C4828m.m7949a().m7885q(context);
            if (q == null) {
                str = "QbSdk initForinitAndNotLoadSo optDir == null";
            } else {
                File file = new File(q, "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    str = "QbSdk initForinitAndNotLoadSo dexFile.exists()=false";
                } else {
                    String absolutePath = q.getAbsolutePath();
                    C4851u.m7803a().m7799b(context);
                    C4905l.m7501a(context);
                    f33210q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, absolutePath, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    return;
                }
            }
            Log.e("QbSdk", str);
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map<String, Object> map2 = f33207n;
        if (map2 == null) {
            f33207n = map;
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
            TbsLog.m7614e("QbSdk", "initX5Environment,context=null");
            return;
        }
        m8191b(context);
        f33191E = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.5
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
            C4828m.m7949a().m7919b(context, C4810d.f33492a == 0);
        }
        TbsDownloader.needDownload(context, false, false, true, new TbsDownloader.TbsDownloaderCallback() { // from class: com.tencent.smtt.sdk.QbSdk.6
            @Override // com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback
            public void onNeedDownloadFinish(boolean z, int i) {
                if (TbsShareManager.findCoreForThirdPartyApp(context) == 0 && !TbsShareManager.getCoreDisabled()) {
                    TbsShareManager.forceToLoadX5ForThirdApp(context, false);
                }
                if (QbSdk.f33202i && TbsShareManager.isThirdPartyApp(context)) {
                    TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
                }
                QbSdk.preInit(context, preInitCallback);
            }
        });
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        C4810d a = C4810d.m8036a(true);
        a.m8038a(context, false, false);
        if (a == null || !a.m8035b()) {
            return false;
        }
        return a.m8040a().m7837a(context, str, str2, bundle);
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
                str3 = IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
            }
            hashMap.put("ChannelID", str3);
            hashMap.put("PosID", "14004");
            if (MttLoader.loadUrl(context, "miniqb://home".equals(str) ? "qb://navicard/addCard?cardId=168&cardName=168" : str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
                C4851u a = C4851u.m7803a();
                if (a != null && a.m7800b() && a.m7798c().m7733a(context, str, null, str2, null) == 0) {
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
        String d = C4861e.m7746d(str);
        if (TextUtils.isEmpty(d)) {
            d = "*/*";
        }
        return sharedPreferences.contains("key_tbs_picked_default_browser_" + d);
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        C4851u a;
        Object invokeStaticMethod;
        if (context == null || TbsDownloader.getOverSea(context) || (a = C4851u.m7803a()) == null || !a.m7800b() || (invokeStaticMethod = a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str)) == null) {
            return false;
        }
        Boolean bool = false;
        if (invokeStaticMethod instanceof Boolean) {
            bool = (Boolean) invokeStaticMethod;
        }
        return bool.booleanValue();
    }

    public static boolean isNeedInitX5FirstTime() {
        return f33216w;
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
        C4810d a = C4810d.m8036a(false);
        return a != null && a.m8028g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if (C4826k.m7971a(context).m7963c() == 2) {
            return false;
        }
        if (!m8189c(context)) {
            return true;
        }
        int i = C4828m.m7949a().m7895i(context);
        Object obj = f33211r;
        Class cls = Integer.TYPE;
        Object a = C4902i.m7518a(obj, "isX5DisabledSync", new Class[]{cls, cls}, Integer.valueOf(i), 43939);
        if (a != null) {
            return ((Boolean) a).booleanValue();
        }
        return true;
    }

    public static void loadTBSSDKExtension(Context context, String str) {
        Constructor<?> constructor;
        boolean z;
        Object newInstance;
        if (f33211r == null) {
            synchronized (QbSdk.class) {
                if (f33211r == null) {
                    if (f33210q == null) {
                        TbsLog.m7612i("QbSdk", "QbSdk loadTBSSDKExtension sExtensionClass is null");
                    }
                    try {
                        constructor = f33210q.getConstructor(Context.class, Context.class, String.class, String.class, String.class);
                        z = true;
                    } catch (Throwable unused) {
                        constructor = null;
                        z = false;
                    }
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        Context e = TbsShareManager.m8096e(context);
                        if (e == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                            TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                            return;
                        }
                        newInstance = !z ? e == null ? f33210q.getConstructor(Context.class, Context.class, String.class).newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null) : f33210q.getConstructor(Context.class, Context.class).newInstance(context, e) : constructor.newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null);
                    } else if (!z) {
                        Constructor<?> constructor2 = f33210q.getConstructor(Context.class, Context.class);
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
                    f33211r = newInstance;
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
            String d = C4861e.m7746d(str);
            isDefaultDialog = false;
            DialogC4857d dVar = new DialogC4857d(context, "选择其它应用打开", intent, bundle, valueCallback, d, string);
            String a = dVar.m7766a();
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
        TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS);
        if (!checkContentProviderPrivilage(context)) {
            return -5;
        }
        if (str != null) {
            String substring = str.substring(str.lastIndexOf(".") + 1, str.length());
            if (substring != null) {
                substring = substring.toLowerCase();
            }
            String str3 = substring;
            if ("apk".equalsIgnoreCase(str3)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                Uri a = FileProvider.m7664a(context, str);
                if (a == null) {
                    valueCallback.onReceiveValue("uri failed");
                    return -6;
                }
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                context.startActivity(intent);
                TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
                Log.e("QbSdk", "open openFileReader ret = 4");
                return 4;
            }
            if (!MttLoader.isBrowserInstalled(context)) {
                str2 = "openFileReader QQ browser not installed";
            } else if (!m8197a(context, str, str3)) {
                Log.e("QbSdk", "openFileReader open in QB isQBSupport: false  ret = 3");
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                return 3;
            } else if (startQBForDoc(context, str, 4, 0, str3, m8196a(context, hashMap))) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue("open QB");
                }
                TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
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
                TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
                tbsLogReport.setLoadErrorCode(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBFAILED, "" + startMiniQBToLoadUrl);
                return 3;
            }
            TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue("filepath error");
        }
        TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
        Log.e("QbSdk", "open openFileReader filepath error ret -1");
        return -1;
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        String str2;
        if (context != null && !context.getApplicationInfo().packageName.equals("com.tencent.qim") && !context.getApplicationInfo().packageName.equals("com.tencent.tim") && !context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            String d = C4861e.m7746d(str);
            if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            Uri a = FileProvider.m7664a(context, str);
            if (a == null) {
                TbsLog.m7612i("QbSdk", "openFileReaderListWithQBDownload,uri failed");
                valueCallback.onReceiveValue("uri failed");
                return;
            }
            TbsLog.m7612i("QbSdk", "openFileReaderListWithQBDownload,fileUri:" + str + ",mimeType:" + d);
            intent.setDataAndType(a, d);
            isDefaultDialog = false;
            DialogC4857d dVar = new DialogC4857d(context, "选择其它应用打开", intent, bundle, valueCallback, d, string);
            String a2 = dVar.m7766a();
            TbsLog.m7612i("QbSdk", "openFileReaderListWithQBDownload,defaultBrowser:" + a2);
            if (a2 != null && !TextUtils.isEmpty(a2) && a2.startsWith("extraMenuEvent:")) {
                TbsLog.m7612i("QbSdk", "openFileReaderListWithQBDownload, is default extra menu action");
                valueCallback.onReceiveValue(a2);
            } else if (a2 != null && !TextUtils.isEmpty(a2) && checkApkExist(context, a2)) {
                TbsLog.m7612i("QbSdk", "openFileReaderListWithQBDownload, is default normal menu action");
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
                    TbsLog.m7612i("QbSdk", "isDefaultDialog=true");
                    if (valueCallback != null) {
                        TbsLog.m7612i("QbSdk", "isDefaultDialog=true, can not open");
                        str2 = "can not open";
                        valueCallback.onReceiveValue(str2);
                    }
                } else {
                    try {
                        TbsLog.m7612i("QbSdk", "isDefaultDialog=false,try to open dialog");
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
                    } catch (Exception e) {
                        e.printStackTrace();
                        TbsLog.m7612i("QbSdk", "isDefaultDialog=false,try to open dialog, but failed");
                        str2 = "TbsReaderDialogClosed";
                    }
                }
                TbsLog.m7612i("QbSdk", "unexpected return, dialogBuilder not show!");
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
        TbsLog.m7612i("QbSdk", "open openFileReader startMiniQBToLoadUrl filepath = " + str);
        if (!checkContentProviderPrivilage(context)) {
            return -1;
        }
        if (str != null) {
            String lowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            if (!MttLoader.isBrowserInstalled(context)) {
                TbsLog.m7612i("QbSdk", "openFileReader QQ browser not installed");
                return -4;
            } else if (!m8197a(context, str, lowerCase)) {
                TbsLog.m7612i("QbSdk", "openFileReader open in QB isQBSupport: false");
                return -2;
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
                hashMap.put("PosID", Integer.toString(4));
                if (MttLoader.openDocWithQb(context, str, 0, lowerCase, str2, hashMap, null)) {
                    return 0;
                }
                TbsLog.m7612i("QbSdk", "openFileReader startQBForDoc return false");
                return -3;
            }
        } else {
            TbsLog.m7612i("QbSdk", "open openFileReader filepath error");
            return -5;
        }
    }

    public static void openNetLog(String str) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            try {
                a.m7798c().m7721b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "openNetLog", new Class[]{String.class}, str);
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
            TbsLog.m7612i("QbSdk", "preInit -- processName: " + getCurrentProcessName(context));
            TbsLog.m7612i("QbSdk", "preInit -- stack: " + Log.getStackTraceString(new Throwable("#")));
            f33205l = f33194a;
            if (!f33212s) {
                final Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.QbSdk.3
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
                        if (r4 != null) goto L14;
                     */
                    @Override // android.os.Handler
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void handleMessage(android.os.Message r4) {
                        /*
                            r3 = this;
                            int r4 = r4.what
                            r0 = 1
                            if (r4 == r0) goto L20
                            r0 = 2
                            if (r4 == r0) goto L14
                            r0 = 3
                            if (r4 == r0) goto Lc
                            goto L47
                        Lc:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L47
                            r4.onCoreInitFinished()
                            goto L47
                        L14:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L1c
                            r0 = 0
                        L19:
                            r4.onViewInitFinished(r0)
                        L1c:
                            com.tencent.smtt.utils.TbsLog.writeLogToDisk()
                            goto L47
                        L20:
                            com.tencent.smtt.sdk.TbsExtensionFunctionManager r4 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance()
                            android.content.Context r1 = r3
                            java.lang.String r2 = "disable_unpreinit.txt"
                            boolean r4 = r4.canUseFunction(r1, r2)
                            com.tencent.smtt.sdk.QbSdk.m8193a(r4)
                            boolean r4 = com.tencent.smtt.sdk.QbSdk.f33203j
                            if (r4 == 0) goto L42
                            com.tencent.smtt.sdk.u r4 = com.tencent.smtt.sdk.C4851u.m7803a()
                            com.tencent.smtt.sdk.v r4 = r4.m7798c()
                            if (r4 == 0) goto L42
                            android.content.Context r1 = r3
                            r4.m7735a(r1)
                        L42:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L1c
                            goto L19
                        L47:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.HandlerC47453.handleMessage(android.os.Message):void");
                    }
                };
                Thread thread = new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.4
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        int a = C4828m.m7949a().m7929a(true, context);
                        TbsDownloader.setAppContext(context);
                        TbsLog.m7612i("QbSdk", "QbSdk preinit ver is " + a);
                        if (a == 0) {
                            C4828m.m7949a().m7919b(context, true);
                        }
                        TbsLog.m7612i("QbSdk", "preInit -- prepare initAndLoadSo");
                        C4810d.m8036a(true).m8038a(context, false, false);
                        C4851u a2 = C4851u.m7803a();
                        a2.m7802a(context);
                        boolean b = a2.m7800b();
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
                f33212s = true;
            }
        }
    }

    public static void reset(Context context) {
        reset(context, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059 A[Catch: Throwable -> 0x0079, TryCatch #0 {Throwable -> 0x0079, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0014, B:12:0x002e, B:14:0x0059, B:16:0x005e), top: B:20:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[Catch: Throwable -> 0x0079, TRY_LEAVE, TryCatch #0 {Throwable -> 0x0079, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0014, B:12:0x002e, B:14:0x0059, B:16:0x005e), top: B:20:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void reset(android.content.Context r5, boolean r6) {
        /*
            r0 = 1
            java.lang.String r1 = "QbSdk"
            java.lang.String r2 = "QbSdk reset!"
            com.tencent.smtt.utils.TbsLog.m7613e(r1, r2, r0)
            com.tencent.smtt.sdk.TbsDownloader.stopDownload()     // Catch: java.lang.Throwable -> L79
            r2 = 0
            if (r6 == 0) goto L2d
            boolean r6 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r5)     // Catch: java.lang.Throwable -> L79
            if (r6 != 0) goto L2d
            com.tencent.smtt.sdk.m r6 = com.tencent.smtt.sdk.C4828m.m7949a()     // Catch: java.lang.Throwable -> L79
            int r6 = r6.m7897h(r5)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.m r3 = com.tencent.smtt.sdk.C4828m.m7949a()     // Catch: java.lang.Throwable -> L79
            int r3 = r3.m7895i(r5)     // Catch: java.lang.Throwable -> L79
            r4 = 43300(0xa924, float:6.0676E-41)
            if (r6 <= r4) goto L2d
            if (r6 == r3) goto L2d
            r6 = 1
            goto L2e
        L2d:
            r6 = 0
        L2e:
            com.tencent.smtt.sdk.TbsDownloader.m8157c(r5)     // Catch: java.lang.Throwable -> L79
            java.io.File r3 = getTbsFolderDir(r5)     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = "core_share_decouple"
            com.tencent.smtt.utils.FileUtil.m7641a(r3, r2, r4)     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = "delete downloaded apk success"
            com.tencent.smtt.utils.TbsLog.m7611i(r1, r3, r0)     // Catch: java.lang.Throwable -> L79
            java.lang.ThreadLocal<java.lang.Integer> r0 = com.tencent.smtt.sdk.C4828m.f33559a     // Catch: java.lang.Throwable -> L79
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L79
            r0.set(r3)     // Catch: java.lang.Throwable -> L79
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L79
            java.io.File r3 = r5.getFilesDir()     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = "bugly_switch.txt"
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L79
            boolean r3 = r0.exists()     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto L5c
            r0.delete()     // Catch: java.lang.Throwable -> L79
        L5c:
            if (r6 == 0) goto L92
            com.tencent.smtt.sdk.m r6 = com.tencent.smtt.sdk.C4828m.m7949a()     // Catch: java.lang.Throwable -> L79
            java.io.File r6 = r6.m7886p(r5)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.m r0 = com.tencent.smtt.sdk.C4828m.m7949a()     // Catch: java.lang.Throwable -> L79
            java.io.File r0 = r0.m7902f(r5, r2)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.utils.FileUtil.m7629b(r6, r0)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.m r6 = com.tencent.smtt.sdk.C4828m.m7949a()     // Catch: java.lang.Throwable -> L79
            r6.m7927b(r5)     // Catch: java.lang.Throwable -> L79
            goto L92
        L79:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "QbSdk reset exception:"
            r6.append(r0)
            java.lang.String r5 = android.util.Log.getStackTraceString(r5)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m7614e(r1, r5)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.reset(android.content.Context, boolean):void");
    }

    public static void resetDecoupleCore(Context context) {
        TbsLog.m7613e("QbSdk", "QbSdk resetDecoupleCore!", true);
        try {
            FileUtil.m7630b(C4828m.m7949a().m7886p(context));
        } catch (Throwable th) {
            TbsLog.m7614e("QbSdk", "QbSdk resetDecoupleCore exception:" + Log.getStackTraceString(th));
        }
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            String substring = str.substring(3);
            f33219z = "0000000000000000".substring(substring.length()) + substring;
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z) {
        f33188B = z;
        TbsLog.m7612i("QbSdk", "setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is " + f33188B);
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z) {
        mDisableUseHostBackupCore = z;
        TbsLog.m7612i("QbSdk", "setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is " + mDisableUseHostBackupCore);
    }

    public static void setDownloadWithoutWifi(boolean z) {
        f33192F = z;
    }

    public static void setNeedInitX5FirstTime(boolean z) {
        f33216w = z;
    }

    public static void setNetLogEncryptionKey(String str) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            try {
                a.m7798c().m7721b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "setNetLogEncryptionKey", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setOnlyDownload(boolean z) {
        f33204k = z;
    }

    public static void setQQBuildNumber(String str) {
        f33187A = str;
    }

    public static void setTBSInstallingStatus(boolean z) {
        f33193G = z;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        f33190D = tbsListener;
    }

    public static void setTbsLogClient(TbsLogClient tbsLogClient) {
        TbsLog.setTbsLogClient(tbsLogClient);
    }

    public static void setUploadCode(Context context, int i) {
        TbsDownloadUpload tbsDownloadUpload;
        Map<String, Object> map;
        Integer valueOf;
        String str;
        if (i >= 130 && i <= 139) {
            tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            map = tbsDownloadUpload.f33305a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else if (i >= 150 && i <= 159) {
            tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            map = tbsDownloadUpload.f33305a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        } else {
            return;
        }
        map.put(str, valueOf);
        tbsDownloadUpload.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS);
        if (context == null) {
            return -100;
        }
        C4851u a = C4851u.m7803a();
        a.m7802a(context);
        if (!a.m7800b()) {
            TbsCoreLoadStat.getInstance().m8179a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE);
            Log.e("QbSdk", "startMiniQBToLoadUrl  ret = -102");
            return PackageHelper.INSTALL_PARSE_FAILED_UNEXPECTED_EXCEPTION;
        } else if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") && getTbsVersion(context) < 25487) {
            return PackageHelper.INSTALL_PARSE_FAILED_BAD_MANIFEST;
        } else {
            int a2 = a.m7798c().m7733a(context, str, hashMap, null, valueCallback);
            if (a2 == 0) {
                TbsCoreLoadStat.getInstance().m8179a(context, 503);
            } else {
                TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
                tbsLogReport.setLoadErrorCode(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "" + a2);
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
        C4851u a;
        Object invokeStaticMethod;
        IX5WebViewBase iX5WebViewBase;
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        if (webView == null) {
            try {
                String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                if (!((str2 != TbsConfig.APP_WX && str2 != TbsConfig.APP_QQ) || (a = C4851u.m7803a()) == null || !a.m7800b() || (invokeStaticMethod = a.m7798c().m7721b().invokeStaticMethod("com.tencent.smtt.webkit.WebViewList", "getCurrentMainWebviewJustForQQandWechat", new Class[0], new Object[0])) == null || (iX5WebViewBase = (IX5WebViewBase) invokeStaticMethod) == null)) {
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
        C4851u a = C4851u.m7803a();
        a.m7802a(context);
        if (hashMap != null && "5".equals(hashMap.get("PosID")) && a.m7800b()) {
            Bundle bundle = (Bundle) a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getAdWebViewInfoFromX5Core", new Class[0], new Object[0]);
        }
        if (MttLoader.loadUrl(context, str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
            return a.m7800b() && (context == null || !context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") || getTbsVersion(context) >= 25487) && a.m7798c().m7733a(context, str, hashMap, null, valueCallback) == 0;
        }
        return true;
    }

    public static void unForceSysWebView() {
        f33195b = false;
        TbsLog.m7614e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        synchronized (QbSdk.class) {
        }
        return true;
    }

    public static void uploadNetLog(String str) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            try {
                a.m7798c().m7721b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "uploadNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean useSoftWare() {
        Object obj = f33211r;
        if (obj == null) {
            return false;
        }
        Object a = C4902i.m7518a(obj, "useSoftWare", new Class[0], new Object[0]);
        if (a == null) {
            a = C4902i.m7518a(f33211r, "useSoftWare", new Class[]{Integer.TYPE}, Integer.valueOf(C4807a.m8044a()));
        }
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }
}
