package uk.p361co.senab.photoview.p362a;

import android.content.Context;
import android.os.Build;

/* renamed from: uk.co.senab.photoview.a.i */
/* loaded from: classes2.dex */
public final class VersionedGestureDetector {
    /* renamed from: a */
    public static GestureDetector m90a(Context context, AbstractC7684g gVar) {
        GestureDetector dVar;
        int i = Build.VERSION.SDK_INT;
        if (i < 5) {
            dVar = new CupcakeGestureDetector(context);
        } else if (i < 8) {
            dVar = new EclairGestureDetector(context);
        } else {
            dVar = new FroyoGestureDetector(context);
        }
        dVar.mo99a(gVar);
        return dVar;
    }
}
