package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.UMLogAnalytics;
import com.umeng.commonsdk.debug.UMLog;

/* loaded from: classes2.dex */
public class MobclickAgent {

    /* loaded from: classes2.dex */
    public enum EScenarioType {
        E_UM_NORMAL(0),
        E_UM_GAME(1);
        

        /* renamed from: d */
        public int f34037d;

        EScenarioType(int i) {
            this.f34037d = i;
        }
    }

    /* loaded from: classes2.dex */
    public enum PageMode {
        AUTO,
        MANUAL,
        LEGACY_AUTO,
        LEGACY_MANUAL
    }

    /* renamed from: a */
    public static void m7385a(Context context) {
        InternalAgent.m7383a().m7376c(context);
    }

    /* renamed from: b */
    public static void m7384b(Context context) {
        if (context == null) {
            UMLog.m7117a(UMLogAnalytics.f34170n, 0, "\\|");
        } else {
            InternalAgent.m7383a().m7379b(context);
        }
    }
}
