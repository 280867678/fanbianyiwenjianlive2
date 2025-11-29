package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.RegisterActivity;

/* loaded from: classes2.dex */
public class RegisterActivity_ViewBinding<T extends RegisterActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21076b;

    /* renamed from: c */
    private View f21077c;

    /* renamed from: d */
    private View f21078d;

    /* renamed from: e */
    private View f21079e;

    /* renamed from: f */
    private View f21080f;

    public RegisterActivity_ViewBinding(final T t, View view) {
        this.f21076b = t;
        View a = Utils.m21578a(view, R.id.send_verify_tv, "field 'mSendVerifyTv' and method 'onClick'");
        t.mSendVerifyTv = (TextView) Utils.m21576b(a, R.id.send_verify_tv, "field 'mSendVerifyTv'", TextView.class);
        this.f21077c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.RegisterActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mMobileEt = (EditText) Utils.m21577a(view, R.id.mobile_et, "field 'mMobileEt'", EditText.class);
        t.mCodeEt = (EditText) Utils.m21577a(view, R.id.code_et, "field 'mCodeEt'", EditText.class);
        t.mPassCodeEt = (EditText) Utils.m21577a(view, R.id.pass_code_et, "field 'mPassCodeEt'", EditText.class);
        View a2 = Utils.m21578a(view, R.id.register_tv, "field 'mRegisterTv' and method 'onClick'");
        t.mRegisterTv = (TextView) Utils.m21576b(a2, R.id.register_tv, "field 'mRegisterTv'", TextView.class);
        this.f21078d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.RegisterActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mPassV = Utils.m21578a(view, R.id.pass_v, "field 'mPassV'");
        View a3 = Utils.m21578a(view, R.id.confirm_tv, "field 'tvConfirmBtn' and method 'onClick'");
        t.tvConfirmBtn = (TextView) Utils.m21576b(a3, R.id.confirm_tv, "field 'tvConfirmBtn'", TextView.class);
        this.f21079e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.RegisterActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.login_tv, "method 'onClick'");
        this.f21080f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.RegisterActivity_ViewBinding.4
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
        T t = this.f21076b;
        if (t != null) {
            t.mSendVerifyTv = null;
            t.mMobileEt = null;
            t.mCodeEt = null;
            t.mPassCodeEt = null;
            t.mRegisterTv = null;
            t.mPassV = null;
            t.tvConfirmBtn = null;
            this.f21077c.setOnClickListener(null);
            this.f21077c = null;
            this.f21078d.setOnClickListener(null);
            this.f21078d = null;
            this.f21079e.setOnClickListener(null);
            this.f21079e = null;
            this.f21080f.setOnClickListener(null);
            this.f21080f = null;
            this.f21076b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
