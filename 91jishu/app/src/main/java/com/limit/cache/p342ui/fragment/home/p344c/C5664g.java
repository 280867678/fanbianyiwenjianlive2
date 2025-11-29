package com.limit.cache.p342ui.fragment.home.p344c;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p342ui.fragment.home.p343b.EnumC5650b;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.c.g */
/* loaded from: classes.dex */
public final class C5664g extends AbstractC5658a {

    /* renamed from: c */
    public TextView f23547c;

    /* renamed from: d */
    public TextView f23548d;

    /* renamed from: e */
    public RecyclerView f23549e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5664g(View view, EnumC5650b enumC5650b) {
        super(view, enumC5650b);
        C7261l.m1863e(view, "itemView");
        C7261l.m1865c(enumC5650b);
        View findViewById = view.findViewById(R.id.tv_title);
        C7261l.m1864d(findViewById, "itemView.findViewById(R.id.tv_title)");
        this.f23547c = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tv_more);
        C7261l.m1864d(findViewById2, "itemView.findViewById(R.id.tv_more)");
        this.f23548d = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.rv_list);
        C7261l.m1864d(findViewById3, "itemView.findViewById(R.id.rv_list)");
        this.f23549e = (RecyclerView) findViewById3;
    }
}
