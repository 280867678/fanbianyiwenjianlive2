package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* renamed from: com.google.android.gms.dynamite.g */
/* loaded from: classes.dex */
final class C3377g implements DynamiteModule.AbstractC3366a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC3366a
    /* renamed from: a */
    public final DynamiteModule.AbstractC3366a.C3368b mo20875a(Context context, String str, DynamiteModule.AbstractC3366a.AbstractC3367a aVar) throws DynamiteModule.LoadingException {
        DynamiteModule.AbstractC3366a.C3368b bVar = new DynamiteModule.AbstractC3366a.C3368b();
        bVar.f21874a = aVar.mo20877a(context, str);
        if (bVar.f21874a != 0) {
            bVar.f21875b = aVar.mo20876a(context, str, false);
        } else {
            bVar.f21875b = aVar.mo20876a(context, str, true);
        }
        if (bVar.f21874a == 0 && bVar.f21875b == 0) {
            bVar.f21876c = 0;
        } else if (bVar.f21875b >= bVar.f21874a) {
            bVar.f21876c = 1;
        } else {
            bVar.f21876c = -1;
        }
        return bVar;
    }
}
