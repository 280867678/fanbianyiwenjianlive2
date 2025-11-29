package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* renamed from: com.umeng.analytics.filter.a */
/* loaded from: classes.dex */
public class C6792a extends EventList {

    /* renamed from: a */
    private C6795d f26817a;

    /* renamed from: b */
    private Object f26818b = new Object();

    public C6792a(String str, String str2) {
        super(str, str2);
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f26818b) {
                this.f26817a = null;
                this.f26817a = new C6795d(false, this.mEventList);
            }
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean m4156a;
        if (!TextUtils.isEmpty(this.mEventList)) {
            synchronized (this.f26818b) {
                if (this.f26817a == null) {
                    this.f26817a = new C6795d(false, this.mEventList);
                }
                m4156a = this.f26817a.m4156a(str);
            }
            return m4156a;
        }
        return false;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_BL = z;
    }
}
