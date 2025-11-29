package com.beloo.widget.chipslayoutmanager.anchor;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p117b.ICanvas;

/* renamed from: com.beloo.widget.chipslayoutmanager.anchor.a */
/* loaded from: classes.dex */
abstract class AbstractAnchorFactory implements IAnchorFactory {

    /* renamed from: a */
    RecyclerView.AbstractC0811g f10233a;

    /* renamed from: b */
    private ICanvas f10234b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractAnchorFactory(RecyclerView.AbstractC0811g gVar, ICanvas gVar2) {
        this.f10233a = gVar;
        this.f10234b = gVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ICanvas m28384a() {
        return this.f10234b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AnchorViewState m28383a(View view) {
        return new AnchorViewState(this.f10233a.m32746e(view), this.f10234b.mo28312a(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: b */
    public AnchorViewState mo28381b() {
        return AnchorViewState.m28393a();
    }
}
