package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* renamed from: com.umeng.analytics.filter.b */
/* loaded from: classes2.dex */
public class EventWhiteList extends EventList {

    /* renamed from: g */
    public SmartDict f34070g;

    /* renamed from: h */
    public Object f34071h = new Object();

    public EventWhiteList(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    /* renamed from: a */
    public void mo7359a(boolean z) {
        AnalyticsConfig.f34024j = z;
    }

    @Override // com.umeng.analytics.filter.EventList
    /* renamed from: a */
    public void mo7360a() {
        if (!TextUtils.isEmpty(this.f34064c)) {
            synchronized (this.f34071h) {
                this.f34070g = null;
                this.f34070g = new SmartDict(true, this.f34064c);
            }
        }
    }
}
