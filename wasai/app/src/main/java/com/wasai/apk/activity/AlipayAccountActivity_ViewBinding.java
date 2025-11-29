package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.AlipayAccountActivity;

/* loaded from: classes2.dex */
public class AlipayAccountActivity_ViewBinding<T extends AlipayAccountActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20172b;

    /* renamed from: c */
    private View f20173c;

    /* renamed from: d */
    private View f20174d;

    public AlipayAccountActivity_ViewBinding(final T t, View view) {
        this.f20172b = t;
        t.mAlipayAccountEt = (EditText) Utils.m21577a(view, R.id.alipay_account_et, "field 'mAlipayAccountEt'", EditText.class);
        t.mRealNameEt = (EditText) Utils.m21577a(view, R.id.real_name_et, "field 'mRealNameEt'", EditText.class);
        View a = Utils.m21578a(view, R.id.submit_tv, "field 'mSubmitTv' and method 'onClick'");
        t.mSubmitTv = (TextView) Utils.m21576b(a, R.id.submit_tv, "field 'mSubmitTv'", TextView.class);
        this.f20173c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AlipayAccountActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mMoneyCodeIv = (ImageView) Utils.m21577a(view, R.id.money_code_iv, "field 'mMoneyCodeIv'", ImageView.class);
        t.mMoneyDesTv = (TextView) Utils.m21577a(view, R.id.money_des_tv, "field 'mMoneyDesTv'", TextView.class);
        View a2 = Utils.m21578a(view, R.id.code_fl, "method 'onClick'");
        this.f20174d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AlipayAccountActivity_ViewBinding.2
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
        T t = this.f20172b;
        if (t != null) {
            t.mAlipayAccountEt = null;
            t.mRealNameEt = null;
            t.mSubmitTv = null;
            t.mMoneyCodeIv = null;
            t.mMoneyDesTv = null;
            this.f20173c.setOnClickListener(null);
            this.f20173c = null;
            this.f20174d.setOnClickListener(null);
            this.f20174d = null;
            this.f20172b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
