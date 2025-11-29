package com.beloo.widget.chipslayoutmanager.anchor;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p.g;

/* compiled from: AbstractAnchorFactory.java */
/* loaded from: classes.dex */
abstract class a implements c {

    /* renamed from: a  reason: collision with root package name */
    RecyclerView.m f3241a;

    /* renamed from: b  reason: collision with root package name */
    private g f3242b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(RecyclerView.m mVar, g gVar) {
        this.f3241a = mVar;
        this.f3242b = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AnchorViewState a(View view) {
        return new AnchorViewState(this.f3241a.getPosition(view), this.f3242b.c(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g c() {
        return this.f3242b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.c
    public AnchorViewState a() {
        return AnchorViewState.e();
    }
}
