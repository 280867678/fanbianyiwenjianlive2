package com.beloo.widget.chipslayoutmanager.p124b.p127c;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.c.d */
/* loaded from: classes.dex */
class DisappearingViewAtStartPlacer extends AbstractPlacer {
    /* JADX INFO: Access modifiers changed from: package-private */
    public DisappearingViewAtStartPlacer(RecyclerView.AbstractC0938f fVar) {
        super(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacer
    /* renamed from: a */
    public void mo32166a(View view) {
        m32169a().addDisappearingView(view, 0);
    }
}
