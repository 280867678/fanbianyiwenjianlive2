package com.applandeo.materialcalendarview.p097c;

import android.view.View;
import java.util.Calendar;

/* renamed from: com.applandeo.materialcalendarview.c.g */
/* loaded from: classes2.dex */
public class C3263g {

    /* renamed from: a */
    private View f9765a;

    /* renamed from: b */
    private Calendar f9766b;

    public C3263g(Calendar calendar) {
        this.f9766b = calendar;
    }

    public C3263g(View view, Calendar calendar) {
        this.f9765a = view;
        this.f9766b = calendar;
    }

    /* renamed from: a */
    public View m61136a() {
        return this.f9765a;
    }

    /* renamed from: a */
    public void m61135a(View view) {
        this.f9765a = view;
    }

    /* renamed from: b */
    public Calendar m61134b() {
        return this.f9766b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3263g) {
            return m61134b().equals(((C3263g) obj).m61134b());
        }
        return super.equals(obj);
    }
}
