package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ApplyCPSActivity;

/* loaded from: classes2.dex */
public class ApplyCPSActivity_ViewBinding<T extends ApplyCPSActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20186b;

    /* renamed from: c */
    private View f20187c;

    /* renamed from: d */
    private View f20188d;

    /* renamed from: e */
    private View f20189e;

    /* renamed from: f */
    private View f20190f;

    public ApplyCPSActivity_ViewBinding(final T t, View view) {
        this.f20186b = t;
        View a = Utils.m21578a(view, R.id.withdraw_way_tv, "field 'mWithdrawWayTv' and method 'onClick'");
        t.mWithdrawWayTv = (TextView) Utils.m21576b(a, R.id.withdraw_way_tv, "field 'mWithdrawWayTv'", TextView.class);
        this.f20187c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCPSActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mChannelNameEt = (EditText) Utils.m21577a(view, R.id.channel_name_et, "field 'mChannelNameEt'", EditText.class);
        t.mChannelWebEt = (EditText) Utils.m21577a(view, R.id.channel_web_et, "field 'mChannelWebEt'", EditText.class);
        t.mActiveNumberEt = (EditText) Utils.m21577a(view, R.id.active_number_et, "field 'mActiveNumberEt'", EditText.class);
        t.mPercentTv = (TextView) Utils.m21577a(view, R.id.percent_tv, "field 'mPercentTv'", TextView.class);
        t.mRealNameEt = (EditText) Utils.m21577a(view, R.id.real_name_et, "field 'mRealNameEt'", EditText.class);
        t.mAccountEt = (EditText) Utils.m21577a(view, R.id.account_et, "field 'mAccountEt'", EditText.class);
        t.mContactEt = (EditText) Utils.m21577a(view, R.id.contact_et, "field 'mContactEt'", EditText.class);
        View a2 = Utils.m21578a(view, R.id.add_tv, "method 'onClick'");
        this.f20188d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCPSActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.sub_tv, "method 'onClick'");
        this.f20189e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCPSActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.apply_tv, "method 'onClick'");
        this.f20190f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCPSActivity_ViewBinding.4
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
        T t = this.f20186b;
        if (t != null) {
            t.mWithdrawWayTv = null;
            t.mChannelNameEt = null;
            t.mChannelWebEt = null;
            t.mActiveNumberEt = null;
            t.mPercentTv = null;
            t.mRealNameEt = null;
            t.mAccountEt = null;
            t.mContactEt = null;
            this.f20187c.setOnClickListener(null);
            this.f20187c = null;
            this.f20188d.setOnClickListener(null);
            this.f20188d = null;
            this.f20189e.setOnClickListener(null);
            this.f20189e = null;
            this.f20190f.setOnClickListener(null);
            this.f20190f = null;
            this.f20186b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
