package android.support.design.transformation;

import android.content.Context;
import android.support.design.p019d.ExpandableWidget;
import android.support.design.widget.CoordinatorLayout;
import android.support.p025v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0176b<View> {

    /* renamed from: a */
    private int f1011a = 0;

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public abstract boolean mo3536a(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* renamed from: a */
    protected abstract boolean mo25437a(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo24943a(CoordinatorLayout coordinatorLayout, final View view, int i) {
        final ExpandableWidget a;
        if (ViewCompat.m23651w(view) || (a = m25461a(coordinatorLayout, view)) == null || !m25460a(a.mo25227a())) {
            return false;
        }
        this.f1011a = a.mo25227a() ? 1 : 2;
        final int i2 = this.f1011a;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: android.support.design.transformation.ExpandableBehavior.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                if (ExpandableBehavior.this.f1011a == i2) {
                    ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                    ExpandableWidget bVar = a;
                    expandableBehavior.mo25437a((View) bVar, view, bVar.mo25227a(), false);
                }
                return false;
            }
        });
        return false;
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: b */
    public boolean mo3534b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        ExpandableWidget bVar = (ExpandableWidget) view2;
        if (!m25460a(bVar.mo25227a())) {
            return false;
        }
        this.f1011a = bVar.mo25227a() ? 1 : 2;
        return mo25437a((View) bVar, view, bVar.mo25227a(), true);
    }

    /* renamed from: a */
    protected ExpandableWidget m25461a(CoordinatorLayout coordinatorLayout, View view) {
        List<View> c = coordinatorLayout.m25286c(view);
        int size = c.size();
        for (int i = 0; i < size; i++) {
            View view2 = c.get(i);
            if (mo3536a(coordinatorLayout, view, view2)) {
                return (ExpandableWidget) view2;
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m25460a(boolean z) {
        if (!z) {
            return this.f1011a == 1;
        }
        int i = this.f1011a;
        return i == 0 || i == 2;
    }
}
