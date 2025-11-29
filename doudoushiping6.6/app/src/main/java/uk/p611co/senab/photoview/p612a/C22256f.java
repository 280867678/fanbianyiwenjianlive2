package uk.p611co.senab.photoview.p612a;

import android.content.Context;
import android.os.Build;

/* renamed from: uk.co.senab.photoview.a.f */
/* loaded from: classes.dex */
public final class C22256f {
    /* renamed from: a */
    public static AbstractC22254d m145a(Context context, AbstractC22255e eVar) {
        AbstractC22254d dVar;
        int i = Build.VERSION.SDK_INT;
        if (i < 5) {
            dVar = new C22250a(context);
        } else if (i < 8) {
            dVar = new C22251b(context);
        } else {
            dVar = new C22252c(context);
        }
        dVar.setOnGestureListener(eVar);
        return dVar;
    }
}
