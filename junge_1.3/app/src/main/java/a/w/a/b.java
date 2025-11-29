package a.w.a;

import a.h.j.j;
import a.h.j.m;
import a.h.j.v;
import android.graphics.Rect;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes.dex */
public class b implements j {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f1538a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPager f1539b;

    public b(ViewPager viewPager) {
        this.f1539b = viewPager;
    }

    @Override // a.h.j.j
    public v a(View view, v vVar) {
        v q = m.q(view, vVar);
        if (q.e()) {
            return q;
        }
        Rect rect = this.f1538a;
        rect.left = q.b();
        rect.top = q.d();
        rect.right = q.c();
        rect.bottom = q.a();
        int childCount = this.f1539b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            v d2 = m.d(this.f1539b.getChildAt(i), q);
            rect.left = Math.min(d2.b(), rect.left);
            rect.top = Math.min(d2.d(), rect.top);
            rect.right = Math.min(d2.c(), rect.right);
            rect.bottom = Math.min(d2.a(), rect.bottom);
        }
        return q.f(rect.left, rect.top, rect.right, rect.bottom);
    }
}
