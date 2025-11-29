package com.limit.cache.p342ui.fragment.home.p344c;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p342ui.fragment.home.p343b.EnumC5650b;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC5658a extends RecyclerView.AbstractC0675d0 {

    /* renamed from: a */
    private View f23533a;

    /* renamed from: b */
    private final EnumC5650b f23534b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5658a(View view, EnumC5650b enumC5650b) {
        super(view);
        C7261l.m1863e(view, "rootView");
        this.f23533a = view;
        this.f23534b = enumC5650b;
    }

    /* renamed from: a */
    public final EnumC5650b m6513a() {
        return this.f23534b;
    }
}
