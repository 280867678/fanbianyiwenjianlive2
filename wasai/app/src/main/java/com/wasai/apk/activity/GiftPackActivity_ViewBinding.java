package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.GiftPackActivity;

/* loaded from: classes2.dex */
public class GiftPackActivity_ViewBinding<T extends GiftPackActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20534b;

    public GiftPackActivity_ViewBinding(T t, View view) {
        this.f20534b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mGiftNumberTv = (TextView) Utils.m21577a(view, R.id.gift_number_tv, "field 'mGiftNumberTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20534b;
        if (t != null) {
            t.mContentRv = null;
            t.mGiftNumberTv = null;
            this.f20534b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
