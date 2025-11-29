package com.umeng.socialize.shareboard;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.umeng.socialize.shareboard.widgets.AbstractC16473c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.umeng.socialize.shareboard.e */
/* loaded from: classes5.dex */
class C16459e extends AbstractC16473c {

    /* renamed from: c */
    private List<C16458d[][]> f51607c;

    /* renamed from: d */
    private Context f51608d;

    /* renamed from: e */
    private C16456c f51609e;

    @Override // com.umeng.socialize.shareboard.widgets.AbstractC16473c
    /* renamed from: a */
    public boolean mo22670a(View view, Object obj) {
        return view == obj;
    }

    public C16459e(Context context, C16455b bVar) {
        this(context, bVar, null);
    }

    public C16459e(Context context, C16455b bVar, List<C16458d> list) {
        this.f51607c = new ArrayList();
        this.f51608d = context;
        this.f51609e = new C16456c(bVar);
        m22732a(list);
    }

    /* renamed from: a */
    public void m22732a(List<C16458d> list) {
        this.f51607c.clear();
        if (list != null) {
            this.f51607c.addAll(this.f51609e.m22733a(list));
        }
        m22658c();
    }

    @Override // com.umeng.socialize.shareboard.widgets.AbstractC16473c
    /* renamed from: a */
    public int mo22677a() {
        List<C16458d[][]> list = this.f51607c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.umeng.socialize.shareboard.widgets.AbstractC16473c
    /* renamed from: a */
    public Object mo22668a(ViewGroup viewGroup, int i) {
        View a = this.f51609e.m22735a(this.f51608d, this.f51607c.get(i));
        viewGroup.addView(a);
        return a;
    }

    @Override // com.umeng.socialize.shareboard.widgets.AbstractC16473c
    /* renamed from: a */
    public void mo22667a(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }
}
