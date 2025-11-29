package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.q */
/* loaded from: classes.dex */
class LTRRowsCreator implements ILayouterCreator {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11850a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LTRRowsCreator(RecyclerView.AbstractC0938f fVar) {
        this.f11850a = fVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: a */
    public Rect mo32077a(AnchorViewState anchorViewState) {
        Rect d = anchorViewState.m32236d();
        return new Rect(0, d == null ? 0 : d.top, d == null ? 0 : d.left, d == null ? 0 : d.bottom);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: b */
    public Rect mo32075b(AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect d = anchorViewState.m32236d();
        int paddingLeft = d == null ? this.f11850a.getPaddingLeft() : d.left;
        if (d == null) {
            i = anchorViewState.m32237c().intValue() == 0 ? this.f11850a.getPaddingTop() : 0;
        } else {
            i = d.top;
        }
        if (d == null) {
            i2 = anchorViewState.m32237c().intValue() == 0 ? this.f11850a.getPaddingBottom() : 0;
        } else {
            i2 = d.bottom;
        }
        return new Rect(paddingLeft, i, 0, i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: a */
    public AbstractLayouter.AbstractC1773a mo32078a() {
        return LTRUpLayouter.m32110D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: b */
    public AbstractLayouter.AbstractC1773a mo32076b() {
        return LTRDownLayouter.m32112D();
    }
}
