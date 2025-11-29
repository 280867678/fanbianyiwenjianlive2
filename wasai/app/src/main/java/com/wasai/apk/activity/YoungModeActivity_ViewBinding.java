package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.YoungModeActivity;

/* loaded from: classes2.dex */
public class YoungModeActivity_ViewBinding<T extends YoungModeActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21742b;

    /* renamed from: c */
    private View f21743c;

    public YoungModeActivity_ViewBinding(final T t, View view) {
        this.f21742b = t;
        View a = Utils.m21578a(view, R.id.open_tv, "method 'onClick'");
        this.f21743c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.YoungModeActivity_ViewBinding.1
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
        if (this.f21742b != null) {
            this.f21743c.setOnClickListener(null);
            this.f21743c = null;
            this.f21742b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
