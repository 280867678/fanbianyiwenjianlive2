package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorEarnDetailActivity;

/* loaded from: classes2.dex */
public class ActorEarnDetailActivity_ViewBinding<T extends ActorEarnDetailActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20149b;

    public ActorEarnDetailActivity_ViewBinding(T t, View view) {
        this.f20149b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.mHeadIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'mHeadIv'", ImageView.class);
        t.mNickTv = (TextView) Utils.m21577a(view, R.id.nick_tv, "field 'mNickTv'", TextView.class);
        t.mTotalTv = (TextView) Utils.m21577a(view, R.id.total_tv, "field 'mTotalTv'", TextView.class);
        t.mTodayTv = (TextView) Utils.m21577a(view, R.id.today_tv, "field 'mTodayTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20149b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.mHeadIv = null;
            t.mNickTv = null;
            t.mTotalTv = null;
            t.mTodayTv = null;
            this.f20149b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
