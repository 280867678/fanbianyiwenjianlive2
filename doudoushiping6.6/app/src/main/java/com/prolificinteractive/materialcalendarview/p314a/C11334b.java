package com.prolificinteractive.materialcalendarview.p314a;

import com.prolificinteractive.materialcalendarview.C11344d;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: com.prolificinteractive.materialcalendarview.a.b */
/* loaded from: classes4.dex */
public class C11334b implements AbstractC11340h {

    /* renamed from: b */
    private final Calendar f38845b;

    public C11334b(Calendar calendar) {
        calendar.get(7);
        this.f38845b = calendar;
    }

    public C11334b() {
        this(C11344d.m33797a());
    }

    @Override // com.prolificinteractive.materialcalendarview.p314a.AbstractC11340h
    /* renamed from: a */
    public CharSequence mo33824a(int i) {
        this.f38845b.set(7, i);
        return this.f38845b.getDisplayName(7, 1, Locale.getDefault());
    }
}
