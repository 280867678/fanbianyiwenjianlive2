package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* compiled from: EventWhiteList.java */
/* loaded from: classes6.dex */
public class b extends EventList {

    /* renamed from: a  reason: collision with root package name */
    private d f4939a;

    /* renamed from: b  reason: collision with root package name */
    private Object f4940b = new Object();

    public b(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean a2;
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f4940b) {
                if (this.f4939a == null) {
                    this.f4939a = new d(true, this.mEventList);
                }
                a2 = this.f4939a.a(str);
            }
            return a2;
        }
        return true;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_WL = z;
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f4940b) {
                this.f4939a = null;
                this.f4939a = new d(true, this.mEventList);
            }
        }
    }
}
