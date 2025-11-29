package com.applandeo.materialcalendarview.p096b;

import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.b.g */
/* loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3251g implements Runnable {

    /* renamed from: a */
    private final C3245a f9732a;

    /* renamed from: b */
    private final Calendar f9733b;

    private RunnableC3251g(C3245a aVar, Calendar calendar) {
        this.f9732a = aVar;
        this.f9733b = calendar;
    }

    /* renamed from: a */
    public static Runnable m61210a(C3245a aVar, Calendar calendar) {
        return new RunnableC3251g(aVar, calendar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9732a.m61217e(this.f9733b);
    }
}
