package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.d */
/* loaded from: classes.dex */
class ColumnsCreator implements ILayouterCreator {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11844a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColumnsCreator(RecyclerView.AbstractC0938f fVar) {
        this.f11844a = fVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: a */
    public AbstractLayouter.AbstractC1773a mo32078a() {
        return LeftLayouter.m32097D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: b */
    public AbstractLayouter.AbstractC1773a mo32076b() {
        return RightLayouter.m32178D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: a */
    public Rect mo32077a(@NonNull AnchorViewState anchorViewState) {
        Rect d = anchorViewState.m32236d();
        return new Rect(d == null ? 0 : d.left, 0, d == null ? 0 : d.right, d == null ? 0 : d.top);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterCreator
    /* renamed from: b */
    public Rect mo32075b(@NonNull AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect d = anchorViewState.m32236d();
        if (d == null) {
            i = anchorViewState.m32237c().intValue() == 0 ? this.f11844a.getPaddingLeft() : 0;
        } else {
            i = d.left;
        }
        int paddingTop = d == null ? this.f11844a.getPaddingTop() : d.top;
        if (d == null) {
            i2 = anchorViewState.m32237c().intValue() == 0 ? this.f11844a.getPaddingRight() : 0;
        } else {
            i2 = d.right;
        }
        return new Rect(i, paddingTop, i2, 0);
    }
}
