package com.limit.cache.p348ui.fragment.home.p350c;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC5859a extends RecyclerView.AbstractC0675d0 {

    /* renamed from: a */
    private View f24004a;

    /* renamed from: b */
    private final EnumC5850b f24005b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5859a(View view, EnumC5850b enumC5850b) {
        super(view);
        C7603l.m1980e(view, "rootView");
        this.f24004a = view;
        this.f24005b = enumC5850b;
    }

    /* renamed from: a */
    public final EnumC5850b m7001a() {
        return this.f24005b;
    }
}
