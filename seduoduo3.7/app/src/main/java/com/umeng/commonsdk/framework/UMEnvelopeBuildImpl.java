package com.umeng.commonsdk.framework;

import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.EnvelopeManager;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.framework.a */
/* loaded from: classes2.dex */
public class UMEnvelopeBuildImpl {
    /* renamed from: a */
    public static long m7063a(Context context) {
        if (context == null) {
            return 0L;
        }
        return UMFrUtils.m7082f(context.getApplicationContext());
    }

    /* renamed from: b */
    public static long m7059b(Context context) {
        if (context == null) {
            return 0L;
        }
        return UMFrUtils.m7083e(context.getApplicationContext());
    }

    /* renamed from: c */
    public static long m7058c(Context context) {
        if (context == null) {
            return 0L;
        }
        return EnvelopeManager.m6709a(context.getApplicationContext());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (com.umeng.commonsdk.framework.UMFrUtils.m7093a(r5, r6) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        if (com.umeng.commonsdk.framework.UMFrUtils.m7093a(r5, r6) != false) goto L16;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m7062a(android.content.Context r5, com.umeng.commonsdk.framework.UMLogDataProtocol.UMBusinessType r6) {
        /*
            r0 = 0
            if (r5 == 0) goto L3b
            android.content.Context r5 = r5.getApplicationContext()
            boolean r1 = com.umeng.commonsdk.framework.UMFrUtils.m7079i(r5)
            int r2 = com.umeng.commonsdk.framework.UMFrUtils.m7095a(r5)
            r3 = 1
            if (r1 == 0) goto L34
            com.umeng.commonsdk.framework.UMLogDataProtocol$UMBusinessType r4 = com.umeng.commonsdk.framework.UMLogDataProtocol.UMBusinessType.U_INTERNAL
            if (r6 != r4) goto L1f
            boolean r5 = com.umeng.commonsdk.framework.UMFrUtils.m7093a(r5, r6)
            if (r5 == 0) goto L1d
            goto L34
        L1d:
            r0 = 1
            goto L34
        L1f:
            boolean r4 = com.umeng.commonsdk.framework.UMNetWorkSender.m7057a()
            if (r4 == 0) goto L2e
            int r5 = com.umeng.commonsdk.framework.UMNetWorkSender.m7051b()
            long r5 = (long) r5
            com.umeng.commonsdk.framework.UMWorkDispatchImpl.m7032a(r5)
            goto L34
        L2e:
            boolean r5 = com.umeng.commonsdk.framework.UMFrUtils.m7093a(r5, r6)
            if (r5 == 0) goto L1d
        L34:
            if (r1 == 0) goto L3b
            if (r2 <= 0) goto L3b
            com.umeng.commonsdk.framework.UMNetWorkSender.m7047d()
        L3b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.framework.UMEnvelopeBuildImpl.m7062a(android.content.Context, com.umeng.commonsdk.framework.UMLogDataProtocol$UMBusinessType):boolean");
    }

    /* renamed from: a */
    public static JSONObject m7060a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONException e;
        ULog.m6607a("--->>> buildEnvelopeFile Enter.");
        if (UMGlobalContext.m6794b().m6793b(context)) {
            return new EnvelopeManager().m6707a(context.getApplicationContext(), jSONObject, jSONObject2);
        }
        JSONObject jSONObject3 = null;
        try {
            jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("exception", 101);
            } catch (JSONException e2) {
                e = e2;
                e.printStackTrace();
                return jSONObject3;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        return jSONObject3;
    }

    /* renamed from: a */
    public static String m7061a(Context context, String str, String str2) {
        return context == null ? str2 : ImprintHandler.m6575a(context.getApplicationContext()).m6566b().m6557a(str, str2);
    }
}
