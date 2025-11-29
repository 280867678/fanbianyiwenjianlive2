package com.beloo.widget.chipslayoutmanager.p124b;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.ab */
/* loaded from: classes.dex */
class RowSquare extends Square {
    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: d */
    public final int mo31993d() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RowSquare(RecyclerView.AbstractC0938f fVar) {
        super(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: a */
    public final int mo31996a() {
        return this.f11815a.getWidth() - this.f11815a.getPaddingRight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: b */
    public final int mo31995b() {
        return this.f11815a.getHeight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: c */
    public final int mo31994c() {
        return this.f11815a.getPaddingLeft();
    }
}
