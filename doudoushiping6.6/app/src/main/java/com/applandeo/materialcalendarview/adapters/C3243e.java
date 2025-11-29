package com.applandeo.materialcalendarview.adapters;

import android.widget.ImageView;
import com.applandeo.materialcalendarview.C3277q;
import com.p042a.p043a.p044a.AbstractC2111d;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.adapters.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3243e implements AbstractC2111d {

    /* renamed from: a */
    private final C3239a f9720a;

    /* renamed from: b */
    private final ImageView f9721b;

    /* renamed from: c */
    private final Calendar f9722c;

    private C3243e(C3239a aVar, ImageView imageView, Calendar calendar) {
        this.f9720a = aVar;
        this.f9721b = imageView;
        this.f9722c = calendar;
    }

    /* renamed from: a */
    public static AbstractC2111d m61238a(C3239a aVar, ImageView imageView, Calendar calendar) {
        return new C3243e(aVar, imageView, calendar);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2111d
    /* renamed from: a */
    public void mo61113a(Object obj) {
        C3239a.m61247a(this.f9720a, this.f9721b, this.f9722c, (C3277q) obj);
    }
}
