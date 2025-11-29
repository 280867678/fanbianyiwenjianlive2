package com.beloo.widget.chipslayoutmanager.p121c.p122a;

import android.util.SparseArray;
import android.view.View;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import java.util.Locale;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a.b */
/* loaded from: classes.dex */
class FillLogger implements IFillLogger {

    /* renamed from: a */
    private SparseArray<View> f10352a;

    /* renamed from: b */
    private int f10353b;

    /* renamed from: c */
    private int f10354c;

    /* renamed from: d */
    private int f10355d;

    /* renamed from: e */
    private int f10356e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FillLogger(SparseArray<View> sparseArray) {
        this.f10352a = sparseArray;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: a */
    public void mo28199a(int i) {
        this.f10353b = 0;
        this.f10354c = 0;
        this.f10355d = this.f10352a.size();
        Log.m28190a("fillWithLayouter", "start position = " + i, 3);
        Log.m28190a("fillWithLayouter", "cached items = " + this.f10355d, 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: a */
    public void mo28200a() {
        this.f10353b++;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: b */
    public void mo28197b() {
        this.f10354c++;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: c */
    public void mo28195c() {
        Log.m28190a("fillWithLayouter", String.format(Locale.getDefault(), "reattached items = %d : requested items = %d recycledItems = %d", Integer.valueOf(this.f10355d - this.f10352a.size()), Integer.valueOf(this.f10353b), Integer.valueOf(this.f10354c)), 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: d */
    public void mo28194d() {
        this.f10356e = this.f10352a.size();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: b */
    public void mo28196b(int i) {
        Log.m28190a("fillWithLayouter", " recycle position =" + this.f10352a.keyAt(i), 3);
        this.f10356e = this.f10356e + 1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: e */
    public void mo28193e() {
        Log.m28190a("fillWithLayouter", "recycled count = " + this.f10356e, 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger
    /* renamed from: a */
    public void mo28198a(AnchorViewState anchorViewState) {
        if (anchorViewState.m28388d() != null) {
            Log.m28190a("fill", "anchorPos " + anchorViewState.m28389c(), 3);
            Log.m28190a("fill", "anchorTop " + anchorViewState.m28388d().top, 3);
        }
    }
}
