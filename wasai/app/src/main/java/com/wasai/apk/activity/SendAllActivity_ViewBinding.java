package com.wasai.apk.activity;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.SendAllActivity;

/* loaded from: classes2.dex */
public class SendAllActivity_ViewBinding<T extends SendAllActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21176b;

    public SendAllActivity_ViewBinding(T t, View view) {
        this.f21176b = t;
        t.tv_send = (TextView) Utils.m21577a(view, R.id.tv_sand_all_btn, "field 'tv_send'", TextView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21176b;
        if (t != null) {
            t.tv_send = null;
            this.f21176b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
