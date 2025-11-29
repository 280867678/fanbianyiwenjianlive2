package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: RTLRowsCreator.java */
/* loaded from: classes.dex */
class x implements i {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.m f3331a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(RecyclerView.m mVar) {
        this.f3331a = mVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public Rect a(AnchorViewState anchorViewState) {
        Rect a2 = anchorViewState.a();
        return new Rect(a2 == null ? 0 : a2.right, a2 == null ? 0 : a2.top, 0, a2 == null ? 0 : a2.bottom);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public a.AbstractC0122a b() {
        return z.M();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public Rect b(AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect a2 = anchorViewState.a();
        if (a2 == null) {
            i = anchorViewState.b().intValue() == 0 ? this.f3331a.getPaddingTop() : 0;
        } else {
            i = a2.top;
        }
        int paddingRight = a2 == null ? this.f3331a.getPaddingRight() : a2.right;
        if (a2 == null) {
            i2 = anchorViewState.b().intValue() == 0 ? this.f3331a.getPaddingBottom() : 0;
        } else {
            i2 = a2.bottom;
        }
        return new Rect(0, i, paddingRight, i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public a.AbstractC0122a a() {
        return w.M();
    }
}
