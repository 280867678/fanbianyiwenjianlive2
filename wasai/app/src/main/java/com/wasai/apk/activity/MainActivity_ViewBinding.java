package com.wasai.apk.activity;

import android.support.p025v4.view.ViewPager;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.MainActivity;
import com.wasai.apk.view.tab.TabPagerLayout;

/* loaded from: classes2.dex */
public class MainActivity_ViewBinding<T extends MainActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20631b;

    public MainActivity_ViewBinding(T t, View view) {
        this.f20631b = t;
        t.mContentVp = (ViewPager) Utils.m21577a(view, R.id.content_vp, "field 'mContentVp'", ViewPager.class);
        t.tabPagerLayout = (TabPagerLayout) Utils.m21577a(view, R.id.tabpager, "field 'tabPagerLayout'", TabPagerLayout.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20631b;
        if (t != null) {
            t.mContentVp = null;
            t.tabPagerLayout = null;
            this.f20631b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
