package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.SearchActivity;

/* loaded from: classes2.dex */
public class SearchActivity_ViewBinding<T extends SearchActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21142b;

    /* renamed from: c */
    private View f21143c;

    /* renamed from: d */
    private View f21144d;

    public SearchActivity_ViewBinding(final T t, View view) {
        this.f21142b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.mSearchEt = (EditText) Utils.m21577a(view, R.id.search_et, "field 'mSearchEt'", EditText.class);
        View a = Utils.m21578a(view, R.id.search_tv, "field 'mSearchTv' and method 'onClick'");
        t.mSearchTv = (TextView) Utils.m21576b(a, R.id.search_tv, "field 'mSearchTv'", TextView.class);
        this.f21143c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SearchActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.back_fl, "method 'onClick'");
        this.f21144d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SearchActivity_ViewBinding.2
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
        T t = this.f21142b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.mSearchEt = null;
            t.mSearchTv = null;
            this.f21143c.setOnClickListener(null);
            this.f21143c = null;
            this.f21144d.setOnClickListener(null);
            this.f21144d = null;
            this.f21142b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
