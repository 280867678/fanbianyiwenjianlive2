package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Objects;
import tencent.p020a0.C0820f;
import tencent.p020a0.ConstraintSet;

/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: a */
    public ConstraintSet f775a;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* renamed from: a */
    public final void m12365a() {
        Log.v("Constraints", " ################# init");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0105a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0105a(getContext(), attributeSet);
    }

    public ConstraintSet getConstraintSet() {
        if (this.f775a == null) {
            this.f775a = new ConstraintSet();
        }
        ConstraintSet cVar = this.f775a;
        Objects.requireNonNull(cVar);
        int childCount = getChildCount();
        cVar.f5158c.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0105a aVar = (C0105a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!cVar.f5157b || id != -1) {
                if (!cVar.f5158c.containsKey(Integer.valueOf(id))) {
                    cVar.f5158c.put(Integer.valueOf(id), new ConstraintSet.C0814a());
                }
                ConstraintSet.C0814a aVar2 = cVar.f5158c.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                    aVar2.m9937c(id, aVar);
                    if (constraintHelper instanceof Barrier) {
                        ConstraintSet.C0815b bVar = aVar2.f5162d;
                        bVar.f5199d0 = 1;
                        Barrier barrier = (Barrier) constraintHelper;
                        bVar.f5195b0 = barrier.getType();
                        aVar2.f5162d.f5201e0 = barrier.getReferencedIds();
                        aVar2.f5162d.f5197c0 = barrier.getMargin();
                    }
                }
                aVar2.m9937c(id, aVar);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
        return this.f775a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C0102a(layoutParams);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12365a();
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12365a();
        super.setVisibility(8);
    }

    /* renamed from: androidx.constraintlayout.widget.Constraints$a */
    /* loaded from: classes.dex */
    public static class C0105a extends ConstraintLayout.C0102a {

        /* renamed from: m0 */
        public float f776m0;

        /* renamed from: n0 */
        public boolean f777n0;

        /* renamed from: o0 */
        public float f778o0;

        /* renamed from: p0 */
        public float f779p0;

        /* renamed from: q0 */
        public float f780q0;

        /* renamed from: r0 */
        public float f781r0;

        /* renamed from: s0 */
        public float f782s0;

        /* renamed from: t0 */
        public float f783t0;

        /* renamed from: u0 */
        public float f784u0;

        /* renamed from: v0 */
        public float f785v0;

        /* renamed from: w0 */
        public float f786w0;

        /* renamed from: x0 */
        public float f787x0;

        /* renamed from: y0 */
        public float f788y0;

        public C0105a(int i, int i2) {
            super(i, i2);
            this.f776m0 = 1.0f;
            this.f777n0 = false;
            this.f778o0 = 0.0f;
            this.f779p0 = 0.0f;
            this.f780q0 = 0.0f;
            this.f781r0 = 0.0f;
            this.f782s0 = 1.0f;
            this.f783t0 = 1.0f;
            this.f784u0 = 0.0f;
            this.f785v0 = 0.0f;
            this.f786w0 = 0.0f;
            this.f787x0 = 0.0f;
            this.f788y0 = 0.0f;
        }

        public C0105a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f776m0 = 1.0f;
            this.f777n0 = false;
            this.f778o0 = 0.0f;
            this.f779p0 = 0.0f;
            this.f780q0 = 0.0f;
            this.f781r0 = 0.0f;
            this.f782s0 = 1.0f;
            this.f783t0 = 1.0f;
            this.f784u0 = 0.0f;
            this.f785v0 = 0.0f;
            this.f786w0 = 0.0f;
            this.f787x0 = 0.0f;
            this.f788y0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5258d);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 15) {
                    this.f776m0 = obtainStyledAttributes.getFloat(index, this.f776m0);
                } else if (index == 28) {
                    this.f778o0 = obtainStyledAttributes.getFloat(index, this.f778o0);
                    this.f777n0 = true;
                } else if (index == 23) {
                    this.f780q0 = obtainStyledAttributes.getFloat(index, this.f780q0);
                } else if (index == 24) {
                    this.f781r0 = obtainStyledAttributes.getFloat(index, this.f781r0);
                } else if (index == 22) {
                    this.f779p0 = obtainStyledAttributes.getFloat(index, this.f779p0);
                } else if (index == 20) {
                    this.f782s0 = obtainStyledAttributes.getFloat(index, this.f782s0);
                } else if (index == 21) {
                    this.f783t0 = obtainStyledAttributes.getFloat(index, this.f783t0);
                } else if (index == 16) {
                    this.f784u0 = obtainStyledAttributes.getFloat(index, this.f784u0);
                } else if (index == 17) {
                    this.f785v0 = obtainStyledAttributes.getFloat(index, this.f785v0);
                } else if (index == 18) {
                    this.f786w0 = obtainStyledAttributes.getFloat(index, this.f786w0);
                } else if (index == 19) {
                    this.f787x0 = obtainStyledAttributes.getFloat(index, this.f787x0);
                } else if (index == 27) {
                    this.f788y0 = obtainStyledAttributes.getFloat(index, this.f788y0);
                }
            }
        }
    }
}
