package com.beloo.widget.chipslayoutmanager.anchor;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p124b.ICanvas;

/* renamed from: com.beloo.widget.chipslayoutmanager.anchor.a */
/* loaded from: classes.dex */
abstract class AbstractAnchorFactory implements IAnchorFactory {

    /* renamed from: a */
    RecyclerView.AbstractC0938f f11763a;

    /* renamed from: b */
    private ICanvas f11764b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractAnchorFactory(RecyclerView.AbstractC0938f fVar, ICanvas gVar) {
        this.f11763a = fVar;
        this.f11764b = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ICanvas m32232a() {
        return this.f11764b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AnchorViewState m32231a(View view) {
        return new AnchorViewState(this.f11763a.getPosition(view), this.f11764b.mo32160a(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: b */
    public AnchorViewState mo32229b() {
        return AnchorViewState.m32241a();
    }
}
