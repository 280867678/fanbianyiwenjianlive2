package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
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
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import androidx.core.provider.FontsContractCompat;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.gms.common.internal.ImagesContract;
import com.tencent.smtt.export.external.DexClassLoaderProvider;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.p034ui.dialog.C2655e;
import com.tencent.smtt.sdk.p034ui.dialog.DialogC2651d;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C2673a;
import com.tencent.smtt.utils.C2674b;
import com.tencent.smtt.utils.C2705i;
import com.tencent.smtt.utils.C2710m;
import com.tencent.smtt.utils.C2717q;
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
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

@SuppressLint({"NewApi"})
/* loaded from: classes4.dex */
public class QbSdk {

    /* renamed from: A */
    public static int f1322A = 170;

    /* renamed from: B */
    public static String f1323B = null;

    /* renamed from: C */
    public static String f1324C = null;

    /* renamed from: D */
    public static boolean f1325D = false;

    /* renamed from: E */
    public static boolean f1326E = true;
    public static final int EXTENSION_INIT_FAILURE = -99999;

    /* renamed from: F */
    public static TbsListener f1327F = null;
    public static final String FILERADER_MENUDATA = "menuData";

    /* renamed from: G */
    public static TbsListener f1328G = null;

    /* renamed from: H */
    public static boolean f1329H = false;

    /* renamed from: I */
    public static boolean f1330I = false;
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
    public static boolean f1335b = false;

    /* renamed from: c */
    public static boolean f1336c = true;

    /* renamed from: d */
    public static String f1337d = null;

    /* renamed from: e */
    public static boolean f1338e = false;

    /* renamed from: f */
    public static long f1339f = 0;

    /* renamed from: g */
    public static long f1340g = 0;

    /* renamed from: i */
    public static boolean f1342i = true;
    public static boolean isDefaultDialog = false;

    /* renamed from: j */
    public static boolean f1343j = true;

    /* renamed from: k */
    public static boolean f1344k = false;

    /* renamed from: l */
    public static boolean f1345l = false;
    public static boolean mDisableUseHostBackupCore = false;

    /* renamed from: p */
    public static int f1349p = 0;

    /* renamed from: q */
    public static String f1350q = "";

    /* renamed from: r */
    public static Class<?> f1351r = null;

    /* renamed from: s */
    public static Object f1352s = null;
    public static boolean sIsVersionPrinted = false;

    /* renamed from: t */
    public static boolean f1353t = false;

    /* renamed from: u */
    public static String[] f1354u = null;

    /* renamed from: v */
    public static String f1355v = "NULL";

    /* renamed from: w */
    public static String f1356w = "UNKNOWN";

    /* renamed from: x */
    public static boolean f1357x = false;

    /* renamed from: y */
    public static boolean f1358y = true;

    /* renamed from: z */
    public static int f1359z;

    /* renamed from: h */
    public static Object f1341h = new Object();

    /* renamed from: a */
    public static boolean f1334a = false;

    /* renamed from: m */
    public static volatile boolean f1346m = f1334a;

    /* renamed from: n */
    public static TbsListener f1347n = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.7
        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadFinish(int i) {
            if (TbsDownloader.needDownloadDecoupleCore()) {
                TbsLog.m213i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is true", true);
                TbsDownloader.f1452a = true;
                return;
            }
            TbsLog.m213i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is false", true);
            TbsDownloader.f1452a = false;
            if (QbSdk.f1327F != null) {
                QbSdk.f1327F.onDownloadFinish(i);
            }
            if (QbSdk.f1328G != null) {
                QbSdk.f1328G.onDownloadFinish(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadProgress(int i) {
            if (QbSdk.f1328G != null) {
                QbSdk.f1328G.onDownloadProgress(i);
            }
            if (QbSdk.f1327F != null) {
                QbSdk.f1327F.onDownloadProgress(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onInstallFinish(int i) {
            if (i != 200) {
            }
            TbsLog.m213i("QbSdk", "onInstallFinish errCode is " + i, true);
            QbSdk.setTBSInstallingStatus(false);
            TbsDownloader.f1452a = false;
            if (TbsDownloader.startDecoupleCoreIfNeeded()) {
                TbsDownloader.f1452a = true;
            } else {
                TbsDownloader.f1452a = false;
            }
            if (QbSdk.f1327F != null) {
                QbSdk.f1327F.onInstallFinish(i);
            }
            if (QbSdk.f1328G != null) {
                QbSdk.f1328G.onInstallFinish(i);
            }
        }
    };

    /* renamed from: o */
    public static Map<String, Object> f1348o = null;

    /* renamed from: J */
    public static boolean f1331J = true;

    /* renamed from: K */
    public static boolean f1332K = true;

    /* renamed from: L */
    public static boolean f1333L = true;

    /* loaded from: classes4.dex */
    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    /* renamed from: a */
    public static Bundle m894a(Context context, Bundle bundle) throws Exception {
        TbsLogReport tbsLogReport;
        String str;
        if (!m897a(context)) {
            tbsLogReport = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        } else {
            Object a = C2705i.m111a(f1352s, "incrUpdate", new Class[]{Context.class, Bundle.class}, context, bundle);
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
    public static Bundle m890a(Context context, Map<String, String> map) {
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
    public static Object m891a(Context context, String str, Bundle bundle) {
        if (!m897a(context)) {
            return Integer.valueOf((int) EXTENSION_INIT_FAILURE);
        }
        Object a = C2705i.m111a(f1352s, "miscCall", new Class[]{String.class, Bundle.class}, str, bundle);
        if (a != null) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public static String m898a() {
        return f1350q;
    }

    /* renamed from: a */
    public static void m893a(Context context, Integer num, Map<Integer, String> map) {
        if (m897a(context)) {
            C2705i.m111a(f1352s, "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        }
    }

    /* renamed from: a */
    public static synchronized void m892a(Context context, String str) {
        synchronized (QbSdk.class) {
            if (!f1334a) {
                f1334a = true;
                f1356w = "forceSysWebViewInner: " + str;
                TbsLog.m217e("QbSdk", "forceSysWebViewInner", "Reason:" + f1356w);
                TbsLog.m217e("QbSdk", "forceSysWebViewInner", Log.getStackTraceString(new Throwable("#")));
                TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER);
            }
        }
    }

    /* renamed from: a */
    public static boolean m897a(Context context) {
        try {
            if (f1351r != null) {
                return true;
            }
            File r = C2626p.m563a().m497r(context);
            if (r == null) {
                TbsLog.m218e("QbSdk", "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(r, "tbs_sdk_extension_dex.jar");
            if (!file.exists()) {
                TbsLog.m216e("QbSdk", "QbSdk initExtension (false) dexFile.exists()=false", true);
                return false;
            }
            TbsLog.m215i("QbSdk", "new DexLoader #3 dexFile is " + file.getAbsolutePath());
            C2661x.m354a().m350b(context);
            C2710m.m85a(context);
            f1351r = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, r.getAbsolutePath(), getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            if (isEnableSensitiveApi() || C2705i.m114a(f1351r, "isSuiteableGetSensitative", (Class<?>[]) new Class[0], new Object[0]) != null) {
                loadTBSSDKExtension(context, file.getParent());
                return true;
            }
            TbsLog.m218e("QbSdk", "isSuiteableGetSensitative check failed,can not use x5");
            return false;
        } catch (Throwable th) {
            TbsLog.m218e("QbSdk", "initExtension sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m896a(Context context, int i) {
        return m895a(context, i, 20000);
    }

    /* renamed from: a */
    public static boolean m895a(Context context, int i, int i2) {
        Map<String, Object> map = f1348o;
        if (map != null && map.containsKey(KEY_SET_SENDREQUEST_AND_UPLOAD) && f1348o.get(KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            TbsLog.m215i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
            return true;
        } else if (isEnableSensitiveApi() || C2705i.m114a(f1351r, "isSuiteableGetSensitative", (Class<?>[]) new Class[0], new Object[0]) != null) {
            C2626p.m563a().m533b(context, C2608g.f1699a == 0);
            if (!m883c(context)) {
                return true;
            }
            Object obj = f1352s;
            Class cls = Integer.TYPE;
            Object a = C2705i.m111a(obj, "isX5Disabled", new Class[]{cls, cls, cls}, Integer.valueOf(i), 44085, Integer.valueOf(i2));
            if (a == null) {
                Object obj2 = f1352s;
                Class cls2 = Integer.TYPE;
                a = C2705i.m111a(obj2, "isX5Disabled", new Class[]{cls2, cls2}, Integer.valueOf(i), 44085);
                if (a == null) {
                    return true;
                }
            }
            return ((Boolean) a).booleanValue();
        } else {
            TbsLog.m218e("QbSdk", "isSuiteableGetSensitative check failed,can not use x5");
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static boolean m889a(Context context, boolean z) {
        int i;
        File file;
        TbsLog.initIfNeed(context);
        if (!sIsVersionPrinted) {
            TbsLog.m215i("QbSdk", "svn revision: jnizz; SDK_VERSION_CODE: 44085; SDK_VERSION_NAME: 4.3.0.185");
            sIsVersionPrinted = true;
        }
        if (f1334a && !z) {
            TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED);
            TbsLog.m217e("QbSdk", "init", "Force WebView Inner, " + f1356w);
            return false;
        } else if (f1335b) {
            TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER);
            TbsLog.m217e("QbSdk", "init", "QbSdk init mIsSysWebViewForcedByOuter = true, " + f1355v);
            return false;
        } else {
            if (!f1326E) {
                m881d(context);
            }
            try {
                File r = C2626p.m563a().m497r(context);
                if (r == null) {
                    TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                    return false;
                }
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (f1349p == 0 || f1349p == TbsShareManager.m788d(context)) {
                        i = TbsShareManager.m788d(context);
                    } else {
                        f1351r = null;
                        f1352s = null;
                        TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY);
                        TbsLog.m207w("QbSdk", "init", "return false, thirdParty not match TBS core ver, details:sTbsVersion: " + f1349p + "; AvailableTbsCoreVersion: " + TbsShareManager.m788d(context));
                        return false;
                    }
                } else if (f1349p != 0) {
                    i = C2626p.m563a().m543a(true, context);
                    if (f1349p != i) {
                        f1351r = null;
                        f1352s = null;
                        TbsCoreLoadStat tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat.m873a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, new Throwable("sTbsVersion: " + f1349p + "; tbsCoreInstalledVer: " + i));
                        return false;
                    }
                } else {
                    i = 0;
                }
                f1349p = i;
                if (TbsDownloader.m867a(context, f1349p)) {
                    TbsLog.m214i("QbSdk", "init", "version " + f1349p + " is in blacklist,can not load! return");
                    return false;
                } else if (f1351r != null && f1352s != null) {
                    return true;
                } else {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        file = new File(C2626p.m563a().m497r(context), "tbs_sdk_extension_dex.jar");
                    } else if (TbsShareManager.m781j(context)) {
                        file = new File(TbsShareManager.m790c(context), "tbs_sdk_extension_dex.jar");
                    } else {
                        TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, new Throwable("isShareTbsCoreAvailable false!"));
                        return false;
                    }
                    if (!file.exists()) {
                        int j = C2626p.m563a().m506j(context);
                        File file2 = new File(file.getParentFile(), DexClassLoaderProvider.LAST_DEX_NAME);
                        TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR);
                        TbsLog.m207w("QbSdk", "init", "[loadMsg] extension is miss, fusion exist is " + file2.exists() + ", core is " + j + ", dexPath is " + file.getPath());
                        return false;
                    }
                    String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : r.getAbsolutePath();
                    TbsLog.m214i("QbSdk", "init", "optDirExtension #1 is " + hostCorePathAppDefined);
                    TbsLog.m214i("QbSdk", "init", "new DexLoader #1 dexFile is " + file.getAbsolutePath());
                    C2661x.m354a().m350b(context);
                    C2710m.m85a(context);
                    f1351r = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    if (isEnableSensitiveApi() || C2705i.m114a(f1351r, "isSuiteableGetSensitative", (Class<?>[]) new Class[0], new Object[0]) != null) {
                        loadTBSSDKExtension(context, file.getParent());
                        C2705i.m111a(f1352s, "setClientVersion", new Class[]{Integer.TYPE}, 1);
                        return true;
                    }
                    TbsLog.m217e("QbSdk", "init", "isSuiteableGetSensitative check failed, can not use x5");
                    return false;
                }
            } catch (Throwable th) {
                TbsLog.m218e("QbSdk", "QbSdk init Throwable: " + Log.getStackTraceString(th));
                TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, th);
                return false;
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01b8 -> B:142:0x01ba). Please submit an issue!!! */
    /* renamed from: a */
    public static boolean m888a(Context context, boolean z, boolean z2) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        int i2;
        Throwable th;
        TbsLog.m214i("QbSdk", "canLoadX5", "#1# installTbsCoreIfNeeded");
        boolean z3 = true;
        boolean z4 = false;
        C2626p.m563a().m533b(context, C2608g.f1699a == 0);
        int disabledCoreVersion = TbsPVConfig.getInstance(context).getDisabledCoreVersion();
        if (disabledCoreVersion != 0 && disabledCoreVersion == C2626p.m563a().m506j(context)) {
            TbsLog.m217e("QbSdk", "canLoadX5", "#2-1# force use sys by remote switch");
            return false;
        } else if (isEnableSensitiveApi() || C2705i.m111a(f1352s, "isSuiteableGetSensitative", new Class[0], new Object[0]) != null) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.m214i("QbSdk", "canLoadX5", "#2# isThirdPartyApp");
                if (!TbsShareManager.m782i(context)) {
                    TbsLog.m207w("QbSdk", "canLoadX5", "#2-3# thirdParty no core available before init");
                    TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY);
                    return false;
                }
            }
            if (!m889a(context, z)) {
                TbsLog.m217e("QbSdk", "canLoadX5", "#2-4# QbSdk.init failure!");
                return false;
            }
            Object a = C2705i.m111a(f1352s, "canLoadX5Core", new Class[]{Integer.TYPE}, 44085);
            StringBuilder sb = new StringBuilder();
            sb.append("#3# invoke sExtensionObj canLoadX5Core and ret is ");
            sb.append(a != null);
            TbsLog.m214i("QbSdk", "canLoadX5", sb.toString());
            if (a == null) {
                Object a2 = C2705i.m111a(f1352s, "canLoadX5", new Class[]{Integer.TYPE}, Integer.valueOf(C2589a.m722a()));
                if (a2 == null) {
                    TbsCoreLoadStat.getInstance().m874a(context, 308);
                } else if ((a2 instanceof String) && ((String) a2).equalsIgnoreCase("AuthenticationFail")) {
                    return false;
                } else {
                    if (a2 instanceof Boolean) {
                        f1349p = C2608g.m652d();
                        boolean a3 = m896a(context, C2608g.m652d());
                        Boolean bool = (Boolean) a2;
                        if (!bool.booleanValue() || a3) {
                            z3 = false;
                        }
                        if (!z3) {
                            TbsLog.m218e(TbsListener.tag_load_error, "318");
                            TbsLog.m208w(TbsListener.tag_load_error, "isX5Disable:" + a3);
                            TbsLog.m208w(TbsListener.tag_load_error, "(Boolean) ret:" + bool);
                        }
                        return z3;
                    }
                }
            } else if ((a instanceof String) && ((String) a).equalsIgnoreCase("AuthenticationFail")) {
                TbsLog.m217e("QbSdk", "canLoadX5", "[LoadError] authenticationFail");
                return false;
            } else if (!(a instanceof Bundle)) {
                TbsCoreLoadStat tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                tbsCoreLoadStat2.m873a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, new Throwable("" + a));
                TbsLog.m217e("QbSdk", "canLoadX5", "[LoadError] ret not instance of bundle, ret:" + a);
                return false;
            } else {
                Bundle bundle = (Bundle) a;
                if (bundle.isEmpty()) {
                    TbsCoreLoadStat tbsCoreLoadStat3 = TbsCoreLoadStat.getInstance();
                    tbsCoreLoadStat3.m873a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_EMPTY_BUNDLE, new Throwable("" + a));
                    TbsLog.m217e("QbSdk", "canLoadX5", "[LoadError] empty bundle" + a);
                    return false;
                }
                try {
                    i = bundle.getInt(FontsContractCompat.Columns.RESULT_CODE, -1);
                } catch (Exception e) {
                    TbsLog.m218e("QbSdk", "bundle.getInt(KEY_RESULT_CODE) error : " + e.toString());
                    i = -1;
                }
                boolean z5 = i == 0;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    C2608g.m660a(TbsShareManager.m788d(context));
                    String valueOf = String.valueOf(TbsShareManager.m788d(context));
                    f1350q = valueOf;
                    if (valueOf.length() == 5) {
                        f1350q = "0" + f1350q;
                    }
                    if (f1350q.length() != 6) {
                        f1350q = "";
                    }
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 12) {
                            f1350q = bundle.getString("tbs_core_version", "0");
                        } else {
                            String string = bundle.getString("tbs_core_version");
                            f1350q = string;
                            if (string == null) {
                                f1350q = "0";
                            }
                        }
                    } catch (Exception unused) {
                        f1350q = "0";
                    }
                    try {
                        f1349p = Integer.parseInt(f1350q);
                    } catch (NumberFormatException unused2) {
                        f1349p = 0;
                    }
                    C2608g.m660a(f1349p);
                    int i3 = f1349p;
                    if (i3 == 0) {
                        TbsCoreLoadStat.getInstance().m873a(context, 307, new Throwable("sTbsVersion is 0"));
                        TbsLog.m217e("QbSdk", "canLoadX5", "[LoadError] sTbsVersion is 0");
                        return false;
                    }
                    if ((i3 <= 0 || i3 > 25442) && f1349p != 25472) {
                        z3 = false;
                    }
                    if (z3) {
                        FileUtil.m235b(C2626p.m563a().m497r(context));
                        TbsCoreLoadStat tbsCoreLoadStat4 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat4.m873a(context, 307, new Throwable("is_obsolete --> delete old core:" + f1349p));
                        TbsLog.m217e("QbSdk", "canLoadX5", "is_obsolete --> delete old core:" + f1349p);
                        return false;
                    }
                }
                try {
                    String[] stringArray = bundle.getStringArray("tbs_jarfiles");
                    f1354u = stringArray;
                    if (!(stringArray instanceof String[])) {
                        TbsCoreLoadStat tbsCoreLoadStat5 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat5.m873a(context, 307, new Throwable("sJarFiles not instanceof String[]: " + f1354u));
                        TbsLog.m217e("QbSdk", "canLoadX5", "sJarFiles not instanceof String[]: " + f1354u);
                        return false;
                    }
                    try {
                        f1337d = bundle.getString("tbs_librarypath");
                        Object obj = null;
                        if (i != 0) {
                            try {
                                obj = C2705i.m111a(f1352s, "getErrorCodeForLogReport", new Class[0], new Object[0]);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (i != -2) {
                            if (i != -1) {
                                if (i != 0) {
                                    tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                    i2 = TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT;
                                    th = new Throwable("detail: " + obj + "errcode" + i);
                                }
                                z4 = z5;
                            } else if (obj instanceof Integer) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = ((Integer) obj).intValue();
                                th = new Throwable("detail: " + obj);
                            } else {
                                TbsCoreLoadStat tbsCoreLoadStat6 = TbsCoreLoadStat.getInstance();
                                tbsCoreLoadStat6.m873a(context, 307, new Throwable("detail: " + obj));
                                z4 = z5;
                            }
                        } else if (obj instanceof Integer) {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = ((Integer) obj).intValue();
                            th = new Throwable("detail: " + obj);
                        } else {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = TbsListener.ErrorCode.INFO_DISABLE_X5;
                            th = new Throwable("detail: " + obj);
                        }
                        tbsCoreLoadStat.m873a(context, i2, th);
                        z4 = z5;
                    } catch (Exception unused3) {
                        return false;
                    }
                } catch (Throwable th2) {
                    TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, th2);
                    return false;
                }
            }
            if (!z4) {
                TbsLog.m207w("QbSdk", "canLoadX5", "#4# error code: 319");
            }
            return z4;
        } else {
            TbsLog.m217e("QbSdk", "canLoadX5", "[LoadError] sensitiveApi is disabled!");
            return false;
        }
    }

    /* renamed from: b */
    public static String m886b() {
        Object invokeStaticMethod;
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b() || (invokeStaticMethod = a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0])) == null || !(invokeStaticMethod instanceof String)) {
            return null;
        }
        return (String) invokeStaticMethod;
    }

    /* renamed from: b */
    public static boolean m885b(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return false;
        }
        try {
            if (!context.getApplicationInfo().packageName.contains("com.tencent.portfolio")) {
                return true;
            }
            TbsLog.m215i("QbSdk", "clearPluginConfigFile #1");
            String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            String str = context.getPackageManager().getPackageInfo("com.tencent.portfolio", 0).versionName;
            TbsLog.m215i("QbSdk", "clearPluginConfigFile oldAppVersionName is " + string + " newAppVersionName is " + str);
            if (string == null || string.contains(str) || (sharedPreferences = context.getSharedPreferences("plugin_setting", 0)) == null) {
                return true;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            TbsLog.m215i("QbSdk", "clearPluginConfigFile done");
            return true;
        } catch (Throwable th) {
            TbsLog.m215i("QbSdk", "clearPluginConfigFile error is " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m883c(Context context) {
        File file;
        try {
            if (f1351r != null) {
                return true;
            }
            File r = C2626p.m563a().m497r(context);
            if (r == null) {
                TbsLog.m218e("QbSdk", "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(C2626p.m563a().m497r(context), "tbs_sdk_extension_dex.jar");
            } else if (TbsShareManager.m781j(context)) {
                file = new File(TbsShareManager.m790c(context), "tbs_sdk_extension_dex.jar");
            } else {
                TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE);
                return false;
            }
            if (!file.exists()) {
                TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
                return false;
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : r.getAbsolutePath();
            TbsLog.m215i("QbSdk", "QbSdk init optDirExtension #3 is " + hostCorePathAppDefined);
            TbsLog.m215i("QbSdk", "new DexLoader #4 dexFile is " + file.getAbsolutePath());
            C2661x.m354a().m350b(context);
            C2710m.m85a(context);
            f1351r = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            if (isEnableSensitiveApi() || C2705i.m114a(f1351r, "isSuiteableGetSensitative", (Class<?>[]) new Class[0], new Object[0]) != null) {
                loadTBSSDKExtension(context, file.getParent());
                C2705i.m111a(f1352s, "setClientVersion", new Class[]{Integer.TYPE}, 1);
                return true;
            }
            TbsLog.m218e("QbSdk", "isSuiteableGetSensitative check failed,can not use x5");
            return false;
        } catch (Throwable th) {
            TbsLog.m218e("QbSdk", "initForX5DisableConfig sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    public static void canGetAndroidId(boolean z) {
        f1332K = z;
        String str = "CanGetAndroidID is " + z;
        TbsLog.m215i("QbSdk", "CanGetAndroidID is " + z);
    }

    public static void canGetDeviceId(boolean z) {
        f1331J = z;
        String str = "canGetDeviceId is " + z;
        TbsLog.m215i("QbSdk", "canGetDeviceId is " + z);
    }

    public static void canGetSubscriberId(boolean z) {
        f1333L = z;
        String str = "canGetSubscriberId is " + z;
        TbsLog.m215i("QbSdk", "canGetSubscriberId is " + z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean canLoadVideo(android.content.Context r5) {
        /*
            java.lang.Object r0 = com.tencent.smtt.sdk.QbSdk.f1352s
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]
            java.lang.Class r3 = java.lang.Integer.TYPE
            r4 = 0
            r2[r4] = r3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r1[r4] = r3
            java.lang.String r3 = "canLoadVideo"
            java.lang.Object r0 = com.tencent.smtt.utils.C2705i.m111a(r0, r3, r2, r1)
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
            r1.m874a(r5, r2)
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
        return m888a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && Build.VERSION.SDK_INT == 19) {
                return true;
            }
            if (f1351r == null) {
                File r = C2626p.m563a().m497r(context);
                if (r == null) {
                    TbsLog.m218e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.m790c(context), "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    TbsLog.m216e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : r.getAbsolutePath();
                TbsLog.m215i("QbSdk", "QbSdk init optDirExtension #2 is " + hostCorePathAppDefined);
                TbsLog.m215i("QbSdk", "new DexLoader #2 dexFile is " + file.getAbsolutePath());
                C2661x.m354a().m350b(context);
                C2710m.m85a(context);
                f1351r = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                if (f1352s == null) {
                    if (TbsShareManager.m786e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                        return false;
                    } else if (isEnableSensitiveApi() || C2705i.m114a(f1351r, "isSuiteableGetSensitative", (Class<?>[]) new Class[0], new Object[0]) != null) {
                        loadTBSSDKExtension(context, file.getParent());
                    } else {
                        TbsLog.m218e("QbSdk", "isSuiteableGetSensitative check failed,can not use x5");
                        return false;
                    }
                }
            }
            Object a = C2705i.m111a(f1352s, "canLoadX5CoreForThirdApp", new Class[0], new Object[0]);
            if (a == null || !(a instanceof Boolean)) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable th) {
            TbsLog.m218e("QbSdk", "canLoadX5FirstTimeThirdApp sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    public static void canOpenFile(final Context context, final String str, final ValueCallback<Boolean> valueCallback) {
        new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C2661x a = C2661x.m354a();
                a.m353a(context);
                final boolean a2 = a.m351b() ? a.m349c().m344a(context, str) : false;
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
        m889a(context, false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.FileInputStream, java.io.InputStream] */
    public static boolean canOpenWebPlus(Context context) {
        Throwable th;
        ?? fileInputStream;
        if (f1359z == 0) {
            f1359z = C2589a.m722a();
        }
        TbsLog.m215i("QbSdk", "canOpenWebPlus - totalRAM: " + f1359z);
        boolean z = false;
        if (Build.VERSION.SDK_INT < 7 || f1359z < f1322A || context == null) {
            return false;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(new File(C2626p.m563a().m497r(context), "tbs.conf")));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream2);
                String property = properties.getProperty("android_sdk_max_supported");
                String property2 = properties.getProperty("android_sdk_min_supported");
                int parseInt = Integer.parseInt(property);
                int parseInt2 = Integer.parseInt(property2);
                int parseInt3 = Integer.parseInt(Build.VERSION.SDK);
                if (parseInt3 <= parseInt && parseInt3 >= parseInt2) {
                    int parseInt4 = Integer.parseInt(properties.getProperty("tbs_core_version"));
                    try {
                        bufferedInputStream2.close();
                    } catch (Exception unused) {
                    }
                    try {
                        fileInputStream = new FileInputStream(new File(C2626p.m495t(context), "tbs_extension.conf"));
                        try {
                            ?? properties2 = new Properties();
                            properties2.load(fileInputStream);
                            int parseInt5 = Integer.parseInt(properties2.getProperty("tbs_local_version"));
                            int parseInt6 = Integer.parseInt(properties2.getProperty(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE_FOR_SWITCH));
                            if (parseInt4 != 88888888 && parseInt5 != 88888888 && parseInt4 <= parseInt5 && parseInt4 == parseInt5 && ((parseInt6 <= 0 || parseInt6 == C2674b.m177e(context)) && Boolean.parseBoolean(properties2.getProperty("x5_disabled")))) {
                                if (!TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_SWITCH_BACKUPCORE_ENABLE, false)) {
                                    z = true;
                                }
                            }
                        } catch (Throwable unused2) {
                            bufferedInputStream = fileInputStream;
                            try {
                                TbsLog.m215i("QbSdk", "canOpenWebPlus - isX5Disabled Exception");
                                z = true;
                                return !z;
                            } finally {
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused4) {
                    }
                    try {
                        fileInputStream.close();
                    } catch (Exception unused5) {
                        return !z;
                    }
                }
                TbsLog.m215i("QbSdk", "canOpenWebPlus - sdkVersion: " + parseInt3);
                try {
                    bufferedInputStream2.close();
                } catch (Exception unused6) {
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                try {
                    th.printStackTrace();
                    TbsLog.m215i("QbSdk", "canOpenWebPlus - canLoadX5 Exception");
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
        }
    }

    public static boolean canUseVideoFeatrue(Context context, int i) {
        Object a = C2705i.m111a(f1352s, "canUseVideoFeatrue", new Class[]{Integer.TYPE}, Integer.valueOf(i));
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
        StringBuilder sb = new StringBuilder();
        sb.append(context.getApplicationInfo().packageName);
        sb.append(".provider");
        return packageManager.resolveContentProvider(sb.toString(), 128) != null;
    }

    public static void checkTbsValidity(Context context) {
        if (context != null && !C2710m.m83b(context)) {
            TbsLog.m218e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
            TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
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
            com.tencent.smtt.utils.TbsLog.m215i(r1, r0)
            r0 = 1
            r2 = 0
            com.tencent.smtt.sdk.WebView r3 = new com.tencent.smtt.sdk.WebView     // Catch: java.lang.Throwable -> L48
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L48
            com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension r3 = r3.getWebViewClientExtension()     // Catch: java.lang.Throwable -> L48
            if (r3 == 0) goto L64
            com.tencent.smtt.sdk.x r2 = com.tencent.smtt.sdk.C2661x.m354a()     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L43
            boolean r3 = r2.m351b()     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L43
            com.tencent.smtt.sdk.y r2 = r2.m349c()     // Catch: java.lang.Throwable -> L45
            r2.m342a(r6, r7)     // Catch: java.lang.Throwable -> L45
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
            com.tencent.smtt.utils.TbsLog.m218e(r1, r2)
            r2 = r3
        L64:
            if (r2 == 0) goto L6c
            java.lang.String r6 = "is_in_x5_mode --> no need to clear system webview!"
            com.tencent.smtt.utils.TbsLog.m215i(r1, r6)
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
            com.tencent.smtt.utils.TbsLog.m218e(r1, r6)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.clearAllWebViewCache(android.content.Context, boolean):void");
    }

    public static void clearDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        String d = C2655e.m375d(str);
        if (TextUtils.isEmpty(d)) {
            d = "*/*";
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.remove("key_tbs_picked_default_browser_" + d).commit();
    }

    public static void closeFileReader(Context context) {
        C2661x a = C2661x.m354a();
        a.m353a(context);
        if (a.m351b()) {
            a.m349c().m291p();
        }
    }

    public static String closeNetLogAndSavaToLocal() {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            try {
                Object invokeStaticMethod = a.m349c().m331b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "closeNetLogAndSavaToLocal", new Class[0], new Object[0]);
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
            C2705i.m111a(f1352s, "continueLoadSo", new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        C2661x a;
        if (!(context == null || TbsDownloader.getOverSea(context) || isMiniQBShortCutExist(context, str, str2) || (a = C2661x.m354a()) == null || !a.m351b())) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            }
            DexLoader b = a.m349c().m331b();
            TbsLog.m218e("QbSdk", "qbsdk createMiniQBShortCut");
            Object invokeStaticMethod = b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            TbsLog.m218e("QbSdk", "qbsdk after createMiniQBShortCut ret: " + invokeStaticMethod);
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
    public static void m881d(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.m881d(android.content.Context):void");
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        C2661x a;
        return (context == null || TbsDownloader.getOverSea(context) || (a = C2661x.m354a()) == null || !a.m351b() || a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) == null) ? false : true;
    }

    public static void disAllowThirdAppDownload() {
        f1336c = false;
    }

    public static void disableAutoCreateX5Webview() {
        f1343j = false;
    }

    public static void disableSensitiveApi() {
        f1358y = false;
        HashMap hashMap = new HashMap();
        hashMap.put(TbsCoreSettings.NO_SENSITIVE_API, Boolean.TRUE);
        initTbsSettings(hashMap);
    }

    public static void fileInfoDetect(Context context, String str, ValueCallback<String> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            try {
                a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, ValueCallback.class}, context, str, valueCallback);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void forceSysWebView() {
        f1335b = true;
        f1355v = "SysWebViewForcedByOuter: " + Log.getStackTraceString(new Throwable());
        TbsLog.m218e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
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
                        if (read <= 0 || i >= 256) {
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
        String[] strArr = f1354u;
        if (strArr instanceof String[]) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                strArr2[i] = str + f1354u[i];
            }
            return strArr2;
        }
        Object a = C2705i.m111a(f1352s, "getJarFiles", new Class[]{Context.class, Context.class, String.class}, context, context2, str);
        if (!(a instanceof String[])) {
            a = new String[]{""};
        }
        return (String[]) a;
    }

    public static boolean getDownloadWithoutWifi() {
        return f1329H;
    }

    public static boolean getIsInitX5Environment() {
        return f1344k;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return f1335b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        String str;
        Object obj = f1352s;
        if (obj == null) {
            str = "getJarFilesAndLibraryPath sExtensionObj is null";
        } else {
            Bundle bundle = (Bundle) C2705i.m111a(obj, "canLoadX5CoreAndNotLoadSo", new Class[]{Integer.TYPE}, 44085);
            if (bundle == null) {
                str = "getJarFilesAndLibraryPath bundle is null and coreverison is " + C2626p.m563a().m543a(true, context);
            } else {
                f1354u = bundle.getStringArray("tbs_jarfiles");
                f1337d = bundle.getString("tbs_librarypath");
                return true;
            }
        }
        TbsLog.m215i("QbSdk", str);
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        C2661x a = C2661x.m354a();
        a.m353a(context);
        if (a == null || !a.m351b()) {
            return null;
        }
        return a.m349c().m315f();
    }

    public static boolean getOnlyDownload() {
        return f1345l;
    }

    public static String getQQBuildNumber() {
        return f1324C;
    }

    public static Map<String, Object> getSettings() {
        return f1348o;
    }

    public static boolean getTBSInstalling() {
        return f1330I;
    }

    public static String getTID() {
        return f1323B;
    }

    public static File getTbsFolderDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (C2674b.m182b()) {
                return context.getDir("tbs_64", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context.getDir("tbs", 0);
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.m784g(context);
    }

    public static int getTbsSdkVersion() {
        return 44085;
    }

    public static int getTbsVersion(Context context) {
        return TbsShareManager.isThirdPartyApp(context) ? TbsShareManager.m793a(context, false) : C2626p.m563a().m506j(context);
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.m793a(context, false);
        }
        int k = C2626p.m563a().m504k(context);
        if (k == 0 && C2624n.m586a(context).m578c() == 3) {
            reset(context);
        }
        return k;
    }

    public static int getTmpDirTbsVersion(Context context) {
        if (C2624n.m586a(context).m578c() == 2) {
            return C2626p.m563a().m519e(context, 0);
        }
        if (C2624n.m586a(context).m579b("copy_status") == 1) {
            return C2626p.m563a().m519e(context, 1);
        }
        return 0;
    }

    public static void initBuglyAsync(boolean z) {
        f1342i = z;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        File r;
        if (f1351r == null && (r = C2626p.m563a().m497r(context)) != null) {
            File file = new File(r, "tbs_sdk_extension_dex.jar");
            if (file.exists()) {
                String absolutePath = r.getAbsolutePath();
                C2661x.m354a().m350b(context);
                C2710m.m85a(context);
                f1351r = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, absolutePath, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            }
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map<String, Object> map2 = f1348o;
        if (map2 == null) {
            f1348o = map;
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
            TbsLog.m218e("QbSdk", "initX5Environment,context=null");
            return;
        }
        m885b(context);
        f1328G = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.5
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
            C2626p.m563a().m533b(context, C2608g.f1699a == 0);
        }
        TbsDownloader.needDownload(context, false, false, true, new TbsDownloader.TbsDownloaderCallback() { // from class: com.tencent.smtt.sdk.QbSdk.6
            @Override // com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback
            public void onNeedDownloadFinish(boolean z, int i) {
                if (TbsShareManager.findCoreForThirdPartyApp(context) == 0 && !TbsShareManager.getCoreDisabled()) {
                    TbsShareManager.forceToLoadX5ForThirdApp(context, false);
                }
                if (QbSdk.f1342i && TbsShareManager.isThirdPartyApp(context)) {
                    TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
                }
                QbSdk.preInit(context, preInitCallback);
            }
        });
        f1344k = true;
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        C2608g a = C2608g.m657a(true);
        a.m659a(context, false, false);
        if (a == null || !a.m656b()) {
            return false;
        }
        return a.m661a().m363a(context, str, str2, bundle);
    }

    public static void installLocalTbsCore(Context context, int i, String str) {
        C2626p.m563a().m551a(context, str, i);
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
                C2661x a = C2661x.m354a();
                if (a != null && a.m351b() && a.m349c().m343a(context, str, null, str2, null) == 0) {
                    return true;
                }
            }
            return false;
        }
        webView.loadUrl(str);
        return false;
    }

    public static boolean isEnableCanGetSubscriberId() {
        return f1333L;
    }

    public static boolean isEnableGetAndroidID() {
        return f1332K;
    }

    public static boolean isEnableGetDeviceID() {
        return f1331J;
    }

    public static boolean isEnableSensitiveApi() {
        return f1358y;
    }

    public static boolean isInDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        String d = C2655e.m375d(str);
        if (TextUtils.isEmpty(d)) {
            d = "*/*";
        }
        return sharedPreferences.contains("key_tbs_picked_default_browser_" + d);
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        C2661x a;
        Object invokeStaticMethod;
        if (context == null || TbsDownloader.getOverSea(context) || (a = C2661x.m354a()) == null || !a.m351b() || (invokeStaticMethod = a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str)) == null) {
            return false;
        }
        Boolean bool = Boolean.FALSE;
        if (invokeStaticMethod instanceof Boolean) {
            bool = (Boolean) invokeStaticMethod;
        }
        return bool.booleanValue();
    }

    public static boolean isNeedInitX5FirstTime() {
        return f1357x;
    }

    public static boolean isSuportOpenFile(String str, int i) {
        List asList;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {"rar", "zip", "tar", "bz2", "gz", "7z", "doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub", "chm", "html", "htm", "xml", "mht", "url", "ini", "log", "bat", "php", "js", "lrc", "jpg", "jpeg", "png", "gif", "bmp", "tiff", "webp", "mp3", "m4a", "aac", "amr", "wav", "ogg", "mid", "ra", "wma", "mpga", "ape", "flac", "RTSP", "RTP", "SDP", "RTMP", "mp4", "flv", "avi", "3gp", "3gpp", MatroskaExtractor.DOC_TYPE_WEBM, "ts", "ogv", "m3u8", "asf", "wmv", "rmvb", "rm", "f4v", "dat", "mov", "mpg", "mkv", "mpeg", "mpeg1", "mpeg2", "xvid", "dvd", "vcd", "vob", "divx"};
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
        C2608g a = C2608g.m657a(false);
        return a != null && a.m649g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if (C2624n.m586a(context).m578c() == 2) {
            return false;
        }
        if (!m883c(context)) {
            return true;
        }
        int j = C2626p.m563a().m506j(context);
        Object obj = f1352s;
        Class cls = Integer.TYPE;
        Object a = C2705i.m111a(obj, "isX5DisabledSync", new Class[]{cls, cls}, Integer.valueOf(j), 44085);
        if (a != null) {
            return ((Boolean) a).booleanValue();
        }
        return true;
    }

    public static void loadTBSSDKExtension(Context context, String str) {
        boolean z;
        Constructor<?> constructor;
        Object newInstance;
        if (f1352s == null) {
            synchronized (QbSdk.class) {
                if (f1352s == null) {
                    if (f1351r == null) {
                        TbsLog.m215i("QbSdk", "QbSdk loadTBSSDKExtension sExtensionClass is null");
                    }
                    try {
                        constructor = f1351r.getConstructor(Context.class, Context.class, String.class, String.class, String.class);
                        z = true;
                    } catch (Throwable unused) {
                        constructor = null;
                        z = false;
                    }
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        Context e = TbsShareManager.m786e(context);
                        if (e == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                            TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL);
                            TbsLog.m207w("QbSdk", "loadTBSSDKExtension", "[LoadWarn] host is context is null.");
                            return;
                        }
                        if (context.getApplicationContext() != null) {
                            context = context.getApplicationContext();
                        }
                        newInstance = !z ? e == null ? f1351r.getConstructor(Context.class, Context.class, String.class).newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null) : f1351r.getConstructor(Context.class, Context.class).newInstance(context, e) : constructor.newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null);
                    } else if (!z) {
                        Constructor<?> constructor2 = f1351r.getConstructor(Context.class, Context.class);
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
                    f1352s = newInstance;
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
            String d = C2655e.m375d(str);
            isDefaultDialog = false;
            DialogC2651d dVar = new DialogC2651d(context, "选择其它应用打开", intent, bundle, valueCallback, d, string);
            String a = dVar.m395a();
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
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }
        TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS);
        if (!checkContentProviderPrivilage(context)) {
            TbsLog.m218e("QbSdk", "Got an unexpected result when check content provider privilege above api 24");
            return -5;
        } else if (!TextUtils.isEmpty(str)) {
            String str2 = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            String str3 = hashMap.get("fileext");
            if (!TextUtils.isEmpty(str3)) {
                str2 = str3;
            }
            if (str2 == null) {
                TbsLog.m218e("QbSdk", "open openFileReader null file type");
            }
            if ("apk".equalsIgnoreCase(str2)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                Uri a = FileProvider.m270a(context, str);
                if (a == null) {
                    valueCallback.onReceiveValue("uri failed");
                    return -6;
                }
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                context.startActivity(intent);
                TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
                TbsLog.m218e("QbSdk", "open openFileReader ret = 4");
                return 4;
            }
            if (MttLoader.isBrowserInstalled(context)) {
                if (!isSuportOpenFile(str2, 2)) {
                    TbsLog.m218e("QbSdk", "Open file reader in qq browser, isQBSupport: false  ret = 3");
                    openFileReaderListWithQBDownload(context, str, valueCallback);
                    TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                    return 3;
                } else if (startQBForDoc(context, str, 4, 0, str2, m890a(context, hashMap))) {
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue("open QB");
                    }
                    TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                    TbsLog.m218e("QbSdk", "open openFileReader open QB ret = 1");
                    return 1;
                }
            }
            hashMap.put(ImagesContract.LOCAL, "true");
            TbsLog.setWriteLogJIT(true);
            int startMiniQBToLoadUrl = startMiniQBToLoadUrl(context, str, hashMap, valueCallback);
            if (startMiniQBToLoadUrl != 0) {
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
                tbsLogReport.setLoadErrorCode(511, "" + startMiniQBToLoadUrl);
                return 3;
            }
            TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        } else {
            if (valueCallback != null) {
                valueCallback.onReceiveValue("filepath error");
            }
            TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
            TbsLog.m218e("QbSdk", "open openFileReader filepath error ret -1");
            return -1;
        }
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        String str2;
        if (context != null && !context.getApplicationInfo().packageName.equals("com.tencent.qim") && !context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            String d = C2655e.m375d(str);
            if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            Uri a = FileProvider.m270a(context, str);
            if (a == null) {
                TbsLog.m215i("QbSdk", "openFileReaderListWithQBDownload,uri failed");
                valueCallback.onReceiveValue("uri failed");
                return;
            }
            TbsLog.m215i("QbSdk", "openFileReaderListWithQBDownload,fileUri:" + str + ",mimeType:" + d);
            intent.setDataAndType(a, d);
            isDefaultDialog = false;
            DialogC2651d dVar = new DialogC2651d(context, "选择其它应用打开", intent, bundle, valueCallback, d, string);
            String a2 = dVar.m395a();
            TbsLog.m215i("QbSdk", "openFileReaderListWithQBDownload,defaultBrowser:" + a2);
            if (a2 != null && !TextUtils.isEmpty(a2) && a2.startsWith("extraMenuEvent:")) {
                TbsLog.m215i("QbSdk", "openFileReaderListWithQBDownload, is default extra menu action");
                valueCallback.onReceiveValue(a2);
            } else if (a2 != null && !TextUtils.isEmpty(a2) && checkApkExist(context, a2)) {
                TbsLog.m215i("QbSdk", "openFileReaderListWithQBDownload, is default normal menu action");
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
                    TbsLog.m215i("QbSdk", "isDefaultDialog=true");
                    if (valueCallback != null) {
                        TbsLog.m215i("QbSdk", "isDefaultDialog=true, can not open");
                        str2 = "can not open";
                        valueCallback.onReceiveValue(str2);
                    }
                } else {
                    try {
                        TbsLog.m215i("QbSdk", "isDefaultDialog=false,try to open dialog");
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
                        TbsLog.m215i("QbSdk", "isDefaultDialog=false,try to open dialog, but failed");
                        str2 = "TbsReaderDialogClosed";
                    }
                }
                TbsLog.m215i("QbSdk", "unexpected return, dialogBuilder not show!");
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
        TbsLog.m215i("QbSdk", "open openFileReader startMiniQBToLoadUrl filepath = " + str);
        if (!checkContentProviderPrivilage(context)) {
            return -1;
        }
        if (str != null) {
            String lowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            if (!MttLoader.isBrowserInstalled(context)) {
                TbsLog.m215i("QbSdk", "openFileReader QQ browser not installed");
                return -4;
            } else if (!isSuportOpenFile(lowerCase, 2)) {
                TbsLog.m215i("QbSdk", "openFileReader open in QB isQBSupport: false");
                return -2;
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
                hashMap.put("PosID", Integer.toString(4));
                if (MttLoader.openDocWithQb(context, str, 0, lowerCase, str2, hashMap, null)) {
                    return 0;
                }
                TbsLog.m215i("QbSdk", "openFileReader startQBForDoc return false");
                return -3;
            }
        } else {
            TbsLog.m215i("QbSdk", "open openFileReader filepath error");
            return -5;
        }
    }

    public static void openNetLog(String str) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            try {
                a.m349c().m331b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "openNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void pauseDownload() {
        TbsDownloader.pauseDownload();
    }

    public static synchronized void preInit(Context context) {
        synchronized (QbSdk.class) {
            preInit(context, null);
        }
    }

    public static synchronized void preInit(final Context context, final PreInitCallback preInitCallback) {
        synchronized (QbSdk.class) {
            TbsLog.initIfNeed(context);
            TbsLog.m214i("QbSdk", "preInit", "processName: " + getCurrentProcessName(context));
            f1346m = f1334a;
            if (!f1353t) {
                TbsLog.m214i("QbSdk", "preInit", "#1# Start new thread to preInit");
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
                            com.tencent.smtt.sdk.QbSdk.m887a(r4)
                            boolean r4 = com.tencent.smtt.sdk.QbSdk.f1343j
                            if (r4 == 0) goto L42
                            com.tencent.smtt.sdk.x r4 = com.tencent.smtt.sdk.C2661x.m354a()
                            com.tencent.smtt.sdk.y r4 = r4.m349c()
                            if (r4 == 0) goto L42
                            android.content.Context r1 = r3
                            r4.m345a(r1)
                        L42:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L1c
                            goto L19
                        L47:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.HandlerC25323.handleMessage(android.os.Message):void");
                    }
                };
                Thread thread = new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.4
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        int a = C2626p.m563a().m543a(true, context);
                        TbsDownloader.setAppContext(context);
                        TbsLog.m215i("QbSdk", "QbSdk preinit ver is " + a);
                        C2626p.m563a().m533b(context, C2608g.f1699a == 0);
                        TbsLog.m214i("QbSdk", "preInit", "#2-1# prepare initAndLoadSo");
                        C2608g.m657a(true).m659a(context, false, false);
                        TbsLog.m214i("QbSdk", "preInit", "#2-2# SDKEngine init finish");
                        C2661x a2 = C2661x.m354a();
                        a2.m353a(context);
                        TbsLog.m214i("QbSdk", "preInit", "#2-3# X5CoreEngine init finish");
                        boolean b = a2.m351b();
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
                f1353t = true;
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
            java.lang.String r0 = "QbSdk"
            java.lang.String r1 = "QbSdk reset!"
            r2 = 1
            com.tencent.smtt.utils.TbsLog.m216e(r0, r1, r2)
            com.tencent.smtt.sdk.TbsDownloader.stopDownload()     // Catch: java.lang.Throwable -> L79
            r1 = 0
            if (r6 == 0) goto L2d
            boolean r6 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r5)     // Catch: java.lang.Throwable -> L79
            if (r6 != 0) goto L2d
            com.tencent.smtt.sdk.p r6 = com.tencent.smtt.sdk.C2626p.m563a()     // Catch: java.lang.Throwable -> L79
            int r6 = r6.m508i(r5)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.p r3 = com.tencent.smtt.sdk.C2626p.m563a()     // Catch: java.lang.Throwable -> L79
            int r3 = r3.m506j(r5)     // Catch: java.lang.Throwable -> L79
            r4 = 43300(0xa924, float:6.0676E-41)
            if (r6 <= r4) goto L2d
            if (r6 == r3) goto L2d
            r6 = 1
            goto L2e
        L2d:
            r6 = 0
        L2e:
            com.tencent.smtt.sdk.TbsDownloader.m850c(r5)     // Catch: java.lang.Throwable -> L79
            java.io.File r3 = getTbsFolderDir(r5)     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = "core_share_decouple"
            com.tencent.smtt.utils.FileUtil.m247a(r3, r1, r4)     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = "delete downloaded apk success"
            com.tencent.smtt.utils.TbsLog.m213i(r0, r3, r2)     // Catch: java.lang.Throwable -> L79
            java.lang.ThreadLocal<java.lang.Integer> r2 = com.tencent.smtt.sdk.C2626p.f1768a     // Catch: java.lang.Throwable -> L79
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L79
            r2.set(r3)     // Catch: java.lang.Throwable -> L79
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L79
            java.io.File r3 = r5.getFilesDir()     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = "bugly_switch.txt"
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L79
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto L5c
            r2.delete()     // Catch: java.lang.Throwable -> L79
        L5c:
            if (r6 == 0) goto L92
            com.tencent.smtt.sdk.p r6 = com.tencent.smtt.sdk.C2626p.m563a()     // Catch: java.lang.Throwable -> L79
            java.io.File r6 = r6.m498q(r5)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.p r2 = com.tencent.smtt.sdk.C2626p.m563a()     // Catch: java.lang.Throwable -> L79
            java.io.File r1 = r2.m515f(r5, r1)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.utils.FileUtil.m234b(r6, r1)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.p r6 = com.tencent.smtt.sdk.C2626p.m563a()     // Catch: java.lang.Throwable -> L79
            r6.m532c(r5)     // Catch: java.lang.Throwable -> L79
            goto L92
        L79:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r1 = "QbSdk reset exception:"
            r6.append(r1)
            java.lang.String r5 = android.util.Log.getStackTraceString(r5)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m218e(r0, r5)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.reset(android.content.Context, boolean):void");
    }

    public static void resetDecoupleCore(Context context) {
        TbsLog.m216e("QbSdk", "QbSdk resetDecoupleCore!", true);
        try {
            if (C2717q.m46b(context)) {
                Context packageContext = TbsShareManager.getPackageContext(context, TbsConfig.APP_WX, false);
                File file = packageContext == null ? new File(FileUtil.m255a(context, TbsConfig.APP_WX, 4, true)) : new File(FileUtil.m258a(packageContext, 4));
                TbsLog.m216e("QbSdk", "QbSdk resetDecoupleCore! mFilePathStable is " + file.getAbsolutePath(), true);
                File[] listFiles = file.listFiles();
                Pattern compile = Pattern.compile(C2673a.m195a(false));
                for (File file2 : listFiles) {
                    if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        TbsLog.m213i(TbsDownloader.LOGTAG, "QbSdk resetDecoupleCore file is " + file2.getAbsolutePath(), true);
                        file2.delete();
                    }
                }
                File file3 = new File(file, TbsDownloader.getBackupFileName(false));
                TbsLog.m213i(TbsDownloader.LOGTAG, "QbSdk resetDecoupleCore file is " + file3.getAbsolutePath(), true);
                file3.delete();
                return;
            }
            FileUtil.m235b(C2626p.m563a().m498q(context));
        } catch (Throwable th) {
            TbsLog.m218e("QbSdk", "QbSdk resetDecoupleCore exception:" + Log.getStackTraceString(th));
        }
    }

    public static void resumeDownload() {
        TbsDownloader.resumeDownload();
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            String substring = str.substring(3);
            f1323B = "0000000000000000".substring(substring.length()) + substring;
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z) {
        f1325D = z;
        TbsLog.m215i("QbSdk", "setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is " + f1325D);
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z) {
        mDisableUseHostBackupCore = z;
        TbsLog.m215i("QbSdk", "setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is " + mDisableUseHostBackupCore);
    }

    public static void setDownloadWithoutWifi(boolean z) {
        f1329H = z;
    }

    public static void setNeedInitX5FirstTime(boolean z) {
        f1357x = z;
    }

    public static void setNetLogEncryptionKey(String str) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            try {
                a.m349c().m331b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "setNetLogEncryptionKey", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setNewDnsHostList(String str) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            try {
                a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "setNewDnsHostList", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setOnlyDownload(boolean z) {
        f1345l = z;
    }

    public static void setQQBuildNumber(String str) {
        f1324C = str;
    }

    public static void setTBSInstallingStatus(boolean z) {
        f1330I = z;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        f1327F = tbsListener;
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
            map = tbsDownloadUpload.f1444a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else if (i >= 150 && i <= 159) {
            tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            map = tbsDownloadUpload.f1444a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        } else {
            return;
        }
        map.put(str, valueOf);
        tbsDownloadUpload.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS);
        if (context == null) {
            return -100;
        }
        C2661x a = C2661x.m354a();
        a.m353a(context);
        if (!a.m351b()) {
            TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE);
            return -102;
        } else if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") && getTbsVersion(context) < 25487) {
            return -101;
        } else {
            int a2 = a.m349c().m343a(context, str, hashMap, null, valueCallback);
            if (a2 == 0) {
                TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_SUCCESS);
            } else {
                TbsLogReport.getInstance(context).setLoadErrorCode(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "" + a2);
            }
            String str2 = "startMiniQBToLoadUrl  ret = " + a2;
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
        C2661x a;
        Object invokeStaticMethod;
        IX5WebViewBase iX5WebViewBase;
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        if (webView == null) {
            try {
                String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                if (!((str2 != TbsConfig.APP_WX && str2 != TbsConfig.APP_QQ) || (a = C2661x.m354a()) == null || !a.m351b() || (invokeStaticMethod = a.m349c().m331b().invokeStaticMethod("com.tencent.smtt.webkit.WebViewList", "getCurrentMainWebviewJustForQQandWechat", new Class[0], new Object[0])) == null || (iX5WebViewBase = (IX5WebViewBase) invokeStaticMethod) == null)) {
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
        C2661x a = C2661x.m354a();
        a.m353a(context);
        if (hashMap != null && "5".equals(hashMap.get("PosID")) && a.m351b()) {
            Bundle bundle = (Bundle) a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getAdWebViewInfoFromX5Core", new Class[0], new Object[0]);
        }
        if (MttLoader.loadUrl(context, str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
            return a.m351b() && (context == null || !context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") || getTbsVersion(context) >= 25487) && a.m349c().m343a(context, str, hashMap, null, valueCallback) == 0;
        }
        return true;
    }

    public static void unForceSysWebView() {
        f1335b = false;
        TbsLog.m218e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        synchronized (QbSdk.class) {
        }
        return true;
    }

    public static void uploadNetLog(String str) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            try {
                a.m349c().m331b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "uploadNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean useSoftWare() {
        Object obj = f1352s;
        if (obj == null) {
            return false;
        }
        Object a = C2705i.m111a(obj, "useSoftWare", new Class[0], new Object[0]);
        if (a == null) {
            a = C2705i.m111a(f1352s, "useSoftWare", new Class[]{Integer.TYPE}, Integer.valueOf(C2589a.m722a()));
        }
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }
}
