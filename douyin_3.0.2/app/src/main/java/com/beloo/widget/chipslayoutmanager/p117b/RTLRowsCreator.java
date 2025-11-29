package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.x */
/* loaded from: classes.dex */
class RTLRowsCreator implements ILayouterCreator {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10343a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RTLRowsCreator(RecyclerView.AbstractC0811g gVar) {
        this.f10343a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: a */
    public Rect mo28228a(AnchorViewState anchorViewState) {
        Rect d = anchorViewState.m28388d();
        return new Rect(d == null ? 0 : d.right, d == null ? 0 : d.top, 0, d == null ? 0 : d.bottom);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: a */
    public AbstractLayouter.AbstractC1561a mo28229a() {
        return RTLUpLayouter.m28221D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: b */
    public AbstractLayouter.AbstractC1561a mo28227b() {
        return RTLDownLayouter.m28231D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: b */
    public Rect mo28226b(AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect d = anchorViewState.m28388d();
        if (d == null) {
            i = anchorViewState.m28389c().intValue() == 0 ? this.f10343a.m32819M() : 0;
        } else {
            i = d.top;
        }
        int N = d == null ? this.f10343a.m32818N() : d.right;
        if (d == null) {
            i2 = anchorViewState.m28389c().intValue() == 0 ? this.f10343a.m32817O() : 0;
        } else {
            i2 = d.bottom;
        }
        return new Rect(0, i, N, i2);
    }
}
