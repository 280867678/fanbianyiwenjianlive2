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
import com.beloo.widget.chipslayoutmanager.p117b.IStateFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.d */
/* loaded from: classes.dex */
public class HorizontalScrollingController extends ScrollingController implements IScrollingController {

    /* renamed from: b */
    private ChipsLayoutManager f10377b;

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public boolean mo28105a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HorizontalScrollingController(ChipsLayoutManager chipsLayoutManager, IStateFactory mVar, ScrollingController.AbstractC1581a aVar) {
        super(chipsLayoutManager, mVar, aVar);
        this.f10377b = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public RecyclerView.AbstractC0826q mo28103a(@NonNull Context context, final int i, final int i2, final AnchorViewState anchorViewState) {
        return new LinearSmoothScroller(context) { // from class: com.beloo.widget.chipslayoutmanager.d.1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q
            /* renamed from: d */
            public PointF mo24098d(int i3) {
                return new PointF(i > anchorViewState.m28389c().intValue() ? 1.0f : -1.0f, 0.0f);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0826q
            /* renamed from: a */
            public void mo28100a(View view, RecyclerView.C0829r rVar, RecyclerView.AbstractC0826q.C0827a aVar) {
                super.mo28100a(view, rVar, aVar);
                aVar.m32637a(HorizontalScrollingController.this.f10377b.m32726o(view) - HorizontalScrollingController.this.f10377b.m32820L(), 0, i2, new LinearInterpolator());
            }
        };
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public boolean mo28101b() {
        this.f10382a.mo28307f();
        if (this.f10377b.m32825G() <= 0) {
            return false;
        }
        int o = this.f10377b.m32726o(this.f10382a.mo28304i());
        int q = this.f10377b.m32724q(this.f10382a.mo28303j());
        if (this.f10382a.mo28302k().intValue() != 0 || this.f10382a.mo28301l().intValue() != this.f10377b.mo28462U() - 1 || o < this.f10377b.m32820L() || q > this.f10377b.m32822J() - this.f10377b.m32818N()) {
            return this.f10377b.mo28129c();
        }
        return false;
    }

    @Override // com.beloo.widget.chipslayoutmanager.ScrollingController
    /* renamed from: a */
    void mo28104a(int i) {
        this.f10377b.mo32503k(i);
    }
}
