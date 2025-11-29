package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* renamed from: com.umeng.analytics.filter.b */
/* loaded from: classes.dex */
public class C6793b extends EventList {

    /* renamed from: a */
    private C6795d f26819a;

    /* renamed from: b */
    private Object f26820b = new Object();

    public C6793b(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f26820b) {
                this.f26819a = null;
                this.f26819a = new C6795d(true, this.mEventList);
            }
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean m4156a;
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f26820b) {
                if (this.f26819a == null) {
                    this.f26819a = new C6795d(true, this.mEventList);
                }
                m4156a = this.f26819a.m4156a(str);
            }
            return m4156a;
        }
        return true;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_WL = z;
    }
}
