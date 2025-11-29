package com.google.android.gms.signin;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.signin.internal.C4152a;

/* renamed from: com.google.android.gms.signin.c */
/* loaded from: classes.dex */
final class C4149c extends C2917a.AbstractC2918a<C4152a, C4146a> {
    @Override // com.google.android.gms.common.api.C2917a.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ C4152a mo18230a(Context context, Looper looper, C3228f fVar, C4146a aVar, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        C4146a aVar2 = aVar;
        return new C4152a(context, looper, true, fVar, aVar2 == null ? C4146a.f23589a : aVar2, bVar, cVar);
    }
}
