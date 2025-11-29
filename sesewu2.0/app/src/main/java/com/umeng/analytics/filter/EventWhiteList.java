package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* renamed from: com.umeng.analytics.filter.b */
/* loaded from: classes.dex */
public class EventWhiteList extends EventList {

    /* renamed from: a */
    private SmartDict f3460a;

    /* renamed from: b */
    private Object f3461b = new Object();

    public EventWhiteList(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    public void eventListChange() {
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f3461b) {
                this.f3460a = null;
                this.f3460a = new SmartDict(true, this.mEventList);
            }
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean a;
        if (TextUtils.isEmpty(this.mEventList)) {
            return true;
        }
        synchronized (this.f3461b) {
            if (this.f3460a == null) {
                this.f3460a = new SmartDict(true, this.mEventList);
            }
            a = this.f3460a.m11248a(str);
        }
        return a;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_WL = z;
    }
}
