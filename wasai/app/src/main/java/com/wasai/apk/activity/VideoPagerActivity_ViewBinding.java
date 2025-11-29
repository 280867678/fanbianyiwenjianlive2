package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.VideoPagerActivity;

/* loaded from: classes2.dex */
public class VideoPagerActivity_ViewBinding<T extends VideoPagerActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21634b;

    /* renamed from: c */
    private View f21635c;

    /* renamed from: d */
    private View f21636d;

    public VideoPagerActivity_ViewBinding(final T t, View view) {
        this.f21634b = t;
        t.f21617rv = (RecyclerView) Utils.m21577a(view, R.id.rv, "field 'rv'", RecyclerView.class);
        t.refreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'refreshLayout'", SmartRefreshLayout.class);
        View a = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f21635c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoPagerActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.complain_iv, "method 'onClick'");
        this.f21636d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoPagerActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21634b;
        if (t != null) {
            t.f21617rv = null;
            t.refreshLayout = null;
            this.f21635c.setOnClickListener(null);
            this.f21635c = null;
            this.f21636d.setOnClickListener(null);
            this.f21636d = null;
            this.f21634b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
