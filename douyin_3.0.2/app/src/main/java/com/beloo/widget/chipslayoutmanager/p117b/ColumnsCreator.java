package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.d */
/* loaded from: classes.dex */
class ColumnsCreator implements ILayouterCreator {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10314a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColumnsCreator(RecyclerView.AbstractC0811g gVar) {
        this.f10314a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: a */
    public AbstractLayouter.AbstractC1561a mo28229a() {
        return LeftLayouter.m28249D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: b */
    public AbstractLayouter.AbstractC1561a mo28227b() {
        return RightLayouter.m28330D();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: a */
    public Rect mo28228a(@NonNull AnchorViewState anchorViewState) {
        Rect d = anchorViewState.m28388d();
        return new Rect(d == null ? 0 : d.left, 0, d == null ? 0 : d.right, d == null ? 0 : d.top);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterCreator
    /* renamed from: b */
    public Rect mo28226b(@NonNull AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect d = anchorViewState.m28388d();
        if (d == null) {
            i = anchorViewState.m28389c().intValue() == 0 ? this.f10314a.m32820L() : 0;
        } else {
            i = d.left;
        }
        int M = d == null ? this.f10314a.m32819M() : d.top;
        if (d == null) {
            i2 = anchorViewState.m28389c().intValue() == 0 ? this.f10314a.m32818N() : 0;
        } else {
            i2 = d.right;
        }
        return new Rect(i, M, i2, 0);
    }
}
