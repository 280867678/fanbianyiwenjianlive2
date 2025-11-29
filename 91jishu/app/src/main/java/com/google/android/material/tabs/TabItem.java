package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.C0242g0;
import p063c.p118i.p119a.p166b.C2559l;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: a */
    public final CharSequence f19235a;

    /* renamed from: b */
    public final Drawable f19236b;

    /* renamed from: c */
    public final int f19237c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0242g0 m25701u = C0242g0.m25701u(context, attributeSet, C2559l.f11518g7);
        this.f19235a = m25701u.m25706p(C2559l.f11551j7);
        this.f19236b = m25701u.m25715g(C2559l.f11529h7);
        this.f19237c = m25701u.m25708n(C2559l.f11540i7, 0);
        m25701u.m25699w();
    }
}
