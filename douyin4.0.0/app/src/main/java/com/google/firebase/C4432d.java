package com.google.firebase;

import android.content.Context;
import com.google.firebase.p233c.AbstractC4403a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4432d implements AbstractC4403a {

    /* renamed from: a */
    private final C4397c f25080a;

    /* renamed from: b */
    private final Context f25081b;

    private C4432d(C4397c cVar, Context context) {
        this.f25080a = cVar;
        this.f25081b = context;
    }

    /* renamed from: a */
    public static AbstractC4403a m16697a(C4397c cVar, Context context) {
        return new C4432d(cVar, context);
    }

    @Override // com.google.firebase.p233c.AbstractC4403a
    /* renamed from: a */
    public Object mo16698a() {
        return C4397c.m16811a(this.f25080a, this.f25081b);
    }
}
