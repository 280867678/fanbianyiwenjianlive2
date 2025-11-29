package com.beloo.widget.chipslayoutmanager.q.d;

import android.util.SparseArray;
import android.view.View;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import java.util.Locale;

/* compiled from: FillLogger.java */
/* loaded from: classes.dex */
class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<View> f3332a;

    /* renamed from: b  reason: collision with root package name */
    private int f3333b;

    /* renamed from: c  reason: collision with root package name */
    private int f3334c;

    /* renamed from: d  reason: collision with root package name */
    private int f3335d;
    private int e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(SparseArray<View> sparseArray) {
        this.f3332a = sparseArray;
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void a() {
        this.e = this.f3332a.size();
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void b(int i) {
        this.f3333b = 0;
        this.f3334c = 0;
        this.f3335d = this.f3332a.size();
        d.a("fillWithLayouter", "start position = " + i, 3);
        d.a("fillWithLayouter", "cached items = " + this.f3335d, 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void c() {
        d.a("fillWithLayouter", "recycled count = " + this.e, 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void d() {
        this.f3333b++;
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void e() {
        this.f3334c++;
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void a(int i) {
        d.a("fillWithLayouter", " recycle position =" + this.f3332a.keyAt(i), 3);
        this.e = this.e + 1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void a(AnchorViewState anchorViewState) {
        if (anchorViewState.a() != null) {
            d.a("fill", "anchorPos " + anchorViewState.b(), 3);
            d.a("fill", "anchorTop " + anchorViewState.a().top, 3);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.c
    public void b() {
        d.a("fillWithLayouter", String.format(Locale.getDefault(), "reattached items = %d : requested items = %d recycledItems = %d", Integer.valueOf(this.f3335d - this.f3332a.size()), Integer.valueOf(this.f3333b), Integer.valueOf(this.f3334c)), 3);
    }
}
