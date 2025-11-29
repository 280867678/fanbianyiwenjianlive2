package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVideoAlbumActivity;

/* loaded from: classes2.dex */
public class ActorVideoAlbumActivity_ViewBinding<T extends ActorVideoAlbumActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20167b;

    public ActorVideoAlbumActivity_ViewBinding(T t, View view) {
        this.f20167b = t;
        t.contentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'contentRv'", RecyclerView.class);
        t.refreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'refreshLayout'", SmartRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20167b;
        if (t != null) {
            t.contentRv = null;
            t.refreshLayout = null;
            this.f20167b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
