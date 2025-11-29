package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.IdTracker;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UMSLEnvelopeBuild {

    /* renamed from: a */
    public static String f34645a;

    /* renamed from: b */
    public static String f34646b;

    /* renamed from: c */
    public static boolean f34647c;

    /* JADX WARN: Removed duplicated region for block: B:59:0x0226 A[Catch: Exception -> 0x022b, Throwable -> 0x0289, all -> 0x02ad, TRY_LEAVE, TryCatch #1 {Exception -> 0x022b, blocks: (B:50:0x01fc, B:57:0x0220, B:59:0x0226), top: B:79:0x01fc }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized org.json.JSONObject m6790a(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.stateless.UMSLEnvelopeBuild.m6790a(android.content.Context):org.json.JSONObject");
    }

    /* renamed from: a */
    public final synchronized JSONObject m6791a(int i, JSONObject jSONObject) {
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
    public synchronized JSONObject m6789a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        UMSLEnvelopeManager cVar;
        String str2;
        ULog.m6601b("walle", "[stateless] build envelope, heade is " + jSONObject.toString());
        ULog.m6601b("walle", "[stateless] build envelope, body is " + jSONObject2.toString());
        ULog.m6601b("walle", "[stateless] build envelope, thread is " + Thread.currentThread());
        if (context == null || jSONObject == null || jSONObject2 == null || str == null) {
            ULog.m6601b("walle", "[stateless] build envelope, context is null or header is null or body is null");
            return m6791a(110, (JSONObject) null);
        }
        Context applicationContext = context.getApplicationContext();
        if (!(jSONObject == null || jSONObject2 == null)) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!(next == null || !(next instanceof String) || (str2 = next) == null || jSONObject2.opt(str2) == null)) {
                    try {
                        jSONObject.put(str2, jSONObject2.opt(str2));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (jSONObject != null) {
            try {
                IdTracker a = IdTracker.m6545a(applicationContext);
                if (a != null) {
                    a.m6546a();
                    String encodeToString = Base64.encodeToString(new TSerializer().m6814a(a.m6542b()), 0);
                    if (!TextUtils.isEmpty(encodeToString)) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                        jSONObject3.put("id_tracking", encodeToString);
                        jSONObject.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, jSONObject3);
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (jSONObject == null || !UMSLUtils.m6723a(jSONObject.toString().getBytes().length, UMSLConfig.f34650c)) {
            ULog.m6601b("walle", "[stateless] build envelope, json size is " + jSONObject.toString().getBytes().length);
            if (jSONObject != null) {
                cVar = m6788a(applicationContext, jSONObject.toString().getBytes());
                if (cVar == null) {
                    ULog.m6601b("walle", "[stateless] build envelope, envelope is null !!!!");
                    return m6791a(111, jSONObject);
                }
            } else {
                cVar = null;
            }
            if (cVar == null || !UMSLUtils.m6723a(cVar.m6739b().length, UMSLConfig.f34651d)) {
                if (!UMSLUtils.m6720a(applicationContext, Base64.encodeToString(str.getBytes(), 0), Base64.encodeToString((str + "_" + System.currentTimeMillis()).getBytes(), 0), cVar.m6739b())) {
                    ULog.m6601b("walle", "[stateless] build envelope, save fail ----->>>>>");
                    return m6791a(101, jSONObject);
                }
                ULog.m6601b("walle", "[stateless] build envelope, save ok ----->>>>>");
                ULog.m6601b("walle", "[stateless] envelope file size is " + jSONObject.toString().getBytes().length);
                new UMSLNetWorkSender(applicationContext);
                UMSLNetWorkSender.m6734a(273);
                ULog.m6601b("walle", "[stateless] build envelope end, thread is " + Thread.currentThread());
                return jSONObject;
            }
            ULog.m6601b("walle", "[stateless] build envelope, envelope overstep!!!! size is " + cVar.m6739b().length);
            return m6791a(114, jSONObject);
        }
        ULog.m6601b("walle", "[stateless] build envelope, json overstep!!!! size is " + jSONObject.toString().getBytes().length);
        return m6791a(113, jSONObject);
    }

    /* renamed from: a */
    public final synchronized UMSLEnvelopeManager m6788a(Context context, byte[] bArr) {
        UMSLEnvelopeManager cVar;
        int i = -1;
        String a = UMEnvelopeBuild.m7100a(context, "slcodex", (String) null);
        ULog.m6601b("walle", "[stateless] build envelope, codexStr is " + a);
        try {
            if (!TextUtils.isEmpty(a)) {
                i = Integer.valueOf(a).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.m7016a(context, e);
        }
        if (i == 0) {
            ULog.m6601b("walle", "[stateless] build envelope, codexValue is 0");
            cVar = UMSLEnvelopeManager.m6742a(context, UMUtils.m6325c(context), bArr);
        } else if (i == 1) {
            ULog.m6601b("walle", "[stateless] build envelope, codexValue is 1");
            cVar = UMSLEnvelopeManager.m6738b(context, UMUtils.m6325c(context), bArr);
        } else if (f34647c) {
            ULog.m6601b("walle", "[stateless] build envelope, isEncryptEnabled is true");
            cVar = UMSLEnvelopeManager.m6738b(context, UMUtils.m6325c(context), bArr);
        } else {
            ULog.m6601b("walle", "[stateless] build envelope, isEncryptEnabled is false");
            cVar = UMSLEnvelopeManager.m6742a(context, UMUtils.m6325c(context), bArr);
        }
        return cVar;
    }
}
