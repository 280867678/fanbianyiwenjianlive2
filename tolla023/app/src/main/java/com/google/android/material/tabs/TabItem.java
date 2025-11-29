package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.C0242g0;
import p063c.p120j.p121a.p168b.C2583l;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: a */
    public final CharSequence f19408a;

    /* renamed from: b */
    public final Drawable f19409b;

    /* renamed from: c */
    public final int f19410c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0242g0 m26736u = C0242g0.m26736u(context, attributeSet, C2583l.f11546g7);
        this.f19408a = m26736u.m26741p(C2583l.f11579j7);
        this.f19409b = m26736u.m26750g(C2583l.f11557h7);
        this.f19410c = m26736u.m26743n(C2583l.f11568i7, 0);
        m26736u.m26734w();
    }
}
