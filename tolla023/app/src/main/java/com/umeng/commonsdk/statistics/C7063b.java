package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6846be;
import com.umeng.analytics.pro.C6889d;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.C7020a;
import com.umeng.commonsdk.internal.C7022c;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C7049a;
import com.umeng.commonsdk.stateless.C7050b;
import com.umeng.commonsdk.stateless.C7055d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C7082e;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C7143b;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.statistics.b */
/* loaded from: classes2.dex */
public class C7063b {

    /* renamed from: a */
    public static String f28716a = null;

    /* renamed from: b */
    public static String f28717b = "";

    /* renamed from: c */
    private static final String f28718c = "EnvelopeManager";

    /* renamed from: d */
    private static final String f28719d = "debug.umeng.umTaskId";

    /* renamed from: e */
    private static final String f28720e = "debug.umeng.umCaseId";

    /* renamed from: f */
    private static final String f28721f = "empty";

    /* renamed from: g */
    private static String f28722g = "";

    /* renamed from: h */
    private static String f28723h = "";

    /* renamed from: i */
    private static String f28724i;

    /* renamed from: j */
    private static Map<String, String> f28725j;

    /* renamed from: l */
    private static boolean f28726l;

    /* renamed from: k */
    private int f28727k = 0;

    static {
        HashMap hashMap = new HashMap();
        f28725j = hashMap;
        hashMap.put("header", "#h");
        f28725j.put(C6817am.f26977u, "#sdt");
        f28725j.put(C6817am.f26880Q, "#ac");
        f28725j.put("device_model", "#dm");
        f28725j.put(C6817am.f26963g, "#umid");
        f28725j.put(C6817am.f26980x, C6817am.f26980x);
        f28725j.put("language", "#lang");
        f28725j.put(C6817am.f26925ai, "#dt");
        f28725j.put(C6817am.f26982z, "#rl");
        f28725j.put(C6817am.f26871H, "#dmf");
        f28725j.put(C6817am.f26873J, "#dn");
        f28725j.put("platform_version", "#pv");
        f28725j.put("font_size_setting", "#fss");
        f28725j.put(C6817am.f26981y, "#ov");
        f28725j.put(C6817am.f26872I, "#did");
        f28725j.put("platform_sdk_version", "#psv");
        f28725j.put(C6817am.f26869F, "#db");
        f28725j.put("appkey", "#ak");
        f28725j.put(C6817am.f26888Y, "#itr");
        f28725j.put("id_type", "#it");
        f28725j.put("uuid", "#ud");
        f28725j.put("device_id", "#dd");
        f28725j.put(C6817am.f26887X, "#imp");
        f28725j.put("sdk_version", "#sv");
        f28725j.put("st", "#st");
        f28725j.put("analytics", "#a");
        f28725j.put(C6817am.f26971o, "#pkg");
        f28725j.put(C6817am.f26972p, "#sig");
        f28725j.put(C6817am.f26973q, "#sis1");
        f28725j.put(C6817am.f26974r, "#sis");
        f28725j.put("app_version", "#av");
        f28725j.put("version_code", "#vc");
        f28725j.put(C6817am.f26978v, "#imd");
        f28725j.put(C6817am.f26865B, "#mnc");
        f28725j.put(C6817am.f26868E, "#boa");
        f28725j.put(C6817am.f26870G, "#mant");
        f28725j.put(C6817am.f26876M, "#tz");
        f28725j.put(C6817am.f26878O, "#ct");
        f28725j.put(C6817am.f26879P, "#car");
        f28725j.put(C6817am.f26975s, "#disn");
        f28725j.put(C6817am.f26883T, "#nt");
        f28725j.put(C6817am.f26943b, "#cv");
        f28725j.put(C6817am.f26960d, "#mv");
        f28725j.put(C6817am.f26959c, "#cot");
        f28725j.put(C6817am.f26961e, "#mod");
        f28725j.put(C6817am.f26926aj, "#al");
        f28725j.put("session_id", "#sid");
        f28725j.put(C6817am.f26882S, "#ip");
        f28725j.put(C6817am.f26884U, "#sre");
        f28725j.put(C6817am.f26885V, "#fre");
        f28725j.put(C6817am.f26886W, "#ret");
        f28725j.put("channel", "#chn");
        f28725j.put("wrapper_type", "#wt");
        f28725j.put("wrapper_version", "#wv");
        f28725j.put(C6817am.f26911aU, "#tsv");
        f28725j.put(C6817am.f26912aV, "#rps");
        f28725j.put(C6817am.f26915aY, "#mov");
        f28725j.put(C6889d.f27270i, "#vt");
        f28725j.put("secret", "#sec");
        f28725j.put(C6889d.f27244ah, "#prv");
        f28725j.put(C6889d.f27273l, "#$prv");
        f28725j.put(C6889d.f27274m, "#uda");
        f28725j.put(C6817am.f26890a, "#tok");
        f28725j.put(C6817am.f26903aM, "#iv");
        f28725j.put(C6817am.f26881R, "#ast");
        f28725j.put("backstate", "#bst");
        f28725j.put("zdata_ver", "#zv");
        f28725j.put("zdata_req_ts", "#zrt");
        f28725j.put("app_b_v", "#bv");
        f28725j.put("zdata", "#zta");
        f28725j.put(C6817am.f26932ap, "#mt");
        f28725j.put(C6817am.f26929am, "#zsv");
        f28725j.put("others_OS", "#oos");
    }

    /* renamed from: a */
    private int m3313a(Context context, Envelope envelope, String str, String str2, String str3) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        String m3327b = C7055d.m3327b(str3);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&&");
        sb.append(str2);
        sb.append("_");
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append(m3327b);
        sb.append(".log");
        byte[] binary = envelope.toBinary();
        return (str.startsWith(C6817am.f26894aD) || str.startsWith(C6817am.f26893aC) || str.startsWith(C6817am.f26938av) || str.startsWith(C6817am.f26898aH)) ? UMFrUtils.saveEnvelopeFile(context, sb.toString(), binary) : C7055d.m3335a(context, C7049a.f28686f, sb.toString(), binary);
    }

    /* renamed from: a */
    public static long m3314a(Context context) {
        long j = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        if (ULog.DEBUG) {
            Log.i(f28718c, "free size is " + j);
        }
        return j;
    }

    /* renamed from: a */
    private Envelope m3309a(Context context, byte[] bArr) {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int i = -1;
        try {
            if (!TextUtils.isEmpty(imprintProperty)) {
                i = Integer.valueOf(imprintProperty).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.reportCrash(context, e);
        }
        return (i != 0 && (i == 1 || f28726l)) ? Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr) : Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    /* renamed from: a */
    public static String m3308a(String str) {
        return f28725j.containsKey(str) ? f28725j.get(str) : str;
    }

    /* renamed from: a */
    private JSONObject m3315a(int i, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("exception", i);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("exception", i);
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:6|7|(1:9)(1:195)|10|(4:12|(1:14)|15|(1:17))|18|(1:20)|21|(1:23)|24|25|(1:27)(2:191|(16:193|29|(1:31)|32|33|(1:35)(1:190)|36|37|(1:39)|40|(1:42)|43|44|(1:46)|47|48)(1:194))|28|29|(0)|32|33|(0)(0)|36|37|(0)|40|(0)|43|44|(0)|47|48) */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023e A[Catch: all -> 0x0595, TryCatch #8 {all -> 0x0595, blocks: (B:3:0x000d, B:197:0x001b, B:53:0x02c5, B:56:0x02d2, B:58:0x0305, B:59:0x030e, B:61:0x0316, B:63:0x0321, B:65:0x033b, B:67:0x0345, B:70:0x0353, B:72:0x035d, B:75:0x0369, B:88:0x03bb, B:90:0x03c3, B:152:0x0560, B:154:0x056a, B:157:0x056d, B:160:0x057c, B:161:0x057f, B:163:0x0585, B:183:0x0366, B:185:0x0350, B:6:0x0028, B:9:0x009d, B:10:0x00ae, B:12:0x00b6, B:14:0x00c0, B:15:0x00c9, B:17:0x00d3, B:18:0x00dc, B:20:0x00e6, B:21:0x00ef, B:23:0x0179, B:24:0x019a, B:27:0x01f8, B:28:0x01fe, B:29:0x0219, B:31:0x0221, B:32:0x022c, B:35:0x0234, B:36:0x023a, B:37:0x0243, B:39:0x0279, B:40:0x0284, B:42:0x0297, B:48:0x02bc, B:190:0x023e, B:191:0x0202, B:193:0x020a, B:194:0x0212, B:195:0x00a7), top: B:2:0x000d, inners: #1, #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0221 A[Catch: all -> 0x0595, TryCatch #8 {all -> 0x0595, blocks: (B:3:0x000d, B:197:0x001b, B:53:0x02c5, B:56:0x02d2, B:58:0x0305, B:59:0x030e, B:61:0x0316, B:63:0x0321, B:65:0x033b, B:67:0x0345, B:70:0x0353, B:72:0x035d, B:75:0x0369, B:88:0x03bb, B:90:0x03c3, B:152:0x0560, B:154:0x056a, B:157:0x056d, B:160:0x057c, B:161:0x057f, B:163:0x0585, B:183:0x0366, B:185:0x0350, B:6:0x0028, B:9:0x009d, B:10:0x00ae, B:12:0x00b6, B:14:0x00c0, B:15:0x00c9, B:17:0x00d3, B:18:0x00dc, B:20:0x00e6, B:21:0x00ef, B:23:0x0179, B:24:0x019a, B:27:0x01f8, B:28:0x01fe, B:29:0x0219, B:31:0x0221, B:32:0x022c, B:35:0x0234, B:36:0x023a, B:37:0x0243, B:39:0x0279, B:40:0x0284, B:42:0x0297, B:48:0x02bc, B:190:0x023e, B:191:0x0202, B:193:0x020a, B:194:0x0212, B:195:0x00a7), top: B:2:0x000d, inners: #1, #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0234 A[Catch: all -> 0x0595, TRY_ENTER, TryCatch #8 {all -> 0x0595, blocks: (B:3:0x000d, B:197:0x001b, B:53:0x02c5, B:56:0x02d2, B:58:0x0305, B:59:0x030e, B:61:0x0316, B:63:0x0321, B:65:0x033b, B:67:0x0345, B:70:0x0353, B:72:0x035d, B:75:0x0369, B:88:0x03bb, B:90:0x03c3, B:152:0x0560, B:154:0x056a, B:157:0x056d, B:160:0x057c, B:161:0x057f, B:163:0x0585, B:183:0x0366, B:185:0x0350, B:6:0x0028, B:9:0x009d, B:10:0x00ae, B:12:0x00b6, B:14:0x00c0, B:15:0x00c9, B:17:0x00d3, B:18:0x00dc, B:20:0x00e6, B:21:0x00ef, B:23:0x0179, B:24:0x019a, B:27:0x01f8, B:28:0x01fe, B:29:0x0219, B:31:0x0221, B:32:0x022c, B:35:0x0234, B:36:0x023a, B:37:0x0243, B:39:0x0279, B:40:0x0284, B:42:0x0297, B:48:0x02bc, B:190:0x023e, B:191:0x0202, B:193:0x020a, B:194:0x0212, B:195:0x00a7), top: B:2:0x000d, inners: #1, #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0279 A[Catch: all -> 0x0595, TryCatch #8 {all -> 0x0595, blocks: (B:3:0x000d, B:197:0x001b, B:53:0x02c5, B:56:0x02d2, B:58:0x0305, B:59:0x030e, B:61:0x0316, B:63:0x0321, B:65:0x033b, B:67:0x0345, B:70:0x0353, B:72:0x035d, B:75:0x0369, B:88:0x03bb, B:90:0x03c3, B:152:0x0560, B:154:0x056a, B:157:0x056d, B:160:0x057c, B:161:0x057f, B:163:0x0585, B:183:0x0366, B:185:0x0350, B:6:0x0028, B:9:0x009d, B:10:0x00ae, B:12:0x00b6, B:14:0x00c0, B:15:0x00c9, B:17:0x00d3, B:18:0x00dc, B:20:0x00e6, B:21:0x00ef, B:23:0x0179, B:24:0x019a, B:27:0x01f8, B:28:0x01fe, B:29:0x0219, B:31:0x0221, B:32:0x022c, B:35:0x0234, B:36:0x023a, B:37:0x0243, B:39:0x0279, B:40:0x0284, B:42:0x0297, B:48:0x02bc, B:190:0x023e, B:191:0x0202, B:193:0x020a, B:194:0x0212, B:195:0x00a7), top: B:2:0x000d, inners: #1, #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0297 A[Catch: all -> 0x0595, TRY_LEAVE, TryCatch #8 {all -> 0x0595, blocks: (B:3:0x000d, B:197:0x001b, B:53:0x02c5, B:56:0x02d2, B:58:0x0305, B:59:0x030e, B:61:0x0316, B:63:0x0321, B:65:0x033b, B:67:0x0345, B:70:0x0353, B:72:0x035d, B:75:0x0369, B:88:0x03bb, B:90:0x03c3, B:152:0x0560, B:154:0x056a, B:157:0x056d, B:160:0x057c, B:161:0x057f, B:163:0x0585, B:183:0x0366, B:185:0x0350, B:6:0x0028, B:9:0x009d, B:10:0x00ae, B:12:0x00b6, B:14:0x00c0, B:15:0x00c9, B:17:0x00d3, B:18:0x00dc, B:20:0x00e6, B:21:0x00ef, B:23:0x0179, B:24:0x019a, B:27:0x01f8, B:28:0x01fe, B:29:0x0219, B:31:0x0221, B:32:0x022c, B:35:0x0234, B:36:0x023a, B:37:0x0243, B:39:0x0279, B:40:0x0284, B:42:0x0297, B:48:0x02bc, B:190:0x023e, B:191:0x0202, B:193:0x020a, B:194:0x0212, B:195:0x00a7), top: B:2:0x000d, inners: #1, #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02ac A[Catch: all -> 0x02bc, TryCatch #12 {all -> 0x02bc, blocks: (B:44:0x02a2, B:46:0x02ac, B:47:0x02b3), top: B:43:0x02a2 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONObject m3312a(Context context, String str, boolean z) {
        SharedPreferences sharedPreferences;
        JSONObject jSONObject;
        String m3308a;
        String str2;
        int[] resolutionArray;
        String m3308a2;
        String str3;
        String m3308a3;
        String uUIDForZid;
        String str4 = "Android";
        try {
            sharedPreferences = PreferenceWrapper.getDefault(context);
            if (!TextUtils.isEmpty(f28724i)) {
                try {
                    jSONObject = new JSONObject(f28724i);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            } else {
                UMUtils.saveSDKComponent();
                jSONObject = new JSONObject();
                jSONObject.put(m3308a(C6817am.f26972p), DeviceConfig.getAppMD5Signature(context));
                jSONObject.put(m3308a(C6817am.f26973q), DeviceConfig.getAppSHA1Key(context));
                jSONObject.put(m3308a(C6817am.f26974r), DeviceConfig.getAppHashKey(context));
                jSONObject.put(m3308a("app_version"), DeviceConfig.getAppVersionName(context));
                jSONObject.put(m3308a("version_code"), Integer.parseInt(DeviceConfig.getAppVersionCode(context)));
                jSONObject.put(m3308a(C6817am.f26978v), DeviceConfig.getDeviceIdUmengMD5(context));
                jSONObject.put(m3308a(C6817am.f26979w), DeviceConfig.getCPU());
                String mccmnc = DeviceConfig.getMCCMNC(context);
                if (!TextUtils.isEmpty(mccmnc)) {
                    jSONObject.put(m3308a(C6817am.f26865B), mccmnc);
                    f28717b = mccmnc;
                } else {
                    jSONObject.put(m3308a(C6817am.f26865B), "");
                }
                if (FieldManager.allow(C7143b.f28955I)) {
                    String subOSName = DeviceConfig.getSubOSName(context);
                    if (!TextUtils.isEmpty(subOSName)) {
                        jSONObject.put(m3308a(C6817am.f26874K), subOSName);
                    }
                    String subOSVersion = DeviceConfig.getSubOSVersion(context);
                    if (!TextUtils.isEmpty(subOSVersion)) {
                        jSONObject.put(m3308a(C6817am.f26875L), subOSVersion);
                    }
                }
                String deviceType = DeviceConfig.getDeviceType(context);
                if (!TextUtils.isEmpty(deviceType)) {
                    jSONObject.put(m3308a(C6817am.f26925ai), deviceType);
                }
                jSONObject.put(m3308a(C6817am.f26971o), DeviceConfig.getPackageName(context));
                jSONObject.put(m3308a(C6817am.f26977u), str4);
                jSONObject.put(m3308a("device_id"), DeviceConfig.getDeviceId(context));
                jSONObject.put(m3308a("device_model"), Build.MODEL);
                jSONObject.put(m3308a(C6817am.f26868E), Build.BOARD);
                jSONObject.put(m3308a(C6817am.f26869F), Build.BRAND);
                jSONObject.put(m3308a(C6817am.f26870G), Build.TIME);
                jSONObject.put(m3308a(C6817am.f26871H), Build.MANUFACTURER);
                jSONObject.put(m3308a(C6817am.f26872I), Build.ID);
                jSONObject.put(m3308a(C6817am.f26873J), Build.DEVICE);
                jSONObject.put(m3308a(C6817am.f26981y), Build.VERSION.RELEASE);
                jSONObject.put(m3308a(C6817am.f26980x), str4);
                if (DeviceConfig.getResolutionArray(context) != null) {
                    jSONObject.put(m3308a(C6817am.f26982z), resolutionArray[1] + "*" + resolutionArray[0]);
                }
                jSONObject.put(m3308a(C6817am.f26864A), DeviceConfig.getMac(context));
                jSONObject.put(m3308a(C6817am.f26876M), DeviceConfig.getTimeZone(context));
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                jSONObject.put(m3308a(C6817am.f26878O), localeInfo[0]);
                jSONObject.put(m3308a("language"), localeInfo[1]);
                jSONObject.put(m3308a(C6817am.f26879P), DeviceConfig.getNetworkOperatorName(context));
                jSONObject.put(m3308a(C6817am.f26975s), DeviceConfig.getAppName(context));
                String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    m3308a2 = m3308a(C6817am.f26880Q);
                    str3 = NetworkUtil.NETWORK_TYPE_WIFI;
                } else if ("2G/3G".equals(networkAccessMode[0])) {
                    jSONObject.put(m3308a(C6817am.f26880Q), "2G/3G");
                    if (!"".equals(networkAccessMode[1])) {
                        jSONObject.put(m3308a(C6817am.f26881R), networkAccessMode[1]);
                    }
                    if (!DeviceConfig.isHarmony(context)) {
                        m3308a3 = m3308a("others_OS");
                        str4 = "harmony";
                    } else {
                        m3308a3 = m3308a("others_OS");
                    }
                    jSONObject.put(m3308a3, str4);
                    jSONObject.put(m3308a(C6817am.f26883T), DeviceConfig.getNetworkType(context));
                    jSONObject.put(m3308a(C6817am.f26943b), "9.4.7");
                    jSONObject.put(m3308a(C6817am.f26959c), SdkVersion.SDK_TYPE);
                    jSONObject.put(m3308a(C6817am.f26960d), SdkVersion.MINI_VERSION);
                    if (!TextUtils.isEmpty(f28716a)) {
                        jSONObject.put(m3308a(C6817am.f26961e), f28716a);
                    }
                    jSONObject.put(m3308a(C6817am.f26926aj), Build.VERSION.SDK_INT);
                    if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                        jSONObject.put(m3308a(C6817am.f26922af), UMUtils.VALUE_REC_VERSION_NAME);
                    }
                    uUIDForZid = UMUtils.getUUIDForZid(context);
                    if (TextUtils.isEmpty(uUIDForZid)) {
                        UMUtils.setUUIDForZid(context);
                        uUIDForZid = UMUtils.getUUIDForZid(context);
                    }
                    jSONObject.put(m3308a("session_id"), uUIDForZid);
                    f28724i = jSONObject.toString();
                } else {
                    m3308a2 = m3308a(C6817am.f26880Q);
                    str3 = "unknow";
                }
                jSONObject.put(m3308a2, str3);
                if (!"".equals(networkAccessMode[1])) {
                }
                if (!DeviceConfig.isHarmony(context)) {
                }
                jSONObject.put(m3308a3, str4);
                jSONObject.put(m3308a(C6817am.f26883T), DeviceConfig.getNetworkType(context));
                jSONObject.put(m3308a(C6817am.f26943b), "9.4.7");
                jSONObject.put(m3308a(C6817am.f26959c), SdkVersion.SDK_TYPE);
                jSONObject.put(m3308a(C6817am.f26960d), SdkVersion.MINI_VERSION);
                if (!TextUtils.isEmpty(f28716a)) {
                }
                jSONObject.put(m3308a(C6817am.f26926aj), Build.VERSION.SDK_INT);
                if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                }
                uUIDForZid = UMUtils.getUUIDForZid(context);
                if (TextUtils.isEmpty(uUIDForZid)) {
                }
                jSONObject.put(m3308a("session_id"), uUIDForZid);
                f28724i = jSONObject.toString();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
        if (jSONObject == null) {
            return null;
        }
        try {
            jSONObject.put(m3308a(C6817am.f26927ak), UMUtils.getOaidRequiredTime(context));
        } catch (Exception unused2) {
        }
        try {
            jSONObject.put(m3308a(C6817am.f26884U), sharedPreferences.getInt("successful_request", 0));
            jSONObject.put(m3308a(C6817am.f26885V), sharedPreferences.getInt(C6817am.f26885V, 0));
            jSONObject.put(m3308a(C6817am.f26886W), sharedPreferences.getInt("last_request_spent_ms", 0));
            String zid = UMUtils.getZid(context);
            if (!TextUtils.isEmpty(zid)) {
                jSONObject.put(m3308a(C6817am.f26928al), zid);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                jSONObject.put(m3308a(C6817am.f26929am), UMUtils.VALUE_ASMS_VERSION);
            }
        } catch (Exception unused3) {
        }
        jSONObject.put(m3308a("channel"), UMUtils.getChannel(context));
        jSONObject.put(m3308a("appkey"), UMUtils.getAppkey(context));
        try {
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject.put(m3308a(C6817am.f26890a), deviceToken);
            }
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
        }
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(context, C6817am.f26963g, null);
            if (!TextUtils.isEmpty(imprintProperty)) {
                jSONObject.put(m3308a(C6817am.f26963g), imprintProperty);
            }
        } catch (Exception e2) {
            UMCrashManager.reportCrash(context, e2);
        }
        try {
            jSONObject.put(m3308a("wrapper_type"), C7062a.f28713a);
            jSONObject.put(m3308a("wrapper_version"), C7062a.f28714b);
        } catch (Exception unused4) {
        }
        try {
            int targetSdkVersion = UMUtils.getTargetSdkVersion(context);
            boolean checkPermission = UMUtils.checkPermission(context, "android.permission.READ_PHONE_STATE");
            jSONObject.put(m3308a(C6817am.f26911aU), targetSdkVersion);
            if (checkPermission) {
                m3308a = m3308a(C6817am.f26912aV);
                str2 = "yes";
            } else {
                m3308a = m3308a(C6817am.f26912aV);
                str2 = "no";
            }
            jSONObject.put(m3308a, str2);
        } catch (Throwable unused5) {
        }
        try {
            if (m3305b()) {
                jSONObject.put("umTaskId", f28722g);
                jSONObject.put("umCaseId", f28723h);
            }
        } catch (Throwable unused6) {
        }
        if ((C6817am.f26898aH.equals(str) || C6817am.f26938av.equals(str)) && z) {
            try {
                int[] m3304b = m3304b(context);
                jSONObject.put(m3308a(C6817am.f26958bo), String.valueOf(m3304b[0]) + String.valueOf(m3304b[1]) + String.valueOf(m3304b[2]));
            } catch (Throwable unused7) {
            }
        }
        try {
            Map<String, String> moduleTags = TagHelper.getModuleTags();
            if (moduleTags != null && moduleTags.size() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, String> entry : moduleTags.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(m3308a(C6817am.f26932ap), jSONObject2);
            }
        } catch (Throwable unused8) {
        }
        try {
            String realTimeDebugKey = AnalyticsConfig.getRealTimeDebugKey();
            if (!TextUtils.isEmpty(realTimeDebugKey)) {
                jSONObject.put(m3308a(C6817am.f26957bn), realTimeDebugKey);
            }
        } catch (Throwable unused9) {
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m3308a(C6817am.f26916aZ), C7020a.f28599e);
            if (!TextUtils.isEmpty(UMUtils.VALUE_ANALYTICS_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26944ba), UMUtils.VALUE_ANALYTICS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_GAME_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26945bb), UMUtils.VALUE_GAME_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_PUSH_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26946bc), UMUtils.VALUE_PUSH_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_SHARE_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26947bd), UMUtils.VALUE_SHARE_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_APM_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26948be), UMUtils.VALUE_APM_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_VERIFY_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26949bf), UMUtils.VALUE_VERIFY_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_SMS_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26950bg), UMUtils.VALUE_SMS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                jSONObject3.put(m3308a(C6817am.f26951bh), UMUtils.VALUE_REC_VERSION_NAME);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_VISUAL_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26952bi), UMUtils.VALUE_VISUAL_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26953bj), UMUtils.VALUE_ASMS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_LINK_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26954bk), UMUtils.VALUE_LINK_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ABTEST_VERSION)) {
                jSONObject3.put(m3308a(C6817am.f26955bl), UMUtils.VALUE_ABTEST_VERSION);
            }
            jSONObject.put(m3308a(C6817am.f26915aY), jSONObject3);
        } catch (Throwable unused10) {
        }
        try {
            String apmFlag = UMUtils.getApmFlag();
            if (!TextUtils.isEmpty(apmFlag)) {
                jSONObject.put(m3308a(C6817am.f26956bm), apmFlag);
            }
        } catch (Throwable unused11) {
        }
        byte[] m3206a = ImprintHandler.getImprintService(context).m3206a();
        if (m3206a != null && m3206a.length > 0) {
            try {
                jSONObject.put(m3308a(C6817am.f26887X), Base64.encodeToString(m3206a, 0));
            } catch (JSONException e3) {
                UMCrashManager.reportCrash(context, e3);
            }
        }
        if (jSONObject.length() > 0) {
            return new JSONObject().put(m3308a("header"), jSONObject);
        }
        return null;
    }

    /* renamed from: a */
    private JSONObject m3307a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null && jSONObject.opt(m3308a("header")) != null && (jSONObject.opt(m3308a("header")) instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt(m3308a("header"));
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && (next instanceof String)) {
                    String str = next;
                    if (jSONObject2.opt(str) != null) {
                        try {
                            jSONObject3.put(str, jSONObject2.opt(str));
                            if (str.equals(m3308a(C6889d.f27270i)) && (jSONObject2.opt(str) instanceof Integer)) {
                                this.f28727k = ((Integer) jSONObject2.opt(str)).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m3316a() {
        if (f28724i != null) {
            f28724i = null;
            C7082e.m3174a();
        }
    }

    /* renamed from: a */
    public static void m3306a(boolean z) {
        f28726l = z;
    }

    /* renamed from: b */
    private static boolean m3305b() {
        f28722g = UMUtils.getSystemProperty(f28719d, "");
        f28723h = UMUtils.getSystemProperty(f28720e, "");
        return (!TextUtils.isEmpty(f28722g) && !f28721f.equals(f28722g)) && (!TextUtils.isEmpty(f28723h) && !f28721f.equals(f28723h));
    }

    /* renamed from: b */
    private static int[] m3304b(Context context) {
        int[] iArr = new int[3];
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(C7022c.f28624a, 0);
            if (sharedPreferences != null) {
                iArr[0] = sharedPreferences.getInt(C7022c.f28625b, 0);
                iArr[1] = sharedPreferences.getInt(C7022c.f28626c, 0);
                iArr[2] = sharedPreferences.getInt("policyGrantResult", 0);
            }
        } catch (Throwable unused) {
        }
        return iArr;
    }

    /* renamed from: a */
    public JSONObject m3311a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Envelope envelope;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m3308a("header"), new JSONObject());
            try {
                if (m3305b()) {
                    jSONObject.put("umTaskId", f28722g);
                    jSONObject.put("umCaseId", f28723h);
                }
            } catch (Throwable unused) {
            }
            if (jSONObject != null) {
                jSONObject3 = m3307a(jSONObject3, jSONObject);
            }
            if (jSONObject3 != null && jSONObject2 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null && (next instanceof String)) {
                        String str2 = next;
                        if (jSONObject2.opt(str2) != null) {
                            try {
                                jSONObject3.put(str2, jSONObject2.opt(str2));
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
            }
            if (jSONObject3 != null && DataHelper.largeThanMaxSize(jSONObject3.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return m3315a(113, jSONObject3);
            }
            String str3 = null;
            if (jSONObject3 != null) {
                Envelope m3309a = m3309a(context, jSONObject3.toString().getBytes());
                if (m3309a == null) {
                    return m3315a(111, jSONObject3);
                }
                envelope = m3309a;
            } else {
                envelope = null;
            }
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m3315a(114, jSONObject3);
            }
            if (jSONObject3 != null) {
                str3 = jSONObject3.optJSONObject(m3308a("header")).optString(m3308a("app_version"));
            }
            int m3313a = m3313a(context, envelope, "z==1.2.0", str3, str);
            if (m3313a != 0) {
                return m3315a(m3313a, jSONObject3);
            }
            if (ULog.DEBUG) {
                Log.i(f28718c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
            }
            return jSONObject3;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            return m3315a(110, new JSONObject());
        }
    }

    /* renamed from: a */
    public JSONObject m3310a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str4;
        boolean z;
        String str5;
        Envelope envelope;
        JSONObject optJSONObject;
        if (ULog.DEBUG && jSONObject != null && jSONObject2 != null) {
            Log.i(f28718c, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(f28718c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context == null || jSONObject2 == null) {
            return m3315a(110, (JSONObject) null);
        }
        try {
            if (!jSONObject2.has("analytics") || (optJSONObject = jSONObject2.optJSONObject("analytics")) == null || !optJSONObject.has(C6889d.f27275n)) {
                str4 = str2;
                z = false;
            } else {
                str4 = str2;
                z = true;
            }
            JSONObject m3312a = m3312a(context, str4, z);
            if (m3312a != null && jSONObject != null) {
                m3312a = m3307a(m3312a, jSONObject);
            }
            JSONObject jSONObject5 = m3312a;
            if (jSONObject5 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null && (next instanceof String)) {
                        String str6 = next;
                        if (jSONObject2.opt(str6) != null) {
                            try {
                                jSONObject5.put(m3308a(str6), jSONObject2.opt(str6));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            String str7 = "1.0.0";
            if (TextUtils.isEmpty(str2)) {
                str4 = C6817am.f26897aG;
            }
            if (!TextUtils.isEmpty(str3)) {
                str7 = str3;
            }
            if (jSONObject5 != null) {
                String str8 = str4 + "==" + str7 + "&=";
                if (TextUtils.isEmpty(str8)) {
                    return m3315a(101, jSONObject5);
                }
                if (str8.endsWith("&=")) {
                    str8 = str8.substring(0, str8.length() - 2);
                }
                str5 = str8;
            } else {
                str5 = null;
            }
            if (jSONObject5 != null) {
                try {
                    C7082e m3172a = C7082e.m3172a(context);
                    if (m3172a != null) {
                        m3172a.m3169b();
                        String encodeToString = Base64.encodeToString(new C6846be().m3962a(m3172a.m3167c()), 0);
                        if (!TextUtils.isEmpty(encodeToString)) {
                            JSONObject jSONObject6 = jSONObject5.getJSONObject(m3308a("header"));
                            jSONObject6.put(m3308a(C6817am.f26888Y), encodeToString);
                            jSONObject5.put(m3308a("header"), jSONObject6);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            if (jSONObject5 != null && DataHelper.largeThanMaxSize(jSONObject5.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return m3315a(113, jSONObject5);
            }
            if (jSONObject5 != null) {
                Envelope m3309a = m3309a(context, jSONObject5.toString().getBytes());
                if (m3309a == null) {
                    return m3315a(111, jSONObject5);
                }
                envelope = m3309a;
            } else {
                envelope = null;
            }
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m3315a(114, jSONObject5);
            }
            int m3313a = m3313a(context, envelope, str5, jSONObject5 != null ? jSONObject5.optJSONObject(m3308a("header")).optString(m3308a("app_version")) : null, str);
            if (m3313a != 0) {
                return m3315a(m3313a, jSONObject5);
            }
            if (ULog.DEBUG) {
                Log.i(f28718c, "constructHeader size is " + jSONObject5.toString().getBytes().length);
            }
            if (!str5.startsWith(C6817am.f26894aD) && !str5.startsWith(C6817am.f26893aC) && !str5.startsWith(C6817am.f26898aH) && !str5.startsWith(C6817am.f26938av) && !C7050b.m3365a()) {
                new C7050b(context);
                C7050b.m3361b();
            }
            return jSONObject5;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            if (jSONObject != null) {
                try {
                    jSONObject4 = new JSONObject();
                } catch (Exception e) {
                    e = e;
                    jSONObject3 = null;
                }
                try {
                    jSONObject4.put("header", jSONObject);
                } catch (JSONException unused3) {
                } catch (Exception e2) {
                    e = e2;
                    jSONObject3 = jSONObject4;
                    UMCrashManager.reportCrash(context, e);
                    return m3315a(110, jSONObject3);
                }
                jSONObject3 = jSONObject4;
            } else {
                jSONObject3 = null;
            }
            if (jSONObject3 == null) {
                try {
                    jSONObject3 = new JSONObject();
                } catch (Exception e3) {
                    e = e3;
                    UMCrashManager.reportCrash(context, e);
                    return m3315a(110, jSONObject3);
                }
            }
            Iterator<String> keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                if (next2 != null && (next2 instanceof String)) {
                    String str9 = next2;
                    if (jSONObject2.opt(str9) != null) {
                        try {
                            jSONObject3.put(str9, jSONObject2.opt(str9));
                        } catch (Exception unused4) {
                        }
                    }
                }
            }
            return m3315a(110, jSONObject3);
        }
    }
}
