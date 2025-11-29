package com.beloo.widget.chipslayoutmanager.p124b.p127c;

import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.c.g */
/* loaded from: classes.dex */
public class PlacerFactory {

    /* renamed from: a */
    private ChipsLayoutManager f11842a;

    public PlacerFactory(ChipsLayoutManager chipsLayoutManager) {
        this.f11842a = chipsLayoutManager;
    }

    /* renamed from: a */
    public IPlacerFactory m32168a() {
        return new RealPlacerFactory(this.f11842a);
    }

    /* renamed from: b */
    public IPlacerFactory m32167b() {
        return new DisappearingPlacerFactory(this.f11842a);
    }
}
