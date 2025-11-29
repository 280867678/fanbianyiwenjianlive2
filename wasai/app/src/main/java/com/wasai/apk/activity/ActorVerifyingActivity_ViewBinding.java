package com.wasai.apk.activity;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVerifyingActivity;

/* loaded from: classes2.dex */
public class ActorVerifyingActivity_ViewBinding<T extends ActorVerifyingActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20158b;

    /* renamed from: c */
    private View f20159c;

    public ActorVerifyingActivity_ViewBinding(final T t, View view) {
        this.f20158b = t;
        t.mWeChatTv = (TextView) Utils.m21577a(view, R.id.we_chat_tv, "field 'mWeChatTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.jump_now_tv, "method 'onClick'");
        this.f20159c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ActorVerifyingActivity_ViewBinding.1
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
        T t = this.f20158b;
        if (t != null) {
            t.mWeChatTv = null;
            this.f20159c.setOnClickListener(null);
            this.f20159c = null;
            this.f20158b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
