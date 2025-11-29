package com.huawei.hms.p321f;

import android.content.Context;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.support.api.p337a.Status;
import com.huawei.hms.support.p343c.HiAnalyticsClient;

/* renamed from: com.huawei.hms.f.o */
/* loaded from: classes.dex */
public final class PushBiUtil {
    /* renamed from: a */
    public static String m8974a(Context context, String str) {
        return HiAnalyticsClient.m8003a(context, str, 50002300);
    }

    /* renamed from: a */
    public static void m8973a(Context context, String str, ResponseErrorCode kVar) {
        HiAnalyticsClient.m8001a(context, str, kVar.mo9064d(), kVar.mo9073a(), kVar.mo9069b(), 50002300);
    }

    /* renamed from: a */
    public static void m8971a(Context context, String str, String str2, ErrorEnum aVar) {
        HiAnalyticsClient.m8001a(context, str, str2, Status.f16237a.m8043a(), aVar.m9010a(), 50002300);
    }

    /* renamed from: a */
    public static void m8972a(Context context, String str, String str2, int i) {
        HiAnalyticsClient.m8001a(context, str, str2, Status.f16237a.m8043a(), i, 50002300);
    }
}
