package com.limit.cache.p343ui.fragment.home.p345c;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p343ui.fragment.home.p344b.EnumC5624b;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.c.g */
/* loaded from: classes.dex */
public final class C5638g extends AbstractC5632a {

    /* renamed from: c */
    public TextView f21395c;

    /* renamed from: d */
    public TextView f21396d;

    /* renamed from: e */
    public RecyclerView f21397e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5638g(View view, EnumC5624b enumC5624b) {
        super(view, enumC5624b);
        C7234l.m30617e(view, "itemView");
        C7234l.m30615c(enumC5624b);
        View findViewById = view.findViewById(R.id.tv_title);
        C7234l.m30616d(findViewById, "itemView.findViewById(R.id.tv_title)");
        this.f21395c = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tv_more);
        C7234l.m30616d(findViewById2, "itemView.findViewById(R.id.tv_more)");
        this.f21396d = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.rv_list);
        C7234l.m30616d(findViewById3, "itemView.findViewById(R.id.rv_list)");
        this.f21397e = (RecyclerView) findViewById3;
    }
}
