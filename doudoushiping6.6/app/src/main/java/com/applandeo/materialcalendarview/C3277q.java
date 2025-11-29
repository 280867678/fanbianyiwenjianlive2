package com.applandeo.materialcalendarview;

import android.support.annotation.RestrictTo;
import com.applandeo.materialcalendarview.p097c.C3260d;
import java.util.Calendar;

/* renamed from: com.applandeo.materialcalendarview.q */
/* loaded from: classes2.dex */
public class C3277q {

    /* renamed from: a */
    private Calendar f9786a;

    /* renamed from: b */
    private int f9787b;

    /* renamed from: c */
    private boolean f9788c;

    public C3277q(Calendar calendar) {
        this.f9786a = calendar;
    }

    public C3277q(Calendar calendar, int i) {
        C3260d.m61146a(calendar);
        this.f9786a = calendar;
        this.f9787b = i;
    }

    /* renamed from: a */
    public int m61109a() {
        return this.f9787b;
    }

    /* renamed from: b */
    public Calendar m61107b() {
        return this.f9786a;
    }

    /* renamed from: c */
    public boolean m61106c() {
        return !this.f9788c;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m61108a(boolean z) {
        this.f9788c = z;
    }
}
