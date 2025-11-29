package p067e.p471v.p472g;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import p067e.p471v.p472g.ViewUtils;

@TargetApi(21)
/* renamed from: e.v.g.l */
/* loaded from: classes2.dex */
public class ViewUtilsLollipop extends ViewUtils.C6101e {

    /* renamed from: d */
    public static final Class f20464d = ReflectionUtils.m881a("android.view.GhostView");

    /* renamed from: e */
    public static final Method f20465e = ReflectionUtils.m888a(View.class, "transformMatrixToGlobal", Matrix.class);

    /* renamed from: f */
    public static final Method f20466f = ReflectionUtils.m888a(View.class, "transformMatrixToLocal", Matrix.class);

    static {
        ReflectionUtils.m888a(f20464d, "addGhost", View.class, ViewGroup.class, Matrix.class);
        ReflectionUtils.m888a(f20464d, "removeGhost", View.class);
        ReflectionUtils.m888a(View.class, "setAnimationMatrix", Matrix.class);
    }

    @Override // p067e.p471v.p472g.ViewUtils.C6097a
    /* renamed from: a */
    public void mo844a(View view, Matrix matrix) {
        ReflectionUtils.m885a(view, (Object) null, f20465e, matrix);
    }

    @Override // p067e.p471v.p472g.ViewUtils.C6097a
    /* renamed from: b */
    public void mo842b(View view, Matrix matrix) {
        ReflectionUtils.m885a(view, (Object) null, f20466f, matrix);
    }

    @Override // p067e.p471v.p472g.ViewUtils.C6097a
    /* renamed from: b */
    public String mo843b(View view) {
        return view.getTransitionName();
    }
}
