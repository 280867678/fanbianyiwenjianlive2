package com.limit.cache.p343ui.fragment.home.p345c;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p343ui.fragment.home.p344b.EnumC5624b;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.c.e */
/* loaded from: classes.dex */
public final class C5636e extends AbstractC5632a {

    /* renamed from: c */
    public TextView f21386c;

    /* renamed from: d */
    public RecyclerView f21387d;

    /* renamed from: e */
    public RecyclerView f21388e;

    /* renamed from: f */
    public LinearLayout f21389f;

    /* renamed from: g */
    public LinearLayout f21390g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5636e(View view, EnumC5624b enumC5624b) {
        super(view, enumC5624b);
        C7234l.m30617e(view, "itemView");
        C7234l.m30615c(enumC5624b);
        View findViewById = view.findViewById(R.id.tv_title);
        C7234l.m30616d(findViewById, "itemView.findViewById(R.id.tv_title)");
        this.f21386c = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.rv_top);
        C7234l.m30616d(findViewById2, "itemView.findViewById(R.id.rv_top)");
        this.f21387d = (RecyclerView) findViewById2;
        View findViewById3 = view.findViewById(R.id.rv_list);
        C7234l.m30616d(findViewById3, "itemView.findViewById(R.id.rv_list)");
        this.f21388e = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(R.id.home_item_refresh);
        C7234l.m30616d(findViewById4, "itemView.findViewById(R.id.home_item_refresh)");
        this.f21389f = (LinearLayout) findViewById4;
        View findViewById5 = view.findViewById(R.id.home_item_more);
        C7234l.m30616d(findViewById5, "itemView.findViewById(R.id.home_item_more)");
        this.f21390g = (LinearLayout) findViewById5;
    }
}
