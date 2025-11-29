package com.applandeo.materialcalendarview.p096b;

import com.applandeo.materialcalendarview.C3277q;
import com.p042a.p043a.p044a.AbstractC2070al;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.b.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3249e implements AbstractC2070al {

    /* renamed from: a */
    private final Calendar f9730a;

    private C3249e(Calendar calendar) {
        this.f9730a = calendar;
    }

    /* renamed from: a */
    public static AbstractC2070al m61212a(Calendar calendar) {
        return new C3249e(calendar);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2070al
    /* renamed from: a */
    public boolean mo61213a(Object obj) {
        boolean equals;
        equals = ((C3277q) obj).m61107b().equals(this.f9730a);
        return equals;
    }
}
