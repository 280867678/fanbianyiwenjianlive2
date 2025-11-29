package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.GoldNotEnoughActivity;

/* loaded from: classes2.dex */
public class GoldNotEnoughActivity_ViewBinding<T extends GoldNotEnoughActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20542b;

    /* renamed from: c */
    private View f20543c;

    /* renamed from: d */
    private View f20544d;

    /* renamed from: e */
    private View f20545e;

    /* renamed from: f */
    private View f20546f;

    /* renamed from: g */
    private View f20547g;

    public GoldNotEnoughActivity_ViewBinding(final T t, View view) {
        this.f20542b = t;
        t.mDefaultRl = (RelativeLayout) Utils.m21577a(view, R.id.default_rl, "field 'mDefaultRl'", RelativeLayout.class);
        t.mDefaultIv = (ImageView) Utils.m21577a(view, R.id.default_iv, "field 'mDefaultIv'", ImageView.class);
        t.mDefaultNameTv = (TextView) Utils.m21577a(view, R.id.default_name_tv, "field 'mDefaultNameTv'", TextView.class);
        t.mDefaultCheckIv = (ImageView) Utils.m21577a(view, R.id.default_check_iv, "field 'mDefaultCheckIv'", ImageView.class);
        View a = Utils.m21578a(view, R.id.charge_tv, "method 'onClick'");
        this.f20543c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.top_v, "method 'onClick'");
        this.f20544d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.upgrade_tv, "method 'onClick'");
        this.f20545e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.more_tv, "method 'onClick'");
        this.f20546f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.get_gold_tv, "method 'onClick'");
        this.f20547g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity_ViewBinding.5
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
        T t = this.f20542b;
        if (t != null) {
            t.mDefaultRl = null;
            t.mDefaultIv = null;
            t.mDefaultNameTv = null;
            t.mDefaultCheckIv = null;
            this.f20543c.setOnClickListener(null);
            this.f20543c = null;
            this.f20544d.setOnClickListener(null);
            this.f20544d = null;
            this.f20545e.setOnClickListener(null);
            this.f20545e = null;
            this.f20546f.setOnClickListener(null);
            this.f20546f = null;
            this.f20547g.setOnClickListener(null);
            this.f20547g = null;
            this.f20542b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
