package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import p006b.p028g.p038l.C1150w;
import p006b.p057p.C1266c;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes.dex */
class C0758j implements AbstractC0757i {

    /* renamed from: a */
    static final AbstractC0757i f3833a = new C0758j();

    C0758j() {
    }

    /* renamed from: e */
    private static float m23176e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float m21512w = C1150w.m21512w(childAt);
                if (m21512w > f) {
                    f = m21512w;
                }
            }
        }
        return f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0757i
    /* renamed from: a */
    public void mo23180a(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            int i = C1266c.f6117a;
            Object tag = view.getTag(i);
            if (tag instanceof Float) {
                C1150w.m21513v0(view, ((Float) tag).floatValue());
            }
            view.setTag(i, null);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.AbstractC0757i
    /* renamed from: b */
    public void mo23179b(View view) {
    }

    @Override // androidx.recyclerview.widget.AbstractC0757i
    /* renamed from: c */
    public void mo23178c(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }

    @Override // androidx.recyclerview.widget.AbstractC0757i
    /* renamed from: d */
    public void mo23177d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 21 && z) {
            int i2 = C1266c.f6117a;
            if (view.getTag(i2) == null) {
                Float valueOf = Float.valueOf(C1150w.m21512w(view));
                C1150w.m21513v0(view, m23176e(recyclerView, view) + 1.0f);
                view.setTag(i2, valueOf);
            }
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }
}
