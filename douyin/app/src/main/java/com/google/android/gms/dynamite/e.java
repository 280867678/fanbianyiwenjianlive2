package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes.dex */
final class e implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.AbstractC0228a aVar) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        bVar.f6148a = aVar.a(context, str);
        if (bVar.f6148a != 0) {
            bVar.f6149b = aVar.a(context, str, false);
        } else {
            bVar.f6149b = aVar.a(context, str, true);
        }
        if (bVar.f6148a == 0 && bVar.f6149b == 0) {
            bVar.f6150c = 0;
        } else if (bVar.f6148a >= bVar.f6149b) {
            bVar.f6150c = -1;
        } else {
            bVar.f6150c = 1;
        }
        return bVar;
    }
}
