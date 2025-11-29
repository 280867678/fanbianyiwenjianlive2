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
import android.support.p019v4.provider.FontsContractCompat;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import cd.AbstractC23039;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.utils.C10723w;
import com.tencent.bugly.Bugly;
import com.tencent.ijk.media.player.IjkMediaMeta;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.p394ui.dialog.C13248e;
import com.tencent.smtt.sdk.p394ui.dialog.DialogC13244d;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C13265b;
import com.tencent.smtt.utils.C13291i;
import com.tencent.smtt.utils.C13294l;
import com.tencent.smtt.utils.FileProvider;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.TbsLogClient;
import com.umeng.socialize.p418c.C16310c;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.XMLConstants;
import org.json.JSONArray;
import org.json.JSONObject;

@SuppressLint({"NewApi"})
/* loaded from: classes3.dex */
public class QbSdk {
    public static final int EXTENSION_INIT_FAILURE = -99999;
    public static final String FILERADER_MENUDATA = "menuData";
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
    static boolean f45832b = false;

    /* renamed from: c */
    static boolean f45833c = true;

    /* renamed from: d */
    static String f45834d = null;

    /* renamed from: e */
    static boolean f45835e = false;

    /* renamed from: f */
    static long f45836f = 0;

    /* renamed from: g */
    static long f45837g = 0;

    /* renamed from: o */
    private static int f45845o = 0;

    /* renamed from: p */
    private static String f45846p = "";

    /* renamed from: q */
    private static Class<?> f45847q = null;

    /* renamed from: r */
    private static Object f45848r = null;

    /* renamed from: s */
    private static boolean f45849s = false;
    public static boolean sIsVersionPrinted = false;

    /* renamed from: t */
    private static String[] f45850t = null;

    /* renamed from: u */
    private static String f45851u = "NULL";

    /* renamed from: v */
    private static String f45852v = "UNKNOWN";

    /* renamed from: h */
    static Object f45838h = new Object();
    public static boolean isDefaultDialog = false;

    /* renamed from: w */
    private static boolean f45853w = false;

    /* renamed from: i */
    static boolean f45839i = true;

    /* renamed from: j */
    static boolean f45840j = true;

    /* renamed from: k */
    static boolean f45841k = false;

    /* renamed from: x */
    private static int f45854x = 0;

    /* renamed from: y */
    private static int f45855y = 170;

    /* renamed from: z */
    private static String f45856z = null;

    /* renamed from: A */
    private static String f45824A = null;

    /* renamed from: a */
    static boolean f45831a = false;

    /* renamed from: l */
    static volatile boolean f45842l = f45831a;
    public static boolean mDisableUseHostBackupCore = false;

    /* renamed from: B */
    private static boolean f45825B = false;

    /* renamed from: C */
    private static boolean f45826C = true;

    /* renamed from: D */
    private static TbsListener f45827D = null;

    /* renamed from: E */
    private static TbsListener f45828E = null;

    /* renamed from: F */
    private static boolean f45829F = false;

    /* renamed from: G */
    private static boolean f45830G = false;

    /* renamed from: m */
    static TbsListener f45843m = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.7
        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadFinish(int i) {
            if (TbsDownloader.needDownloadDecoupleCore()) {
                TbsLog.m26594i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is true", true);
                TbsDownloader.f45949a = true;
                return;
            }
            TbsLog.m26594i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is false", true);
            TbsDownloader.f45949a = false;
            if (QbSdk.f45827D != null) {
                QbSdk.f45827D.onDownloadFinish(i);
            }
            if (QbSdk.f45828E != null) {
                QbSdk.f45828E.onDownloadFinish(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onDownloadProgress(int i) {
            if (QbSdk.f45828E != null) {
                QbSdk.f45828E.onDownloadProgress(i);
            }
            if (QbSdk.f45827D != null) {
                QbSdk.f45827D.onDownloadProgress(i);
            }
        }

        @Override // com.tencent.smtt.sdk.TbsListener
        public void onInstallFinish(int i) {
            if (i != 200) {
            }
            boolean z = false;
            QbSdk.setTBSInstallingStatus(false);
            TbsDownloader.f45949a = false;
            if (TbsDownloader.startDecoupleCoreIfNeeded()) {
                z = true;
            }
            TbsDownloader.f45949a = z;
            if (QbSdk.f45827D != null) {
                QbSdk.f45827D.onInstallFinish(i);
            }
            if (QbSdk.f45828E != null) {
                QbSdk.f45828E.onInstallFinish(i);
            }
        }
    };

    /* renamed from: n */
    static Map<String, Object> f45844n = null;

    /* loaded from: classes2.dex */
    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bundle m27241a(Context context, Bundle bundle) throws Exception {
        TbsLogReport tbsLogReport;
        String str;
        if (!m27244a(context)) {
            tbsLogReport = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        } else {
            Object a = C13291i.m26498a(f45848r, "incrUpdate", new Class[]{Context.class, Bundle.class}, context, bundle);
            if (a != null) {
                return (Bundle) a;
            }
            tbsLogReport = TbsLogReport.getInstance(context);
            str = "incrUpdate return null!";
        }
        tbsLogReport.setInstallErrorCode(216, str);
        return null;
    }

    /* renamed from: a */
    private static Bundle m27236a(Context context, Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(C6639b.f21512h, map.get(C6639b.f21512h) == null ? "0" : map.get(C6639b.f21512h));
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
    public static Object m27238a(Context context, String str, Bundle bundle) {
        if (!m27244a(context)) {
            return Integer.valueOf((int) EXTENSION_INIT_FAILURE);
        }
        Object a = C13291i.m26498a(f45848r, "miscCall", new Class[]{String.class, Bundle.class}, str, bundle);
        if (a != null) {
            return a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m27245a() {
        return f45846p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m27240a(Context context, Integer num, Map<Integer, String> map) {
        if (m27244a(context)) {
            C13291i.m26498a(f45848r, "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m27239a(Context context, String str) {
        synchronized (QbSdk.class) {
            if (!f45831a) {
                f45831a = true;
                f45852v = "forceSysWebViewInner: " + str;
                TbsLog.m26597e("QbSdk", "QbSdk.SysWebViewForcedInner..." + f45852v);
                TbsCoreLoadStat.getInstance().m27218a(context, 401, new Throwable(f45852v));
            }
        }
    }

    /* renamed from: a */
    static boolean m27244a(Context context) {
        try {
            if (f45847q != null) {
                return true;
            }
            File q = C13217o.m26933a().m26869q(context);
            if (q == null) {
                TbsLog.m26597e("QbSdk", "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(q, "tbs_sdk_extension_dex.jar");
            if (!file.exists()) {
                TbsLog.m26596e("QbSdk", "QbSdk initExtension (false) dexFile.exists()=false", true);
                return false;
            }
            TbsLog.m26595i("QbSdk", "new DexLoader #3 dexFile is " + file.getAbsolutePath());
            C13253w.m26727a().m26723b(context);
            C13294l.m26481a(context);
            f45847q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, q.getAbsolutePath(), getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            return true;
        } catch (Throwable th) {
            TbsLog.m26597e("QbSdk", "initExtension sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m27243a(Context context, int i) {
        return m27242a(context, i, 20000);
    }

    /* renamed from: a */
    static boolean m27242a(Context context, int i, int i2) {
        Map<String, Object> map = f45844n;
        if (map == null || !map.containsKey(KEY_SET_SENDREQUEST_AND_UPLOAD) || !f45844n.get(KEY_SET_SENDREQUEST_AND_UPLOAD).equals(Bugly.SDK_IS_DEV)) {
            C13217o.m26933a().m26903b(context, C13199f.f46181a == 0);
            if (!m27229c(context)) {
                return true;
            }
            Object a = C13291i.m26498a(f45848r, "isX5Disabled", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), 43967, Integer.valueOf(i2));
            if (a == null && (a = C13291i.m26498a(f45848r, "isX5Disabled", new Class[]{Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), 43967)) == null) {
                return true;
            }
            return ((Boolean) a).booleanValue();
        }
        TbsLog.m26595i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
        return true;
    }

    /* renamed from: a */
    private static boolean m27237a(Context context, String str, String str2) {
        return isSuportOpenFile(str2, 2);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m27235a(Context context, boolean z) {
        int i;
        File file;
        TbsCoreLoadStat tbsCoreLoadStat;
        int i2;
        Exception exc;
        TbsLog.initIfNeed(context);
        if (!sIsVersionPrinted) {
            TbsLog.m26595i("QbSdk", "svn revision: jnizz; SDK_VERSION_CODE: 43967; SDK_VERSION_NAME: 4.3.0.67");
            sIsVersionPrinted = true;
        }
        if (f45831a && !z) {
            TbsLog.m26596e("QbSdk", "QbSdk init: " + f45852v, false);
            TbsCoreLoadStat.getInstance().m27218a(context, 414, new Throwable(f45852v));
            return false;
        } else if (f45832b) {
            TbsLog.m26596e("QbSdk", "QbSdk init mIsSysWebViewForcedByOuter = true", true);
            TbsCoreLoadStat.getInstance().m27218a(context, 402, new Throwable(f45851u));
            return false;
        } else {
            if (!f45826C) {
                m27227d(context);
            }
            try {
                File q = C13217o.m26933a().m26869q(context);
                if (q == null) {
                    TbsLog.m26597e("QbSdk", "QbSdk init (false) optDir == null");
                    TbsCoreLoadStat.getInstance().m27218a(context, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                    return false;
                }
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (f45845o == 0 || f45845o == TbsShareManager.m27138d(context)) {
                        i = TbsShareManager.m27138d(context);
                    } else {
                        f45847q = null;
                        f45848r = null;
                        TbsLog.m26597e("QbSdk", "QbSdk init (false) ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY!");
                        TbsCoreLoadStat tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat2.m27218a(context, 302, new Throwable("sTbsVersion: " + f45845o + "; AvailableTbsCoreVersion: " + TbsShareManager.m27138d(context)));
                        return false;
                    }
                } else if (f45845o != 0) {
                    i = C13217o.m26933a().m26913a(true, context);
                    if (f45845o != i) {
                        f45847q = null;
                        f45848r = null;
                        TbsLog.m26596e("QbSdk", "QbSdk init (false) not isThirdPartyApp tbsCoreInstalledVer=" + i, true);
                        TbsLog.m26596e("QbSdk", "QbSdk init (false) not isThirdPartyApp sTbsVersion=" + f45845o, true);
                        TbsCoreLoadStat tbsCoreLoadStat3 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat3.m27218a(context, 303, new Throwable("sTbsVersion: " + f45845o + "; tbsCoreInstalledVer: " + i));
                        return false;
                    }
                } else {
                    i = 0;
                }
                f45845o = i;
                if (TbsDownloader.m27213a(context, f45845o)) {
                    TbsLog.m26595i("QbSdk", "version " + f45845o + " is in blacklist,can not load! return");
                    return false;
                } else if (f45847q != null && f45848r != null) {
                    return true;
                } else {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        file = new File(C13217o.m26933a().m26869q(context), "tbs_sdk_extension_dex.jar");
                    } else if (TbsShareManager.m27131j(context)) {
                        file = new File(TbsShareManager.m27140c(context), "tbs_sdk_extension_dex.jar");
                    } else {
                        TbsCoreLoadStat.getInstance().m27218a(context, 304, new Throwable("isShareTbsCoreAvailable false!"));
                        return false;
                    }
                    if (!file.exists()) {
                        TbsLog.m26597e("QbSdk", "QbSdk init (false) tbs_sdk_extension_dex.jar is not exist!");
                        int i3 = C13217o.m26933a().m26879i(context);
                        if (new File(file.getParentFile(), "tbs_jars_fusion_dex.jar").exists()) {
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
                        tbsCoreLoadStat.m27218a(context, i2, exc);
                        return false;
                    }
                    String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                    TbsLog.m26595i("QbSdk", "QbSdk init optDirExtension #1 is " + hostCorePathAppDefined);
                    TbsLog.m26595i("QbSdk", "new DexLoader #1 dexFile is " + file.getAbsolutePath());
                    C13253w.m26727a().m26723b(context);
                    C13294l.m26481a(context);
                    f45847q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    loadTBSSDKExtension(context, file.getParent());
                    C13291i.m26498a(f45848r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
                    return true;
                }
            } catch (Throwable th) {
                TbsLog.m26597e("QbSdk", "QbSdk init Throwable: " + Log.getStackTraceString(th));
                TbsCoreLoadStat.getInstance().m27218a(context, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, th);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0149 -> B:127:0x014b). Please submit an issue!!! */
    /* renamed from: a */
    public static boolean m27234a(Context context, boolean z, boolean z2) {
        int i;
        TbsCoreLoadStat tbsCoreLoadStat;
        Throwable th;
        int i2;
        int disabledCoreVersion = TbsPVConfig.getInstance(context).getDisabledCoreVersion();
        boolean z3 = false;
        if (disabledCoreVersion != 0 && disabledCoreVersion == C13217o.m26933a().m26879i(context)) {
            TbsLog.m26597e("QbSdk", "force use sys by remote switch");
            return false;
        } else if (TbsShareManager.isThirdPartyApp(context) && !TbsShareManager.m27132i(context)) {
            TbsCoreLoadStat.getInstance().m27219a(context, 302);
            return false;
        } else if (!m27235a(context, z)) {
            TbsLog.m26597e("QbSdk", "QbSdk.init failure!");
            return false;
        } else {
            boolean z4 = true;
            Object a = C13291i.m26498a(f45848r, "canLoadX5Core", new Class[]{Integer.TYPE}, 43967);
            if (a == null) {
                Object a2 = C13291i.m26498a(f45848r, "canLoadX5", new Class[]{Integer.TYPE}, Integer.valueOf(C13182a.m27084a()));
                if (a2 == null) {
                    TbsCoreLoadStat.getInstance().m27219a(context, 308);
                } else if ((a2 instanceof String) && ((String) a2).equalsIgnoreCase("AuthenticationFail")) {
                    return false;
                } else {
                    if (a2 instanceof Boolean) {
                        f45845o = C13199f.m27018d();
                        boolean a3 = m27243a(context, C13199f.m27018d());
                        Boolean bool = (Boolean) a2;
                        if (!bool.booleanValue() || a3) {
                            z4 = false;
                        }
                        if (!z4) {
                            TbsLog.m26597e(TbsListener.tag_load_error, "318");
                            TbsLog.m26590w(TbsListener.tag_load_error, "isX5Disable:" + a3);
                            TbsLog.m26590w(TbsListener.tag_load_error, "(Boolean) ret:" + bool);
                        }
                        return z4;
                    }
                }
            } else if ((a instanceof String) && ((String) a).equalsIgnoreCase("AuthenticationFail")) {
                return false;
            } else {
                if (!(a instanceof Bundle)) {
                    TbsCoreLoadStat tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                    tbsCoreLoadStat2.m27218a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, new Throwable("" + a));
                    TbsLog.m26597e(TbsListener.tag_load_error, "ret not instance of bundle");
                    return false;
                }
                Bundle bundle = (Bundle) a;
                if (bundle.isEmpty()) {
                    TbsCoreLoadStat tbsCoreLoadStat3 = TbsCoreLoadStat.getInstance();
                    tbsCoreLoadStat3.m27218a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_EMPTY_BUNDLE, new Throwable("" + a));
                    TbsLog.m26597e(TbsListener.tag_load_error, "empty bundle");
                    return false;
                }
                try {
                    i = bundle.getInt(FontsContractCompat.Columns.RESULT_CODE, -1);
                } catch (Exception e) {
                    TbsLog.m26597e("QbSdk", "bundle.getInt(KEY_RESULT_CODE) error : " + e.toString());
                    i = -1;
                }
                boolean z5 = i == 0;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    C13199f.m27026a(TbsShareManager.m27138d(context));
                    f45846p = String.valueOf(TbsShareManager.m27138d(context));
                    if (f45846p.length() == 5) {
                        f45846p = "0" + f45846p;
                    }
                    if (f45846p.length() != 6) {
                        f45846p = "";
                    }
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 12) {
                            f45846p = bundle.getString("tbs_core_version", "0");
                        } else {
                            f45846p = bundle.getString("tbs_core_version");
                            if (f45846p == null) {
                                f45846p = "0";
                            }
                        }
                    } catch (Exception unused) {
                        f45846p = "0";
                    }
                    try {
                        f45845o = Integer.parseInt(f45846p);
                    } catch (NumberFormatException unused2) {
                        f45845o = 0;
                    }
                    C13199f.m27026a(f45845o);
                    int i3 = f45845o;
                    if (i3 == 0) {
                        TbsCoreLoadStat.getInstance().m27218a(context, 307, new Throwable("sTbsVersion is 0"));
                        return false;
                    }
                    if ((i3 <= 0 || i3 > 25442) && f45845o != 25472) {
                        z4 = false;
                    }
                    if (z4) {
                        TbsLog.m26597e(TbsDownloader.LOGTAG, "is_obsolete --> delete old core:" + f45845o);
                        FileUtil.m26613b(C13217o.m26933a().m26869q(context));
                        TbsCoreLoadStat tbsCoreLoadStat4 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat4.m27218a(context, 307, new Throwable("is_obsolete --> delete old core:" + f45845o));
                        return false;
                    }
                }
                try {
                    f45850t = bundle.getStringArray("tbs_jarfiles");
                    if (!(f45850t instanceof String[])) {
                        TbsCoreLoadStat tbsCoreLoadStat5 = TbsCoreLoadStat.getInstance();
                        tbsCoreLoadStat5.m27218a(context, 307, new Throwable("sJarFiles not instanceof String[]: " + f45850t));
                        return false;
                    }
                    try {
                        f45834d = bundle.getString("tbs_librarypath");
                        Object obj = null;
                        if (i != 0) {
                            try {
                                obj = C13291i.m26498a(f45848r, "getErrorCodeForLogReport", new Class[0], new Object[0]);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (i != -2) {
                            if (i != -1) {
                                if (i != 0) {
                                    TbsCoreLoadStat tbsCoreLoadStat6 = TbsCoreLoadStat.getInstance();
                                    tbsCoreLoadStat6.m27218a(context, 415, new Throwable("detail: " + obj + "errcode" + i));
                                }
                            } else if (obj instanceof Integer) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                i2 = ((Integer) obj).intValue();
                                th = new Throwable("detail: " + obj);
                            } else {
                                TbsCoreLoadStat tbsCoreLoadStat7 = TbsCoreLoadStat.getInstance();
                                tbsCoreLoadStat7.m27218a(context, 307, new Throwable("detail: " + obj));
                            }
                            z3 = z5;
                        } else if (obj instanceof Integer) {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = ((Integer) obj).intValue();
                            th = new Throwable("detail: " + obj);
                        } else {
                            tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                            i2 = 404;
                            th = new Throwable("detail: " + obj);
                        }
                        tbsCoreLoadStat.m27218a(context, i2, th);
                        z3 = z5;
                    } catch (Exception unused3) {
                        return false;
                    }
                } catch (Throwable th2) {
                    TbsCoreLoadStat.getInstance().m27218a(context, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, th2);
                    return false;
                }
            }
            if (!z3) {
                TbsLog.m26597e(TbsListener.tag_load_error, "319");
            }
            return z3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static String m27232b() {
        Object invokeStaticMethod;
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b() || (invokeStaticMethod = a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0])) == null || !(invokeStaticMethod instanceof String)) {
            return null;
        }
        return (String) invokeStaticMethod;
    }

    /* renamed from: b */
    static boolean m27231b(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return false;
        }
        try {
            if (!context.getApplicationInfo().packageName.contains("com.tencent.portfolio")) {
                return true;
            }
            TbsLog.m26595i("QbSdk", "clearPluginConfigFile #1");
            String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            String str = context.getPackageManager().getPackageInfo("com.tencent.portfolio", 0).versionName;
            TbsLog.m26595i("QbSdk", "clearPluginConfigFile oldAppVersionName is " + string + " newAppVersionName is " + str);
            if (string == null || string.contains(str) || (sharedPreferences = context.getSharedPreferences("plugin_setting", 0)) == null) {
                return true;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            TbsLog.m26595i("QbSdk", "clearPluginConfigFile done");
            return true;
        } catch (Throwable th) {
            TbsLog.m26595i("QbSdk", "clearPluginConfigFile error is " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m27229c(Context context) {
        File file;
        try {
            if (f45847q != null) {
                return true;
            }
            File q = C13217o.m26933a().m26869q(context);
            if (q == null) {
                TbsLog.m26597e("QbSdk", "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(C13217o.m26933a().m26869q(context), "tbs_sdk_extension_dex.jar");
            } else if (TbsShareManager.m27131j(context)) {
                file = new File(TbsShareManager.m27140c(context), "tbs_sdk_extension_dex.jar");
            } else {
                TbsCoreLoadStat.getInstance().m27219a(context, 304);
                return false;
            }
            if (!file.exists()) {
                TbsCoreLoadStat.getInstance().m27218a(context, 406, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
                return false;
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
            TbsLog.m26595i("QbSdk", "QbSdk init optDirExtension #3 is " + hostCorePathAppDefined);
            TbsLog.m26595i("QbSdk", "new DexLoader #4 dexFile is " + file.getAbsolutePath());
            C13253w.m26727a().m26723b(context);
            C13294l.m26481a(context);
            f45847q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            C13291i.m26498a(f45848r, "setClientVersion", new Class[]{Integer.TYPE}, 1);
            return true;
        } catch (Throwable th) {
            TbsLog.m26597e("QbSdk", "initForX5DisableConfig sys WebView: " + Log.getStackTraceString(th));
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
            java.lang.Object r0 = com.tencent.smtt.sdk.QbSdk.f45848r
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]
            java.lang.Class r3 = java.lang.Integer.TYPE
            r4 = 0
            r2[r4] = r3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r1[r4] = r3
            java.lang.String r3 = "canLoadVideo"
            java.lang.Object r0 = com.tencent.smtt.utils.C13291i.m26498a(r0, r3, r2, r1)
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
            r1.m27219a(r5, r2)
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
        return m27234a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && Build.VERSION.SDK_INT == 19) {
                return true;
            }
            if (f45847q == null) {
                File q = C13217o.m26933a().m26869q(context);
                if (q == null) {
                    TbsLog.m26597e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.m27140c(context), "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    TbsLog.m26596e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                TbsLog.m26595i("QbSdk", "QbSdk init optDirExtension #2 is " + hostCorePathAppDefined);
                TbsLog.m26595i("QbSdk", "new DexLoader #2 dexFile is " + file.getAbsolutePath());
                C13253w.m26727a().m26723b(context);
                C13294l.m26481a(context);
                f45847q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                if (f45848r == null) {
                    if (TbsShareManager.m27136e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(227, "host context is null!");
                        return false;
                    }
                    loadTBSSDKExtension(context, file.getParent());
                }
            }
            Object a = C13291i.m26498a(f45848r, "canLoadX5CoreForThirdApp", new Class[0], new Object[0]);
            if (a == null || !(a instanceof Boolean)) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable th) {
            TbsLog.m26597e("QbSdk", "canLoadX5FirstTimeThirdApp sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.smtt.sdk.QbSdk$1] */
    public static void canOpenFile(final Context context, final String str, final ValueCallback<Boolean> valueCallback) {
        new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C13253w a = C13253w.m26727a();
                a.m26726a(context);
                final boolean a2 = a.m26724b() ? a.m26722c().m26717a(context, str) : false;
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
        if (!m27235a(context, false)) {
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:38:0x00e9 in {1, 4, 10, 16, 18, 24, 26, 31, 36, 37, 39, 44, 45, 47, 49, 50, 52, 53, 55, 58, 61, 62, 64, 65, 66} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:281)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:233)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static boolean canOpenWebPlus(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.canOpenWebPlus(android.content.Context):boolean");
    }

    public static boolean canUseVideoFeatrue(Context context, int i) {
        Object a = C13291i.m26498a(f45848r, "canUseVideoFeatrue", new Class[]{Integer.TYPE}, Integer.valueOf(i));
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
        if (context != null && !C13294l.m26479b(context)) {
            TbsLog.m26597e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
            TbsCoreLoadStat.getInstance().m27219a(context, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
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
            com.tencent.smtt.utils.TbsLog.m26595i(r1, r0)
            r0 = 1
            r2 = 0
            com.tencent.smtt.sdk.WebView r3 = new com.tencent.smtt.sdk.WebView     // Catch: java.lang.Throwable -> L48
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L48
            com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension r3 = r3.getWebViewClientExtension()     // Catch: java.lang.Throwable -> L48
            if (r3 == 0) goto L64
            com.tencent.smtt.sdk.w r2 = com.tencent.smtt.sdk.C13253w.m26727a()     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L43
            boolean r3 = r2.m26724b()     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L43
            com.tencent.smtt.sdk.x r2 = r2.m26722c()     // Catch: java.lang.Throwable -> L45
            r2.m26715a(r6, r7)     // Catch: java.lang.Throwable -> L45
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
            com.tencent.smtt.utils.TbsLog.m26597e(r1, r2)
            r2 = r3
        L64:
            if (r2 == 0) goto L6c
            java.lang.String r6 = "is_in_x5_mode --> no need to clear system webview!"
            com.tencent.smtt.utils.TbsLog.m26595i(r1, r6)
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
            com.tencent.smtt.utils.TbsLog.m26597e(r1, r6)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.clearAllWebViewCache(android.content.Context, boolean):void");
    }

    public static void clearDefaultBrowser(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARE_PREFERENCES_NAME, 0);
        String e = C13248e.m26740e(str);
        if (TextUtils.isEmpty(e)) {
            e = AbstractC23039.f69749;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.remove("key_tbs_picked_default_browser_" + e).commit();
    }

    public static void closeFileReader(Context context) {
        C13253w a = C13253w.m26727a();
        a.m26726a(context);
        if (a.m26724b()) {
            a.m26722c().m26664p();
        }
    }

    public static String closeNetLogAndSavaToLocal() {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            try {
                Object invokeStaticMethod = a.m26722c().m26704b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "closeNetLogAndSavaToLocal", new Class[0], new Object[0]);
                if (invokeStaticMethod != null && (invokeStaticMethod instanceof String)) {
                    return (String) invokeStaticMethod;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static void continueLoadSo(Context context) {
        if ("com.tencent.mm".equals(getCurrentProcessName(context)) && WebView.mWebViewCreated) {
            C13291i.m26498a(f45848r, "continueLoadSo", new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        C13253w a;
        if (!(context == null || TbsDownloader.getOverSea(context) || isMiniQBShortCutExist(context, str, str2) || (a = C13253w.m26727a()) == null || !a.m26724b())) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            }
            DexLoader b = a.m26722c().m26704b();
            TbsLog.m26597e("QbSdk", "qbsdk createMiniQBShortCut");
            Object invokeStaticMethod = b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            TbsLog.m26597e("QbSdk", "qbsdk after createMiniQBShortCut ret: " + invokeStaticMethod);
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
    private static void m27227d(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.m27227d(android.content.Context):void");
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        C13253w a;
        return (context == null || TbsDownloader.getOverSea(context) || (a = C13253w.m26727a()) == null || !a.m26724b() || a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) == null) ? false : true;
    }

    public static void disAllowThirdAppDownload() {
        f45833c = false;
    }

    public static void disableAutoCreateX5Webview() {
        f45840j = false;
    }

    public static void fileInfoDetect(Context context, String str, ValueCallback<String> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            try {
                a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, ValueCallback.class}, context, str, valueCallback);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void forceSysWebView() {
        f45832b = true;
        f45851u = "SysWebViewForcedByOuter: " + Log.getStackTraceString(new Throwable());
        TbsLog.m26597e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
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
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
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
        } catch (Throwable th3) {
            th = th3;
            try {
                th.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (Throwable th4) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th4;
            }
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
        String[] strArr = f45850t;
        if (strArr instanceof String[]) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                strArr2[i] = str + f45850t[i];
            }
            return strArr2;
        }
        Object a = C13291i.m26498a(f45848r, "getJarFiles", new Class[]{Context.class, Context.class, String.class}, context, context2, str);
        if (!(a instanceof String[])) {
            a = new String[]{""};
        }
        return (String[]) a;
    }

    public static boolean getDownloadWithoutWifi() {
        return f45829F;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return f45832b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        String str;
        Object obj = f45848r;
        if (obj == null) {
            str = "getJarFilesAndLibraryPath sExtensionObj is null";
        } else {
            Bundle bundle = (Bundle) C13291i.m26498a(obj, "canLoadX5CoreAndNotLoadSo", new Class[]{Integer.TYPE}, 43967);
            if (bundle == null) {
                str = "getJarFilesAndLibraryPath bundle is null and coreverison is " + C13217o.m26933a().m26913a(true, context);
            } else {
                f45850t = bundle.getStringArray("tbs_jarfiles");
                f45834d = bundle.getString("tbs_librarypath");
                return true;
            }
        }
        TbsLog.m26595i("QbSdk", str);
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        C13253w a = C13253w.m26727a();
        a.m26726a(context);
        if (a == null || !a.m26724b()) {
            return null;
        }
        return a.m26722c().m26688f();
    }

    public static boolean getOnlyDownload() {
        return f45841k;
    }

    public static String getQQBuildNumber() {
        return f45824A;
    }

    public static Map<String, Object> getSettings() {
        return f45844n;
    }

    public static boolean getTBSInstalling() {
        return f45830G;
    }

    public static String getTID() {
        return f45856z;
    }

    public static File getTbsFolderDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (C13265b.m26561d()) {
                return context.getDir("tbs_64", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context.getDir("tbs", 0);
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.m27134g(context);
    }

    public static int getTbsSdkVersion() {
        return 43967;
    }

    public static int getTbsVersion(Context context) {
        return TbsShareManager.isThirdPartyApp(context) ? TbsShareManager.m27143a(context, false) : C13217o.m26933a().m26879i(context);
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.m27143a(context, false);
        }
        int j = C13217o.m26933a().m26877j(context);
        if (j == 0 && C13215m.m26955a(context).m26947c() == 3) {
            reset(context);
        }
        return j;
    }

    public static int getTmpDirTbsVersion(Context context) {
        if (C13215m.m26955a(context).m26947c() == 2) {
            return C13217o.m26933a().m26890e(context, 0);
        }
        if (C13215m.m26955a(context).m26948b("copy_status") == 1) {
            return C13217o.m26933a().m26890e(context, 1);
        }
        return 0;
    }

    public static void initBuglyAsync(boolean z) {
        f45839i = z;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        String str;
        if (f45847q == null) {
            File q = C13217o.m26933a().m26869q(context);
            if (q == null) {
                str = "QbSdk initForinitAndNotLoadSo optDir == null";
            } else {
                File file = new File(q, "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    str = "QbSdk initForinitAndNotLoadSo dexFile.exists()=false";
                } else {
                    String absolutePath = q.getAbsolutePath();
                    C13253w.m26727a().m26723b(context);
                    C13294l.m26481a(context);
                    f45847q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, absolutePath, getSettings()).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    return;
                }
            }
            Log.e("QbSdk", str);
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map<String, Object> map2 = f45844n;
        if (map2 == null) {
            f45844n = map;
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
            TbsLog.m26597e("QbSdk", "initX5Environment,context=null");
            return;
        }
        m27231b(context);
        f45828E = new TbsListener() { // from class: com.tencent.smtt.sdk.QbSdk.5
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
            C13217o.m26933a().m26903b(context, C13199f.f46181a == 0);
        }
        TbsDownloader.needDownload(context, false, false, true, new TbsDownloader.TbsDownloaderCallback() { // from class: com.tencent.smtt.sdk.QbSdk.6
            @Override // com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback
            public void onNeedDownloadFinish(boolean z, int i) {
                if (TbsShareManager.findCoreForThirdPartyApp(context) == 0 && !TbsShareManager.getCoreDisabled()) {
                    TbsShareManager.forceToLoadX5ForThirdApp(context, false);
                }
                if (QbSdk.f45839i && TbsShareManager.isThirdPartyApp(context)) {
                    TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
                }
                QbSdk.preInit(context, preInitCallback);
            }
        });
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        C13199f a = C13199f.m27023a(true);
        a.m27025a(context, false, false);
        if (a == null || !a.m27022b()) {
            return false;
        }
        return a.m27027a().m26796a(context, str, str2, bundle);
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
                C13253w a = C13253w.m26727a();
                if (a != null && a.m26724b() && a.m26722c().m26716a(context, str, null, str2, null) == 0) {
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
        String e = C13248e.m26740e(str);
        if (TextUtils.isEmpty(e)) {
            e = AbstractC23039.f69749;
        }
        return sharedPreferences.contains("key_tbs_picked_default_browser_" + e);
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        C13253w a;
        Object invokeStaticMethod;
        if (context == null || TbsDownloader.getOverSea(context) || (a = C13253w.m26727a()) == null || !a.m26724b() || (invokeStaticMethod = a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str)) == null) {
            return false;
        }
        Boolean bool = false;
        if (invokeStaticMethod instanceof Boolean) {
            bool = (Boolean) invokeStaticMethod;
        }
        return bool.booleanValue();
    }

    public static boolean isNeedInitX5FirstTime() {
        return f45853w;
    }

    public static boolean isSuportOpenFile(String str, int i) {
        List asList;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {"rar", "zip", "tar", "bz2", "gz", "7z", "doc", "docx", "ppt", "pptx", "xls", "xlsx", C16310c.f50906t, "pdf", "epub", "chm", "html", "htm", XMLConstants.XML_NS_PREFIX, "mht", "url", "ini", C10723w.f36403b, "bat", "php", "js", "lrc", "jpg", "jpeg", "png", "gif", "bmp", "tiff", "webp", "mp3", "m4a", "aac", "amr", "wav", "ogg", "mid", "ra", "wma", "mpga", "ape", "flac", "RTSP", "RTP", "SDP", "RTMP", "mp4", "flv", "avi", "3gp", "3gpp", "webm", "ts", "ogv", IjkMediaMeta.IJKM_KEY_M3U8, "asf", "wmv", "rmvb", "rm", "f4v", "dat", "mov", "mpg", "mkv", "mpeg", "mpeg1", "mpeg2", "xvid", "dvd", "vcd", "vob", "divx"};
        String[] strArr2 = {"doc", "docx", "ppt", "pptx", "xls", "xlsx", C16310c.f50906t, "pdf", "epub"};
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
        C13199f a = C13199f.m27023a(false);
        return a != null && a.m27015g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if (C13215m.m26955a(context).m26947c() == 2) {
            return false;
        }
        if (!m27229c(context)) {
            return true;
        }
        Object a = C13291i.m26498a(f45848r, "isX5DisabledSync", new Class[]{Integer.TYPE, Integer.TYPE}, Integer.valueOf(C13217o.m26933a().m26879i(context)), 43967);
        if (a != null) {
            return ((Boolean) a).booleanValue();
        }
        return true;
    }

    public static void loadTBSSDKExtension(Context context, String str) {
        Constructor<?> constructor;
        boolean z;
        Object newInstance;
        if (f45848r == null) {
            synchronized (QbSdk.class) {
                if (f45848r == null) {
                    if (f45847q == null) {
                        TbsLog.m26595i("QbSdk", "QbSdk loadTBSSDKExtension sExtensionClass is null");
                    }
                    try {
                        constructor = f45847q.getConstructor(Context.class, Context.class, String.class, String.class, String.class);
                        z = true;
                    } catch (Throwable unused) {
                        constructor = null;
                        z = false;
                    }
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        Context e = TbsShareManager.m27136e(context);
                        if (e == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                            TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(227, "host context is null!");
                            return;
                        }
                        if (context.getApplicationContext() != null) {
                            context = context.getApplicationContext();
                        }
                        newInstance = !z ? e == null ? f45847q.getConstructor(Context.class, Context.class, String.class).newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null) : f45847q.getConstructor(Context.class, Context.class).newInstance(context, e) : constructor.newInstance(context, e, TbsShareManager.getHostCorePathAppDefined(), str, null);
                    } else if (!z) {
                        Constructor<?> constructor2 = f45847q.getConstructor(Context.class, Context.class);
                        if (context.getApplicationContext() != null) {
                            context = context.getApplicationContext();
                        }
                        newInstance = constructor2.newInstance(context, context);
                    } else {
                        String str2 = (!"com.tencent.mm".equals(getCurrentProcessName(context)) || WebView.mWebViewCreated) ? null : "notLoadSo";
                        if (context.getApplicationContext() != null) {
                            context = context.getApplicationContext();
                        }
                        newInstance = constructor.newInstance(context, context, null, str, str2);
                    }
                    f45848r = newInstance;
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
            String e = C13248e.m26740e(str);
            isDefaultDialog = false;
            DialogC13244d dVar = new DialogC13244d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a = dVar.m26761a();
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
        TbsCoreLoadStat.getInstance().m27219a(context, 505);
        if (!checkContentProviderPrivilage(context)) {
            return -5;
        }
        if (str != null) {
            String substring = str.substring(str.lastIndexOf(".") + 1, str.length());
            if (substring != null) {
                substring = substring.toLowerCase();
            }
            String str3 = substring;
            if (C10723w.f36404c.equalsIgnoreCase(str3)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                Uri a = FileProvider.m26647a(context, str);
                if (a == null) {
                    valueCallback.onReceiveValue("uri failed");
                    return -6;
                }
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                context.startActivity(intent);
                TbsCoreLoadStat.getInstance().m27219a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
                Log.e("QbSdk", "open openFileReader ret = 4");
                return 4;
            }
            if (!MttLoader.isBrowserInstalled(context)) {
                str2 = "openFileReader QQ browser not installed";
            } else if (!m27237a(context, str, str3)) {
                Log.e("QbSdk", "openFileReader open in QB isQBSupport: false  ret = 3");
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsCoreLoadStat.getInstance().m27219a(context, 507);
                return 3;
            } else if (startQBForDoc(context, str, 4, 0, str3, m27236a(context, hashMap))) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue("open QB");
                }
                TbsCoreLoadStat.getInstance().m27219a(context, 507);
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
                tbsLogReport.setLoadErrorCode(511, "" + startMiniQBToLoadUrl);
                return 3;
            }
            TbsCoreLoadStat.getInstance().m27219a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue("filepath error");
        }
        TbsCoreLoadStat.getInstance().m27219a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
        Log.e("QbSdk", "open openFileReader filepath error ret -1");
        return -1;
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, Bundle bundle, final ValueCallback<String> valueCallback) {
        String str2;
        if (context != null && !context.getApplicationInfo().packageName.equals("com.tencent.qim") && !context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
            String string = bundle != null ? bundle.getString("ChannelId") : "";
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            String e = C13248e.m26740e(str);
            if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            Uri a = FileProvider.m26647a(context, str);
            if (a == null) {
                TbsLog.m26595i("QbSdk", "openFileReaderListWithQBDownload,uri failed");
                valueCallback.onReceiveValue("uri failed");
                return;
            }
            TbsLog.m26595i("QbSdk", "openFileReaderListWithQBDownload,fileUri:" + str + ",mimeType:" + e);
            intent.setDataAndType(a, e);
            isDefaultDialog = false;
            DialogC13244d dVar = new DialogC13244d(context, "选择其它应用打开", intent, bundle, valueCallback, e, string);
            String a2 = dVar.m26761a();
            TbsLog.m26595i("QbSdk", "openFileReaderListWithQBDownload,defaultBrowser:" + a2);
            if (a2 != null && !TextUtils.isEmpty(a2) && a2.startsWith("extraMenuEvent:")) {
                TbsLog.m26595i("QbSdk", "openFileReaderListWithQBDownload, is default extra menu action");
                valueCallback.onReceiveValue(a2);
            } else if (a2 != null && !TextUtils.isEmpty(a2) && checkApkExist(context, a2)) {
                TbsLog.m26595i("QbSdk", "openFileReaderListWithQBDownload, is default normal menu action");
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
                    TbsLog.m26595i("QbSdk", "isDefaultDialog=true");
                    if (valueCallback != null) {
                        TbsLog.m26595i("QbSdk", "isDefaultDialog=true, can not open");
                        str2 = "can not open";
                        valueCallback.onReceiveValue(str2);
                    }
                } else {
                    try {
                        TbsLog.m26595i("QbSdk", "isDefaultDialog=false,try to open dialog");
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
                        TbsLog.m26595i("QbSdk", "isDefaultDialog=false,try to open dialog, but failed");
                        str2 = "TbsReaderDialogClosed";
                    }
                }
                TbsLog.m26595i("QbSdk", "unexpected return, dialogBuilder not show!");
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
        TbsLog.m26595i("QbSdk", "open openFileReader startMiniQBToLoadUrl filepath = " + str);
        if (!checkContentProviderPrivilage(context)) {
            return -1;
        }
        if (str != null) {
            String lowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            if (!MttLoader.isBrowserInstalled(context)) {
                TbsLog.m26595i("QbSdk", "openFileReader QQ browser not installed");
                return -4;
            } else if (!m27237a(context, str, lowerCase)) {
                TbsLog.m26595i("QbSdk", "openFileReader open in QB isQBSupport: false");
                return -2;
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("ChannelID", context.getApplicationContext().getApplicationInfo().processName);
                hashMap.put("PosID", Integer.toString(4));
                if (MttLoader.openDocWithQb(context, str, 0, lowerCase, str2, hashMap, null)) {
                    return 0;
                }
                TbsLog.m26595i("QbSdk", "openFileReader startQBForDoc return false");
                return -3;
            }
        } else {
            TbsLog.m26595i("QbSdk", "open openFileReader filepath error");
            return -5;
        }
    }

    public static void openNetLog(String str) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            try {
                a.m26722c().m26704b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "openNetLog", new Class[]{String.class}, str);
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
            TbsLog.m26595i("QbSdk", "preInit -- processName: " + getCurrentProcessName(context));
            TbsLog.m26595i("QbSdk", "preInit -- stack: " + Log.getStackTraceString(new Throwable("#")));
            f45842l = f45831a;
            if (!f45849s) {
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
                            com.tencent.smtt.sdk.QbSdk.m27233a(r4)
                            boolean r4 = com.tencent.smtt.sdk.QbSdk.f45840j
                            if (r4 == 0) goto L42
                            com.tencent.smtt.sdk.w r4 = com.tencent.smtt.sdk.C13253w.m26727a()
                            com.tencent.smtt.sdk.x r4 = r4.m26722c()
                            if (r4 == 0) goto L42
                            android.content.Context r1 = r3
                            r4.m26718a(r1)
                        L42:
                            com.tencent.smtt.sdk.QbSdk$PreInitCallback r4 = r2
                            if (r4 == 0) goto L1c
                            goto L19
                        L47:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.HandlerC131263.handleMessage(android.os.Message):void");
                    }
                };
                Thread thread = new Thread() { // from class: com.tencent.smtt.sdk.QbSdk.4
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        int a = C13217o.m26933a().m26913a(true, context);
                        TbsDownloader.setAppContext(context);
                        TbsLog.m26595i("QbSdk", "QbSdk preinit ver is " + a);
                        if (a == 0) {
                            C13217o.m26933a().m26903b(context, true);
                        }
                        TbsLog.m26595i("QbSdk", "preInit -- prepare initAndLoadSo");
                        C13199f.m27023a(true).m27025a(context, false, false);
                        C13253w a2 = C13253w.m26727a();
                        a2.m26726a(context);
                        boolean b = a2.m26724b();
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
                f45849s = true;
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
            com.tencent.smtt.utils.TbsLog.m26596e(r1, r2, r0)
            com.tencent.smtt.sdk.TbsDownloader.stopDownload()     // Catch: java.lang.Throwable -> L79
            r2 = 0
            if (r6 == 0) goto L2d
            boolean r6 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r5)     // Catch: java.lang.Throwable -> L79
            if (r6 != 0) goto L2d
            com.tencent.smtt.sdk.o r6 = com.tencent.smtt.sdk.C13217o.m26933a()     // Catch: java.lang.Throwable -> L79
            int r6 = r6.m26881h(r5)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.o r3 = com.tencent.smtt.sdk.C13217o.m26933a()     // Catch: java.lang.Throwable -> L79
            int r3 = r3.m26879i(r5)     // Catch: java.lang.Throwable -> L79
            r4 = 43300(0xa924, float:6.0676E-41)
            if (r6 <= r4) goto L2d
            if (r6 == r3) goto L2d
            r6 = 1
            goto L2e
        L2d:
            r6 = 0
        L2e:
            com.tencent.smtt.sdk.TbsDownloader.m27197c(r5)     // Catch: java.lang.Throwable -> L79
            java.io.File r3 = getTbsFolderDir(r5)     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = "core_share_decouple"
            com.tencent.smtt.utils.FileUtil.m26624a(r3, r2, r4)     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = "delete downloaded apk success"
            com.tencent.smtt.utils.TbsLog.m26594i(r1, r3, r0)     // Catch: java.lang.Throwable -> L79
            java.lang.ThreadLocal<java.lang.Integer> r0 = com.tencent.smtt.sdk.C13217o.f46249a     // Catch: java.lang.Throwable -> L79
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
            com.tencent.smtt.sdk.o r6 = com.tencent.smtt.sdk.C13217o.m26933a()     // Catch: java.lang.Throwable -> L79
            java.io.File r6 = r6.m26870p(r5)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.o r0 = com.tencent.smtt.sdk.C13217o.m26933a()     // Catch: java.lang.Throwable -> L79
            java.io.File r0 = r0.m26886f(r5, r2)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.utils.FileUtil.m26612b(r6, r0)     // Catch: java.lang.Throwable -> L79
            com.tencent.smtt.sdk.o r6 = com.tencent.smtt.sdk.C13217o.m26933a()     // Catch: java.lang.Throwable -> L79
            r6.m26911b(r5)     // Catch: java.lang.Throwable -> L79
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
            com.tencent.smtt.utils.TbsLog.m26597e(r1, r5)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.QbSdk.reset(android.content.Context, boolean):void");
    }

    public static void resetDecoupleCore(Context context) {
        TbsLog.m26596e("QbSdk", "QbSdk resetDecoupleCore!", true);
        try {
            FileUtil.m26613b(C13217o.m26933a().m26870p(context));
        } catch (Throwable th) {
            TbsLog.m26597e("QbSdk", "QbSdk resetDecoupleCore exception:" + Log.getStackTraceString(th));
        }
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            String substring = str.substring(3);
            f45856z = "0000000000000000".substring(substring.length()) + substring;
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z) {
        f45825B = z;
        TbsLog.m26595i("QbSdk", "setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is " + f45825B);
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z) {
        mDisableUseHostBackupCore = z;
        TbsLog.m26595i("QbSdk", "setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is " + mDisableUseHostBackupCore);
    }

    public static void setDownloadWithoutWifi(boolean z) {
        f45829F = z;
    }

    public static void setNeedInitX5FirstTime(boolean z) {
        f45853w = z;
    }

    public static void setNetLogEncryptionKey(String str) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            try {
                a.m26722c().m26704b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "setNetLogEncryptionKey", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setNewDnsHostList(String str) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            try {
                a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "setNewDnsHostList", new Class[0], str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setOnlyDownload(boolean z) {
        f45841k = z;
    }

    public static void setQQBuildNumber(String str) {
        f45824A = str;
    }

    public static void setTBSInstallingStatus(boolean z) {
        f45830G = z;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        f45827D = tbsListener;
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
            map = tbsDownloadUpload.f45941a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else if (i >= 150 && i <= 159) {
            tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            map = tbsDownloadUpload.f45941a;
            valueOf = Integer.valueOf(i);
            str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        } else {
            return;
        }
        map.put(str, valueOf);
        tbsDownloadUpload.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> hashMap, ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().m27219a(context, 501);
        if (context == null) {
            return -100;
        }
        C13253w a = C13253w.m26727a();
        a.m26726a(context);
        if (!a.m26724b()) {
            TbsCoreLoadStat.getInstance().m27219a(context, 502);
            Log.e("QbSdk", "startMiniQBToLoadUrl  ret = -102");
            return -102;
        } else if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") && getTbsVersion(context) < 25487) {
            return -101;
        } else {
            int a2 = a.m26722c().m26716a(context, str, hashMap, null, valueCallback);
            if (a2 == 0) {
                TbsCoreLoadStat.getInstance().m27219a(context, 503);
            } else {
                TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
                tbsLogReport.setLoadErrorCode(504, "" + a2);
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
        C13253w a;
        Object invokeStaticMethod;
        IX5WebViewBase iX5WebViewBase;
        HashMap hashMap = new HashMap();
        hashMap.put("ChannelID", context.getApplicationInfo().processName);
        hashMap.put("PosID", Integer.toString(i));
        if (webView == null) {
            try {
                String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                if (!((str2 != "com.tencent.mm" && str2 != TbsConfig.APP_QQ) || (a = C13253w.m26727a()) == null || !a.m26724b() || (invokeStaticMethod = a.m26722c().m26704b().invokeStaticMethod("com.tencent.smtt.webkit.WebViewList", "getCurrentMainWebviewJustForQQandWechat", new Class[0], new Object[0])) == null || (iX5WebViewBase = (IX5WebViewBase) invokeStaticMethod) == null)) {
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
        C13253w a = C13253w.m26727a();
        a.m26726a(context);
        if (hashMap != null && "5".equals(hashMap.get("PosID")) && a.m26724b()) {
            Bundle bundle = (Bundle) a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getAdWebViewInfoFromX5Core", new Class[0], new Object[0]);
        }
        if (MttLoader.loadUrl(context, str, hashMap, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
            return a.m26724b() && (context == null || !context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") || getTbsVersion(context) >= 25487) && a.m26722c().m26716a(context, str, hashMap, null, valueCallback) == 0;
        }
        return true;
    }

    public static void unForceSysWebView() {
        f45832b = false;
        TbsLog.m26597e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        synchronized (QbSdk.class) {
        }
        return true;
    }

    public static void uploadNetLog(String str) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            try {
                a.m26722c().m26704b().invokeStaticMethod("com.tencent.smtt.livelog.NetLogManager", "uploadNetLog", new Class[]{String.class}, str);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean useSoftWare() {
        Object obj = f45848r;
        if (obj == null) {
            return false;
        }
        Object a = C13291i.m26498a(obj, "useSoftWare", new Class[0], new Object[0]);
        if (a == null) {
            a = C13291i.m26498a(f45848r, "useSoftWare", new Class[]{Integer.TYPE}, Integer.valueOf(C13182a.m27084a()));
        }
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }
}
