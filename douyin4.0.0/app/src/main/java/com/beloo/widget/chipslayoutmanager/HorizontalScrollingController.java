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
/* renamed from: com.beloo.widget.chipslayoutmanager.d */
/* loaded from: classes.dex */
public class HorizontalScrollingController extends ScrollingController implements IScrollingController {

    /* renamed from: b */
    private ChipsLayoutManager f11907b;

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public boolean mo31954a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HorizontalScrollingController(ChipsLayoutManager chipsLayoutManager, IStateFactory mVar, ScrollingController.AbstractC1793a aVar) {
        super(chipsLayoutManager, mVar, aVar);
        this.f11907b = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public RecyclerView.AbstractC0953p mo31952a(@NonNull Context context, final int i, final int i2, final AnchorViewState anchorViewState) {
        return new LinearSmoothScroller(context) { // from class: com.beloo.widget.chipslayoutmanager.d.1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0953p
            public PointF computeScrollVectorForPosition(int i3) {
                return new PointF(i > anchorViewState.m32237c().intValue() ? 1.0f : -1.0f, 0.0f);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0953p
            public void onTargetFound(View view, RecyclerView.C0956q qVar, RecyclerView.AbstractC0953p.C0954a aVar) {
                super.onTargetFound(view, qVar, aVar);
                aVar.m36652a(HorizontalScrollingController.this.f11907b.getDecoratedLeft(view) - HorizontalScrollingController.this.f11907b.getPaddingLeft(), 0, i2, new LinearInterpolator());
            }
        };
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public boolean mo31950b() {
        this.f11912a.mo32155f();
        if (this.f11907b.getChildCount() <= 0) {
            return false;
        }
        int decoratedLeft = this.f11907b.getDecoratedLeft(this.f11912a.mo32152i());
        int decoratedRight = this.f11907b.getDecoratedRight(this.f11912a.mo32151j());
        if (this.f11912a.mo32150k().intValue() != 0 || this.f11912a.mo32149l().intValue() != this.f11907b.getItemCount() - 1 || decoratedLeft < this.f11907b.getPaddingLeft() || decoratedRight > this.f11907b.getWidth() - this.f11907b.getPaddingRight()) {
            return this.f11907b.mo31979b();
        }
        return false;
    }

    @Override // com.beloo.widget.chipslayoutmanager.ScrollingController
    /* renamed from: a */
    void mo31953a(int i) {
        this.f11907b.offsetChildrenHorizontal(i);
    }
}
