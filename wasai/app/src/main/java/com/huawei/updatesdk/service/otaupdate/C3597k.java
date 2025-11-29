package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

/* renamed from: com.huawei.updatesdk.service.otaupdate.k */
/* loaded from: classes.dex */
public class C3597k {
    /* renamed from: a */
    public static int m7329a(long j, long j2) {
        if (j2 <= 0) {
            return 0;
        }
        int round = (int) Math.round((j / j2) * 100.0d);
        if (round > 100) {
            return 100;
        }
        return round;
    }

    /* renamed from: a */
    public static String m7330a(int i) {
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMinimumFractionDigits(0);
        return percentInstance.format(i / 100.0d);
    }

    /* renamed from: a */
    public static String m7328a(Context context, long j) {
        if (j == 0) {
            return context.getString(C3593i.m7344b(context, "upsdk_storage_utils"), "0");
        }
        DecimalFormat decimalFormat = null;
        if (j > 104857) {
            decimalFormat = new DecimalFormat("###.#");
        } else if (j > 10485) {
            decimalFormat = new DecimalFormat("###.##");
        }
        return decimalFormat != null ? context.getString(C3593i.m7344b(context, "upsdk_storage_utils"), decimalFormat.format(j / 1048576.0d)) : context.getString(C3593i.m7344b(context, "upsdk_storage_utils"), "0.01");
    }

    /* renamed from: a */
    public static boolean m7327a(List list) {
        return list == null || list.size() <= 0;
    }
}
