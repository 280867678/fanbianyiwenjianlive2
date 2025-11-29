package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.SystemMessageActivity;

/* loaded from: classes2.dex */
public class SystemMessageActivity_ViewBinding<T extends SystemMessageActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21318b;

    public SystemMessageActivity_ViewBinding(T t, View view) {
        this.f21318b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21318b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            this.f21318b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
