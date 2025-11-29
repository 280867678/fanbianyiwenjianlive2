package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* renamed from: com.umeng.analytics.filter.a */
/* loaded from: classes.dex */
public class C6423a extends EventList {

    /* renamed from: a */
    private C6426d f23898a;

    /* renamed from: b */
    private Object f23899b = new Object();

    public C6423a(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f23899b) {
                this.f23898a = null;
                this.f23898a = new C6426d(false, this.mEventList);
            }
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean mo23498a;
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f23899b) {
                if (this.f23898a == null) {
                    this.f23898a = new C6426d(false, this.mEventList);
                }
                mo23498a = this.f23898a.mo23498a(str);
            }
            return mo23498a;
        }
        return false;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_BL = z;
    }
}
