package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.ServiceMsgActivity;

/* loaded from: classes2.dex */
public class ServiceMsgActivity_ViewBinding<T extends ServiceMsgActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21182b;

    public ServiceMsgActivity_ViewBinding(T t, View view) {
        this.f21182b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.refreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'refreshLayout'", SmartRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21182b;
        if (t != null) {
            t.mContentRv = null;
            t.refreshLayout = null;
            this.f21182b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
