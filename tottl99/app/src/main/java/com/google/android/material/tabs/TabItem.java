package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.C0231g0;
import p063c.p118i.p119a.p166b.C2541l;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: a */
    public final CharSequence f19222a;

    /* renamed from: b */
    public final Drawable f19223b;

    /* renamed from: c */
    public final int f19224c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0231g0 m1192u = C0231g0.m1192u(context, attributeSet, C2541l.f11512g7);
        this.f19222a = m1192u.mo1715p(C2541l.f11545j7);
        this.f19223b = m1192u.mo1706g(C2541l.f11523h7);
        this.f19224c = m1192u.mo1713n(C2541l.f11534i7, 0);
        m1192u.mo1719w();
    }
}
