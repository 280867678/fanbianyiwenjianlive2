package com.beloo.widget.chipslayoutmanager.p124b;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.IScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.m */
/* loaded from: classes.dex */
public interface IStateFactory {
    /* renamed from: a */
    int mo32133a(View view);

    /* renamed from: a */
    int mo32132a(AnchorViewState anchorViewState);

    /* renamed from: a */
    AbstractCriteriaFactory mo32134a();

    /* renamed from: a */
    LayouterFactory mo32131a(ICriteriaFactory oVar, IPlacerFactory fVar);

    /* renamed from: b */
    int mo32129b(View view);

    /* renamed from: b */
    int mo32128b(AnchorViewState anchorViewState);

    /* renamed from: b */
    IAnchorFactory mo32130b();

    /* renamed from: c */
    IScrollingController mo32127c();

    /* renamed from: d */
    ICanvas mo32126d();

    /* renamed from: e */
    int mo32125e();

    /* renamed from: f */
    int mo32124f();

    /* renamed from: g */
    int mo32123g();

    /* renamed from: h */
    int mo32122h();

    /* renamed from: i */
    int mo32121i();

    /* renamed from: j */
    int mo32120j();

    /* renamed from: k */
    int mo32119k();

    /* renamed from: l */
    int mo32118l();

    /* renamed from: m */
    int mo32117m();

    /* renamed from: n */
    int mo32116n();
}
