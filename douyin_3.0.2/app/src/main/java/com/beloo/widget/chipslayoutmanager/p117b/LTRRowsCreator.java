package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.q */
/* loaded from: classes.dex */
class LTRRowsCreator implements ILayouterCreator {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10320a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LTRRowsCreator(RecyclerView.AbstractC0811g gVar) {
        this.f10320a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: a */
    public Rect mo28228a(AnchorViewState anchorViewState) {
        Rect d = anchorViewState.m28388d();
        return new Rect(0, d == null ? 0 : d.top, d == null ? 0 : d.left, d == null ? 0 : d.bottom);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: b */
    public Rect mo28226b(AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect d = anchorViewState.m28388d();
        int L = d == null ? this.f10320a.m32820L() : d.left;
        if (d == null) {
            i = anchorViewState.m28389c().intValue() == 0 ? this.f10320a.m32819M() : 0;
        } else {
            i = d.top;
        }
        if (d == null) {
            i2 = anchorViewState.m28389c().intValue() == 0 ? this.f10320a.m32817O() : 0;
        } else {
            i2 = d.bottom;
        }
        return new Rect(L, i, 0, i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: a */
    public AbstractLayouter.AbstractC1561a mo28229a() {
        return LTRUpLayouter.m28262D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: b */
    public AbstractLayouter.AbstractC1561a mo28227b() {
        return LTRDownLayouter.m28264D();
    }
}
