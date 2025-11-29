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
import android.os.Parcelable;
import android.support.p001v4.provider.FontsContractCompat;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.tencent.smtt.export.external.DexClassLoaderProvider;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.p059ui.dialog.C3772e;
import com.tencent.smtt.sdk.p059ui.dialog.DialogC3768d;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C3789b;
import com.tencent.smtt.utils.C3815i;
import com.tencent.smtt.utils.C3818l;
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
/* loaded from: classes2.dex */
public class QbSdk {

    /* renamed from: A */
    public static String f10772A = null;

    /* renamed from: B */
    public static boolean f10773B = false;

    /* renamed from: C */
    public static boolean f10774C = true;

    /* renamed from: D */
    public static TbsListener f10775D = null;

    /* renamed from: E */
    public static TbsListener f10776E = null;
    public static final int EXTENSION_INIT_FAILURE = -99999;

    /* renamed from: F */
    public static boolean f10777F = false;
    public static final String FILERADER_MENUDATA = "menuData";

    /* renamed from: G */
    public static boolean f10778G = false;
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
    public static boolean f10780b = false;

    /* renamed from: c */
    public static boolean f10781c = true;

    /* renamed from: d */
    public static String f10782d = null;

    /* renamed from: e */
    public static boolean f10783e = false;

    /* renamed from: f */
    public static long f10784f = 0;

    /* renamed from: g */
    public static long f10785g = 0;

    /* renamed from: i */
    public static boolean f10787i = true;
    public static boolean isDefaultDialog = false;

    /* renamed from: j */
    public static boolean f10788j = true;

    /* renamed from: k */
    public static boolean f10789k = false;
    public static boolean mDisableUseHostBackupCore = false;

    /* renamed from: o */
    public static int f10793o = 0;

    /* renamed from: p */
    public static String f10794p = "";

    /* renamed from: q */
    public static Class<?> f10795q = null;

    /* renamed from: r */
    public static Object f10796r = null;

    /* renamed from: s */
    public static boolean f10797s = false;
    public static boolean sIsVersionPrinted = false;

    /* renamed from: t */
    public static String[] f10798t = null;

    /* renamed from: u */
    public static String f10799u = "NULL";

    /* renamed from: v */
    public static String f10800v = "UNKNOWN";

    /* renamed from: w */
    public static boolean f10801w = false;

    /* renamed from: x */
    public static int f10802x = 0;

    /* renamed from: y */
    public static int f10803y = 170;

    /* renamed from: z */
    public static String f10804z;

    /* renamed from: h */
    public static Object f10786h = new Object();

    /* renamed from: a */
    public static boolean f10779a = false;

    /* renamed from: l */
    public static volatile boolean f10790l = f10779a;

    /* renamed from: m */
    public static TbsListener f10791m = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.7
        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadFinish(int i) {
            if (TbsDownloader.needDownloadDecoupleCore()) {
                TbsLog.m11333i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is true", true);
                TbsDownloader.f10897a = true;
                return;
            }
            TbsLog.m11333i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is false", true);
            TbsDownloader.f10897a = false;
            if (QbSdk.f10775D != null) {
                QbSdk.f10775D.onDownloadFinish(i);
            }
            if (QbSdk.f10776E != null) {
                QbSdk.f10776E.onDownloadFinish(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadProgress(int i) {
            if (QbSdk.f10776E != null) {
                QbSdk.f10776E.onDownloadProgress(i);
            }
            if (QbSdk.f10775D != null) {
                QbSdk.f10775D.onDownloadProgress(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onInstallFinish(int i) {
            if (i != 200) {
            }
            boolean z = false;
            QbSdk.setTBSInstallingStatus(false);
            TbsDownloader.f10897a = false;
            if (TbsDownloader.startDecoupleCoreIfNeeded()) {
                z = true;
            }
            TbsDownloader.f10897a = z;
            if (QbSdk.f10775D != null) {
                QbSdk.f10775D.onInstallFinish(i);
            }
            if (QbSdk.f10776E != null) {
                QbSdk.f10776E.onInstallFinish(i);
            }
        }
    };

    /* renamed from: n */
    public static Map<String, Object> f10792n = null;

    /* loaded from: classes2.dex */
    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    /* renamed from: a */
    public static Bundle m11980a(Context context, Bundle bundle) throws Exception {
        TbsLogReport instance;
        String str;
        if (!m11983a(context)) {
            instance = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        } else {
            Object a = C3815i.m11237a(f10796r, "incrUpdate", new Class[]{Context.class, Bundle.class}, context, bundle);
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
    public static Bundle m11975a(Context context, Map<String, String> map) {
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
    public static Object m11977a(Context context, String str, Bundle bundle) {
        if (!m11983a(context)) {
            return Integer.valueOf((int) EXTENSION_INIT_FAILURE);
        }
        Object a = C3815i.m11237a(f10796r, "miscCall", new Class[]{String.class, Bundle.class}, str, bundle);
        if (a != null) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public static String m11984a() {
        return f10794p;
    }

    /* renamed from: a */
    public static void m11979a(Context context, Integer num, Map<Integer, String> map) {
        if (m11983a(context)) {
            C3815i.m11237a(f10796r, "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        }
    }

    /* renamed from: a */
    public static synchronized void m11978a(Context context, String str) {
        synchronized (QbSdk.class) {
            if (!f10779a) {
                f10779a = true;
                f10800v = "forceSysWebViewInner: " + str;
                TbsLog.m11336e("QbSdk", "QbSdk.SysWebViewForcedInner..." + f10800v);
                TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER, new Throwable(f10800v));
            }
        }
    }

    /* renamed from: a */
    public static boolean m11983a(Context context) {
        try {
            if (f10795q != null) {
                return true;
            }
            File q = C3741o.m11672a().m11608q(context);
            if (q == null) {
                TbsLog.m11336e("QbSdk", "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(q, "tbs_sdk_extension_dex.jar");
            if (!file.exists()) {
                TbsLog.m11335e("QbSdk", "QbSdk initExtension (false) dexFile.exists()=false", true);
                return false;
            }
            TbsLog.m11334i("QbSdk", "new DexLoader #3 dexFile is " + file.getAbsolutePath());
            C3777w.m11466a().m11462b(context);
            C3818l.m11220a(context);
            f10795q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, q.getAbsolutePath(), getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            return true;
        } catch (Throwable th) {
            TbsLog.m11336e("QbSdk", "initExtension sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m11982a(Context context, int i) {
        return m11981a(context, i, 20000);
    }

    /* renamed from: a */
    public static boolean m11981a(Context context, int i, int i2) {
        Map<String, Object> map = f10792n;
        if (map == null || !map.containsKey(KEY_SET_SENDREQUEST_AND_UPLOAD) || !f10792n.get(KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            C3741o.m11672a().m11642b(context, C3723f.f11129a == 0);
            if (!m11968c(context)) {
                return true;
            }
            Object obj = f10796r;
            Class cls = Integer.TYPE;
            Object a = C3815i.m11237a(obj, "isX5Disabled", new Class[]{cls, cls, cls}, Integer.valueOf(i), 43967, Integer.valueOf(i2));
            if (a == null) {
                Object obj2 = f10796r;
                Class cls2 = Integer.TYPE;
                a = C3815i.m11237a(obj2, "isX5Disabled", new Class[]{cls2, cls2}, Integer.valueOf(i), 43967);
                if (a == null) {
                    return true;
                }
            }
            return ((Boolean) a).booleanValue();
        }
        TbsLog.m11334i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
        return true;
    }

    /* renamed from: a */
    public static boolean m11976a(Context context, String str, String str2) {
        return isSuportOpenFile(str2, 2);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static boolean m11974a(Context context, boolean z) {
        int i;
        File file;
        TbsCoreLoadStat instance;
        int i2;
        Exception exc;
        TbsLog.initIfNeed(context);
        if (!sIsVersionPrinted) {
            TbsLog.m11334i("QbSdk", "svn revision: jnizz; SDK_VERSION_CODE: 43967; SDK_VERSION_NAME: 4.3.0.67");
            sIsVersionPrinted = true;
        }
        if (f10779a && !z) {
            TbsLog.m11335e("QbSdk", "QbSdk init: " + f10800v, false);
            TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED, new Throwable(f10800v));
            return false;
        } else if (f10780b) {
            TbsLog.m11335e("QbSdk", "QbSdk init mIsSysWebViewForcedByOuter = true", true);
            TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable(f10799u));
            return false;
        } else {
            if (!f10774C) {
                m11966d(context);
            }
            try {
                File q = C3741o.m11672a().m11608q(context);
                if (q == null) {
                    TbsLog.m11336e("QbSdk", "QbSdk init (false) optDir == null");
                    TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                    return false;
                }
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (f10793o == 0 || f10793o == TbsShareManager.m11877d(context)) {
                        i = TbsShareManager.m11877d(context);
                    } else {
                        f10795q = null;
                        f10796r = null;
                        TbsLog.m11336e("QbSdk", "QbSdk init (false) ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY!");
                        TbsCoreLoadStat instance2 = TbsCoreLoadStat.getInstance();
                        instance2.m11957a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, new Throwable("sTbsVersion: " + f10793o + "; AvailableTbsCoreVersion: " + TbsShareManager.m11877d(context)));
                        return false;
                    }
                } else if (f10793o != 0) {
                    i = C3741o.m11672a().m11652a(true, context);
                    if (f10793o != i) {
                        f10795q = null;
                        f10796r = null;
                        TbsLog.m11335e("QbSdk", "QbSdk init (false) not isThirdPartyApp tbsCoreInstalledVer=" + i, true);
                        TbsLog.m11335e("QbSdk", "QbSdk init (false) not isThirdPartyApp sTbsVersion=" + f10793o, true);
                        TbsCoreLoadStat instance3 = TbsCoreLoadStat.getInstance();
                        instance3.m11957a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, new Throwable("sTbsVersion: " + f10793o + "; tbsCoreInstalledVer: " + i));
                        return false;
                    }
                } else {
                    i = 0;
                }
                f10793o = i;
                if (TbsDownloader.m11952a(context, f10793o)) {
                    TbsLog.m11334i("QbSdk", "version " + f10793o + " is in blacklist,can not load! return");
                    return false;
                } else if (f10795q != null && f10796r != null) {
                    return true;
                } else {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        file = new File(C3741o.m11672a().m11608q(context), "tbs_sdk_extension_dex.jar");
                    } else if (TbsShareManager.m11870j(context)) {
                        file = new File(TbsShareManager.m11879c(context), "tbs_sdk_extension_dex.jar");
                    } else {
                        TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, new Throwable("isShareTbsCoreAvailable false!"));
                        return false;
                    }
                    if (!file.exists()) {
                        TbsLog.m11336e("QbSdk", "QbSdk init (false) tbs_sdk_extension_dex.jar is not exist!");
                        int i3 = C3741o.m11672a().m11618i(context);
                        if (new File(file.getParentFile(), DexClassLoaderProvider.LAST_DEX_NAME).exists()) {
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
                        instance.m11957a(context, i2, exc);
                        return false;
                    }
                    String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                    TbsLog.m11334i("QbSdk", "QbSdk init optDirExtension #1 is " + hostCorePathAppDefined);
                    TbsLog.m11334i("QbSdk", "new DexLoader #1 dexFile is " + file.getAbsolutePath());
                    C3777w.m11466a().m11462b(context);
                    C3818l.m11220a(context);
                    f10795q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    loadTBSSDKExtension(context, file.getParent());
                    C3815i.m11237a(f10796r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
                    return true;
                }
            } catch (Throwable th) {
                TbsLog.m11336e("QbSdk", "QbSdk init Throwable: " + Log.getStackTraceString(th));
                TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, th);
                return false;
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0149 -> B:125:0x014b). Please submit an issue!!! */
    /* renamed from: a */
    public static boolean m11973a(Context context, boolean z, boolean z2) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        Throwable th;
        int i2;
        int disabledCoreVersion = TbsPVConfig.getInstance(context).getDisabledCoreVersion();
        boolean z3 = false;
        if (disabledCoreVersion != 0 && disabledCoreVersion == C3741o.m11672a().m11618i(context)) {
            TbsLog.m11336e("QbSdk", "force use sys by remote switch");
            return false;
        } else if (TbsShareManager.isThirdPartyApp(context) && !TbsShareManager.m11871i(context)) {
            TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY);
            return false;
        } else if (!m11974a(context, z)) {
            TbsLog.m11336e("QbSdk", "QbSdk.init failure!");
            return false;
        } else {
            boolean z4 = true;
            Object a = C3815i.m11237a(f10796r, "canLoadX5Core", new Class[]{Integer.TYPE}, 43967);
            if (a == null) {
                Object a2 = C3815i.m11237a(f10796r, "canLoadX5", new Class[]{Integer.TYPE}, Integer.valueOf(C3706a.m11823a()));
                if (a2 == null) {
                    TbsCoreLoadStat.getInstance().m11958a(context, 308);
                } else if ((a2 instanceof String) && ((String) a2).equalsIgnoreCase("AuthenticationFail")) {
                    return false;
                } else {
                    if (a2 instanceof Boolean) {
                        f10793o = C3723f.m11757d();
                        boolean a3 = m11982a(context, C3723f.m11757d());
                        Boolean bool = (Boolean) a2;
                        if (!bool.booleanValue() || a3) {
                            z4 = false;
                        }
                        if (!z4) {
                            TbsLog.m11336e(TbsListener.tag_load_error, "318");
                            TbsLog.m11329w(TbsListener.tag_load_error, "isX5Disable:" + a3);
                            TbsLog.m11329w(TbsListener.tag_load_error, "(Boolean) ret:" + bool);
                        }
                        return z4;
                    }
                }
            } else if ((a instanceof String) && ((String) a).equalsIgnoreCase("AuthenticationFail")) {
                return false;
            } else {
                if (!(a instanceof Bundle)) {
                    TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
                    instance.m11957a(context, 330, new Throwable("" + a));
                    TbsLog.m11336e(TbsListener.tag_load_error, "ret not instance of bundle");
                    return false;
                }
                Bundle bundle = (Bundle) a;
                if (bundle.isEmpty()) {
                    TbsCoreLoadStat instance2 = TbsCoreLoadStat.getInstance();
                    instance2.m11957a(context, 331, new Throwable("" + a));
                    TbsLog.m11336e(TbsListener.tag_load_error, "empty bundle");
                    return false;
                }
                try {
                    i = bundle.getInt(FontsContractCompat.Columns.RESULT_CODE, -1);
                } catch (Exception e) {
                    TbsLog.m11336e("QbSdk", "bundle.getInt(KEY_RESULT_CODE) error : " + e.toString());
                    i = -1;
                }
                z3 = i == 0;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    C3723f.m11765a(TbsShareManager.m11877d(context));
                    f10794p = String.valueOf(TbsShareManager.m11877d(context));
                    if (f10794p.length() == 5) {
                        f10794p = "0" + f10794p;
                    }
                    if (f10794p.length() != 6) {
                        f10794p = "";
                    }
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 12) {
                            f10794p = bundle.getString("tbs_core_version", "0");
                        } else {
                            f10794p = bundle.getString("tbs_core_version");
                            if (f10794p == null) {
                                f10794p = "0";
                            }
                        }
                    } catch (Exception unused) {
                        f10794p = "0";
                    }
                    try {
                        f10793o = Integer.parseInt(f10794p);
                    } catch (NumberFormatException unused2) {
                        f10793o = 0;
                    }
                    C3723f.m11765a(f10793o);
                    int i3 = f10793o;
                    if (i3 == 0) {
                        TbsCoreLoadStat.getInstance().m11957a(context, 307, new Throwable("sTbsVersion is 0"));
                        return false;
                    }
                    if ((i3 <= 0 || i3 > 25442) && f10793o != 25472) {
                        z4 = false;
                    }
                    if (z4) {
                        TbsLog.m11336e(TbsDownloader.LOGTAG, "is_obsolete --> delete old core:" + f10793o);
                        FileUtil.m11352b(C3741o.m11672a().m11608q(context));
                        TbsCoreLoadStat instance3 = TbsCoreLoadStat.getInstance();
                        instance3.m11957a(context, 307, new Throwable("is_obsolete --> delete old core:" + f10793o));
                        return false;
                    }
                }
                try {
                    f10798t = bundle.getStringArray("tbs_jarfiles");
                    if (!(f10798t instanceof String[])) {
                        TbsCoreLoadStat instance4 = TbsCoreLoadStat.getInstance();
                        instance4.m11957a(context, 307, new Throwable("sJarFiles not instanceof String[]: " + f10798t));
                        return false;
                    }
                    try {
                        f10782d = bundle.getString("tbs_librarypath");
                        Object obj = null;
                        if (i != 0) {
                            try {
                                obj = C3815i.m11237a(f10796r, "getErrorCodeForLogReport", new Class[0], new Object[0]);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (i != -2) {
                            if (i != -1) {
                                if (i != 0) {
                                    TbsCoreLoadStat instance5 = TbsCoreLoadStat.getInstance();
                                    instance5.m11957a(context, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, new Throwable("detail: " + obj + "errcode" + i));
                                }
                            } else if (obj instanceof Integer) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = ((Integer) obj).intValue();
                                th = new Throwable("detail: " + obj);
                            } else {
                                TbsCoreLoadStat instance6 = TbsCoreLoadStat.getInstance();
                                instance6.m11957a(context, 307, new Throwable("detail: " + obj));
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
                        tbsCoreLoadStat.m11957a(context, i2, th);
                    } catch (Exception unused3) {
                        return false;
                    }
                } catch (Throwable th2) {
                    TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, th2);
                    return false;
                }
            }
            if (!z3) {
                TbsLog.m11336e(TbsListener.tag_load_error, "319");
            }
            return z3;
        }
    }

    /* renamed from: b */
    public static String m11971b() {
        Object invokeStaticMethod;
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b() || (invokeStaticMethod = a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0])) == null || !(invokeStaticMethod instanceof String)) {
            return null;
        }
        return (String) invokeStaticMethod;
    }

    /* renamed from: b */
    public static boolean m11970b(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return false;
        }
        try {
            if (!context.getApplicationInfo().packageName.contains("com.tencent.portfolio")) {
                return true;
            }
            TbsLog.m11334i("QbSdk", "clearPluginConfigFile #1");
            String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            String str = context.getPackageManager().getPackageInfo("com.tencent.portfolio", 0).versionName;
            TbsLog.m11334i("QbSdk", "clearPluginConfigFile oldAppVersionName is " + string + " newAppVersionName is " + str);
            if (string == null || string.contains(str) || (sharedPreferences = context.getSharedPreferences("plugin_setting", 0)) == null) {
                return true;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            TbsLog.m11334i("QbSdk", "clearPluginConfigFile done");
            return true;
        } catch (Throwable th) {
            TbsLog.m11334i("QbSdk", "clearPluginConfigFile error is " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m11968c(Context context) {
        File file;
        try {
            if (f10795q != null) {
                return true;
            }
            File q = C3741o.m11672a().m11608q(context);
            if (q == null) {
                TbsLog.m11336e("QbSdk", "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(C3741o.m11672a().m11608q(context), "tbs_sdk_extension_dex.jar");
            } else if (TbsShareManager.m11870j(context)) {
                file = new File(TbsShareManager.m11879c(context), "tbs_sdk_extension_dex.jar");
            } else {
                TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE);
                return false;
            }
            if (!file.exists()) {
                TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
                return false;
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
            TbsLog.m11334i("QbSdk", "QbSdk init optDirExtension #3 is " + hostCorePathAppDefined);
            TbsLog.m11334i("QbSdk", "new DexLoader #4 dexFile is " + file.getAbsolutePath());
            C3777w.m11466a().m11462b(context);
            C3818l.m11220a(context);
            f10795q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            C3815i.m11237a(f10796r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
            return true;
        } catch (Throwable th) {
            TbsLog.m11336e("QbSdk", "initForX5DisableConfig sys WebView: " + Log.getStackTraceString(th));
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
            java.lang.Object r0 = com.tencent.smtt.sdk.QbSdk.f10796r
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]
            java.lang.Class r3 = java.lang.Integer.TYPE
            r4 = 0
            r2[r4] = r3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r1[r4] = r3
            java.lang.String r3 = "canLoadVideo"
            java.lang.Object r0 = com.tencent.smtt.utils.C3815i.m11237a(r0, r3, r2, r1)
            if (r0 == 0) goto L_0x002a
            r1 = r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x0033
            com.tencent.smtt.sdk.TbsCoreLoadStat r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance()
            r2 = 313(0x139, float:4.39E-43)
            goto L_0x0030
        L_0x002a:
            com.tencent.smtt.sdk.TbsCoreLoadStat r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance()
            r2 = 314(0x13a, float:4.4E-43)
        L_0x0030:
            r1.m11958a(r5, r2)
        L_0x0033:
            if (r0 != 0) goto L_0x0036
            goto L_0x003c
        L_0x0036:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
        L_0x003c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.canLoadVideo(android.content.Context):boolean");
    }

    public static boolean canLoadX5(Context context) {
        return m11973a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && Build.VERSION.SDK_INT == 19) {
                return true;
            }
            if (f10795q == null) {
                File q = C3741o.m11672a().m11608q(context);
                if (q == null) {
                    TbsLog.m11336e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.m11879c(context), "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    TbsLog.m11335e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                TbsLog.m11334i("QbSdk", "QbSdk init optDirExtension #2 is " + hostCorePathAppDefined);
                TbsLog.m11334i("QbSdk", "new DexLoader #2 dexFile is " + file.getAbsolutePath());
                C3777w.m11466a().m11462b(context);
                C3818l.m11220a(context);
                f10795q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                if (f10796r == null) {
                    if (TbsShareManager.m11875e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                        return false;
                    }
                    loadTBSSDKExtension(context, file.getParent());
                }
            }
            Object a = C3815i.m11237a(f10796r, "canLoadX5CoreForThirdApp", new Class[0], new Object[0]);
            if (a == null || !(a instanceof Boolean)) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable th) {
            TbsLog.m11336e("QbSdk", "canLoadX5FirstTimeThirdApp sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    public static void canOpenFile(final Context context, final String str, final ValueCallback<Boolean> valueCallback) {
        new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C3777w a = C3777w.m11466a();
                a.m11465a(context);
                final boolean a2 = a.m11463b() ? a.m11461c().m11456a(context, str) : false;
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
        m11974a(context, false);
        return false;
    }

    public static boolean canOpenWebPlus(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream;
        if (f10802x == 0) {
            f10802x = C3706a.m11823a();
        }
        TbsLog.m11334i("QbSdk", "canOpenWebPlus - totalRAM: " + f10802x);
        boolean z = false;
        if (Build.VERSION.SDK_INT < 7 || f10802x < f10803y || context == null) {
            return false;
        }
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(C3741o.m11672a().m11608q(context), "tbs.conf")));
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
                        fileInputStream = new FileInputStream(new File(C3741o.m11606s(context), "tbs_extension.conf"));
                    } catch (Throwable unused2) {
                        fileInputStream = null;
                    }
                    try {
                        Properties properties2 = new Properties();
                        properties2.load(fileInputStream);
                        int parseInt5 = Integer.parseInt(properties2.getProperty("tbs_local_version"));
                        int parseInt6 = Integer.parseInt(properties2.getProperty(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE_FOR_SWITCH));
                        if (parseInt4 != 88888888 && parseInt5 != 88888888 && parseInt4 <= parseInt5 && parseInt4 == parseInt5 && ((parseInt6 <= 0 || parseInt6 == C3789b.m11299d(context)) && Boolean.parseBoolean(properties2.getProperty("x5_disabled")))) {
                            if (!TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_SWITCH_BACKUPCORE_ENABLE, false)) {
                                z = true;
                            }
                        }
                    } catch (Throwable unused3) {
                        try {
                            TbsLog.m11334i("QbSdk", "canOpenWebPlus - isX5Disabled Exception");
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
                TbsLog.m11334i("QbSdk", "canOpenWebPlus - sdkVersion: " + parseInt3);
                try {
                    bufferedInputStream.close();
                } catch (Exception unused6) {
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    TbsLog.m11334i("QbSdk", "canOpenWebPlus - canLoadX5 Exception");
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
        Object a = C3815i.m11237a(f10796r, "canUseVideoFeatrue", new Class[]{Integer.TYPE}, Integer.valueOf(i));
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
        if (context != null && !C3818l.m11218b(context)) {
            TbsLog.m11336e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
            TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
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
            com.tencent.smtt.utils.TbsLog.m11334i(r1, r0)
            r0 = 1
            r2 = 0
            com.tencent.smtt.sdk.WebView r3 = new com.tencent.smtt.sdk.WebView     // Catch: all -> 0x0048
            r3.<init>(r6)     // Catch: all -> 0x0048
            com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension r3 = r3.getWebViewClientExtension()     // Catch: all -> 0x0048
            if (r3 == 0) goto L_0x0064
            com.tencent.smtt.sdk.w r2 = com.tencent.smtt.sdk.C3777w.m11466a()     // Catch: all -> 0x0045
            if (r2 == 0) goto L_0x0043
            boolean r3 = r2.m11463b()     // Catch: all -> 0x0045
            if (r3 == 0) goto L_0x0043
            com.tencent.smtt.sdk.x r2 = r2.m11461c()     // Catch: all -> 0x0045
            r2.m11454a(r6, r7)     // Catch: all -> 0x0045
        L_0x0043:
            r2 = 1
            goto L_0x0064
        L_0x0045:
            r2 = move-exception
            r3 = 1
            goto L_0x004b
        L_0x0048:
            r3 = move-exception
            r2 = r3
            r3 = 0
        L_0x004b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "clearAllWebViewCache exception 2 -- "
            r4.append(r5)
            java.lang.String r2 = android.util.Log.getStackTraceString(r2)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.tencent.smtt.utils.TbsLog.m11336e(r1, r2)
            r2 = r3
        L_0x0064:
            if (r2 == 0) goto L_0x006c
            java.lang.String r6 = "is_in_x5_mode --> no need to clear system webview!"
            com.tencent.smtt.utils.TbsLog.m11334i(r1, r6)
            return
        L_0x006c:
            android.webkit.WebView r2 = new android.webkit.WebView     // Catch: all -> 0x00b9
            r2.<init>(r6)     // Catch: all -> 0x00b9
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x00b9
            r4 = 11
            if (r3 < r4) goto L_0x0086
            java.lang.String r3 = "searchBoxJavaBridge_"
            r2.removeJavascriptInterface(r3)     // Catch: all -> 0x00b9
            java.lang.String r3 = "accessibility"
            r2.removeJavascriptInterface(r3)     // Catch: all -> 0x00b9
            java.lang.String r3 = "accessibilityTraversal"
            r2.removeJavascriptInterface(r3)     // Catch: all -> 0x00b9
        L_0x0086:
            r2.clearCache(r0)     // Catch: all -> 0x00b9
            if (r7 == 0) goto L_0x0095
            android.webkit.CookieSyncManager.createInstance(r6)     // Catch: all -> 0x00b9
            android.webkit.CookieManager r7 = android.webkit.CookieManager.getInstance()     // Catch: all -> 0x00b9
            r7.removeAllCookie()     // Catch: all -> 0x00b9
        L_0x0095:
            android.webkit.WebViewDatabase r7 = android.webkit.WebViewDatabase.getInstance(r6)     // Catch: all -> 0x00b9
            r7.clearUsernamePassword()     // Catch: all -> 0x00b9
            android.webkit.WebViewDatabase r7 = android.webkit.WebViewDatabase.getInstance(r6)     // Catch: all -> 0x00b9
            r7.clearHttpAuthUsernamePassword()     // Catch: all -> 0x00b9
            android.webkit.WebViewDatabase r6 = android.webkit.WebViewDatabase.getInstance(r6)     // Catch: all -> 0x00b9
            r6.clearFormData()     // Catch: all -> 0x00b9
            android.webkit.WebStorage r6 = android.webkit.WebStorage.getInstance()     // Catch: all -> 0x00b9
            r6.deleteAllData()     // Catch: all -> 0x00b9
            android.webkit.WebIconDatabase r6 = android.webkit.WebIconDatabase.getInstance()     // Catch: all -> 0x00b9
            r6.removeAllIcons()     // Catch: all -> 0x00b9
            goto L_0x00d2
        L_0x00b9:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "clearAllWebViewCache exception 1 -- "
            r7.append(r0)
            java.lang.String r6 = android.util.Log.getStackTraceString(r6)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.tencent.smtt.utils.TbsLog.m11336e(r1, r6)
        L_0x00d2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.clearAllWebViewCache(android.content.Context, boolean):void");
    }

    public static void clearDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        String e = C3772e.m11479e(str);
        if (TextUtils.isEmpty(e)) {
            e = "*/*";
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.remove("key_tbs_picked_default_browser_" + e).commit();
    }

    public static void closeFileReader(Context context) {
        C3777w a = C3777w.m11466a();
        a.m11465a(context);
        if (a.m11463b()) {
            a.m11461c().m11403p();
        }
    }

    public static String closeNetLogAndSavaToLocal() {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            try {
                Object invokeStaticMethod = a.m11461c().m11443b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "closeNetLogAndSavaToLocal", new Class[0], new Object[0]);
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
            C3815i.m11237a(f10796r, "continueLoadSo", new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        C3777w a;
        if (!(context == null || TbsDownloader.getOverSea(context) || isMiniQBShortCutExist(context, str, str2) || (a = C3777w.m11466a()) == null || !a.m11463b())) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            }
            DexLoader b = a.m11461c().m11443b();
            TbsLog.m11336e("QbSdk", "qbsdk createMiniQBShortCut");
            Object invokeStaticMethod = b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            TbsLog.m11336e("QbSdk", "qbsdk after createMiniQBShortCut ret: " + invokeStaticMethod);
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m11966d(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.m11966d(android.content.Context):void");
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        C3777w a;
        return (context == null || TbsDownloader.getOverSea(context) || (a = C3777w.m11466a()) == null || !a.m11463b() || a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) == null) ? false : true;
    }

    public static void disAllowThirdAppDownload() {
        f10781c = false;
    }

    public static void disableAutoCreateX5Webview() {
        f10788j = false;
    }

    public static void fileInfoDetect(Context context, String str, ValueCallback<String> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            try {
                a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, ValueCallback.class}, context, str, valueCallback);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void forceSysWebView() {
        f10780b = true;
        f10799u = "SysWebViewForcedByOuter: " + Log.getStackTraceString(new Throwable());
        TbsLog.m11336e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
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
        String[] strArr = f10798t;
        if (strArr instanceof String[]) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                strArr2[i] = str + f10798t[i];
            }
            return strArr2;
        }
        Object a = C3815i.m11237a(f10796r, "getJarFiles", new Class[]{Context.class, Context.class, String.class}, context, context2, str);
        if (!(a instanceof String[])) {
            a = new String[]{""};
        }
        return (String[]) a;
    }

    public static boolean getDownloadWithoutWifi() {
        return f10777F;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return f10780b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        String str;
        Object obj = f10796r;
        if (obj == null) {
            str = "getJarFilesAndLibraryPath sExtensionObj is null";
        } else {
            Bundle bundle = (Bundle) C3815i.m11237a(obj, "canLoadX5CoreAndNotLoadSo", new Class[]{Integer.TYPE}, 43967);
            if (bundle == null) {
                str = "getJarFilesAndLibraryPath bundle is null and coreverison is " + C3741o.m11672a().m11652a(true, context);
            } else {
                f10798t = bundle.getStringArray("tbs_jarfiles");
                f10782d = bundle.getString("tbs_librarypath");
                return true;
            }
        }
        TbsLog.m11334i("QbSdk", str);
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        C3777w a = C3777w.m11466a();
        a.m11465a(context);
        if (a == null || !a.m11463b()) {
            return null;
        }
        return a.m11461c().m11427f();
    }

    public static boolean getOnlyDownload() {
        return f10789k;
    }

    public static String getQQBuildNumber() {
        return f10772A;
    }

    public static Map<String, Object> getSettings() {
        return f10792n;
    }

    public static boolean getTBSInstalling() {
        return f10778G;
    }

    public static String getTID() {
        return f10804z;
    }

    public static File getTbsFolderDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (C3789b.m11300d()) {
                return context.getDir("tbs_64", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context.getDir("tbs", 0);
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.m11873g(context);
    }

    public static int getTbsSdkVersion() {
        return 43967;
    }

    public static int getTbsVersion(Context context) {
        return TbsShareManager.isThirdPartyApp(context) ? TbsShareManager.m11882a(context, false) : C3741o.m11672a().m11618i(context);
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.m11882a(context, false);
        }
        int j = C3741o.m11672a().m11616j(context);
        if (j == 0 && C3739m.m11694a(context).m11686c() == 3) {
            reset(context);
        }
        return j;
    }

    public static int getTmpDirTbsVersion(Context context) {
        if (C3739m.m11694a(context).m11686c() == 2) {
            return C3741o.m11672a().m11629e(context, 0);
        }
        if (C3739m.m11694a(context).m11687b("copy_status") == 1) {
            return C3741o.m11672a().m11629e(context, 1);
        }
        return 0;
    }

    public static void initBuglyAsync(boolean z) {
        f10787i = z;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        String str;
        if (f10795q == null) {
            File q = C3741o.m11672a().m11608q(context);
            if (q == null) {
                str = "QbSdk initForinitAndNotLoadSo optDir == null";
            } else {
                File file = new File(q, "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    str = "QbSdk initForinitAndNotLoadSo dexFile.exists()=false";
                } else {
                    String absolutePath = q.getAbsolutePath();
                    C3777w.m11466a().m11462b(context);
                    C3818l.m11220a(context);
                    f10795q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, absolutePath, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    return;
                }
            }
            Log.e("QbSdk", str);
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map<String, Object> map2 = f10792n;
        if (map2 == null) {
            f10792n = map;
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
            TbsLog.m11336e("QbSdk", "initX5Environment,context=null");
            return;
        }
        m11970b(context);
        f10776E = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.5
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
            C3741o.m11672a().m11642b(context, C3723f.f11129a == 0);
        }
        TbsDownloader.needDownload(context, false, false, true, new TbsDownloader.TbsDownloaderCallback() { // from class: com.tencent.smtt.sdk.QbSdk.6
            @Override // com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback
            public void onNeedDownloadFinish(boolean z, int i) {
                if (TbsShareManager.findCoreForThirdPartyApp(context) == 0 && !TbsShareManager.getCoreDisabled()) {
                    TbsShareManager.forceToLoadX5ForThirdApp(context, false);
                }
                if (QbSdk.f10787i && TbsShareManager.isThirdPartyApp(context)) {
                    TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
                }
                QbSdk.preInit(context, preInitCallback);
            }
        });
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        C3723f a = C3723f.m11762a(true);
        a.m11764a(context, false, false);
        if (a == null || !a.m11761b()) {
            return false;
        }
        return a.m11766a().m11535a(context, str, str2, bundle);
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
                C3777w a = C3777w.m11466a();
                if (a != null && a.m11463b() && a.m11461c().m11455a(context, str, null, str2, null) == 0) {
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
        String e = C3772e.m11479e(str);
        if (TextUtils.isEmpty(e)) {
            e = "*/*";
        }
        return sharedPreferences.contains("key_tbs_picked_default_browser_" + e);
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        C3777w a;
        Object invokeStaticMethod;
        if (context == null || TbsDownloader.getOverSea(context) || (a = C3777w.m11466a()) == null || !a.m11463b() || (invokeStaticMethod = a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str)) == null) {
            return false;
        }
        Boolean bool = false;
        if (invokeStaticMethod instanceof Boolean) {
            bool = (Boolean) invokeStaticMethod;
        }
        return bool.booleanValue();
    }

    public static boolean isNeedInitX5FirstTime() {
        return f10801w;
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
        C3723f a = C3723f.m11762a(false);
        return a != null && a.m11754g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if (C3739m.m11694a(context).m11686c() == 2) {
            return false;
        }
        if (!m11968c(context)) {
            return true;
        }
        int i = C3741o.m11672a().m11618i(context);
        Object obj = f10796r;
        Class cls = Integer.TYPE;
        Object a = C3815i.m11237a(obj, "isX5DisabledSync", new Class[]{cls, cls}, Integer.valueOf(i), 43967);
        if (a != null) {
            return ((Boolean) a).booleanValue();
        }
        return true;
    }

    public static void loadTBSSDKExtension(Context context, String str) {
        Constructor<?> constructor;
        boolean z;
        Object newInstance;
        if (f10796r == null) {
            synchronized (QbSdk.class) {
                if (f10796r == null) {
                    if (f10795q == null) {
                        TbsLog.m11334i("QbSdk", "QbSdk loadTBSSDKExtension sExtensionClass is null");
                    }
                    try {
                        constructor = f10795q.getConstructor(Context.class, Context.class, String.class, String.class, String.class);
                        z = true;
                    } catch (Throwable unused) {
                        constructor = null;
                        z = false;
                    }
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        Context e = TbsShareManager.m11875e(context);
                        if (e == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                            TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                            return;
                        }
                        if (context.getApplicationContext() != null) {
                            context = context.getApplicationContext();
                        }
                        newInstance = !z ? e == null ? f10795q.getConstructor(Context.class, Context.class, String.class).newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null) : f10795q.getConstructor(Context.class, Context.class).newInstance(context, e) : constructor.newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null);
                    } else if (!z) {
                        Constructor<?> constructor2 = f10795q.getConstructor(Context.class, Context.class);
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
                    f10796r = newInstance;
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
            String e = C3772e.m11479e(str);
            isDefaultDialog = false;
            DialogC3768d dVar = new DialogC3768d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a = dVar.m11500a();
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
        TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS);
        if (!checkContentProviderPrivilage(context)) {
            return -5;
        }
        if (str != null) {
            String substring = str.substring(str.lastIndexOf(InstructionFileId.DOT) + 1, str.length());
            if (substring != null) {
                substring = substring.toLowerCase();
            }
            if ("apk".equalsIgnoreCase(substring)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                Uri a = FileProvider.m11386a(context, str);
                if (a == null) {
                    valueCallback.onReceiveValue("uri failed");
                    return -6;
                }
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                context.startActivity(intent);
                TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
                Log.e("QbSdk", "open openFileReader ret = 4");
                return 4;
            }
            if (!MttLoader.isBrowserInstalled(context)) {
                str2 = "openFileReader QQ browser not installed";
            } else if (!m11976a(context, str, substring)) {
                Log.e("QbSdk", "openFileReader open in QB isQBSupport: false  ret = 3");
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                return 3;
            } else if (startQBForDoc(context, str, 4, 0, substring, m11975a(context, hashMap))) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue("open QB");
                }
                TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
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
            TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue("filepath error");
        }
        TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
        Log.e("QbSdk", "open openFileReader filepath error ret -1");
        return -1;
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        String str2;
        if (context != null && !context.getApplicationInfo().packageName.equals("com.tencent.qim") && !context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            String e = C3772e.m11479e(str);
            if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            Uri a = FileProvider.m11386a(context, str);
            if (a == null) {
                TbsLog.m11334i("QbSdk", "openFileReaderListWithQBDownload,uri failed");
                valueCallback.onReceiveValue("uri failed");
                return;
            }
            TbsLog.m11334i("QbSdk", "openFileReaderListWithQBDownload,fileUri:" + str + ",mimeType:" + e);
            intent.setDataAndType(a, e);
            isDefaultDialog = false;
            DialogC3768d dVar = new DialogC3768d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a2 = dVar.m11500a();
            TbsLog.m11334i("QbSdk", "openFileReaderListWithQBDownload,defaultBrowser:" + a2);
            if (a2 != null && !TextUtils.isEmpty(a2) && a2.startsWith("extraMenuEvent:")) {
                TbsLog.m11334i("QbSdk", "openFileReaderListWithQBDownload, is default extra menu action");
                valueCallback.onReceiveValue(a2);
            } else if (a2 != null && !TextUtils.isEmpty(a2) && checkApkExist(context, a2)) {
                TbsLog.m11334i("QbSdk", "openFileReaderListWithQBDownload, is default normal menu action");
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
                    TbsLog.m11334i("QbSdk", "isDefaultDialog=true");
                    if (valueCallback != null) {
                        TbsLog.m11334i("QbSdk", "isDefaultDialog=true, can not open");
                        str2 = "can not open";
                        valueCallback.onReceiveValue(str2);
                    }
                } else {
                    try {
                        TbsLog.m11334i("QbSdk", "isDefaultDialog=false,try to open dialog");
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
                        TbsLog.m11334i("QbSdk", "isDefaultDialog=false,try to open dialog, but failed");
                        str2 = "TbsReaderDialogClosed";
                    }
                }
                TbsLog.m11334i("QbSdk", "unexpected return, dialogBuilder not show!");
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
        TbsLog.m11334i("QbSdk", "open openFileReader startMiniQBToLoadUrl filepath = " + str);
        if (!checkContentProviderPrivilage(context)) {
            return -1;
        }
        if (str != null) {
            String lowerCase = str.substring(str.lastIndexOf(InstructionFileId.DOT) + 1).toLowerCase();
            if (!MttLoader.isBrowserInstalled(context)) {
                TbsLog.m11334i("QbSdk", "openFileReader QQ browser not installed");
                return -4;
            } else if (!m11976a(context, str, lowerCase)) {
                TbsLog.m11334i("QbSdk", "openFileReader open in QB isQBSupport: false");
                return -2;
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
                hashMap.put("PosID", Integer.toString(4));
                if (MttLoader.openDocWithQb(context, str, 0, lowerCase, str2, hashMap, null)) {
                    return 0;
                }
                TbsLog.m11334i("QbSdk", "openFileReader startQBForDoc return false");
                return -3;
            }
        } else {
            TbsLog.m11334i("QbSdk", "open openFileReader filepath error");
            return -5;
        }
    }

    public static void openNetLog(String str) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            try {
                a.m11461c().m11443b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "openNetLog", new Class[]{String.class}, str);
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
            TbsLog.m11334i("QbSdk", "preInit -- processName: " + getCurrentProcessName(context));
            TbsLog.m11334i("QbSdk", "preInit -- stack: " + Log.getStackTraceString(new Throwable("#")));
            f10790l = f10779a;
            if (!f10797s) {
                final Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.QbSdk.3
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
                        if (r4 != null) goto L_0x0019;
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
                            if (r4 == r0) goto L_0x0020
                            r0 = 2
                            if (r4 == r0) goto L_0x0014
                            r0 = 3
                            if (r4 == r0) goto L_0x000c
                            goto L_0x0047
                        L_0x000c:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L_0x0047
                            r4.onCoreInitFinished()
                            goto L_0x0047
                        L_0x0014:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L_0x001c
                            r0 = 0
                        L_0x0019:
                            r4.onViewInitFinished(r0)
                        L_0x001c:
                            com.tencent.smtt.utils.TbsLog.writeLogToDisk()
                            goto L_0x0047
                        L_0x0020:
                            com.tencent.smtt.sdk.TbsExtensionFunctionManager r4 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance()
                            android.content.Context r1 = r3
                            java.lang.String r2 = "disable_unpreinit.txt"
                            boolean r4 = r4.canUseFunction(r1, r2)
                            com.tencent.smtt.sdk.QbSdk.m11972a(r4)
                            boolean r4 = com.tencent.smtt.sdk.QbSdk.f10788j
                            if (r4 == 0) goto L_0x0042
                            com.tencent.smtt.sdk.w r4 = com.tencent.smtt.sdk.C3777w.m11466a()
                            com.tencent.smtt.sdk.x r4 = r4.m11461c()
                            if (r4 == 0) goto L_0x0042
                            android.content.Context r1 = r3
                            r4.m11457a(r1)
                        L_0x0042:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L_0x001c
                            goto L_0x0019
                        L_0x0047:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.HandlerC36503.handleMessage(android.os.Message):void");
                    }
                };
                Thread thread = new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.4
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        int a = C3741o.m11672a().m11652a(true, context);
                        TbsDownloader.setAppContext(context);
                        TbsLog.m11334i("QbSdk", "QbSdk preinit ver is " + a);
                        if (a == 0) {
                            C3741o.m11672a().m11642b(context, true);
                        }
                        TbsLog.m11334i("QbSdk", "preInit -- prepare initAndLoadSo");
                        C3723f.m11762a(true).m11764a(context, false, false);
                        C3777w a2 = C3777w.m11466a();
                        a2.m11465a(context);
                        boolean b = a2.m11463b();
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
                f10797s = true;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void reset(android.content.Context r5, boolean r6) {
        /*
            r0 = 1
            java.lang.String r1 = "QbSdk"
            java.lang.String r2 = "QbSdk reset!"
            com.tencent.smtt.utils.TbsLog.m11335e(r1, r2, r0)
            com.tencent.smtt.sdk.TbsDownloader.stopDownload()     // Catch: all -> 0x0079
            r2 = 0
            if (r6 == 0) goto L_0x002d
            boolean r6 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r5)     // Catch: all -> 0x0079
            if (r6 != 0) goto L_0x002d
            com.tencent.smtt.sdk.o r6 = com.tencent.smtt.sdk.C3741o.m11672a()     // Catch: all -> 0x0079
            int r6 = r6.m11620h(r5)     // Catch: all -> 0x0079
            com.tencent.smtt.sdk.o r3 = com.tencent.smtt.sdk.C3741o.m11672a()     // Catch: all -> 0x0079
            int r3 = r3.m11618i(r5)     // Catch: all -> 0x0079
            r4 = 43300(0xa924, float:6.0676E-41)
            if (r6 <= r4) goto L_0x002d
            if (r6 == r3) goto L_0x002d
            r6 = 1
            goto L_0x002e
        L_0x002d:
            r6 = 0
        L_0x002e:
            com.tencent.smtt.sdk.TbsDownloader.m11936c(r5)     // Catch: all -> 0x0079
            java.io.File r3 = getTbsFolderDir(r5)     // Catch: all -> 0x0079
            java.lang.String r4 = "core_share_decouple"
            com.tencent.smtt.utils.FileUtil.m11363a(r3, r2, r4)     // Catch: all -> 0x0079
            java.lang.String r3 = "delete downloaded apk success"
            com.tencent.smtt.utils.TbsLog.m11333i(r1, r3, r0)     // Catch: all -> 0x0079
            java.lang.ThreadLocal<java.lang.Integer> r0 = com.tencent.smtt.sdk.C3741o.f11197a     // Catch: all -> 0x0079
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: all -> 0x0079
            r0.set(r3)     // Catch: all -> 0x0079
            java.io.File r0 = new java.io.File     // Catch: all -> 0x0079
            java.io.File r3 = r5.getFilesDir()     // Catch: all -> 0x0079
            java.lang.String r4 = "bugly_switch.txt"
            r0.<init>(r3, r4)     // Catch: all -> 0x0079
            boolean r3 = r0.exists()     // Catch: all -> 0x0079
            if (r3 == 0) goto L_0x005c
            r0.delete()     // Catch: all -> 0x0079
        L_0x005c:
            if (r6 == 0) goto L_0x0092
            com.tencent.smtt.sdk.o r6 = com.tencent.smtt.sdk.C3741o.m11672a()     // Catch: all -> 0x0079
            java.io.File r6 = r6.m11609p(r5)     // Catch: all -> 0x0079
            com.tencent.smtt.sdk.o r0 = com.tencent.smtt.sdk.C3741o.m11672a()     // Catch: all -> 0x0079
            java.io.File r0 = r0.m11625f(r5, r2)     // Catch: all -> 0x0079
            com.tencent.smtt.utils.FileUtil.m11351b(r6, r0)     // Catch: all -> 0x0079
            com.tencent.smtt.sdk.o r6 = com.tencent.smtt.sdk.C3741o.m11672a()     // Catch: all -> 0x0079
            r6.m11650b(r5)     // Catch: all -> 0x0079
            goto L_0x0092
        L_0x0079:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "QbSdk reset exception:"
            r6.append(r0)
            java.lang.String r5 = android.util.Log.getStackTraceString(r5)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m11336e(r1, r5)
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.reset(android.content.Context, boolean):void");
    }

    public static void resetDecoupleCore(Context context) {
        TbsLog.m11335e("QbSdk", "QbSdk resetDecoupleCore!", true);
        try {
            FileUtil.m11352b(C3741o.m11672a().m11609p(context));
        } catch (Throwable th) {
            TbsLog.m11336e("QbSdk", "QbSdk resetDecoupleCore exception:" + Log.getStackTraceString(th));
        }
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            String substring = str.substring(3);
            f10804z = "0000000000000000".substring(substring.length()) + substring;
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z) {
        f10773B = z;
        TbsLog.m11334i("QbSdk", "setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is " + f10773B);
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z) {
        mDisableUseHostBackupCore = z;
        TbsLog.m11334i("QbSdk", "setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is " + mDisableUseHostBackupCore);
    }

    public static void setDownloadWithoutWifi(boolean z) {
        f10777F = z;
    }

    public static void setNeedInitX5FirstTime(boolean z) {
        f10801w = z;
    }

    public static void setNetLogEncryptionKey(String str) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            try {
                a.m11461c().m11443b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "setNetLogEncryptionKey", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setNewDnsHostList(String str) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            try {
                a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "setNewDnsHostList", new Class[0], str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setOnlyDownload(boolean z) {
        f10789k = z;
    }

    public static void setQQBuildNumber(String str) {
        f10772A = str;
    }

    public static void setTBSInstallingStatus(boolean z) {
        f10778G = z;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        f10775D = tbsListener;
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
            map = instance.f10889a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else if (i >= 150 && i <= 159) {
            instance = TbsDownloadUpload.getInstance(context);
            map = instance.f10889a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        } else {
            return;
        }
        map.put(str, valueOf);
        instance.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS);
        if (context == null) {
            return -100;
        }
        C3777w a = C3777w.m11466a();
        a.m11465a(context);
        if (!a.m11463b()) {
            TbsCoreLoadStat.getInstance().m11958a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE);
            Log.e("QbSdk", "startMiniQBToLoadUrl  ret = -102");
            return -102;
        } else if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") && getTbsVersion(context) < 25487) {
            return -101;
        } else {
            int a2 = a.m11461c().m11455a(context, str, hashMap, null, valueCallback);
            if (a2 == 0) {
                TbsCoreLoadStat.getInstance().m11958a(context, 503);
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
        C3777w a;
        Object invokeStaticMethod;
        IX5WebViewBase iX5WebViewBase;
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        if (webView == null) {
            try {
                String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                if (!((str2 != TbsConfig.APP_WX && str2 != TbsConfig.APP_QQ) || (a = C3777w.m11466a()) == null || !a.m11463b() || (invokeStaticMethod = a.m11461c().m11443b().invokeStaticMethod("com.tencent.smtt.webkit.WebViewList", "getCurrentMainWebviewJustForQQandWechat", new Class[0], new Object[0])) == null || (iX5WebViewBase = (IX5WebViewBase) invokeStaticMethod) == null)) {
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
        C3777w a = C3777w.m11466a();
        a.m11465a(context);
        if (hashMap != null && "5".equals(hashMap.get("PosID")) && a.m11463b()) {
            Bundle bundle = (Bundle) a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getAdWebViewInfoFromX5Core", new Class[0], new Object[0]);
        }
        if (MttLoader.loadUrl(context, str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
            return a.m11463b() && (context == null || !context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") || getTbsVersion(context) >= 25487) && a.m11461c().m11455a(context, str, hashMap, null, valueCallback) == 0;
        }
        return true;
    }

    public static void unForceSysWebView() {
        f10780b = false;
        TbsLog.m11336e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        synchronized (QbSdk.class) {
        }
        return true;
    }

    public static void uploadNetLog(String str) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            try {
                a.m11461c().m11443b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "uploadNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean useSoftWare() {
        Object obj = f10796r;
        if (obj == null) {
            return false;
        }
        Object a = C3815i.m11237a(obj, "useSoftWare", new Class[0], new Object[0]);
        if (a == null) {
            a = C3815i.m11237a(f10796r, "useSoftWare", new Class[]{Integer.TYPE}, Integer.valueOf(C3706a.m11823a()));
        }
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }
}
