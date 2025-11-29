package b.b.a.a.d;

import a.h.j.w.d;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes.dex */
public class e implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f2061a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f2062b;

    public e(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, boolean z) {
        this.f2061a = appBarLayout;
        this.f2062b = z;
    }

    @Override // a.h.j.w.d
    public boolean a(View view, d.a aVar) {
        this.f2061a.setExpanded(this.f2062b);
        return true;
    }
}
