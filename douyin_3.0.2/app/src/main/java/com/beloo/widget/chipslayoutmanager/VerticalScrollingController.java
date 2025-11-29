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
/* renamed from: com.beloo.widget.chipslayoutmanager.n */
/* loaded from: classes.dex */
public class VerticalScrollingController extends ScrollingController implements IScrollingController {

    /* renamed from: b */
    private ChipsLayoutManager f10388b;

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public boolean mo28101b() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VerticalScrollingController(ChipsLayoutManager chipsLayoutManager, IStateFactory mVar, ScrollingController.AbstractC1581a aVar) {
        super(chipsLayoutManager, mVar, aVar);
        this.f10388b = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public RecyclerView.AbstractC0826q mo28103a(@NonNull Context context, final int i, final int i2, final AnchorViewState anchorViewState) {
        return new LinearSmoothScroller(context) { // from class: com.beloo.widget.chipslayoutmanager.n.1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q
            /* renamed from: d */
            public PointF mo24098d(int i3) {
                return new PointF(0.0f, i > anchorViewState.m28389c().intValue() ? 1.0f : -1.0f);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0826q
            /* renamed from: a */
            public void mo28100a(View view, RecyclerView.C0829r rVar, RecyclerView.AbstractC0826q.C0827a aVar) {
                super.mo28100a(view, rVar, aVar);
                aVar.m32637a(0, VerticalScrollingController.this.f10388b.m32725p(view) - VerticalScrollingController.this.f10388b.m32819M(), i2, new LinearInterpolator());
            }
        };
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public boolean mo28105a() {
        this.f10382a.mo28307f();
        if (this.f10388b.m32825G() <= 0) {
            return false;
        }
        int p = this.f10388b.m32725p(this.f10382a.mo28306g());
        int r = this.f10388b.m32723r(this.f10382a.mo28305h());
        if (this.f10382a.mo28302k().intValue() != 0 || this.f10382a.mo28301l().intValue() != this.f10388b.mo28462U() - 1 || p < this.f10388b.m32819M() || r > this.f10388b.m32821K() - this.f10388b.m32817O()) {
            return this.f10388b.mo28129c();
        }
        return false;
    }

    @Override // com.beloo.widget.chipslayoutmanager.ScrollingController
    /* renamed from: a */
    void mo28104a(int i) {
        this.f10388b.mo32501l(i);
    }
}
