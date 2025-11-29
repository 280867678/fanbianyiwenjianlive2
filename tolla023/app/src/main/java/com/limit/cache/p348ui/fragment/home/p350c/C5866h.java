package com.limit.cache.p348ui.fragment.home.p350c;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.c.h */
/* loaded from: classes.dex */
public final class C5866h extends AbstractC5859a {

    /* renamed from: c */
    private RecyclerView f24021c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5866h(View view, EnumC5850b enumC5850b) {
        super(view, enumC5850b);
        C7603l.m1980e(view, "itemView");
        C7603l.m1982c(enumC5850b);
        View findViewById = view.findViewById(R.id.rv_list);
        C7603l.m1981d(findViewById, "itemView.findViewById(R.id.rv_list)");
        this.f24021c = (RecyclerView) findViewById;
    }

    /* renamed from: b */
    public final RecyclerView m7000b() {
        return this.f24021c;
    }
}
