package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import p006b.p028g.p038l.C1158w;
import p006b.p057p.C1274c;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes.dex */
class C0765j implements AbstractC0764i {

    /* renamed from: a */
    static final AbstractC0764i f3878a = new C0765j();

    C0765j() {
    }

    /* renamed from: e */
    private static float m24178e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float m22557w = C1158w.m22557w(childAt);
                if (m22557w > f) {
                    f = m22557w;
                }
            }
        }
        return f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0764i
    /* renamed from: a */
    public void mo24182a(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            int i = C1274c.f6104a;
            Object tag = view.getTag(i);
            if (tag instanceof Float) {
                C1158w.m22558v0(view, ((Float) tag).floatValue());
            }
            view.setTag(i, null);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.AbstractC0764i
    /* renamed from: b */
    public void mo24181b(View view) {
    }

    @Override // androidx.recyclerview.widget.AbstractC0764i
    /* renamed from: c */
    public void mo24180c(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }

    @Override // androidx.recyclerview.widget.AbstractC0764i
    /* renamed from: d */
    public void mo24179d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 21 && z) {
            int i2 = C1274c.f6104a;
            if (view.getTag(i2) == null) {
                Float valueOf = Float.valueOf(C1158w.m22557w(view));
                C1158w.m22558v0(view, m24178e(recyclerView, view) + 1.0f);
                view.setTag(i2, valueOf);
            }
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }
}
