package com.beloo.widget.chipslayoutmanager.p124b;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.c */
/* loaded from: classes.dex */
class ColumnSquare extends Square {
    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: c */
    public final int mo31994c() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColumnSquare(RecyclerView.AbstractC0938f fVar) {
        super(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: a */
    public final int mo31996a() {
        return this.f11815a.getWidth();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: b */
    public final int mo31995b() {
        return this.f11815a.getHeight() - this.f11815a.getPaddingBottom();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: d */
    public final int mo31993d() {
        return this.f11815a.getPaddingTop();
    }
}
