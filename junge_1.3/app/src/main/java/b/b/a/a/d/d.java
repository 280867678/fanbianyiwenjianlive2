package b.b.a.a.d;

import a.h.j.w.d;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes.dex */
public class d implements a.h.j.w.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f2056a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f2057b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f2058c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2059d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f2060e;

    public d(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        this.f2060e = baseBehavior;
        this.f2056a = coordinatorLayout;
        this.f2057b = appBarLayout;
        this.f2058c = view;
        this.f2059d = i;
    }

    @Override // a.h.j.w.d
    public boolean a(View view, d.a aVar) {
        this.f2060e.L(this.f2056a, this.f2057b, this.f2058c, this.f2059d, new int[]{0, 0});
        return true;
    }
}
