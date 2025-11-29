package com.wasai.apk.activity;

import android.support.constraint.ConstraintLayout;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.SetBdBeautyActivity;

/* loaded from: classes2.dex */
public class SetBdBeautyActivity_ViewBinding<T extends SetBdBeautyActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21184b;

    /* renamed from: c */
    private View f21185c;

    /* renamed from: d */
    private View f21186d;

    public SetBdBeautyActivity_ViewBinding(final T t, View view) {
        this.f21184b = t;
        t.mContentFl = (ConstraintLayout) Utils.m21577a(view, R.id.content_fl, "field 'mContentFl'", ConstraintLayout.class);
        View a = Utils.m21578a(view, R.id.finish_iv, "method 'onClick'");
        this.f21185c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetBdBeautyActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.switch_iv, "method 'onClick'");
        this.f21186d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetBdBeautyActivity_ViewBinding.2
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
        T t = this.f21184b;
        if (t != null) {
            t.mContentFl = null;
            this.f21185c.setOnClickListener(null);
            this.f21185c = null;
            this.f21186d.setOnClickListener(null);
            this.f21186d = null;
            this.f21184b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
