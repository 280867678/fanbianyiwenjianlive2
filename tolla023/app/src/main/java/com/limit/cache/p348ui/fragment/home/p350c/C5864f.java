package com.limit.cache.p348ui.fragment.home.p350c;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.c.f */
/* loaded from: classes.dex */
public final class C5864f extends AbstractC5859a {

    /* renamed from: c */
    public TextView f24014c;

    /* renamed from: d */
    public RecyclerView f24015d;

    /* renamed from: e */
    public LinearLayout f24016e;

    /* renamed from: f */
    public LinearLayout f24017f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5864f(View view, EnumC5850b enumC5850b) {
        super(view, enumC5850b);
        C7603l.m1980e(view, "itemView");
        C7603l.m1982c(enumC5850b);
        View findViewById = view.findViewById(R.id.tv_title);
        C7603l.m1981d(findViewById, "itemView.findViewById(R.id.tv_title)");
        this.f24014c = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.rv_list);
        C7603l.m1981d(findViewById2, "itemView.findViewById(R.id.rv_list)");
        this.f24015d = (RecyclerView) findViewById2;
        View findViewById3 = view.findViewById(R.id.home_item_refresh);
        C7603l.m1981d(findViewById3, "itemView.findViewById(R.id.home_item_refresh)");
        this.f24016e = (LinearLayout) findViewById3;
        View findViewById4 = view.findViewById(R.id.home_item_more);
        C7603l.m1981d(findViewById4, "itemView.findViewById(R.id.home_item_more)");
        this.f24017f = (LinearLayout) findViewById4;
    }
}
