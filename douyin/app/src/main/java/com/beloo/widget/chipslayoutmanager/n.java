package com.beloo.widget.chipslayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.l;
import com.beloo.widget.chipslayoutmanager.p.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VerticalScrollingController.java */
/* loaded from: classes.dex */
public class n extends l implements j {
    private ChipsLayoutManager e;

    /* compiled from: VerticalScrollingController.java */
    /* loaded from: classes.dex */
    class a extends q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AnchorViewState f3267a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f3268b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f3269c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, AnchorViewState anchorViewState, int i, int i2) {
            super(context);
            this.f3267a = anchorViewState;
            this.f3268b = i;
            this.f3269c = i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.w
        public PointF computeScrollVectorForPosition(int i) {
            return new PointF(0.0f, this.f3268b > this.f3267a.b().intValue() ? 1.0f : -1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.q, androidx.recyclerview.widget.RecyclerView.w
        public void onTargetFound(View view, RecyclerView.x xVar, RecyclerView.w.a aVar) {
            super.onTargetFound(view, xVar, aVar);
            aVar.a(0, n.this.e.getDecoratedTop(view) - n.this.e.getPaddingTop(), this.f3269c, new LinearInterpolator());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(ChipsLayoutManager chipsLayoutManager, m mVar, l.a aVar) {
        super(chipsLayoutManager, mVar, aVar);
        this.e = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.l
    void b(int i) {
        this.e.offsetChildrenVertical(i);
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public boolean b() {
        return false;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public RecyclerView.w a(@NonNull Context context, int i, int i2, AnchorViewState anchorViewState) {
        return new a(context, anchorViewState, i, i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public boolean a() {
        this.f3264d.l();
        if (this.e.getChildCount() <= 0) {
            return false;
        }
        int decoratedTop = this.e.getDecoratedTop(this.f3264d.j());
        int decoratedBottom = this.e.getDecoratedBottom(this.f3264d.i());
        if (this.f3264d.g().intValue() != 0 || this.f3264d.m().intValue() != this.e.getItemCount() - 1 || decoratedTop < this.e.getPaddingTop() || decoratedBottom > this.e.getHeight() - this.e.getPaddingBottom()) {
            return this.e.b();
        }
        return false;
    }
}
