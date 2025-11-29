package e.v.g;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import e.v.g.k;
import java.lang.reflect.Method;

/* compiled from: ViewUtilsLollipop.java */
@TargetApi(21)
/* loaded from: classes2.dex */
public class l extends k.e {

    /* renamed from: d  reason: collision with root package name */
    public static final Class f14201d = g.a("android.view.GhostView");

    /* renamed from: e  reason: collision with root package name */
    public static final Method f14202e = g.a(View.class, "transformMatrixToGlobal", Matrix.class);

    /* renamed from: f  reason: collision with root package name */
    public static final Method f14203f = g.a(View.class, "transformMatrixToLocal", Matrix.class);

    static {
        g.a(f14201d, "addGhost", View.class, ViewGroup.class, Matrix.class);
        g.a(f14201d, "removeGhost", View.class);
        g.a(View.class, "setAnimationMatrix", Matrix.class);
    }

    @Override // e.v.g.k.a
    public void a(View view, Matrix matrix) {
        g.a(view, (Object) null, f14202e, matrix);
    }

    @Override // e.v.g.k.a
    public void b(View view, Matrix matrix) {
        g.a(view, (Object) null, f14203f, matrix);
    }

    @Override // e.v.g.k.a
    public String b(View view) {
        return view.getTransitionName();
    }
}
