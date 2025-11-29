package b.b.a.a.d;

import a.h.j.m;
import android.view.View;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public final View f2077a;

    /* renamed from: b  reason: collision with root package name */
    public int f2078b;

    /* renamed from: c  reason: collision with root package name */
    public int f2079c;

    /* renamed from: d  reason: collision with root package name */
    public int f2080d;

    /* renamed from: e  reason: collision with root package name */
    public int f2081e;

    public i(View view) {
        this.f2077a = view;
    }

    public void a() {
        View view = this.f2077a;
        m.p(view, this.f2080d - (view.getTop() - this.f2078b));
        View view2 = this.f2077a;
        m.o(view2, this.f2081e - (view2.getLeft() - this.f2079c));
    }
}
