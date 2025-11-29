package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* renamed from: com.umeng.analytics.filter.b */
/* loaded from: classes.dex */
public class C6451b extends EventList {

    /* renamed from: a */
    private C6453d f26061a;

    /* renamed from: b */
    private Object f26062b = new Object();

    public C6451b(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f26062b) {
                this.f26061a = null;
                this.f26061a = new C6453d(true, this.mEventList);
            }
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean m4027a;
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f26062b) {
                if (this.f26061a == null) {
                    this.f26061a = new C6453d(true, this.mEventList);
                }
                m4027a = this.f26061a.m4027a(str);
            }
            return m4027a;
        }
        return true;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_WL = z;
    }
}
