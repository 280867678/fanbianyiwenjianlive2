package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.PhoneVerifyActivity;

/* loaded from: classes2.dex */
public class PhoneVerifyActivity_ViewBinding<T extends PhoneVerifyActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20879b;

    /* renamed from: c */
    private View f20880c;

    /* renamed from: d */
    private View f20881d;

    public PhoneVerifyActivity_ViewBinding(final T t, View view) {
        this.f20879b = t;
        View a = Utils.m21578a(view, R.id.get_tv, "field 'mSendVerifyTv' and method 'onClick'");
        t.mSendVerifyTv = (TextView) Utils.m21576b(a, R.id.get_tv, "field 'mSendVerifyTv'", TextView.class);
        this.f20880c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneVerifyActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mMobileEt = (EditText) Utils.m21577a(view, R.id.mobile_et, "field 'mMobileEt'", EditText.class);
        t.mCodeEt = (EditText) Utils.m21577a(view, R.id.code_et, "field 'mCodeEt'", EditText.class);
        View a2 = Utils.m21578a(view, R.id.finish_tv, "method 'onClick'");
        this.f20881d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneVerifyActivity_ViewBinding.2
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
        T t = this.f20879b;
        if (t != null) {
            t.mSendVerifyTv = null;
            t.mMobileEt = null;
            t.mCodeEt = null;
            this.f20880c.setOnClickListener(null);
            this.f20880c = null;
            this.f20881d.setOnClickListener(null);
            this.f20881d = null;
            this.f20879b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
