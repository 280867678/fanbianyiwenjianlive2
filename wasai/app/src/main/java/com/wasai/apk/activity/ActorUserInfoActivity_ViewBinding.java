package com.wasai.apk.activity;

import android.view.View;
import android.widget.ProgressBar;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;

/* loaded from: classes2.dex */
public class ActorUserInfoActivity_ViewBinding<T extends ActorUserInfoActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20152b;

    /* renamed from: c */
    private View f20153c;

    public ActorUserInfoActivity_ViewBinding(final T t, View view) {
        this.f20152b = t;
        t.loadPb = (ProgressBar) Utils.m21577a(view, R.id.load_pb, "field 'loadPb'", ProgressBar.class);
        t.errorBtn = Utils.m21578a(view, R.id.error_btn, "field 'errorBtn'");
        View a = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f20153c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ActorUserInfoActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick();
            }
        });
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20152b;
        if (t != null) {
            t.loadPb = null;
            t.errorBtn = null;
            this.f20153c.setOnClickListener(null);
            this.f20153c = null;
            this.f20152b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
