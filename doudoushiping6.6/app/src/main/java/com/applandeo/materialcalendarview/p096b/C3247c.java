package com.applandeo.materialcalendarview.p096b;

import com.p042a.p043a.p044a.AbstractC2070al;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.b.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3247c implements AbstractC2070al {

    /* renamed from: a */
    private final C3245a f9728a;

    private C3247c(C3245a aVar) {
        this.f9728a = aVar;
    }

    /* renamed from: a */
    public static AbstractC2070al m61215a(C3245a aVar) {
        return new C3247c(aVar);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2070al
    /* renamed from: a */
    public boolean mo61213a(Object obj) {
        return C3245a.m61220c(this.f9728a, (Calendar) obj);
    }
}
