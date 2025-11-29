package com.coloros.ocs.base.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import com.coloros.ocs.base.common.p131b.C4096b;
import com.coloros.ocs.base.p128a.C4017e;

/* renamed from: com.coloros.ocs.base.common.a */
/* loaded from: classes2.dex */
public class C4059a {

    /* renamed from: a */
    private PendingIntent f11807a;

    /* renamed from: b */
    private int f11808b;

    public C4059a(int i) {
        this(i, null);
    }

    protected C4059a(int i, PendingIntent pendingIntent) {
        this.f11808b = i;
        this.f11807a = pendingIntent;
    }

    /* renamed from: a */
    public int m57034a() {
        return this.f11808b;
    }

    /* renamed from: b */
    public String m57032b() {
        return C4096b.m56919a(this.f11808b);
    }

    /* renamed from: c */
    protected PendingIntent m57031c() {
        return this.f11807a;
    }

    /* renamed from: d */
    protected boolean m57030d() {
        return (this.f11808b == 0 || this.f11807a == null) ? false : true;
    }

    /* renamed from: a */
    protected void m57033a(Activity activity, int i) throws IntentSender.SendIntentException {
        if (m57030d()) {
            activity.startIntentSenderForResult(this.f11807a.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    public String toString() {
        return C4017e.m57123a(this).m57121a("statusCode", C4096b.m56919a(this.f11808b)).toString();
    }
}
