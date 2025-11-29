package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import p006b.p028g.p038l.C1132w;
import p006b.p057p.C1248c;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes.dex */
class C0741j implements AbstractC0740i {

    /* renamed from: a */
    static final AbstractC0740i f3827a = new C0741j();

    C0741j() {
    }

    /* renamed from: e */
    private static float m4281e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float m6336w = C1132w.m6336w(childAt);
                if (m6336w > f) {
                    f = m6336w;
                }
            }
        }
        return f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0740i
    /* renamed from: a */
    public void mo4513a(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            int i = C1248c.f6111a;
            Object tag = view.getTag(i);
            if (tag instanceof Float) {
                C1132w.m6335v0(view, ((Float) tag).floatValue());
            }
            view.setTag(i, null);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.AbstractC0740i
    /* renamed from: b */
    public void mo4514b(View view) {
    }

    @Override // androidx.recyclerview.widget.AbstractC0740i
    /* renamed from: c */
    public void mo4515c(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }

    @Override // androidx.recyclerview.widget.AbstractC0740i
    /* renamed from: d */
    public void mo4516d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 21 && z) {
            int i2 = C1248c.f6111a;
            if (view.getTag(i2) == null) {
                Float valueOf = Float.valueOf(C1132w.m6336w(view));
                C1132w.m6335v0(view, m4281e(recyclerView, view) + 1.0f);
                view.setTag(i2, valueOf);
            }
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }
}
