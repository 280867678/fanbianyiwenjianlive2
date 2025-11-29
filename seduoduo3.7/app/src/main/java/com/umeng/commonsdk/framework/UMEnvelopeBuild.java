package com.umeng.commonsdk.framework;

import android.content.Context;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UMEnvelopeBuild {
    /* renamed from: a */
    public static boolean m7102a(Context context) {
        return UMFrUtils.m7079i(context);
    }

    /* renamed from: b */
    public static long m7098b(Context context) {
        return UMEnvelopeBuildImpl.m7059b(context);
    }

    /* renamed from: c */
    public static long m7097c(Context context) {
        return UMEnvelopeBuildImpl.m7063a(context);
    }

    /* renamed from: d */
    public static long m7096d(Context context) {
        return UMEnvelopeBuildImpl.m7058c(context);
    }

    /* renamed from: a */
    public static boolean m7101a(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        return UMEnvelopeBuildImpl.m7062a(context, uMBusinessType);
    }

    /* renamed from: a */
    public static JSONObject m7099a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        return UMEnvelopeBuildImpl.m7060a(context, jSONObject, jSONObject2);
    }

    /* renamed from: a */
    public static String m7100a(Context context, String str, String str2) {
        return UMEnvelopeBuildImpl.m7061a(context, str, str2);
    }
}
