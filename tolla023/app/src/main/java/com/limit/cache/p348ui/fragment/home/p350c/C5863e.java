package com.limit.cache.p348ui.fragment.home.p350c;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.c.e */
/* loaded from: classes.dex */
public final class C5863e extends AbstractC5859a {

    /* renamed from: c */
    public TextView f24009c;

    /* renamed from: d */
    public RecyclerView f24010d;

    /* renamed from: e */
    public RecyclerView f24011e;

    /* renamed from: f */
    public LinearLayout f24012f;

    /* renamed from: g */
    public LinearLayout f24013g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5863e(View view, EnumC5850b enumC5850b) {
        super(view, enumC5850b);
        C7603l.m1980e(view, "itemView");
        C7603l.m1982c(enumC5850b);
        View findViewById = view.findViewById(R.id.tv_title);
        C7603l.m1981d(findViewById, "itemView.findViewById(R.id.tv_title)");
        this.f24009c = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.rv_top);
        C7603l.m1981d(findViewById2, "itemView.findViewById(R.id.rv_top)");
        this.f24010d = (RecyclerView) findViewById2;
        View findViewById3 = view.findViewById(R.id.rv_list);
        C7603l.m1981d(findViewById3, "itemView.findViewById(R.id.rv_list)");
        this.f24011e = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(R.id.home_item_refresh);
        C7603l.m1981d(findViewById4, "itemView.findViewById(R.id.home_item_refresh)");
        this.f24012f = (LinearLayout) findViewById4;
        View findViewById5 = view.findViewById(R.id.home_item_more);
        C7603l.m1981d(findViewById5, "itemView.findViewById(R.id.home_item_more)");
        this.f24013g = (LinearLayout) findViewById5;
    }
}
