package com.wasai.apk.base;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.base.BasePageActivity;

/* loaded from: classes2.dex */
public class BasePageActivity_ViewBinding<T extends BasePageActivity> implements Unbinder {

    /* renamed from: b */
    protected T f22056b;

    public BasePageActivity_ViewBinding(T t, View view) {
        this.f22056b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.emptyTv = (TextView) Utils.m21577a(view, R.id.empty_tv, "field 'emptyTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f22056b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.emptyTv = null;
            this.f22056b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
