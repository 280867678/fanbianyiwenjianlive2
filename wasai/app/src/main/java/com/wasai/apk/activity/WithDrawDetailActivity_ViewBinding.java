package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.WithDrawDetailActivity;

/* loaded from: classes2.dex */
public class WithDrawDetailActivity_ViewBinding<T extends WithDrawDetailActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21737b;

    /* renamed from: c */
    private View f21738c;

    public WithDrawDetailActivity_ViewBinding(final T t, View view) {
        this.f21737b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.mNoHistoryTv = (TextView) Utils.m21577a(view, R.id.no_history_tv, "field 'mNoHistoryTv'", TextView.class);
        t.mYearTv = (TextView) Utils.m21577a(view, R.id.year_tv, "field 'mYearTv'", TextView.class);
        t.mMonthTv = (TextView) Utils.m21577a(view, R.id.month_tv, "field 'mMonthTv'", TextView.class);
        t.mNumberTv = (TextView) Utils.m21577a(view, R.id.number_tv, "field 'mNumberTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.year_ll, "method 'onClick'");
        this.f21738c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WithDrawDetailActivity_ViewBinding.1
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
        T t = this.f21737b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.mNoHistoryTv = null;
            t.mYearTv = null;
            t.mMonthTv = null;
            t.mNumberTv = null;
            this.f21738c.setOnClickListener(null);
            this.f21738c = null;
            this.f21737b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
