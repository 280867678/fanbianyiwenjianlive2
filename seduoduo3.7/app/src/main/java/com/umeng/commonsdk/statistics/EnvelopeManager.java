package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.alipay.android.phone.mrpc.core.C2501ad;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.IdTracker;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.statistics.b */
/* loaded from: classes2.dex */
public class EnvelopeManager {

    /* renamed from: a */
    public static String f34735a = null;

    /* renamed from: b */
    public static String f34736b = null;

    /* renamed from: c */
    public static String f34737c = "";

    /* renamed from: d */
    public static boolean f34738d;

    /* renamed from: e */
    public int f34739e = 0;

    /* renamed from: a */
    public static long m6709a(Context context) {
        long j = DataHelper.f34756c - DataHelper.f34755b;
        JSONObject b = m6704b(context);
        if (!(b == null || b.toString() == null || b.toString().getBytes() == null)) {
            long length = b.toString().getBytes().length;
            if (ULog.f34781a) {
                Log.i("EnvelopeManager", "headerLen size is " + length);
            }
            j -= length;
        }
        if (ULog.f34781a) {
            Log.i("EnvelopeManager", "free size is " + j);
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x022e A[Catch: Exception -> 0x0234, Throwable -> 0x0287, TRY_LEAVE, TryCatch #6 {Exception -> 0x0234, blocks: (B:53:0x0204, B:60:0x0228, B:62:0x022e), top: B:101:0x0204, outer: #7 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject m6704b(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.EnvelopeManager.m6704b(android.content.Context):org.json.JSONObject");
    }

    /* renamed from: a */
    public final JSONObject m6710a(int i, JSONObject jSONObject) {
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

    /* renamed from: a */
    public JSONObject m6707a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str;
        String str2;
        Envelope envelope;
        String str3;
        String str4;
        if (!(!ULog.f34781a || jSONObject == null || jSONObject2 == null)) {
            Log.i("EnvelopeManager", "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i("EnvelopeManager", "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context == null || jSONObject2 == null) {
            return m6710a(110, (JSONObject) null);
        }
        try {
            JSONObject b = m6704b(context);
            if (!(b == null || jSONObject == null)) {
                m6705a(b, jSONObject);
            }
            if (!(b == null || jSONObject2 == null)) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!(next == null || !(next instanceof String) || (str4 = next) == null || jSONObject2.opt(str4) == null)) {
                        try {
                            b.put(str4, jSONObject2.opt(str4));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (b != null) {
                StringBuilder sb = new StringBuilder();
                if (b.length() > 0) {
                    if (b.has("push")) {
                        String optString = b.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).optString("p_sdk_v");
                        if (!TextUtils.isEmpty("p") && !TextUtils.isEmpty(optString)) {
                            sb.append("p");
                            sb.append("==");
                            sb.append(optString);
                            sb.append("&=");
                        }
                    }
                    if (b.has("share")) {
                        String optString2 = b.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).optString("s_sdk_v");
                        if (!TextUtils.isEmpty("s") && !TextUtils.isEmpty(optString2)) {
                            sb.append("s");
                            sb.append("==");
                            sb.append(optString2);
                            sb.append("&=");
                        }
                    }
                    if (b.has("analytics")) {
                        if (b.has("dplus")) {
                            str3 = C2501ad.f8627a;
                        } else {
                            str3 = "a";
                            if (b.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).has("st")) {
                                str3 = "t";
                            }
                        }
                        String optString3 = b.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).optString("sdk_version");
                        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(optString3)) {
                            sb.append(str3);
                            sb.append("==");
                            sb.append(optString3);
                            sb.append("&=");
                        }
                    }
                    if (b.has("dplus")) {
                        String optString4 = b.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).optString("sdk_version");
                        if (b.has("analytics")) {
                            if (!sb.toString().contains(C2501ad.f8627a) && !TextUtils.isEmpty(C2501ad.f8627a) && !TextUtils.isEmpty(optString4)) {
                                sb.append(C2501ad.f8627a);
                                sb.append("==");
                                sb.append(optString4);
                                sb.append("&=");
                            }
                        } else if (!TextUtils.isEmpty("d") && !TextUtils.isEmpty(optString4)) {
                            sb.append("d");
                            sb.append("==");
                            sb.append(optString4);
                            sb.append("&=");
                        }
                    }
                    if (b.has("inner")) {
                        String optString5 = b.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).optString("i_sdk_v");
                        if (!TextUtils.isEmpty("i") && !TextUtils.isEmpty(optString5)) {
                            sb.append("i");
                            sb.append("==");
                            sb.append(optString5);
                            sb.append("&=");
                        }
                    }
                }
                str2 = sb.toString();
                if (TextUtils.isEmpty(str2)) {
                    return m6710a(101, b);
                }
                if (str2.endsWith("&=")) {
                    str2 = str2.substring(0, str2.length() - 2);
                }
            } else {
                str2 = null;
            }
            if (b != null) {
                try {
                    IdTracker a = IdTracker.m6545a(context);
                    if (a != null) {
                        a.m6546a();
                        String encodeToString = Base64.encodeToString(new TSerializer().m6814a(a.m6542b()), 0);
                        if (!TextUtils.isEmpty(encodeToString)) {
                            JSONObject jSONObject5 = b.getJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                            jSONObject5.put("id_tracking", encodeToString);
                            b.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, jSONObject5);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            if (b == null || !DataHelper.m6699a(b.toString().getBytes().length, DataHelper.f34756c)) {
                if (b != null) {
                    envelope = m6706a(context, b.toString().getBytes());
                    if (envelope == null) {
                        return m6710a(111, b);
                    }
                } else {
                    envelope = null;
                }
                if (envelope != null && DataHelper.m6699a(envelope.m6577e().length, DataHelper.f34757d)) {
                    return m6710a(114, b);
                }
                int a2 = m6708a(context, envelope, str2, b != null ? b.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).optString("app_version") : null);
                if (a2 != 0) {
                    return m6710a(a2, b);
                }
                if (ULog.f34781a) {
                    Log.i("EnvelopeManager", "constructHeader size is " + b.toString().getBytes().length);
                }
                return b;
            }
            SharedPreferences a3 = PreferenceWrapper.m6519a(context);
            if (a3 != null) {
                a3.edit().putInt("serial", a3.getInt("serial", 1) + 1).commit();
            }
            return m6710a(113, b);
        } catch (Throwable th) {
            UMCrashManager.m7016a(context, th);
            if (jSONObject != null) {
                try {
                    jSONObject3 = new JSONObject();
                    try {
                        try {
                            jSONObject3.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, jSONObject);
                        } catch (Exception e) {
                            e = e;
                            UMCrashManager.m7016a(context, e);
                            return m6710a(110, jSONObject3);
                        }
                    } catch (JSONException unused3) {
                    }
                    jSONObject4 = jSONObject2;
                } catch (Exception e2) {
                    e = e2;
                    jSONObject3 = null;
                    UMCrashManager.m7016a(context, e);
                    return m6710a(110, jSONObject3);
                }
            } else {
                jSONObject4 = jSONObject2;
                jSONObject3 = null;
            }
            if (jSONObject4 != null) {
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                if (jSONObject4 != null) {
                    Iterator<String> keys2 = jSONObject2.keys();
                    while (keys2.hasNext()) {
                        String next2 = keys2.next();
                        if (!(next2 == null || !(next2 instanceof String) || (str = next2) == null || jSONObject4.opt(str) == null)) {
                            try {
                                jSONObject3.put(str, jSONObject4.opt(str));
                            } catch (Exception unused4) {
                            }
                        }
                    }
                }
            }
            return m6710a(110, jSONObject3);
        }
    }

    /* renamed from: a */
    public final JSONObject m6705a(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        if (!(jSONObject == null || jSONObject2 == null || jSONObject.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER) == null || !(jSONObject.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER) instanceof JSONObject))) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!(next == null || !(next instanceof String) || (str = next) == null || jSONObject2.opt(str) == null)) {
                    try {
                        jSONObject3.put(str, jSONObject2.opt(str));
                        if (str.equals("vertical_type") && (jSONObject2.opt(str) instanceof Integer)) {
                            this.f34739e = ((Integer) jSONObject2.opt(str)).intValue();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public final Envelope m6706a(Context context, byte[] bArr) {
        String a = UMEnvelopeBuild.m7100a(context, "codex", (String) null);
        int i = -1;
        try {
            if (!TextUtils.isEmpty(a)) {
                i = Integer.valueOf(a).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.m7016a(context, e);
        }
        if (i == 0) {
            return Envelope.m6580b(context, UMUtils.m6325c(context), bArr);
        }
        if (i == 1) {
            return Envelope.m6586a(context, UMUtils.m6325c(context), bArr);
        }
        if (f34738d) {
            return Envelope.m6586a(context, UMUtils.m6325c(context), bArr);
        }
        return Envelope.m6580b(context, UMUtils.m6325c(context), bArr);
    }

    /* renamed from: a */
    public final int m6708a(Context context, Envelope envelope, String str, String str2) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.m6664g(context);
        }
        return UMFrUtils.m7091a(context, str + "&&" + str2 + "_" + System.currentTimeMillis() + "_envelope.log", envelope.m6577e());
    }
}
