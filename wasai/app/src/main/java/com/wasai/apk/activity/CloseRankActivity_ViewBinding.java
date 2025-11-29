package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.CloseRankActivity;

/* loaded from: classes2.dex */
public class CloseRankActivity_ViewBinding<T extends CloseRankActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20497b;

    public CloseRankActivity_ViewBinding(T t, View view) {
        this.f20497b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20497b;
        if (t != null) {
            t.mContentRv = null;
            this.f20497b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
