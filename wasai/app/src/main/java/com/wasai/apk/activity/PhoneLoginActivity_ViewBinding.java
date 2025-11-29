package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.PhoneLoginActivity;

/* loaded from: classes2.dex */
public class PhoneLoginActivity_ViewBinding<T extends PhoneLoginActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20822b;

    /* renamed from: c */
    private View f20823c;

    /* renamed from: d */
    private View f20824d;

    /* renamed from: e */
    private View f20825e;

    /* renamed from: f */
    private View f20826f;

    /* renamed from: g */
    private View f20827g;

    /* renamed from: h */
    private View f20828h;

    /* renamed from: i */
    private View f20829i;

    /* renamed from: j */
    private View f20830j;

    public PhoneLoginActivity_ViewBinding(final T t, View view) {
        this.f20822b = t;
        View a = Utils.m21578a(view, R.id.send_verify_tv, "field 'mSendVerifyTv' and method 'onClick'");
        t.mSendVerifyTv = (TextView) Utils.m21576b(a, R.id.send_verify_tv, "field 'mSendVerifyTv'", TextView.class);
        this.f20823c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mMobileEt = (EditText) Utils.m21577a(view, R.id.mobile_et, "field 'mMobileEt'", EditText.class);
        t.mCodeEt = (EditText) Utils.m21577a(view, R.id.code_et, "field 'mCodeEt'", EditText.class);
        t.mAccountV = Utils.m21578a(view, R.id.account_v, "field 'mAccountV'");
        t.mAccountSmallTv = (TextView) Utils.m21577a(view, R.id.account_small_tv, "field 'mAccountSmallTv'", TextView.class);
        t.mAccountBigTv = (TextView) Utils.m21577a(view, R.id.account_big_tv, "field 'mAccountBigTv'", TextView.class);
        t.mVerifySmallTv = (TextView) Utils.m21577a(view, R.id.verify_small_tv, "field 'mVerifySmallTv'", TextView.class);
        t.mVerifyBigTv = (TextView) Utils.m21577a(view, R.id.verify_big_tv, "field 'mVerifyBigTv'", TextView.class);
        t.mVerifyV = Utils.m21578a(view, R.id.verify_v, "field 'mVerifyV'");
        View a2 = Utils.m21578a(view, R.id.forget_tv, "field 'mForgetTv' and method 'onClick'");
        t.mForgetTv = (TextView) Utils.m21576b(a2, R.id.forget_tv, "field 'mForgetTv'", TextView.class);
        this.f20824d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.login_tv, "field 'mLoginBtn' and method 'onClick'");
        t.mLoginBtn = (TextView) Utils.m21576b(a3, R.id.login_tv, "field 'mLoginBtn'", TextView.class);
        this.f20825e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.host_address = (EditText) Utils.m21577a(view, R.id.host_address, "field 'host_address'", EditText.class);
        t.socket_ip = (EditText) Utils.m21577a(view, R.id.socket_ip, "field 'socket_ip'", EditText.class);
        View a4 = Utils.m21578a(view, R.id.account_ll, "method 'onClick'");
        this.f20826f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.verify_code_ll, "method 'onClick'");
        this.f20827g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.register_tv, "method 'onClick'");
        this.f20828h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.agree_tv, "method 'onClick'");
        this.f20829i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.7
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a8 = Utils.m21578a(view, R.id.we_chat_tv, "method 'onClick'");
        this.f20830j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity_ViewBinding.8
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
        T t = this.f20822b;
        if (t != null) {
            t.mSendVerifyTv = null;
            t.mMobileEt = null;
            t.mCodeEt = null;
            t.mAccountV = null;
            t.mAccountSmallTv = null;
            t.mAccountBigTv = null;
            t.mVerifySmallTv = null;
            t.mVerifyBigTv = null;
            t.mVerifyV = null;
            t.mForgetTv = null;
            t.mLoginBtn = null;
            t.host_address = null;
            t.socket_ip = null;
            this.f20823c.setOnClickListener(null);
            this.f20823c = null;
            this.f20824d.setOnClickListener(null);
            this.f20824d = null;
            this.f20825e.setOnClickListener(null);
            this.f20825e = null;
            this.f20826f.setOnClickListener(null);
            this.f20826f = null;
            this.f20827g.setOnClickListener(null);
            this.f20827g = null;
            this.f20828h.setOnClickListener(null);
            this.f20828h = null;
            this.f20829i.setOnClickListener(null);
            this.f20829i = null;
            this.f20830j.setOnClickListener(null);
            this.f20830j = null;
            this.f20822b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
