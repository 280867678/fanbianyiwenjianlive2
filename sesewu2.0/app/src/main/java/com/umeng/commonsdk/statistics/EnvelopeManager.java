package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.proguard.UMCommonContent;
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
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.statistics.b */
/* loaded from: classes.dex */
public class EnvelopeManager {

    /* renamed from: a */
    public static String f4573a = null;

    /* renamed from: b */
    public static String f4574b = "";

    /* renamed from: c */
    private static final String f4575c = "EnvelopeManager";

    /* renamed from: d */
    private static String f4576d;

    /* renamed from: f */
    private static boolean f4577f;

    /* renamed from: e */
    private int f4578e = 0;

    /* renamed from: a */
    public static long m10381a(Context context) {
        long j = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        JSONObject b = m10375b(context);
        if (!(b == null || b.toString() == null || b.toString().getBytes() == null)) {
            long length = b.toString().getBytes().length;
            if (ULog.DEBUG) {
                Log.i(f4575c, "headerLen size is " + length);
            }
            j -= length;
        }
        if (ULog.DEBUG) {
            Log.i(f4575c, "free size is " + j);
        }
        return j;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: ClassNotFoundException -> 0x0225
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    /* renamed from: b */
    private static org.json.JSONObject m10375b(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.EnvelopeManager.m10375b(android.content.Context):org.json.JSONObject");
    }

    /* renamed from: a */
    private JSONObject m10382a(int i, JSONObject jSONObject) {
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
    public JSONObject m10379a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        String str;
        Envelope envelope;
        String str2;
        if (!(!ULog.DEBUG || jSONObject == null || jSONObject2 == null)) {
            StringBuilder T = outline.m3646T("headerJSONObject size is ");
            T.append(jSONObject.toString().getBytes().length);
            Log.i(f4575c, T.toString());
            Log.i(f4575c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context == null || jSONObject2 == null) {
            return m10382a(110, (JSONObject) null);
        }
        try {
            JSONObject b = m10375b(context);
            if (!(b == null || jSONObject == null)) {
                b = m10377a(b, jSONObject);
            }
            if (b != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null && (next instanceof String)) {
                        String str3 = next;
                        if (jSONObject2.opt(str3) != null) {
                            try {
                                b.put(str3, jSONObject2.opt(str3));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            if (b != null) {
                StringBuilder sb = new StringBuilder();
                if (b.length() > 0) {
                    if (b.has("push")) {
                        String optString = b.optJSONObject("header").optString(UMCommonContent.f4358au);
                        if (!TextUtils.isEmpty(UMCommonContent.f4352ao) && !TextUtils.isEmpty(optString)) {
                            sb.append(UMCommonContent.f4352ao);
                            sb.append("==");
                            sb.append(optString);
                            sb.append("&=");
                        }
                    }
                    if (b.has("share")) {
                        String optString2 = b.optJSONObject("header").optString(UMCommonContent.f4359av);
                        if (!TextUtils.isEmpty(UMCommonContent.f4353ap) && !TextUtils.isEmpty(optString2)) {
                            sb.append(UMCommonContent.f4353ap);
                            sb.append("==");
                            sb.append(optString2);
                            sb.append("&=");
                        }
                    }
                    if (b.has("analytics")) {
                        if (b.has("dplus")) {
                            str2 = UMCommonContent.f4351an;
                        } else {
                            str2 = "a";
                            if (b.optJSONObject("header").has("st")) {
                                str2 = UMCommonContent.f4355ar;
                            }
                        }
                        String optString3 = b.optJSONObject("header").optString("sdk_version");
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(optString3)) {
                            sb.append(str2);
                            sb.append("==");
                            sb.append(optString3);
                            sb.append("&=");
                        }
                    }
                    if (b.has("dplus")) {
                        String optString4 = b.optJSONObject("header").optString("sdk_version");
                        if (b.has("analytics")) {
                            if (!sb.toString().contains(UMCommonContent.f4351an) && !TextUtils.isEmpty(UMCommonContent.f4351an) && !TextUtils.isEmpty(optString4)) {
                                sb.append(UMCommonContent.f4351an);
                                sb.append("==");
                                sb.append(optString4);
                                sb.append("&=");
                            }
                        } else if (!TextUtils.isEmpty(UMCommonContent.f4350am) && !TextUtils.isEmpty(optString4)) {
                            sb.append(UMCommonContent.f4350am);
                            sb.append("==");
                            sb.append(optString4);
                            sb.append("&=");
                        }
                    }
                    if (b.has(UMCommonContent.f4348ak)) {
                        String optString5 = b.optJSONObject("header").optString(UMCommonContent.f4360aw);
                        if (!TextUtils.isEmpty(UMCommonContent.f4354aq) && !TextUtils.isEmpty(optString5)) {
                            sb.append(UMCommonContent.f4354aq);
                            sb.append("==");
                            sb.append(optString5);
                            sb.append("&=");
                        }
                    }
                }
                str = sb.toString();
                if (TextUtils.isEmpty(str)) {
                    return m10382a(UMErrorCode.E_UM_BE_SAVE_FAILED, b);
                }
                if (str.endsWith("&=")) {
                    str = str.substring(0, str.length() - 2);
                }
            } else {
                str = null;
            }
            if (b != null) {
                try {
                    IdTracker a = IdTracker.m10245a(context);
                    if (a != null) {
                        a.m10247a();
                        String encodeToString = Base64.encodeToString(new TSerializer().m10532a(a.m10242b()), 0);
                        if (!TextUtils.isEmpty(encodeToString)) {
                            JSONObject jSONObject4 = b.getJSONObject("header");
                            jSONObject4.put(UMCommonContent.f4330V, encodeToString);
                            b.put("header", jSONObject4);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            if (b == null || !DataHelper.largeThanMaxSize(b.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                if (b != null) {
                    envelope = m10378a(context, b.toString().getBytes());
                    if (envelope == null) {
                        return m10382a(UMErrorCode.E_UM_BE_CREATE_FAILED, b);
                    }
                } else {
                    envelope = null;
                }
                if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                    return m10382a(UMErrorCode.E_UM_BE_FILE_OVERSIZE, b);
                }
                int a2 = m10380a(context, envelope, str, b != null ? b.optJSONObject("header").optString("app_version") : null);
                if (a2 != 0) {
                    return m10382a(a2, b);
                }
                if (ULog.DEBUG) {
                    Log.i(f4575c, "constructHeader size is " + b.toString().getBytes().length);
                }
                return b;
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
            }
            return m10382a(UMErrorCode.E_UM_BE_RAW_OVERSIZE, b);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            if (jSONObject != null) {
                try {
                    jSONObject3 = new JSONObject();
                } catch (Exception e) {
                    e = e;
                    jSONObject3 = null;
                    UMCrashManager.reportCrash(context, e);
                    return m10382a(110, jSONObject3);
                }
                try {
                    try {
                        jSONObject3.put("header", jSONObject);
                    } catch (JSONException unused3) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    UMCrashManager.reportCrash(context, e);
                    return m10382a(110, jSONObject3);
                }
            } else {
                jSONObject3 = null;
            }
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            Iterator<String> keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                if (next2 != null && (next2 instanceof String)) {
                    String str4 = next2;
                    if (jSONObject2.opt(str4) != null) {
                        try {
                            jSONObject3.put(str4, jSONObject2.opt(str4));
                        } catch (Exception unused4) {
                        }
                    }
                }
            }
            return m10382a(110, jSONObject3);
        }
    }

    /* renamed from: a */
    private JSONObject m10377a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (!(jSONObject == null || jSONObject2 == null || jSONObject.opt("header") == null || !(jSONObject.opt("header") instanceof JSONObject))) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt("header");
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && (next instanceof String)) {
                    String str = next;
                    if (jSONObject2.opt(str) != null) {
                        try {
                            jSONObject3.put(str, jSONObject2.opt(str));
                            if (str.equals(UContent.f3533i) && (jSONObject2.opt(str) instanceof Integer)) {
                                this.f4578e = ((Integer) jSONObject2.opt(str)).intValue();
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
    private Envelope m10378a(Context context, byte[] bArr) {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int i = -1;
        try {
            if (!TextUtils.isEmpty(imprintProperty)) {
                i = Integer.valueOf(imprintProperty).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.reportCrash(context, e);
        }
        if (i == 0) {
            return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (i == 1) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (f4577f) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    /* renamed from: a */
    private int m10380a(Context context, Envelope envelope, String str, String str2) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return UMErrorCode.E_UM_BE_SAVE_FAILED;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        return UMFrUtils.saveEnvelopeFile(context, str + "&&" + str2 + "_" + System.currentTimeMillis() + "_envelope.log", envelope.toBinary());
    }

    /* renamed from: a */
    public static void m10376a(boolean z) {
        f4577f = z;
    }
}
