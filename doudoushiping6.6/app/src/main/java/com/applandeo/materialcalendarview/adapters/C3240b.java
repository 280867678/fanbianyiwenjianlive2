package com.applandeo.materialcalendarview.adapters;

import com.applandeo.materialcalendarview.p097c.C3263g;
import com.p042a.p043a.p044a.AbstractC2070al;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.adapters.b */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3240b implements AbstractC2070al {

    /* renamed from: a */
    private final Calendar f9717a;

    private C3240b(Calendar calendar) {
        this.f9717a = calendar;
    }

    /* renamed from: a */
    public static AbstractC2070al m61241a(Calendar calendar) {
        return new C3240b(calendar);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2070al
    /* renamed from: a */
    public boolean mo61213a(Object obj) {
        boolean equals;
        equals = ((C3263g) obj).m61134b().equals(this.f9717a);
        return equals;
    }
}
