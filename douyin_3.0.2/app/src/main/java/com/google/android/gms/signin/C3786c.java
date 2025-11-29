package com.google.android.gms.signin;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.signin.internal.C3789a;

/* renamed from: com.google.android.gms.signin.c */
/* loaded from: classes.dex */
final class C3786c extends C2554a.AbstractC2555a<C3789a, C3783a> {
    @Override // com.google.android.gms.common.api.C2554a.AbstractC2555a
    /* renamed from: a */
    public final /* synthetic */ C3789a mo15645a(Context context, Looper looper, C2865f fVar, C3783a aVar, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        C3783a aVar2 = aVar;
        return new C3789a(context, looper, true, fVar, aVar2 == null ? C3783a.f21563a : aVar2, bVar, cVar);
    }
}
