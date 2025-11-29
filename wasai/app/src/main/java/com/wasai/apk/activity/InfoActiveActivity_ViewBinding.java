package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.InfoActiveActivity;

/* loaded from: classes2.dex */
public class InfoActiveActivity_ViewBinding<T extends InfoActiveActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20565b;

    /* renamed from: c */
    private View f20566c;

    /* renamed from: d */
    private View f20567d;

    /* renamed from: e */
    private View f20568e;

    public InfoActiveActivity_ViewBinding(final T t, View view) {
        this.f20565b = t;
        t.mAllTv = (TextView) Utils.m21577a(view, R.id.all_tv, "field 'mAllTv'", TextView.class);
        t.mAllV = Utils.m21578a(view, R.id.all_v, "field 'mAllV'");
        t.mFocusTv = (TextView) Utils.m21577a(view, R.id.focus_tv, "field 'mFocusTv'", TextView.class);
        t.mFocusV = Utils.m21578a(view, R.id.focus_v, "field 'mFocusV'");
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        View a = Utils.m21578a(view, R.id.all_ll, "method 'onClick'");
        this.f20566c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InfoActiveActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.focus_ll, "method 'onClick'");
        this.f20567d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InfoActiveActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.back_fl, "method 'onClick'");
        this.f20568e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InfoActiveActivity_ViewBinding.3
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
        T t = this.f20565b;
        if (t != null) {
            t.mAllTv = null;
            t.mAllV = null;
            t.mFocusTv = null;
            t.mFocusV = null;
            t.mContentRv = null;
            t.mRefreshLayout = null;
            this.f20566c.setOnClickListener(null);
            this.f20566c = null;
            this.f20567d.setOnClickListener(null);
            this.f20567d = null;
            this.f20568e.setOnClickListener(null);
            this.f20568e = null;
            this.f20565b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
