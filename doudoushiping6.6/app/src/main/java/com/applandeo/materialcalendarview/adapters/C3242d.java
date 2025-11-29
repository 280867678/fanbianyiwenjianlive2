package com.applandeo.materialcalendarview.adapters;

import com.applandeo.materialcalendarview.C3277q;
import com.p042a.p043a.p044a.AbstractC2070al;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.adapters.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3242d implements AbstractC2070al {

    /* renamed from: a */
    private final Calendar f9719a;

    private C3242d(Calendar calendar) {
        this.f9719a = calendar;
    }

    /* renamed from: a */
    public static AbstractC2070al m61239a(Calendar calendar) {
        return new C3242d(calendar);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2070al
    /* renamed from: a */
    public boolean mo61213a(Object obj) {
        boolean equals;
        equals = ((C3277q) obj).m61107b().equals(this.f9719a);
        return equals;
    }
}
