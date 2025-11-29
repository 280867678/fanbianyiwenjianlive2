package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.IdTracker;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UMSLEnvelopeBuild {
    private static final String TAG = "UMSLEnvelopeBuild";
    private static String cacheSystemheader;
    private static boolean isEncryptEnabled;
    public static Context mContext;
    public static String module;

    private synchronized UMSLEnvelopeManager constructEnvelope(Context context, byte[] bArr) {
        UMSLEnvelopeManager cVar;
        int i = -1;
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "slcodex", null);
        ULog.m10325i("walle", "[stateless] build envelope, codexStr is " + imprintProperty);
        try {
            if (!TextUtils.isEmpty(imprintProperty)) {
                i = Integer.valueOf(imprintProperty).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.reportCrash(context, e);
        }
        if (i == 0) {
            ULog.m10325i("walle", "[stateless] build envelope, codexValue is 0");
            cVar = UMSLEnvelopeManager.m10416a(context, UMUtils.getAppkey(context), bArr);
        } else if (i == 1) {
            ULog.m10325i("walle", "[stateless] build envelope, codexValue is 1");
            cVar = UMSLEnvelopeManager.m10412b(context, UMUtils.getAppkey(context), bArr);
        } else if (isEncryptEnabled) {
            ULog.m10325i("walle", "[stateless] build envelope, isEncryptEnabled is true");
            cVar = UMSLEnvelopeManager.m10412b(context, UMUtils.getAppkey(context), bArr);
        } else {
            ULog.m10325i("walle", "[stateless] build envelope, isEncryptEnabled is false");
            cVar = UMSLEnvelopeManager.m10416a(context, UMUtils.getAppkey(context), bArr);
        }
        return cVar;
    }

    private synchronized JSONObject makeErrorResult(int i, JSONObject jSONObject) {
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

    public static void setEncryptEnabled(boolean z) {
        isEncryptEnabled = z;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: ClassNotFoundException -> 0x021d
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    public synchronized org.json.JSONObject buildSLBaseHeader(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.stateless.UMSLEnvelopeBuild.buildSLBaseHeader(android.content.Context):org.json.JSONObject");
    }

    public synchronized JSONObject buildSLEnvelope(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        ULog.m10325i("walle", "[stateless] build envelope, heade is " + jSONObject.toString());
        ULog.m10325i("walle", "[stateless] build envelope, body is " + jSONObject2.toString());
        ULog.m10325i("walle", "[stateless] build envelope, thread is " + Thread.currentThread());
        if (context == null || str == null) {
            ULog.m10325i("walle", "[stateless] build envelope, context is null or header is null or body is null");
            return makeErrorResult(110, null);
        }
        Context applicationContext = context.getApplicationContext();
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (next != null && (next instanceof String)) {
                String str2 = next;
                if (jSONObject2.opt(str2) != null) {
                    try {
                        jSONObject.put(str2, jSONObject2.opt(str2));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        try {
            IdTracker a = IdTracker.m10245a(applicationContext);
            if (a != null) {
                a.m10247a();
                String encodeToString = Base64.encodeToString(new TSerializer().m10532a(a.m10242b()), 0);
                if (!TextUtils.isEmpty(encodeToString)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject("header");
                    jSONObject3.put(UMCommonContent.f4330V, encodeToString);
                    jSONObject.put("header", jSONObject3);
                }
            }
        } catch (Exception unused2) {
        }
        if (UMSLUtils.m10394a(jSONObject.toString().getBytes().length, UMSLConfig.f4488c)) {
            ULog.m10325i("walle", "[stateless] build envelope, json overstep!!!! size is " + jSONObject.toString().getBytes().length);
            return makeErrorResult(UMErrorCode.E_UM_BE_RAW_OVERSIZE, jSONObject);
        }
        ULog.m10325i("walle", "[stateless] build envelope, json size is " + jSONObject.toString().getBytes().length);
        UMSLEnvelopeManager constructEnvelope = constructEnvelope(applicationContext, jSONObject.toString().getBytes());
        if (constructEnvelope == null) {
            ULog.m10325i("walle", "[stateless] build envelope, envelope is null !!!!");
            return makeErrorResult(UMErrorCode.E_UM_BE_CREATE_FAILED, jSONObject);
        } else if (constructEnvelope == null || !UMSLUtils.m10394a(constructEnvelope.m10413b().length, UMSLConfig.f4489d)) {
            String encodeToString2 = Base64.encodeToString(str.getBytes(), 0);
            if (!UMSLUtils.m10391a(applicationContext, encodeToString2, Base64.encodeToString((str + "_" + System.currentTimeMillis()).getBytes(), 0), constructEnvelope.m10413b())) {
                ULog.m10325i("walle", "[stateless] build envelope, save fail ----->>>>>");
                return makeErrorResult(UMErrorCode.E_UM_BE_SAVE_FAILED, jSONObject);
            }
            ULog.m10325i("walle", "[stateless] build envelope, save ok ----->>>>>");
            ULog.m10325i("walle", "[stateless] envelope file size is " + jSONObject.toString().getBytes().length);
            new UMSLNetWorkSender(applicationContext);
            UMSLNetWorkSender.m10404b(UMSLNetWorkSender.f4552a);
            ULog.m10325i("walle", "[stateless] build envelope end, thread is " + Thread.currentThread());
            return jSONObject;
        } else {
            ULog.m10325i("walle", "[stateless] build envelope, envelope overstep!!!! size is " + constructEnvelope.m10413b().length);
            return makeErrorResult(UMErrorCode.E_UM_BE_FILE_OVERSIZE, jSONObject);
        }
    }
}
