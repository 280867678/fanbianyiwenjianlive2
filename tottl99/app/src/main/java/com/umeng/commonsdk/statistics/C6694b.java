package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6477be;
import com.umeng.analytics.pro.C6520d;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.C6651a;
import com.umeng.commonsdk.internal.C6653c;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C6680a;
import com.umeng.commonsdk.stateless.C6681b;
import com.umeng.commonsdk.stateless.C6686d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C6713e;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C6774b;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.statistics.b */
/* loaded from: classes.dex */
public class C6694b {

    /* renamed from: a */
    public static String f25109a = null;

    /* renamed from: b */
    public static String f25110b = "";

    /* renamed from: c */
    private static final String f25111c = "EnvelopeManager";

    /* renamed from: d */
    private static final String f25112d = "debug.umeng.umTaskId";

    /* renamed from: e */
    private static final String f25113e = "debug.umeng.umCaseId";

    /* renamed from: f */
    private static final String f25114f = "empty";

    /* renamed from: g */
    private static String f25115g = "";

    /* renamed from: h */
    private static String f25116h = "";

    /* renamed from: i */
    private static String f25117i;

    /* renamed from: j */
    private static Map<String, String> f25118j;

    /* renamed from: l */
    private static boolean f25119l;

    /* renamed from: k */
    private int f25120k = 0;

    static {
        HashMap hashMap = new HashMap();
        f25118j = hashMap;
        hashMap.put("header", "#h");
        f25118j.put(C6448am.f24058u, "#sdt");
        f25118j.put(C6448am.f23961Q, "#ac");
        f25118j.put("device_model", "#dm");
        f25118j.put(C6448am.f24044g, "#umid");
        f25118j.put(C6448am.f24061x, C6448am.f24061x);
        f25118j.put("language", "#lang");
        f25118j.put(C6448am.f24006ai, "#dt");
        f25118j.put(C6448am.f24063z, "#rl");
        f25118j.put(C6448am.f23952H, "#dmf");
        f25118j.put(C6448am.f23954J, "#dn");
        f25118j.put("platform_version", "#pv");
        f25118j.put("font_size_setting", "#fss");
        f25118j.put(C6448am.f24062y, "#ov");
        f25118j.put(C6448am.f23953I, "#did");
        f25118j.put("platform_sdk_version", "#psv");
        f25118j.put(C6448am.f23950F, "#db");
        f25118j.put("appkey", "#ak");
        f25118j.put(C6448am.f23969Y, "#itr");
        f25118j.put("id_type", "#it");
        f25118j.put("uuid", "#ud");
        f25118j.put("device_id", "#dd");
        f25118j.put(C6448am.f23968X, "#imp");
        f25118j.put("sdk_version", "#sv");
        f25118j.put("st", "#st");
        f25118j.put("analytics", "#a");
        f25118j.put(C6448am.f24052o, "#pkg");
        f25118j.put(C6448am.f24053p, "#sig");
        f25118j.put(C6448am.f24054q, "#sis1");
        f25118j.put(C6448am.f24055r, "#sis");
        f25118j.put("app_version", "#av");
        f25118j.put("version_code", "#vc");
        f25118j.put(C6448am.f24059v, "#imd");
        f25118j.put(C6448am.f23946B, "#mnc");
        f25118j.put(C6448am.f23949E, "#boa");
        f25118j.put(C6448am.f23951G, "#mant");
        f25118j.put(C6448am.f23957M, "#tz");
        f25118j.put(C6448am.f23959O, "#ct");
        f25118j.put(C6448am.f23960P, "#car");
        f25118j.put(C6448am.f24056s, "#disn");
        f25118j.put(C6448am.f23964T, "#nt");
        f25118j.put(C6448am.f24024b, "#cv");
        f25118j.put(C6448am.f24041d, "#mv");
        f25118j.put(C6448am.f24040c, "#cot");
        f25118j.put(C6448am.f24042e, "#mod");
        f25118j.put(C6448am.f24007aj, "#al");
        f25118j.put("session_id", "#sid");
        f25118j.put(C6448am.f23963S, "#ip");
        f25118j.put(C6448am.f23965U, "#sre");
        f25118j.put(C6448am.f23966V, "#fre");
        f25118j.put(C6448am.f23967W, "#ret");
        f25118j.put("channel", "#chn");
        f25118j.put("wrapper_type", "#wt");
        f25118j.put("wrapper_version", "#wv");
        f25118j.put(C6448am.f23992aU, "#tsv");
        f25118j.put(C6448am.f23993aV, "#rps");
        f25118j.put(C6448am.f23996aY, "#mov");
        f25118j.put(C6520d.f24351i, "#vt");
        f25118j.put("secret", "#sec");
        f25118j.put(C6520d.f24325ah, "#prv");
        f25118j.put(C6520d.f24354l, "#$prv");
        f25118j.put(C6520d.f24355m, "#uda");
        f25118j.put(C6448am.f23971a, "#tok");
        f25118j.put(C6448am.f23984aM, "#iv");
        f25118j.put(C6448am.f23962R, "#ast");
        f25118j.put("backstate", "#bst");
        f25118j.put("zdata_ver", "#zv");
        f25118j.put("zdata_req_ts", "#zrt");
        f25118j.put("app_b_v", "#bv");
        f25118j.put("zdata", "#zta");
        f25118j.put(C6448am.f24013ap, "#mt");
        f25118j.put(C6448am.f24010am, "#zsv");
        f25118j.put("others_OS", "#oos");
    }

    /* renamed from: a */
    private int m29079a(Context context, Envelope envelope, String str, String str2, String str3) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        String m29067b = C6686d.m29067b(str3);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&&");
        sb.append(str2);
        sb.append("_");
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append(m29067b);
        sb.append(".log");
        byte[] binary = envelope.toBinary();
        return (str.startsWith(C6448am.f23975aD) || str.startsWith(C6448am.f23974aC) || str.startsWith(C6448am.f24019av) || str.startsWith(C6448am.f23979aH)) ? UMFrUtils.saveEnvelopeFile(context, sb.toString(), binary) : C6686d.m29056a(context, C6680a.f25079f, sb.toString(), binary);
    }

    /* renamed from: a */
    public static long m29080a(Context context) {
        long j = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        if (ULog.DEBUG) {
            Log.i(f25111c, "free size is " + j);
        }
        return j;
    }

    /* renamed from: a */
    private Envelope m29081a(Context context, byte[] bArr) {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int i = -1;
        try {
            if (!TextUtils.isEmpty(imprintProperty)) {
                i = Integer.valueOf(imprintProperty).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.reportCrash(context, e);
        }
        return (i != 0 && (i == 1 || f25119l)) ? Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr) : Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    /* renamed from: a */
    public static String m29082a(String str) {
        return f25118j.containsKey(str) ? f25118j.get(str) : str;
    }

    /* renamed from: a */
    private JSONObject m29083a(int i, JSONObject jSONObject) {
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
    private static JSONObject m29084a(Context context, String str, boolean z) {
        SharedPreferences sharedPreferences;
        JSONObject jSONObject;
        String m29082a;
        String str2;
        int[] resolutionArray;
        String m29082a2;
        String str3;
        String m29082a3;
        String uUIDForZid;
        String str4 = "Android";
        try {
            sharedPreferences = PreferenceWrapper.getDefault(context);
            if (!TextUtils.isEmpty(f25117i)) {
                try {
                    jSONObject = new JSONObject(f25117i);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            } else {
                UMUtils.saveSDKComponent();
                jSONObject = new JSONObject();
                jSONObject.put(m29082a(C6448am.f24053p), DeviceConfig.getAppMD5Signature(context));
                jSONObject.put(m29082a(C6448am.f24054q), DeviceConfig.getAppSHA1Key(context));
                jSONObject.put(m29082a(C6448am.f24055r), DeviceConfig.getAppHashKey(context));
                jSONObject.put(m29082a("app_version"), DeviceConfig.getAppVersionName(context));
                jSONObject.put(m29082a("version_code"), Integer.parseInt(DeviceConfig.getAppVersionCode(context)));
                jSONObject.put(m29082a(C6448am.f24059v), DeviceConfig.getDeviceIdUmengMD5(context));
                jSONObject.put(m29082a(C6448am.f24060w), DeviceConfig.getCPU());
                String mccmnc = DeviceConfig.getMCCMNC(context);
                if (!TextUtils.isEmpty(mccmnc)) {
                    jSONObject.put(m29082a(C6448am.f23946B), mccmnc);
                    f25110b = mccmnc;
                } else {
                    jSONObject.put(m29082a(C6448am.f23946B), "");
                }
                if (FieldManager.allow(C6774b.f25348I)) {
                    String subOSName = DeviceConfig.getSubOSName(context);
                    if (!TextUtils.isEmpty(subOSName)) {
                        jSONObject.put(m29082a(C6448am.f23955K), subOSName);
                    }
                    String subOSVersion = DeviceConfig.getSubOSVersion(context);
                    if (!TextUtils.isEmpty(subOSVersion)) {
                        jSONObject.put(m29082a(C6448am.f23956L), subOSVersion);
                    }
                }
                String deviceType = DeviceConfig.getDeviceType(context);
                if (!TextUtils.isEmpty(deviceType)) {
                    jSONObject.put(m29082a(C6448am.f24006ai), deviceType);
                }
                jSONObject.put(m29082a(C6448am.f24052o), DeviceConfig.getPackageName(context));
                jSONObject.put(m29082a(C6448am.f24058u), str4);
                jSONObject.put(m29082a("device_id"), DeviceConfig.getDeviceId(context));
                jSONObject.put(m29082a("device_model"), Build.MODEL);
                jSONObject.put(m29082a(C6448am.f23949E), Build.BOARD);
                jSONObject.put(m29082a(C6448am.f23950F), Build.BRAND);
                jSONObject.put(m29082a(C6448am.f23951G), Build.TIME);
                jSONObject.put(m29082a(C6448am.f23952H), Build.MANUFACTURER);
                jSONObject.put(m29082a(C6448am.f23953I), Build.ID);
                jSONObject.put(m29082a(C6448am.f23954J), Build.DEVICE);
                jSONObject.put(m29082a(C6448am.f24062y), Build.VERSION.RELEASE);
                jSONObject.put(m29082a(C6448am.f24061x), str4);
                if (DeviceConfig.getResolutionArray(context) != null) {
                    jSONObject.put(m29082a(C6448am.f24063z), resolutionArray[1] + "*" + resolutionArray[0]);
                }
                jSONObject.put(m29082a(C6448am.f23945A), DeviceConfig.getMac(context));
                jSONObject.put(m29082a(C6448am.f23957M), DeviceConfig.getTimeZone(context));
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                jSONObject.put(m29082a(C6448am.f23959O), localeInfo[0]);
                jSONObject.put(m29082a("language"), localeInfo[1]);
                jSONObject.put(m29082a(C6448am.f23960P), DeviceConfig.getNetworkOperatorName(context));
                jSONObject.put(m29082a(C6448am.f24056s), DeviceConfig.getAppName(context));
                String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    m29082a2 = m29082a(C6448am.f23961Q);
                    str3 = NetworkUtil.NETWORK_TYPE_WIFI;
                } else if ("2G/3G".equals(networkAccessMode[0])) {
                    jSONObject.put(m29082a(C6448am.f23961Q), "2G/3G");
                    if (!"".equals(networkAccessMode[1])) {
                        jSONObject.put(m29082a(C6448am.f23962R), networkAccessMode[1]);
                    }
                    if (!DeviceConfig.isHarmony(context)) {
                        m29082a3 = m29082a("others_OS");
                        str4 = "harmony";
                    } else {
                        m29082a3 = m29082a("others_OS");
                    }
                    jSONObject.put(m29082a3, str4);
                    jSONObject.put(m29082a(C6448am.f23964T), DeviceConfig.getNetworkType(context));
                    jSONObject.put(m29082a(C6448am.f24024b), "9.4.7");
                    jSONObject.put(m29082a(C6448am.f24040c), SdkVersion.SDK_TYPE);
                    jSONObject.put(m29082a(C6448am.f24041d), SdkVersion.MINI_VERSION);
                    if (!TextUtils.isEmpty(f25109a)) {
                        jSONObject.put(m29082a(C6448am.f24042e), f25109a);
                    }
                    jSONObject.put(m29082a(C6448am.f24007aj), Build.VERSION.SDK_INT);
                    if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                        jSONObject.put(m29082a(C6448am.f24003af), UMUtils.VALUE_REC_VERSION_NAME);
                    }
                    uUIDForZid = UMUtils.getUUIDForZid(context);
                    if (TextUtils.isEmpty(uUIDForZid)) {
                        UMUtils.setUUIDForZid(context);
                        uUIDForZid = UMUtils.getUUIDForZid(context);
                    }
                    jSONObject.put(m29082a("session_id"), uUIDForZid);
                    f25117i = jSONObject.toString();
                } else {
                    m29082a2 = m29082a(C6448am.f23961Q);
                    str3 = "unknow";
                }
                jSONObject.put(m29082a2, str3);
                if (!"".equals(networkAccessMode[1])) {
                }
                if (!DeviceConfig.isHarmony(context)) {
                }
                jSONObject.put(m29082a3, str4);
                jSONObject.put(m29082a(C6448am.f23964T), DeviceConfig.getNetworkType(context));
                jSONObject.put(m29082a(C6448am.f24024b), "9.4.7");
                jSONObject.put(m29082a(C6448am.f24040c), SdkVersion.SDK_TYPE);
                jSONObject.put(m29082a(C6448am.f24041d), SdkVersion.MINI_VERSION);
                if (!TextUtils.isEmpty(f25109a)) {
                }
                jSONObject.put(m29082a(C6448am.f24007aj), Build.VERSION.SDK_INT);
                if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                }
                uUIDForZid = UMUtils.getUUIDForZid(context);
                if (TextUtils.isEmpty(uUIDForZid)) {
                }
                jSONObject.put(m29082a("session_id"), uUIDForZid);
                f25117i = jSONObject.toString();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
        if (jSONObject == null) {
            return null;
        }
        try {
            jSONObject.put(m29082a(C6448am.f24008ak), UMUtils.getOaidRequiredTime(context));
        } catch (Exception unused2) {
        }
        try {
            jSONObject.put(m29082a(C6448am.f23965U), sharedPreferences.getInt("successful_request", 0));
            jSONObject.put(m29082a(C6448am.f23966V), sharedPreferences.getInt(C6448am.f23966V, 0));
            jSONObject.put(m29082a(C6448am.f23967W), sharedPreferences.getInt("last_request_spent_ms", 0));
            String zid = UMUtils.getZid(context);
            if (!TextUtils.isEmpty(zid)) {
                jSONObject.put(m29082a(C6448am.f24009al), zid);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                jSONObject.put(m29082a(C6448am.f24010am), UMUtils.VALUE_ASMS_VERSION);
            }
        } catch (Exception unused3) {
        }
        jSONObject.put(m29082a("channel"), UMUtils.getChannel(context));
        jSONObject.put(m29082a("appkey"), UMUtils.getAppkey(context));
        try {
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject.put(m29082a(C6448am.f23971a), deviceToken);
            }
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
        }
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(context, C6448am.f24044g, null);
            if (!TextUtils.isEmpty(imprintProperty)) {
                jSONObject.put(m29082a(C6448am.f24044g), imprintProperty);
            }
        } catch (Exception e2) {
            UMCrashManager.reportCrash(context, e2);
        }
        try {
            jSONObject.put(m29082a("wrapper_type"), C6693a.f25106a);
            jSONObject.put(m29082a("wrapper_version"), C6693a.f25107b);
        } catch (Exception unused4) {
        }
        try {
            int targetSdkVersion = UMUtils.getTargetSdkVersion(context);
            boolean checkPermission = UMUtils.checkPermission(context, "android.permission.READ_PHONE_STATE");
            jSONObject.put(m29082a(C6448am.f23992aU), targetSdkVersion);
            if (checkPermission) {
                m29082a = m29082a(C6448am.f23993aV);
                str2 = "yes";
            } else {
                m29082a = m29082a(C6448am.f23993aV);
                str2 = "no";
            }
            jSONObject.put(m29082a, str2);
        } catch (Throwable unused5) {
        }
        try {
            if (m29088b()) {
                jSONObject.put("umTaskId", f25115g);
                jSONObject.put("umCaseId", f25116h);
            }
        } catch (Throwable unused6) {
        }
        if ((C6448am.f23979aH.equals(str) || C6448am.f24019av.equals(str)) && z) {
            try {
                int[] m29089b = m29089b(context);
                jSONObject.put(m29082a(C6448am.f24039bo), String.valueOf(m29089b[0]) + String.valueOf(m29089b[1]) + String.valueOf(m29089b[2]));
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
                jSONObject.put(m29082a(C6448am.f24013ap), jSONObject2);
            }
        } catch (Throwable unused8) {
        }
        try {
            String realTimeDebugKey = AnalyticsConfig.getRealTimeDebugKey();
            if (!TextUtils.isEmpty(realTimeDebugKey)) {
                jSONObject.put(m29082a(C6448am.f24038bn), realTimeDebugKey);
            }
        } catch (Throwable unused9) {
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m29082a(C6448am.f23997aZ), C6651a.f24992e);
            if (!TextUtils.isEmpty(UMUtils.VALUE_ANALYTICS_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24025ba), UMUtils.VALUE_ANALYTICS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_GAME_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24026bb), UMUtils.VALUE_GAME_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_PUSH_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24027bc), UMUtils.VALUE_PUSH_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_SHARE_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24028bd), UMUtils.VALUE_SHARE_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_APM_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24029be), UMUtils.VALUE_APM_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_VERIFY_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24030bf), UMUtils.VALUE_VERIFY_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_SMS_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24031bg), UMUtils.VALUE_SMS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                jSONObject3.put(m29082a(C6448am.f24032bh), UMUtils.VALUE_REC_VERSION_NAME);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_VISUAL_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24033bi), UMUtils.VALUE_VISUAL_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24034bj), UMUtils.VALUE_ASMS_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_LINK_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24035bk), UMUtils.VALUE_LINK_VERSION);
            }
            if (!TextUtils.isEmpty(UMUtils.VALUE_ABTEST_VERSION)) {
                jSONObject3.put(m29082a(C6448am.f24036bl), UMUtils.VALUE_ABTEST_VERSION);
            }
            jSONObject.put(m29082a(C6448am.f23996aY), jSONObject3);
        } catch (Throwable unused10) {
        }
        try {
            String apmFlag = UMUtils.getApmFlag();
            if (!TextUtils.isEmpty(apmFlag)) {
                jSONObject.put(m29082a(C6448am.f24037bm), apmFlag);
            }
        } catch (Throwable unused11) {
        }
        byte[] mo24037a = ImprintHandler.getImprintService(context).mo24037a();
        if (mo24037a != null && mo24037a.length > 0) {
            try {
                jSONObject.put(m29082a(C6448am.f23968X), Base64.encodeToString(mo24037a, 0));
            } catch (JSONException e3) {
                UMCrashManager.reportCrash(context, e3);
            }
        }
        if (jSONObject.length() > 0) {
            return new JSONObject().put(m29082a("header"), jSONObject);
        }
        return null;
    }

    /* renamed from: a */
    private JSONObject m29085a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null && jSONObject.opt(m29082a("header")) != null && (jSONObject.opt(m29082a("header")) instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt(m29082a("header"));
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && (next instanceof String)) {
                    String str = next;
                    if (jSONObject2.opt(str) != null) {
                        try {
                            jSONObject3.put(str, jSONObject2.opt(str));
                            if (str.equals(m29082a(C6520d.f24351i)) && (jSONObject2.opt(str) instanceof Integer)) {
                                this.f25120k = ((Integer) jSONObject2.opt(str)).intValue();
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
    public static void m29086a() {
        if (f25117i != null) {
            f25117i = null;
            C6713e.m29226a();
        }
    }

    /* renamed from: a */
    public static void m29087a(boolean z) {
        f25119l = z;
    }

    /* renamed from: b */
    private static boolean m29088b() {
        f25115g = UMUtils.getSystemProperty(f25112d, "");
        f25116h = UMUtils.getSystemProperty(f25113e, "");
        return (!TextUtils.isEmpty(f25115g) && !f25114f.equals(f25115g)) && (!TextUtils.isEmpty(f25116h) && !f25114f.equals(f25116h));
    }

    /* renamed from: b */
    private static int[] m29089b(Context context) {
        int[] iArr = new int[3];
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(C6653c.f25017a, 0);
            if (sharedPreferences != null) {
                iArr[0] = sharedPreferences.getInt(C6653c.f25018b, 0);
                iArr[1] = sharedPreferences.getInt(C6653c.f25019c, 0);
                iArr[2] = sharedPreferences.getInt("policyGrantResult", 0);
            }
        } catch (Throwable unused) {
        }
        return iArr;
    }

    /* renamed from: a */
    public JSONObject mo23987a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Envelope envelope;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m29082a("header"), new JSONObject());
            try {
                if (m29088b()) {
                    jSONObject.put("umTaskId", f25115g);
                    jSONObject.put("umCaseId", f25116h);
                }
            } catch (Throwable unused) {
            }
            if (jSONObject != null) {
                jSONObject3 = m29085a(jSONObject3, jSONObject);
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
                return m29083a(113, jSONObject3);
            }
            String str3 = null;
            if (jSONObject3 != null) {
                Envelope m29081a = m29081a(context, jSONObject3.toString().getBytes());
                if (m29081a == null) {
                    return m29083a(111, jSONObject3);
                }
                envelope = m29081a;
            } else {
                envelope = null;
            }
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m29083a(114, jSONObject3);
            }
            if (jSONObject3 != null) {
                str3 = jSONObject3.optJSONObject(m29082a("header")).optString(m29082a("app_version"));
            }
            int m29079a = m29079a(context, envelope, "z==1.2.0", str3, str);
            if (m29079a != 0) {
                return m29083a(m29079a, jSONObject3);
            }
            if (ULog.DEBUG) {
                Log.i(f25111c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
            }
            return jSONObject3;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            return m29083a(110, new JSONObject());
        }
    }

    /* renamed from: a */
    public JSONObject mo23988a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str4;
        boolean z;
        String str5;
        Envelope envelope;
        JSONObject optJSONObject;
        if (ULog.DEBUG && jSONObject != null && jSONObject2 != null) {
            Log.i(f25111c, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(f25111c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context == null || jSONObject2 == null) {
            return m29083a(110, (JSONObject) null);
        }
        try {
            if (!jSONObject2.has("analytics") || (optJSONObject = jSONObject2.optJSONObject("analytics")) == null || !optJSONObject.has(C6520d.f24356n)) {
                str4 = str2;
                z = false;
            } else {
                str4 = str2;
                z = true;
            }
            JSONObject m29084a = m29084a(context, str4, z);
            if (m29084a != null && jSONObject != null) {
                m29084a = m29085a(m29084a, jSONObject);
            }
            JSONObject jSONObject5 = m29084a;
            if (jSONObject5 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null && (next instanceof String)) {
                        String str6 = next;
                        if (jSONObject2.opt(str6) != null) {
                            try {
                                jSONObject5.put(m29082a(str6), jSONObject2.opt(str6));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            String str7 = "1.0.0";
            if (TextUtils.isEmpty(str2)) {
                str4 = C6448am.f23978aG;
            }
            if (!TextUtils.isEmpty(str3)) {
                str7 = str3;
            }
            if (jSONObject5 != null) {
                String str8 = str4 + "==" + str7 + "&=";
                if (TextUtils.isEmpty(str8)) {
                    return m29083a(101, jSONObject5);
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
                    C6713e m29225a = C6713e.m29225a(context);
                    if (m29225a != null) {
                        m29225a.mo24060b();
                        String encodeToString = Base64.encodeToString(new C6477be().mo23648a(m29225a.mo24061c()), 0);
                        if (!TextUtils.isEmpty(encodeToString)) {
                            JSONObject jSONObject6 = jSONObject5.getJSONObject(m29082a("header"));
                            jSONObject6.put(m29082a(C6448am.f23969Y), encodeToString);
                            jSONObject5.put(m29082a("header"), jSONObject6);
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
                return m29083a(113, jSONObject5);
            }
            if (jSONObject5 != null) {
                Envelope m29081a = m29081a(context, jSONObject5.toString().getBytes());
                if (m29081a == null) {
                    return m29083a(111, jSONObject5);
                }
                envelope = m29081a;
            } else {
                envelope = null;
            }
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m29083a(114, jSONObject5);
            }
            int m29079a = m29079a(context, envelope, str5, jSONObject5 != null ? jSONObject5.optJSONObject(m29082a("header")).optString(m29082a("app_version")) : null, str);
            if (m29079a != 0) {
                return m29083a(m29079a, jSONObject5);
            }
            if (ULog.DEBUG) {
                Log.i(f25111c, "constructHeader size is " + jSONObject5.toString().getBytes().length);
            }
            if (!str5.startsWith(C6448am.f23975aD) && !str5.startsWith(C6448am.f23974aC) && !str5.startsWith(C6448am.f23979aH) && !str5.startsWith(C6448am.f24019av) && !C6681b.m29032a()) {
                new C6681b(context);
                C6681b.m29034b();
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
                    return m29083a(110, jSONObject3);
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
                    return m29083a(110, jSONObject3);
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
            return m29083a(110, jSONObject3);
        }
    }
}
