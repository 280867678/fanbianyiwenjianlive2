package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ApplyVerifyOneActivity;

/* loaded from: classes2.dex */
public class ApplyVerifyOneActivity_ViewBinding<T extends ApplyVerifyOneActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20250b;

    /* renamed from: c */
    private View f20251c;

    /* renamed from: d */
    private View f20252d;

    /* renamed from: e */
    private View f20253e;

    /* renamed from: f */
    private View f20254f;

    public ApplyVerifyOneActivity_ViewBinding(final T t, View view) {
        this.f20250b = t;
        View a = Utils.m21578a(view, R.id.head_img_iv, "field 'mHeadImgIv' and method 'onClick'");
        t.mHeadImgIv = (ImageView) Utils.m21576b(a, R.id.head_img_iv, "field 'mHeadImgIv'", ImageView.class);
        this.f20251c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.self_iv, "field 'mSelfIv' and method 'onClick'");
        t.mSelfIv = (ImageView) Utils.m21576b(a2, R.id.self_iv, "field 'mSelfIv'", ImageView.class);
        this.f20252d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.submit_now_tv, "method 'onClick'");
        this.f20253e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.agree_tv, "method 'onClick'");
        this.f20254f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity_ViewBinding.4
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
        T t = this.f20250b;
        if (t != null) {
            t.mHeadImgIv = null;
            t.mSelfIv = null;
            this.f20251c.setOnClickListener(null);
            this.f20251c = null;
            this.f20252d.setOnClickListener(null);
            this.f20252d = null;
            this.f20253e.setOnClickListener(null);
            this.f20253e = null;
            this.f20254f.setOnClickListener(null);
            this.f20254f = null;
            this.f20250b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
