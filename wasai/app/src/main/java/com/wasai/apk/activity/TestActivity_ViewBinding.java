package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.TestActivity;
import com.wasai.apk.view.banner.ScrollBanner;

/* loaded from: classes2.dex */
public class TestActivity_ViewBinding<T extends TestActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21326b;

    public TestActivity_ViewBinding(T t, View view) {
        this.f21326b = t;
        t.banner = (ScrollBanner) Utils.m21577a(view, R.id.banner, "field 'banner'", ScrollBanner.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21326b;
        if (t != null) {
            t.banner = null;
            this.f21326b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
