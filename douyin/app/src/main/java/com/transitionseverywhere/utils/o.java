package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.n;
import java.lang.reflect.Method;

/* compiled from: ViewUtilsLollipop.java */
@TargetApi(21)
/* loaded from: classes2.dex */
class o extends n.e {
    private static final Class e = j.a("android.view.GhostView");
    private static final Method f = j.a(e, "addGhost", View.class, ViewGroup.class, Matrix.class);
    private static final Method g = j.a(e, "removeGhost", View.class);
    private static final Method h = j.a(View.class, "transformMatrixToGlobal", Matrix.class);
    private static final Method i = j.a(View.class, "transformMatrixToLocal", Matrix.class);
    private static final Method j = j.a(View.class, "setAnimationMatrix", Matrix.class);

    @Override // com.transitionseverywhere.utils.n.a
    public void a(View view, Matrix matrix) {
        j.a(view, (Object) null, j, matrix);
    }

    @Override // com.transitionseverywhere.utils.n.a
    public void b(View view, Matrix matrix) {
        j.a(view, (Object) null, h, matrix);
    }

    @Override // com.transitionseverywhere.utils.n.a
    public void c(View view, Matrix matrix) {
        j.a(view, (Object) null, i, matrix);
    }

    @Override // com.transitionseverywhere.utils.n.a
    public float d(View view) {
        return view.getTranslationZ();
    }

    @Override // com.transitionseverywhere.utils.n.a
    public void h(View view) {
        j.a(view, (Object) null, g, view);
    }

    @Override // com.transitionseverywhere.utils.n.a
    public View a(View view, ViewGroup viewGroup, Matrix matrix) {
        return (View) j.a(null, null, f, view, viewGroup, matrix);
    }

    @Override // com.transitionseverywhere.utils.n.a
    public String c(View view) {
        return view.getTransitionName();
    }

    @Override // com.transitionseverywhere.utils.n.a
    public void a(View view, String str) {
        view.setTransitionName(str);
    }

    @Override // com.transitionseverywhere.utils.n.a
    public void a(View view, float f2) {
        view.setTranslationZ(f2);
    }
}
