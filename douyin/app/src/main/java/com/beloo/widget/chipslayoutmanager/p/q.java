package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: LTRRowsCreator.java */
/* loaded from: classes.dex */
class q implements i {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.m f3321a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(RecyclerView.m mVar) {
        this.f3321a = mVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public Rect a(AnchorViewState anchorViewState) {
        Rect a2 = anchorViewState.a();
        return new Rect(0, a2 == null ? 0 : a2.top, a2 == null ? 0 : a2.left, a2 == null ? 0 : a2.bottom);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public Rect b(AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect a2 = anchorViewState.a();
        int paddingLeft = a2 == null ? this.f3321a.getPaddingLeft() : a2.left;
        if (a2 == null) {
            i = anchorViewState.b().intValue() == 0 ? this.f3321a.getPaddingTop() : 0;
        } else {
            i = a2.top;
        }
        if (a2 == null) {
            i2 = anchorViewState.b().intValue() == 0 ? this.f3321a.getPaddingBottom() : 0;
        } else {
            i2 = a2.bottom;
        }
        return new Rect(paddingLeft, i, 0, i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public a.AbstractC0122a a() {
        return p.M();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public a.AbstractC0122a b() {
        return s.M();
    }
}
