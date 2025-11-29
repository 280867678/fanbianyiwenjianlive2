package uk.co.senab.photoview.f;

import android.content.Context;
import android.os.Build;

/* compiled from: VersionedGestureDetector.java */
/* loaded from: classes2.dex */
public final class i {
    public static d a(Context context, g gVar) {
        d dVar;
        int i = Build.VERSION.SDK_INT;
        if (i < 5) {
            dVar = new a(context);
        } else if (i < 8) {
            dVar = new b(context);
        } else {
            dVar = new c(context);
        }
        dVar.a(gVar);
        return dVar;
    }
}
