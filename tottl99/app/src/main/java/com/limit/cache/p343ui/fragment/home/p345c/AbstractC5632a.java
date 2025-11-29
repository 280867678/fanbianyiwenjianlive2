package com.limit.cache.p343ui.fragment.home.p345c;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p343ui.fragment.home.p344b.EnumC5624b;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC5632a extends RecyclerView.AbstractC0658d0 {

    /* renamed from: a */
    private View f21381a;

    /* renamed from: b */
    private final EnumC5624b f21382b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5632a(View view, EnumC5624b enumC5624b) {
        super(view);
        C7234l.m30617e(view, "rootView");
        this.f21381a = view;
        this.f21382b = enumC5624b;
    }

    /* renamed from: a */
    public final EnumC5624b mo21341a() {
        return this.f21382b;
    }
}
