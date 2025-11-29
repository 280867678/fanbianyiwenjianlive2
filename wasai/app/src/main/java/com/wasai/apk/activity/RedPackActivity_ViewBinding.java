package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.RedPackActivity;

/* loaded from: classes2.dex */
public class RedPackActivity_ViewBinding<T extends RedPackActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21049b;

    /* renamed from: c */
    private View f21050c;

    public RedPackActivity_ViewBinding(final T t, View view) {
        this.f21049b = t;
        t.mHeadIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'mHeadIv'", ImageView.class);
        t.mNickOneTv = (TextView) Utils.m21577a(view, R.id.nick_one_tv, "field 'mNickOneTv'", TextView.class);
        t.mDesTv = (TextView) Utils.m21577a(view, R.id.des_tv, "field 'mDesTv'", TextView.class);
        t.mGoldNumberTv = (TextView) Utils.m21577a(view, R.id.gold_number_tv, "field 'mGoldNumberTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f21050c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.RedPackActivity_ViewBinding.1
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
        T t = this.f21049b;
        if (t != null) {
            t.mHeadIv = null;
            t.mNickOneTv = null;
            t.mDesTv = null;
            t.mGoldNumberTv = null;
            this.f21050c.setOnClickListener(null);
            this.f21050c = null;
            this.f21049b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
