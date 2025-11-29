package com.beloo.widget.chipslayoutmanager.p117b.p120c;

import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.c.g */
/* loaded from: classes.dex */
public class PlacerFactory {

    /* renamed from: a */
    private ChipsLayoutManager f10312a;

    public PlacerFactory(ChipsLayoutManager chipsLayoutManager) {
        this.f10312a = chipsLayoutManager;
    }

    /* renamed from: a */
    public IPlacerFactory m28320a() {
        return new RealPlacerFactory(this.f10312a);
    }

    /* renamed from: b */
    public IPlacerFactory m28319b() {
        return new DisappearingPlacerFactory(this.f10312a);
    }
}
