package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* renamed from: com.umeng.analytics.filter.a */
/* loaded from: classes2.dex */
public class EventBlackList extends EventList {

    /* renamed from: g */
    public SmartDict f34068g;

    /* renamed from: h */
    public Object f34069h = new Object();

    public EventBlackList(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    /* renamed from: a */
    public void mo7359a(boolean z) {
        AnalyticsConfig.f34023i = z;
    }

    @Override // com.umeng.analytics.filter.EventList
    /* renamed from: a */
    public void mo7360a() {
        if (!TextUtils.isEmpty(this.f34064c)) {
            synchronized (this.f34069h) {
                this.f34068g = null;
                this.f34068g = new SmartDict(false, this.f34064c);
            }
        }
    }
}
