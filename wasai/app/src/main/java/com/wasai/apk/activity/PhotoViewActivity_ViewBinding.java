package com.wasai.apk.activity;

import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.PhotoViewActivity;

/* loaded from: classes2.dex */
public class PhotoViewActivity_ViewBinding<T extends PhotoViewActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20893b;

    public PhotoViewActivity_ViewBinding(T t, View view) {
        this.f20893b = t;
        t.mContentVp = (ViewPager) Utils.m21577a(view, R.id.content_vp, "field 'mContentVp'", ViewPager.class);
        t.mIndicatorLl = (LinearLayout) Utils.m21577a(view, R.id.indicator_ll, "field 'mIndicatorLl'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20893b;
        if (t != null) {
            t.mContentVp = null;
            t.mIndicatorLl = null;
            this.f20893b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
