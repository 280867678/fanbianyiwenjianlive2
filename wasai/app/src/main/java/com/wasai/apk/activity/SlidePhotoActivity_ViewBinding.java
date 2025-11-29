package com.wasai.apk.activity;

import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.SlidePhotoActivity;

/* loaded from: classes2.dex */
public class SlidePhotoActivity_ViewBinding<T extends SlidePhotoActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21306b;

    /* renamed from: c */
    private View f21307c;

    public SlidePhotoActivity_ViewBinding(final T t, View view) {
        this.f21306b = t;
        t.contentVp = (ViewPager) Utils.m21577a(view, R.id.content_vp, "field 'contentVp'", ViewPager.class);
        t.indexTv = (TextView) Utils.m21577a(view, R.id.index_tv, "field 'indexTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.finish_btn, "method 'onClick'");
        this.f21307c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SlidePhotoActivity_ViewBinding.1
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
        T t = this.f21306b;
        if (t != null) {
            t.contentVp = null;
            t.indexTv = null;
            this.f21307c.setOnClickListener(null);
            this.f21307c = null;
            this.f21306b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
