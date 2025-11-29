package com.limit.cache.p348ui.fragment.home.p350c;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.c.g */
/* loaded from: classes.dex */
public final class C5865g extends AbstractC5859a {

    /* renamed from: c */
    public TextView f24018c;

    /* renamed from: d */
    public TextView f24019d;

    /* renamed from: e */
    public RecyclerView f24020e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5865g(View view, EnumC5850b enumC5850b) {
        super(view, enumC5850b);
        C7603l.m1980e(view, "itemView");
        C7603l.m1982c(enumC5850b);
        View findViewById = view.findViewById(R.id.tv_title);
        C7603l.m1981d(findViewById, "itemView.findViewById(R.id.tv_title)");
        this.f24018c = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tv_more);
        C7603l.m1981d(findViewById2, "itemView.findViewById(R.id.tv_more)");
        this.f24019d = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.rv_list);
        C7603l.m1981d(findViewById3, "itemView.findViewById(R.id.rv_list)");
        this.f24020e = (RecyclerView) findViewById3;
    }
}
