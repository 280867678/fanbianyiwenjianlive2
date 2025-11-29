package com.beloo.widget.chipslayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p124b.IStateFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.n */
/* loaded from: classes.dex */
public class VerticalScrollingController extends ScrollingController implements IScrollingController {

    /* renamed from: b */
    private ChipsLayoutManager f11918b;

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public boolean mo31950b() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VerticalScrollingController(ChipsLayoutManager chipsLayoutManager, IStateFactory mVar, ScrollingController.AbstractC1793a aVar) {
        super(chipsLayoutManager, mVar, aVar);
        this.f11918b = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public RecyclerView.AbstractC0953p mo31952a(@NonNull Context context, final int i, final int i2, final AnchorViewState anchorViewState) {
        return new LinearSmoothScroller(context) { // from class: com.beloo.widget.chipslayoutmanager.n.1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0953p
            public PointF computeScrollVectorForPosition(int i3) {
                return new PointF(0.0f, i > anchorViewState.m32237c().intValue() ? 1.0f : -1.0f);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0953p
            public void onTargetFound(View view, RecyclerView.C0956q qVar, RecyclerView.AbstractC0953p.C0954a aVar) {
                super.onTargetFound(view, qVar, aVar);
                aVar.m36652a(0, VerticalScrollingController.this.f11918b.getDecoratedTop(view) - VerticalScrollingController.this.f11918b.getPaddingTop(), i2, new LinearInterpolator());
            }
        };
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public boolean mo31954a() {
        this.f11912a.mo32155f();
        if (this.f11918b.getChildCount() <= 0) {
            return false;
        }
        int decoratedTop = this.f11918b.getDecoratedTop(this.f11912a.mo32154g());
        int decoratedBottom = this.f11918b.getDecoratedBottom(this.f11912a.mo32153h());
        if (this.f11912a.mo32150k().intValue() != 0 || this.f11912a.mo32149l().intValue() != this.f11918b.getItemCount() - 1 || decoratedTop < this.f11918b.getPaddingTop() || decoratedBottom > this.f11918b.getHeight() - this.f11918b.getPaddingBottom()) {
            return this.f11918b.mo31979b();
        }
        return false;
    }

    @Override // com.beloo.widget.chipslayoutmanager.ScrollingController
    /* renamed from: a */
    void mo31953a(int i) {
        this.f11918b.offsetChildrenVertical(i);
    }
}
