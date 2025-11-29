package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* renamed from: com.google.android.gms.dynamite.e */
/* loaded from: classes.dex */
final class C3012e implements DynamiteModule.AbstractC3003a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC3003a
    /* renamed from: a */
    public final DynamiteModule.AbstractC3003a.C3005b mo18290a(Context context, String str, DynamiteModule.AbstractC3003a.AbstractC3004a aVar) throws DynamiteModule.LoadingException {
        DynamiteModule.AbstractC3003a.C3005b bVar = new DynamiteModule.AbstractC3003a.C3005b();
        bVar.f19848a = aVar.mo18292a(context, str);
        if (bVar.f19848a != 0) {
            bVar.f19849b = aVar.mo18291a(context, str, false);
        } else {
            bVar.f19849b = aVar.mo18291a(context, str, true);
        }
        if (bVar.f19848a == 0 && bVar.f19849b == 0) {
            bVar.f19850c = 0;
        } else if (bVar.f19848a >= bVar.f19849b) {
            bVar.f19850c = -1;
        } else {
            bVar.f19850c = 1;
        }
        return bVar;
    }
}
