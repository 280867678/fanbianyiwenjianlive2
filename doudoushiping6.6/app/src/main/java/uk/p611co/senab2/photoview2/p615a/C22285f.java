package uk.p611co.senab2.photoview2.p615a;

import android.content.Context;
import android.os.Build;

/* renamed from: uk.co.senab2.photoview2.a.f */
/* loaded from: classes.dex */
public final class C22285f {
    /* renamed from: a */
    public static AbstractC22283d m67a(Context context, AbstractC22284e eVar) {
        AbstractC22283d dVar;
        int i = Build.VERSION.SDK_INT;
        if (i < 5) {
            dVar = new C22279a(context);
        } else if (i < 8) {
            dVar = new C22280b(context);
        } else {
            dVar = new C22281c(context);
        }
        dVar.setOnGestureListener(eVar);
        return dVar;
    }
}
