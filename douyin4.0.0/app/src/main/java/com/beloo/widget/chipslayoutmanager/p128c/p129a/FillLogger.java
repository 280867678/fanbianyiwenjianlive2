package com.beloo.widget.chipslayoutmanager.p128c.p129a;

import android.util.SparseArray;
import android.view.View;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import java.util.Locale;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a.b */
/* loaded from: classes.dex */
class FillLogger implements IFillLogger {

    /* renamed from: a */
    private SparseArray<View> f11882a;

    /* renamed from: b */
    private int f11883b;

    /* renamed from: c */
    private int f11884c;

    /* renamed from: d */
    private int f11885d;

    /* renamed from: e */
    private int f11886e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FillLogger(SparseArray<View> sparseArray) {
        this.f11882a = sparseArray;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: a */
    public void mo32048a(int i) {
        this.f11883b = 0;
        this.f11884c = 0;
        this.f11885d = this.f11882a.size();
        Log.m32039a("fillWithLayouter", "start position = " + i, 3);
        Log.m32039a("fillWithLayouter", "cached items = " + this.f11885d, 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: a */
    public void mo32049a() {
        this.f11883b++;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: b */
    public void mo32046b() {
        this.f11884c++;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: c */
    public void mo32044c() {
        Log.m32039a("fillWithLayouter", String.format(Locale.getDefault(), "reattached items = %d : requested items = %d recycledItems = %d", Integer.valueOf(this.f11885d - this.f11882a.size()), Integer.valueOf(this.f11883b), Integer.valueOf(this.f11884c)), 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: d */
    public void mo32043d() {
        this.f11886e = this.f11882a.size();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: b */
    public void mo32045b(int i) {
        Log.m32039a("fillWithLayouter", " recycle position =" + this.f11882a.keyAt(i), 3);
        this.f11886e = this.f11886e + 1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: e */
    public void mo32042e() {
        Log.m32039a("fillWithLayouter", "recycled count = " + this.f11886e, 3);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger
    /* renamed from: a */
    public void mo32047a(AnchorViewState anchorViewState) {
        if (anchorViewState.m32236d() != null) {
            Log.m32039a("fill", "anchorPos " + anchorViewState.m32237c(), 3);
            Log.m32039a("fill", "anchorTop " + anchorViewState.m32236d().top, 3);
        }
    }
}
