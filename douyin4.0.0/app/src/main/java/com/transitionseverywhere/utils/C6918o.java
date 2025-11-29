package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.C6912n;
import java.lang.reflect.Method;

/* compiled from: ViewUtilsLollipop.java */
@TargetApi(21)
/* renamed from: com.transitionseverywhere.utils.o */
/* loaded from: classes2.dex */
class C6918o extends C6912n.C6917e {

    /* renamed from: a */
    private static final Class f34788a = ReflectionUtils.m4437a("android.view.GhostView");

    /* renamed from: b */
    private static final Method f34789b = ReflectionUtils.m4446a(f34788a, "addGhost", View.class, ViewGroup.class, Matrix.class);

    /* renamed from: c */
    private static final Method f34790c = ReflectionUtils.m4446a(f34788a, "removeGhost", View.class);

    /* renamed from: d */
    private static final Method f34791d = ReflectionUtils.m4446a(View.class, "transformMatrixToGlobal", Matrix.class);

    /* renamed from: e */
    private static final Method f34792e = ReflectionUtils.m4446a(View.class, "transformMatrixToLocal", Matrix.class);

    /* renamed from: f */
    private static final Method f34793f = ReflectionUtils.m4446a(View.class, "setAnimationMatrix", Matrix.class);

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: a */
    public void mo4381a(View view, Matrix matrix) {
        ReflectionUtils.m4443a(view, (Object) null, f34791d, matrix);
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: b */
    public void mo4378b(View view, Matrix matrix) {
        ReflectionUtils.m4443a(view, (Object) null, f34792e, matrix);
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: c */
    public void mo4376c(View view, Matrix matrix) {
        ReflectionUtils.m4443a(view, (Object) null, f34793f, matrix);
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: a */
    public View mo4380a(View view, ViewGroup viewGroup, Matrix matrix) {
        return (View) ReflectionUtils.m4441a(null, null, f34789b, view, viewGroup, matrix);
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: e */
    public void mo4374e(View view) {
        ReflectionUtils.m4443a(view, (Object) null, f34790c, view);
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: a */
    public void mo4379a(View view, String str) {
        view.setTransitionName(str);
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: c */
    public String mo4377c(View view) {
        return view.getTransitionName();
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: d */
    public float mo4375d(View view) {
        return view.getTranslationZ();
    }

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: a */
    public void mo4382a(View view, float f) {
        view.setTranslationZ(f);
    }
}
