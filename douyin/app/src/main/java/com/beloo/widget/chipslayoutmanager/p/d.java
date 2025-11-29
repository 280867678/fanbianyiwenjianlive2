package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: ColumnsCreator.java */
/* loaded from: classes.dex */
class d implements i {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.m f3285a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(RecyclerView.m mVar) {
        this.f3285a = mVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public a.AbstractC0122a a() {
        return a0.M();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public a.AbstractC0122a b() {
        return u.M();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public Rect a(@NonNull AnchorViewState anchorViewState) {
        Rect a2 = anchorViewState.a();
        return new Rect(a2 == null ? 0 : a2.left, 0, a2 == null ? 0 : a2.right, a2 == null ? 0 : a2.top);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.i
    public Rect b(@NonNull AnchorViewState anchorViewState) {
        int i;
        int i2;
        Rect a2 = anchorViewState.a();
        if (a2 == null) {
            i = anchorViewState.b().intValue() == 0 ? this.f3285a.getPaddingLeft() : 0;
        } else {
            i = a2.left;
        }
        int paddingTop = a2 == null ? this.f3285a.getPaddingTop() : a2.top;
        if (a2 == null) {
            i2 = anchorViewState.b().intValue() == 0 ? this.f3285a.getPaddingRight() : 0;
        } else {
            i2 = a2.right;
        }
        return new Rect(i, paddingTop, i2, 0);
    }
}
