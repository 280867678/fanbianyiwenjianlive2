package com.google.firebase;

import android.content.Context;
import com.google.firebase.p213c.AbstractC4040a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C4069d implements AbstractC4040a {

    /* renamed from: a */
    private final C4034c f23054a;

    /* renamed from: b */
    private final Context f23055b;

    private C4069d(C4034c cVar, Context context) {
        this.f23054a = cVar;
        this.f23055b = context;
    }

    /* renamed from: a */
    public static AbstractC4040a m14112a(C4034c cVar, Context context) {
        return new C4069d(cVar, context);
    }

    @Override // com.google.firebase.p213c.AbstractC4040a
    /* renamed from: a */
    public Object mo14113a() {
        return C4034c.m14226a(this.f23054a, this.f23055b);
    }
}
