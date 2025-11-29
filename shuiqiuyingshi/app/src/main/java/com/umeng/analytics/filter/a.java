package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* compiled from: EventBlackList.java */
/* loaded from: classes6.dex */
public class a extends EventList {

    /* renamed from: a  reason: collision with root package name */
    private d f4937a;

    /* renamed from: b  reason: collision with root package name */
    private Object f4938b = new Object();

    public a(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean a2;
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f4938b) {
                if (this.f4937a == null) {
                    this.f4937a = new d(false, this.mEventList);
                }
                a2 = this.f4937a.a(str);
            }
            return a2;
        }
        return false;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_BL = z;
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f4938b) {
                this.f4937a = null;
                this.f4937a = new d(false, this.mEventList);
            }
        }
    }
}
