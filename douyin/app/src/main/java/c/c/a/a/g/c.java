package c.c.a.a.g;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.f;

/* loaded from: classes.dex */
final class c extends a.AbstractC0213a<com.google.android.gms.signin.internal.a, a> {
    @Override // com.google.android.gms.common.api.a.AbstractC0213a
    public final /* synthetic */ com.google.android.gms.signin.internal.a a(Context context, Looper looper, f fVar, a aVar, i.b bVar, i.c cVar) {
        a aVar2 = aVar;
        if (aVar2 == null) {
            aVar2 = a.w0;
        }
        return new com.google.android.gms.signin.internal.a(context, looper, true, fVar, aVar2, bVar, cVar);
    }
}
