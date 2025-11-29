package com.limit.cache.p342ui.fragment.home.p344c;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p342ui.fragment.home.p343b.EnumC5650b;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.c.e */
/* loaded from: classes.dex */
public final class C5662e extends AbstractC5658a {

    /* renamed from: c */
    public TextView f23538c;

    /* renamed from: d */
    public RecyclerView f23539d;

    /* renamed from: e */
    public RecyclerView f23540e;

    /* renamed from: f */
    public LinearLayout f23541f;

    /* renamed from: g */
    public LinearLayout f23542g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5662e(View view, EnumC5650b enumC5650b) {
        super(view, enumC5650b);
        C7261l.m1863e(view, "itemView");
        C7261l.m1865c(enumC5650b);
        View findViewById = view.findViewById(R.id.tv_title);
        C7261l.m1864d(findViewById, "itemView.findViewById(R.id.tv_title)");
        this.f23538c = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.rv_top);
        C7261l.m1864d(findViewById2, "itemView.findViewById(R.id.rv_top)");
        this.f23539d = (RecyclerView) findViewById2;
        View findViewById3 = view.findViewById(R.id.rv_list);
        C7261l.m1864d(findViewById3, "itemView.findViewById(R.id.rv_list)");
        this.f23540e = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(R.id.home_item_refresh);
        C7261l.m1864d(findViewById4, "itemView.findViewById(R.id.home_item_refresh)");
        this.f23541f = (LinearLayout) findViewById4;
        View findViewById5 = view.findViewById(R.id.home_item_more);
        C7261l.m1864d(findViewById5, "itemView.findViewById(R.id.home_item_more)");
        this.f23542g = (LinearLayout) findViewById5;
    }
}
