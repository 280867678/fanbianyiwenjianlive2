package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6504be;
import com.umeng.analytics.pro.C6547d;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.C6678a;
import com.umeng.commonsdk.internal.C6680c;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C6707a;
import com.umeng.commonsdk.stateless.C6708b;
import com.umeng.commonsdk.stateless.C6713d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C6740e;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C6801b;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.statistics.b */
/* loaded from: classes.dex */
public class C6721b {

    /* renamed from: a */
    public static String f27958a = null;

    /* renamed from: b */
    public static String f27959b = "";

    /* renamed from: c */
    private static final String f27960c = "EnvelopeManager";

    /* renamed from: d */
    private static final String f27961d = "debug.umeng.umTaskId";

    /* renamed from: e */
    private static final String f27962e = "debug.umeng.umCaseId";

    /* renamed from: f */
    private static final String f27963f = "empty";

    /* renamed from: g */
    private static String f27964g = "";

    /* renamed from: h */
    private static String f27965h = "";

    /* renamed from: i */
    private static String f27966i;

    /* renamed from: j */
    private static Map<String, String> f27967j;

    /* renamed from: l */
    private static boolean f27968l;

    /* renamed from: k */
    private int f27969k = 0;

    static {
        HashMap hashMap = new HashMap();
        f27967j = hashMap;
        hashMap.put("header", "#h");
        f27967j.put(C6475am.f26219u, "#sdt");
        f27967j.put(C6475am.f26122Q, "#ac");
        f27967j.put("device_model", "#dm");
        f27967j.put(C6475am.f26205g, "#umid");
        f27967j.put(C6475am.f26222x, C6475am.f26222x);
        f27967j.put("language", "#lang");
        f27967j.put(C6475am.f26167ai, "#dt");
        f27967j.put(C6475am.f26224z, "#rl");
        f27967j.put(C6475am.f26113H, "#dmf");
        f27967j.put(C6475am.f26115J, "#dn");
        f27967j.put("platform_version", "#pv");
        f27967j.put("font_size_setting", "#fss");
        f27967j.put(C6475am.f26223y, "#ov");
        f27967j.put(C6475am.f26114I, "#did");
        f27967j.put("platform_sdk_version", "#psv");
        f27967j.put(C6475am.f26111F, "#db");
        f27967j.put("appkey", "#ak");
        f27967j.put(C6475am.f26130Y, "#itr");
        f27967j.put("id_type", "#it");
        f27967j.put("uuid", "#ud");
        f27967j.put("device_id", "#dd");
        f27967j.put(C6475am.f26129X, "#imp");
        f27967j.put("sdk_version", "#sv");
        f27967j.put("st", "#st");
        f27967j.put("analytics", "#a");
        f27967j.put(C6475am.f26213o, "#pkg");
        f27967j.put(C6475am.f26214p, "#sig");
        f27967j.put(C6475am.f26215q, "#sis1");
        f27967j.put(C6475am.f26216r, "#sis");
        f27967j.put("app_version", "#av");
        f27967j.put("version_code", "#vc");
        f27967j.put(C6475am.f26220v, "#imd");
        f27967j.put(C6475am.f26107B, "#mnc");
        f27967j.put(C6475am.f26110E, "#boa");
        f27967j.put(C6475am.f26112G, "#mant");
        f27967j.put(C6475am.f26118M, "#tz");
        f27967j.put(C6475am.f26120O, "#ct");
        f27967j.put(C6475am.f26121P, "#car");
        f27967j.put(C6475am.f26217s, "#disn");
        f27967j.put(C6475am.f26125T, "#nt");
        f27967j.put(C6475am.f26185b, "#cv");
        f27967j.put(C6475am.f26202d, "#mv");
        f27967j.put(C6475am.f26201c, "#cot");
        f27967j.put(C6475am.f26203e, "#mod");
        f27967j.put(C6475am.f26168aj, "#al");
        f27967j.put("session_id", "#sid");
        f27967j.put(C6475am.f26124S, "#ip");
        f27967j.put(C6475am.f26126U, "#sre");
        f27967j.put(C6475am.f26127V, "#fre");
        f27967j.put(C6475am.f26128W, "#ret");
        f27967j.put("channel", "#chn");
        f27967j.put("wrapper_type", "#wt");
        f27967j.put("wrapper_version", "#wv");
        f27967j.put(C6475am.f26153aU, "#tsv");
        f27967j.put(C6475am.f26154aV, "#rps");
        f27967j.put(C6475am.f26157aY, "#mov");
        f27967j.put(C6547d.f26512i, "#vt");
        f27967j.put("secret", "#sec");
        f27967j.put(C6547d.f26486ah, "#prv");
        f27967j.put(C6547d.f26515l, "#$prv");
        f27967j.put(C6547d.f26516m, "#uda");
        f27967j.put(C6475am.f26132a, "#tok");
        f27967j.put(C6475am.f26145aM, "#iv");
        f27967j.put(C6475am.f26123R, "#ast");
        f27967j.put("backstate", "#bst");
        f27967j.put("zdata_ver", "#zv");
        f27967j.put("zdata_req_ts", "#zrt");
        f27967j.put("app_b_v", "#bv");
        f27967j.put("zdata", "#zta");
        f27967j.put(C6475am.f26174ap, "#mt");
        f27967j.put(C6475am.f26171am, "#zsv");
        f27967j.put("others_OS", "#oos");
    }

    /* renamed from: a */
    private int m3184a(Context context, Envelope envelope, String str, String str2, String str3) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        String m3198b = C6713d.m3198b(str3);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&&");
        sb.append(str2);
        sb.append("_");
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append(m3198b);
        sb.append(".log");
        byte[] binary = envelope.toBinary();
        return (str.startsWith(C6475am.f26136aD) || str.startsWith(C6475am.f26135aC) || str.startsWith(C6475am.f26180av) || str.startsWith(C6475am.f26140aH)) ? UMFrUtils.saveEnvelopeFile(context, sb.toString(), binary) : C6713d.m3206a(context, C6707a.f27928f, sb.toString(), binary);
    }

    /* renamed from: a */
    public static long m3185a(Context context) {
        long j = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        if (ULog.DEBUG) {
            Log.i(f27960c, "free size is " + j);
        }
        return j;
    }

    /* renamed from: a */
    private Envelope m3180a(Context context, byte[] bArr) {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int i = -1;
        try {
            if (!TextUtils.isEmpty(imprintProperty)) {
                i = Integer.valueOf(imprintProperty).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.reportCrash(context, e);
        }
        return (i != 0 && (i == 1 || f27968l)) ? Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr) : Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    /* renamed from: a */
    public static String m3179a(String str) {
        return f27967j.containsKey(str) ? f27967j.get(str) : str;
    }

    /* renamed from: a */
    private JSONObject m3186a(int i, JSONObject jSONObject) {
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
    private static JSONObject m3183a(Context context, String str, boolean z) {
        SharedPreferences sharedPreferences;
        JSONObject jSONObject;
        String m3179a;
        String str2;
        int[] resolutionArray;
        String m3179a2;
        String str3;
        String m3179a3;
        String uUIDForZid;
        String str4 = "Android";
        try {
            sharedPreferences = PreferenceWrapper.getDefault(context);
            if (!TextUtils.isEmpty(f27966i)) {
                try {
                    jSONObject = new JSONObject(f27966i);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            } else {
                UMUtils.saveSDKComponent();
                jSONObject = new JSONObject();
                jSONObject.put(m3179a(C6475am.f26214p), DeviceConfig.getAppMD5Signature(context));
                jSONObject.put(m3179a(C6475am.f26215q), DeviceConfig.getAppSHA1Key(context));
                jSONObject.put(m3179a(C6475am.f26216r), DeviceConfig.getAppHashKey(context));
                jSONObject.put(m3179a("app_version"), DeviceConfig.getAppVersionName(context));
                jSONObject.put(m3179a("version_code"), Integer.parseInt(DeviceConfig.getAppVersionCode(context)));
                jSONObject.put(m3179a(C6475am.f26220v), DeviceConfig.getDeviceIdUmengMD5(context));
                jSONObject.put(m3179a(C6475am.f26221w), DeviceConfig.getCPU());
                String mccmnc = DeviceConfig.getMCCMNC(context);
                if (!TextUtils.isEmpty(mccmnc)) {
                    jSONObject.put(m3179a(C6475am.f26107B), mccmnc);
                    f27959b = mccmnc;
                } else {
                    jSONObject.put(m3179a(C6475am.f26107B), "");
                }
                if (FieldManager.allow(C6801b.f28197I)) {
                    String subOSName = DeviceConfig.getSubOSName(context);
                    if (!TextUtils.isEmpty(subOSName)) {
                        jSONObject.put(m3179a(C6475am.f26116K), subOSName);
                    }
                    String subOSVersion = DeviceConfig.getSubOSVersion(context);
                    if (!TextUtils.isEmpty(subOSVersion)) {
                        jSONObject.put(m3179a(C6475am.f26117L), subOSVersion);
                    }
                }
                String deviceType = DeviceConfig.getDeviceType(context);
                if (!TextUtils.isEmpty(deviceType)) {
                    jSONObject.put(m3179a(C6475am.f26167ai), deviceType);
                }
                jSONObject.put(m3179a(C6475am.f26213o), DeviceConfig.getPackageName(context));
                jSONObject.put(m3179a(C6475am.f26219u), str4);
                jSONObject.put(m3179a("device_id"), DeviceConfig.getDeviceId(context));
                jSONObject.put(m3179a("device_model"), Build.MODEL);
                jSONObject.put(m3179a(C6475am.f26110E), Build.BOARD);
                jSONObject.put(m3179a(C6475am.f26111F), Build.BRAND);
                jSONObject.put(m3179a(C6475am.f26112G), Build.TIME);
                jSONObject.put(m3179a(C6475am.f26113H), Build.MANUFACTURER);
                jSONObject.put(m3179a(C6475am.f26114I), Build.ID);
                jSONObject.put(m3179a(C6475am.f26115J), Build.DEVICE);
                jSONObject.put(m3179a(C6475am.f26223y), Build.VERSION.RELEASE);
                jSONObject.put(m3179a(C6475am.f26222x), str4);
                if (DeviceConfig.getResolutionArray(context) != null) {
                    jSONObject.put(m3179a(C6475am.f26224z), resolutionArray[1] + "*" + resolutionArray[0]);
                }
                jSONObject.put(m3179a(C6475am.f26106A), DeviceConfig.getMac(context));
                jSONObject.put(m3179a(C6475am.f26118M), DeviceConfig.getTimeZone(context));
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                jSONObject.put(m3179a(C6475am.f26120O), localeInfo[0]);
                jSONObject.put(m3179a("language"), localeInfo[1]);
                jSONObject.put(m3179a(C6475am.f26121P), DeviceConfig.getNetworkOperatorName(context));
                jSONObject.put(m3179a(C6475am.f26217s), DeviceConfig.getAppName(context));
                String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    m3179a2 = m3179a(C6475am.f26122Q);
                    str3 = NetworkUtil.NETWORK_TYPE_WIFI;
                } else if ("2G/3G".equals(networkAccessMode[0])) {
                    jSONObject.put(m3179a(C6475am.f26122Q), "2G/3G");
                    if (!"".equals(networkAccessMode[1])) {
                        jSONObject.put(m3179a(C6475am.f26123R), networkAccessMode[1]);
                    }
                    if (!DeviceConfig.isHarmony(context)) {
                        m3179a3 = m3179a("others_OS");
                        str4 = "harmony";
                    } else {
                        m3179a3 = m3179a("others_OS");
                    }
                    jSONObject.put(m3179a3, str4);
                    jSONObject.put(m3179a(C6475am.f26125T), DeviceConfig.getNetworkType(context));
                    jSONObject.put(m3179a(C6475am.f26185b), "9.4.7");
                    jSONObject.put(m3179a(C6475am.f26201c), SdkVersion.SDK_TYPE);
                    jSONObject.put(m3179a(C6475am.f26202d), SdkVersion.MINI_VERSION);
                    if (!TextUtils.isEmpty(f27958a)) {
                        jSONObject.put(m3179a(C6475am.f26203e), f27958a);
                    }
                    jSONObject.put(m3179a(C6475am.f26168aj), Build.VERSION.SDK_INT);
                    if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                        jSONObject.put(m3179a(C6475am.f26164af), UMUtils.VALUE_REC_VERSION_NAME);
                    }
                    uUIDForZid = UMUtils.getUUIDForZid(context);
                    if (TextUtils.isEmpty(uUIDForZid)) {
                        UMUtils.setUUIDForZid(context);
                        uUIDForZid = UMUtils.getUUIDForZid(context);
                    }
                    jSONObject.put(m3179a("session_id"), uUIDForZid);
                    f27966i = jSONObject.toString();
                } else {
                    m3179a2 = m3179a(C6475am.f26122Q);
                    str3 = "unknow";
                }
                jSONObject.put(m3179a2, str3);
                if (!"".equals(networkAccessMode[1])) {
                }
                if (!DeviceConfig.isHarmony(context)) {
                }
                jSONObject.put(m3179a3, str4);
                jSONObject.put(m3179a(C6475am.f26125T), DeviceConfig.getNetworkType(context));
                jSONObject.put(m3179a(C6475am.f26185b), "9.4.7");
                jSONObject.put(m3179a(C6475am.f26201c), SdkVersion.SDK_TYPE);
                jSONObject.put(m3179a(C6475am.f26202d), SdkVersion.MINI_VERSION);
                if (!TextUtils.isEmpty(f27958a)) {
                }
                jSONObject.put(m3179a(C6475am.f26168aj), Build.VERSION.SDK_INT);
                if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                }
                uUIDForZid = UMUtils.getUUIDForZid(context);
                if (TextUtils.isEmpty(uUIDForZid)) {
                }
                jSONObject.put(m3179a("session_id"), uUIDForZid);
                f27966i = jSONObject.toString();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
        if (jSONObject == null) {
            return null;
        }
        try {
            jSONObject.put(m3179a(C6475am.f26169ak), UMUtils.getOaidRequiredTime(context));
        } catch (Exception unused2) {
        }
        try {
            jSONObject.put(m3179a(C6475am.f26126U), sharedPreferences.getInt("successful_request", 0));
            jSONObject.put(m3179a(C6475am.f26127V), sharedPreferences.getInt(C6475am.f26127V, 0));
            jSONObject.put(m3179a(C6475am.f26128W), sharedPreferences.getInt("last_request_spent_ms", 0));
            String zid = UMUtils.getZid(context);
            if (!TextUtils.isEmpty(zid)) {
                jSONObject.put(m3179a(C6475am.f26170al), zid);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                jSONObject.put(m3179a(C6475am.f26171am), UMUtils.VALUE_ASMS_VERSION);
            }
        } catch (Exception unused3) {
        }
        jSONObject.put(m3179a("channel"), UMUtils.getChannel(context));
        jSONObject.put(m3179a("appkey"), UMUtils.getAppkey(context));
        try {
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject.put(m3179a(C6475am.f26132a), deviceToken);
            }
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
        }
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(context, C6475am.f26205g, null);
            if (!TextUtils.isEmpty(imprintProperty)) {
                jSONObject.put(m3179a(C6475am.f26205g), imprintProperty);
            }
        } catch (Exception e2) {
            UMCrashManager.reportCrash(context, e2);
        }
        try {
            jSONObject.put(m3179a("wrapper_type"), C6720a.f27955a);
            jSONObject.put(m3179a("wrapper_version"), C6720a.f27956b);
        } catch (Exception unused4) {
        }
        try {
            int targetSdkVersion = UMUtils.getTargetSdkVersion(context);
            boolean checkPermission = UMUtils.checkPermission(context, "android.permission.READ_PHONE_STATE");
            jSONObject.put(m3179a(C6475am.f26153aU), targetSdkVersion);
            if (checkPermission) {
                m3179a = m3179a(C6475am.f26154aV);
                str2 = "yes";
            } else {
                m3179a = m3179a(C6475am.f26154aV);
                str2 = "no";
            }
            jSONObject.put(m3179a, str2);
        } catch (Throwable unused5) {
        }
        try {
            if (m3176b()) {
                jSONObject.put("umTaskId", f27964g);
                jSONObject.put("umCaseId", f27965h);
            }
        } catch (Throwable unused6) {
        }
        if ((C6475am.f26140aH.equals(str) || C6475am.f26180av.equals(str)) && z) {
            try {
                int[] m3175b = m3175b(context);
                jSONObject.put(m3179a(C6475am.f26200bo), String.valueOf(m3175b[0]) + String.valueOf(m3175b[1]) + String.valueOf(m3175b[2]));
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
                jSONObject.put(m3179a(C6475am.f26174ap), jSONObject2);
            }
        } catch (Throwable unused8) {
        }
        try {
            String realTimeDebugKey = AnalyticsConfig.getRealTimeDebugKey();
            if (!TextUtils.isEmpty(realTimeDebugKey)) {
                jSONObject.put(m3179a(C6475am.f26199bn), realTimeDebugKey);
            }
        } catch (Throwable unused9) {
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m3179a(C6475am.f26158aZ), C6678a.f27841e);
            if (!TextUtils.isEmpty(UMUtils.VALUE_ANALYTICS_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26186ba), UMUtils.VALUE_ANALYTICS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_GAME_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26187bb), UMUtils.VALUE_GAME_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_PUSH_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26188bc), UMUtils.VALUE_PUSH_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_SHARE_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26189bd), UMUtils.VALUE_SHARE_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_APM_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26190be), UMUtils.VALUE_APM_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_VERIFY_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26191bf), UMUtils.VALUE_VERIFY_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_SMS_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26192bg), UMUtils.VALUE_SMS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                jSONObject3.put(m3179a(C6475am.f26193bh), UMUtils.VALUE_REC_VERSION_NAME);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_VISUAL_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26194bi), UMUtils.VALUE_VISUAL_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26195bj), UMUtils.VALUE_ASMS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_LINK_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26196bk), UMUtils.VALUE_LINK_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ABTEST_VERSION)) {
                jSONObject3.put(m3179a(C6475am.f26197bl), UMUtils.VALUE_ABTEST_VERSION);
            }
            jSONObject.put(m3179a(C6475am.f26157aY), jSONObject3);
        } catch (Throwable unused10) {
        }
        try {
            String apmFlag = UMUtils.getApmFlag();
            if (!TextUtils.isEmpty(apmFlag)) {
                jSONObject.put(m3179a(C6475am.f26198bm), apmFlag);
            }
        } catch (Throwable unused11) {
        }
        byte[] m3077a = ImprintHandler.getImprintService(context).m3077a();
        if (m3077a != null && m3077a.length > 0) {
            try {
                jSONObject.put(m3179a(C6475am.f26129X), Base64.encodeToString(m3077a, 0));
            } catch (JSONException e3) {
                UMCrashManager.reportCrash(context, e3);
            }
        }
        if (jSONObject.length() > 0) {
            return new JSONObject().put(m3179a("header"), jSONObject);
        }
        return null;
    }

    /* renamed from: a */
    private JSONObject m3178a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null && jSONObject.opt(m3179a("header")) != null && (jSONObject.opt(m3179a("header")) instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt(m3179a("header"));
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && (next instanceof String)) {
                    String str = next;
                    if (jSONObject2.opt(str) != null) {
                        try {
                            jSONObject3.put(str, jSONObject2.opt(str));
                            if (str.equals(m3179a(C6547d.f26512i)) && (jSONObject2.opt(str) instanceof Integer)) {
                                this.f27969k = ((Integer) jSONObject2.opt(str)).intValue();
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
    public static void m3187a() {
        if (f27966i != null) {
            f27966i = null;
            C6740e.m3045a();
        }
    }

    /* renamed from: a */
    public static void m3177a(boolean z) {
        f27968l = z;
    }

    /* renamed from: b */
    private static boolean m3176b() {
        f27964g = UMUtils.getSystemProperty(f27961d, "");
        f27965h = UMUtils.getSystemProperty(f27962e, "");
        return (!TextUtils.isEmpty(f27964g) && !f27963f.equals(f27964g)) && (!TextUtils.isEmpty(f27965h) && !f27963f.equals(f27965h));
    }

    /* renamed from: b */
    private static int[] m3175b(Context context) {
        int[] iArr = new int[3];
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(C6680c.f27866a, 0);
            if (sharedPreferences != null) {
                iArr[0] = sharedPreferences.getInt(C6680c.f27867b, 0);
                iArr[1] = sharedPreferences.getInt(C6680c.f27868c, 0);
                iArr[2] = sharedPreferences.getInt("policyGrantResult", 0);
            }
        } catch (Throwable unused) {
        }
        return iArr;
    }

    /* renamed from: a */
    public JSONObject m3182a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Envelope envelope;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m3179a("header"), new JSONObject());
            try {
                if (m3176b()) {
                    jSONObject.put("umTaskId", f27964g);
                    jSONObject.put("umCaseId", f27965h);
                }
            } catch (Throwable unused) {
            }
            if (jSONObject != null) {
                jSONObject3 = m3178a(jSONObject3, jSONObject);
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
                return m3186a(113, jSONObject3);
            }
            String str3 = null;
            if (jSONObject3 != null) {
                Envelope m3180a = m3180a(context, jSONObject3.toString().getBytes());
                if (m3180a == null) {
                    return m3186a(111, jSONObject3);
                }
                envelope = m3180a;
            } else {
                envelope = null;
            }
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m3186a(114, jSONObject3);
            }
            if (jSONObject3 != null) {
                str3 = jSONObject3.optJSONObject(m3179a("header")).optString(m3179a("app_version"));
            }
            int m3184a = m3184a(context, envelope, "z==1.2.0", str3, str);
            if (m3184a != 0) {
                return m3186a(m3184a, jSONObject3);
            }
            if (ULog.DEBUG) {
                Log.i(f27960c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
            }
            return jSONObject3;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            return m3186a(110, new JSONObject());
        }
    }

    /* renamed from: a */
    public JSONObject m3181a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str4;
        boolean z;
        String str5;
        Envelope envelope;
        JSONObject optJSONObject;
        if (ULog.DEBUG && jSONObject != null && jSONObject2 != null) {
            Log.i(f27960c, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(f27960c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context == null || jSONObject2 == null) {
            return m3186a(110, (JSONObject) null);
        }
        try {
            if (!jSONObject2.has("analytics") || (optJSONObject = jSONObject2.optJSONObject("analytics")) == null || !optJSONObject.has(C6547d.f26517n)) {
                str4 = str2;
                z = false;
            } else {
                str4 = str2;
                z = true;
            }
            JSONObject m3183a = m3183a(context, str4, z);
            if (m3183a != null && jSONObject != null) {
                m3183a = m3178a(m3183a, jSONObject);
            }
            JSONObject jSONObject5 = m3183a;
            if (jSONObject5 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null && (next instanceof String)) {
                        String str6 = next;
                        if (jSONObject2.opt(str6) != null) {
                            try {
                                jSONObject5.put(m3179a(str6), jSONObject2.opt(str6));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            String str7 = "1.0.0";
            if (TextUtils.isEmpty(str2)) {
                str4 = C6475am.f26139aG;
            }
            if (!TextUtils.isEmpty(str3)) {
                str7 = str3;
            }
            if (jSONObject5 != null) {
                String str8 = str4 + "==" + str7 + "&=";
                if (TextUtils.isEmpty(str8)) {
                    return m3186a(101, jSONObject5);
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
                    C6740e m3043a = C6740e.m3043a(context);
                    if (m3043a != null) {
                        m3043a.m3040b();
                        String encodeToString = Base64.encodeToString(new C6504be().m3833a(m3043a.m3038c()), 0);
                        if (!TextUtils.isEmpty(encodeToString)) {
                            JSONObject jSONObject6 = jSONObject5.getJSONObject(m3179a("header"));
                            jSONObject6.put(m3179a(C6475am.f26130Y), encodeToString);
                            jSONObject5.put(m3179a("header"), jSONObject6);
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
                return m3186a(113, jSONObject5);
            }
            if (jSONObject5 != null) {
                Envelope m3180a = m3180a(context, jSONObject5.toString().getBytes());
                if (m3180a == null) {
                    return m3186a(111, jSONObject5);
                }
                envelope = m3180a;
            } else {
                envelope = null;
            }
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m3186a(114, jSONObject5);
            }
            int m3184a = m3184a(context, envelope, str5, jSONObject5 != null ? jSONObject5.optJSONObject(m3179a("header")).optString(m3179a("app_version")) : null, str);
            if (m3184a != 0) {
                return m3186a(m3184a, jSONObject5);
            }
            if (ULog.DEBUG) {
                Log.i(f27960c, "constructHeader size is " + jSONObject5.toString().getBytes().length);
            }
            if (!str5.startsWith(C6475am.f26136aD) && !str5.startsWith(C6475am.f26135aC) && !str5.startsWith(C6475am.f26140aH) && !str5.startsWith(C6475am.f26180av) && !C6708b.m3236a()) {
                new C6708b(context);
                C6708b.m3232b();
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
                    return m3186a(110, jSONObject3);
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
                    return m3186a(110, jSONObject3);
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
            return m3186a(110, jSONObject3);
        }
    }
}
