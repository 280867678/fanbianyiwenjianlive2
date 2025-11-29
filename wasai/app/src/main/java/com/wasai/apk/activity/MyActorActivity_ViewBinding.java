package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.MyActorActivity;

/* loaded from: classes2.dex */
public class MyActorActivity_ViewBinding<T extends MyActorActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20740b;

    /* renamed from: c */
    private View f20741c;

    public MyActorActivity_ViewBinding(final T t, View view) {
        this.f20740b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.mNumberTv = (TextView) Utils.m21577a(view, R.id.number_tv, "field 'mNumberTv'", TextView.class);
        t.mGoldTv = (TextView) Utils.m21577a(view, R.id.gold_tv, "field 'mGoldTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f20741c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.MyActorActivity_ViewBinding.1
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
        T t = this.f20740b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.mNumberTv = null;
            t.mGoldTv = null;
            this.f20741c.setOnClickListener(null);
            this.f20741c = null;
            this.f20740b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
