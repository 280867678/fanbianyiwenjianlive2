package com.beloo.widget.chipslayoutmanager.p117b;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.IScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.m */
/* loaded from: classes.dex */
public interface IStateFactory {
    /* renamed from: a */
    int mo28285a(View view);

    /* renamed from: a */
    int mo28284a(AnchorViewState anchorViewState);

    /* renamed from: a */
    AbstractCriteriaFactory mo28286a();

    /* renamed from: a */
    LayouterFactory mo28283a(ICriteriaFactory oVar, IPlacerFactory fVar);

    /* renamed from: b */
    int mo28281b(View view);

    /* renamed from: b */
    int mo28280b(AnchorViewState anchorViewState);

    /* renamed from: b */
    IAnchorFactory mo28282b();

    /* renamed from: c */
    IScrollingController mo28279c();

    /* renamed from: d */
    ICanvas mo28278d();

    /* renamed from: e */
    int mo28277e();

    /* renamed from: f */
    int mo28276f();

    /* renamed from: g */
    int mo28275g();

    /* renamed from: h */
    int mo28274h();

    /* renamed from: i */
    int mo28273i();

    /* renamed from: j */
    int mo28272j();

    /* renamed from: k */
    int mo28271k();

    /* renamed from: l */
    int mo28270l();

    /* renamed from: m */
    int mo28269m();

    /* renamed from: n */
    int mo28268n();
}
