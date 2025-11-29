package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.AccountBalanceActivity;

/* loaded from: classes2.dex */
public class AccountBalanceActivity_ViewBinding<T extends AccountBalanceActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20124b;

    /* renamed from: c */
    private View f20125c;

    public AccountBalanceActivity_ViewBinding(final T t, View view) {
        this.f20124b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.mYearTv = (TextView) Utils.m21577a(view, R.id.year_tv, "field 'mYearTv'", TextView.class);
        t.mMonthTv = (TextView) Utils.m21577a(view, R.id.month_tv, "field 'mMonthTv'", TextView.class);
        t.mLeftNumberTv = (TextView) Utils.m21577a(view, R.id.left_number_tv, "field 'mLeftNumberTv'", TextView.class);
        t.mIncomeTv = (TextView) Utils.m21577a(view, R.id.income_tv, "field 'mIncomeTv'", TextView.class);
        t.mOutComeTv = (TextView) Utils.m21577a(view, R.id.out_come_tv, "field 'mOutComeTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.year_ll, "method 'onClick'");
        this.f20125c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AccountBalanceActivity_ViewBinding.1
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
        T t = this.f20124b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.mYearTv = null;
            t.mMonthTv = null;
            t.mLeftNumberTv = null;
            t.mIncomeTv = null;
            t.mOutComeTv = null;
            this.f20125c.setOnClickListener(null);
            this.f20125c = null;
            this.f20124b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
