package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.x */
/* loaded from: classes.dex */
class RTLRowsCreator implements ILayouterCreator {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11873a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RTLRowsCreator(RecyclerView.AbstractC0938f fVar) {
        this.f11873a = fVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: a */
    public Rect mo32077a(AnchorViewState anchorViewState) {
        Rect d = anchorViewState.m32236d();
        return new Rect(d == null ? 0 : d.right, d == null ? 0 : d.top, 0, d == null ? 0 : d.bottom);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: a */
    public AbstractLayouter.AbstractC1773a mo32078a() {
        return RTLUpLayouter.m32070D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: b */
    public AbstractLayouter.AbstractC1773a mo32076b() {
        return RTLDownLayouter.m32080D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: b */
    public Rect mo32075b(AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect d = anchorViewState.m32236d();
        if (d == null) {
            i = anchorViewState.m32237c().intValue() == 0 ? this.f11873a.getPaddingTop() : 0;
        } else {
            i = d.top;
        }
        int paddingRight = d == null ? this.f11873a.getPaddingRight() : d.right;
        if (d == null) {
            i2 = anchorViewState.m32237c().intValue() == 0 ? this.f11873a.getPaddingBottom() : 0;
        } else {
            i2 = d.bottom;
        }
        return new Rect(0, i, paddingRight, i2);
    }
}
