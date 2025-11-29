package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.MyFocusActivity;

/* loaded from: classes2.dex */
public class MyFocusActivity_ViewBinding<T extends MyFocusActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20749b;

    public MyFocusActivity_ViewBinding(T t, View view) {
        this.f20749b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.mNoFocusTv = (TextView) Utils.m21577a(view, R.id.no_focus_tv, "field 'mNoFocusTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20749b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.mNoFocusTv = null;
            this.f20749b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
