package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.C5840n;
import java.lang.reflect.Method;

/* compiled from: ViewUtilsLollipop.java */
@TargetApi(21)
/* renamed from: com.transitionseverywhere.utils.o */
/* loaded from: classes2.dex */
class C5846o extends C5840n.C5845e {

    /* renamed from: a */
    private static final Class f31155a = ReflectionUtils.m4521a("android.view.GhostView");

    /* renamed from: b */
    private static final Method f31156b = ReflectionUtils.m4530a(f31155a, "addGhost", View.class, ViewGroup.class, Matrix.class);

    /* renamed from: c */
    private static final Method f31157c = ReflectionUtils.m4530a(f31155a, "removeGhost", View.class);

    /* renamed from: d */
    private static final Method f31158d = ReflectionUtils.m4530a(View.class, "transformMatrixToGlobal", Matrix.class);

    /* renamed from: e */
    private static final Method f31159e = ReflectionUtils.m4530a(View.class, "transformMatrixToLocal", Matrix.class);

    /* renamed from: f */
    private static final Method f31160f = ReflectionUtils.m4530a(View.class, "setAnimationMatrix", Matrix.class);

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: a */
    public void mo4465a(View view, Matrix matrix) {
        ReflectionUtils.m4527a(view, (Object) null, f31158d, matrix);
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: b */
    public void mo4462b(View view, Matrix matrix) {
        ReflectionUtils.m4527a(view, (Object) null, f31159e, matrix);
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: c */
    public void mo4460c(View view, Matrix matrix) {
        ReflectionUtils.m4527a(view, (Object) null, f31160f, matrix);
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: a */
    public View mo4464a(View view, ViewGroup viewGroup, Matrix matrix) {
        return (View) ReflectionUtils.m4525a(null, null, f31156b, view, viewGroup, matrix);
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: e */
    public void mo4458e(View view) {
        ReflectionUtils.m4527a(view, (Object) null, f31157c, view);
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: a */
    public void mo4463a(View view, String str) {
        view.setTransitionName(str);
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: c */
    public String mo4461c(View view) {
        return view.getTransitionName();
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: d */
    public float mo4459d(View view) {
        return view.getTranslationZ();
    }

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: a */
    public void mo4466a(View view, float f) {
        view.setTranslationZ(f);
    }
}
