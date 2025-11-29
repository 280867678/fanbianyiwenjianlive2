package com.applandeo.materialcalendarview.p096b;

import com.applandeo.materialcalendarview.p097c.C3263g;
import com.p042a.p043a.p044a.AbstractC2111d;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.b.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3248d implements AbstractC2111d {

    /* renamed from: a */
    private final C3245a f9729a;

    private C3248d(C3245a aVar) {
        this.f9729a = aVar;
    }

    /* renamed from: a */
    public static AbstractC2111d m61214a(C3245a aVar) {
        return new C3248d(aVar);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2111d
    /* renamed from: a */
    public void mo61113a(Object obj) {
        this.f9729a.f9724a.m61254a(new C3263g((Calendar) obj));
    }
}
