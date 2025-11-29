package com.huawei.hms.p329g;

import android.util.Log;

/* renamed from: com.huawei.hms.g.h */
/* loaded from: classes.dex */
public class C3386h {

    /* renamed from: a */
    private boolean f15947a = false;

    /* renamed from: b */
    private int f15948b = 4;

    /* renamed from: a */
    public void m8409a(int i, String str, String str2) {
        m8408b(i, "HiAnalyticsSDK", str + "=> " + str2);
    }

    /* renamed from: a */
    public boolean m8410a(int i) {
        return this.f15947a && i >= this.f15948b;
    }

    /* renamed from: b */
    public void m8408b(int i, String str, String str2) {
        switch (i) {
            case 3:
                Log.d(str, str2);
                return;
            case 4:
            default:
                Log.i(str, str2);
                return;
            case 5:
                Log.w(str, str2);
                return;
            case 6:
                Log.e(str, str2);
                return;
        }
    }
}
