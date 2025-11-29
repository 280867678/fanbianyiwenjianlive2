package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.VipCenterActivity;

/* loaded from: classes2.dex */
public class VipCenterActivity_ViewBinding<T extends VipCenterActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21660b;

    /* renamed from: c */
    private View f21661c;

    public VipCenterActivity_ViewBinding(final T t, View view) {
        this.f21660b = t;
        View a = Utils.m21578a(view, R.id.finish_btn, "method 'onClick'");
        this.f21661c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VipCenterActivity_ViewBinding.1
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
        if (this.f21660b != null) {
            this.f21661c.setOnClickListener(null);
            this.f21661c = null;
            this.f21660b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
