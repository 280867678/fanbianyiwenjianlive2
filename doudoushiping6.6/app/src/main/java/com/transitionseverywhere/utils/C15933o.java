package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.C15927n;
import java.lang.reflect.Method;

@TargetApi(21)
/* renamed from: com.transitionseverywhere.utils.o */
/* loaded from: classes5.dex */
class C15933o extends C15927n.C15932e {

    /* renamed from: a */
    private static final Class f49459a = C15915j.m24839a("android.view.GhostView");

    /* renamed from: b */
    private static final Method f49460b = C15915j.m24848a(f49459a, "addGhost", View.class, ViewGroup.class, Matrix.class);

    /* renamed from: c */
    private static final Method f49461c = C15915j.m24848a(f49459a, "removeGhost", View.class);

    /* renamed from: d */
    private static final Method f49462d = C15915j.m24848a(View.class, "transformMatrixToGlobal", Matrix.class);

    /* renamed from: e */
    private static final Method f49463e = C15915j.m24848a(View.class, "transformMatrixToLocal", Matrix.class);

    /* renamed from: f */
    private static final Method f49464f = C15915j.m24848a(View.class, "setAnimationMatrix", Matrix.class);

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: a */
    public void mo24783a(View view, Matrix matrix) {
        C15915j.m24845a(view, (Object) null, f49462d, matrix);
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: b */
    public void mo24780b(View view, Matrix matrix) {
        C15915j.m24845a(view, (Object) null, f49463e, matrix);
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: c */
    public void mo24778c(View view, Matrix matrix) {
        C15915j.m24845a(view, (Object) null, f49464f, matrix);
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: a */
    public View mo24782a(View view, ViewGroup viewGroup, Matrix matrix) {
        return (View) C15915j.m24843a(null, null, f49460b, view, viewGroup, matrix);
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: e */
    public void mo24776e(View view) {
        C15915j.m24845a(view, (Object) null, f49461c, view);
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: a */
    public void mo24781a(View view, String str) {
        view.setTransitionName(str);
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: c */
    public String mo24779c(View view) {
        return view.getTransitionName();
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: d */
    public float mo24777d(View view) {
        return view.getTranslationZ();
    }

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: a */
    public void mo24784a(View view, float f) {
        view.setTranslationZ(f);
    }
}
