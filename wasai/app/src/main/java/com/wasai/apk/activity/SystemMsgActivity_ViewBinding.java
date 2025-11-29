package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.SystemMsgActivity;

/* loaded from: classes2.dex */
public class SystemMsgActivity_ViewBinding<T extends SystemMsgActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21325b;

    public SystemMsgActivity_ViewBinding(T t, View view) {
        this.f21325b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21325b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            this.f21325b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
