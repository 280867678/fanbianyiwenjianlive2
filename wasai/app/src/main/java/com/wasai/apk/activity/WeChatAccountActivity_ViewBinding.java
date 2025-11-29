package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.WeChatAccountActivity;

/* loaded from: classes2.dex */
public class WeChatAccountActivity_ViewBinding<T extends WeChatAccountActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21684b;

    /* renamed from: c */
    private View f21685c;

    /* renamed from: d */
    private View f21686d;

    public WeChatAccountActivity_ViewBinding(final T t, View view) {
        this.f21684b = t;
        t.mWeChatAccountEt = (EditText) Utils.m21577a(view, R.id.we_chat_account_et, "field 'mWeChatAccountEt'", EditText.class);
        t.mRealNameEt = (EditText) Utils.m21577a(view, R.id.real_name_et, "field 'mRealNameEt'", EditText.class);
        View a = Utils.m21578a(view, R.id.submit_tv, "field 'mSubmitTv' and method 'onClick'");
        t.mSubmitTv = (TextView) Utils.m21576b(a, R.id.submit_tv, "field 'mSubmitTv'", TextView.class);
        this.f21685c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WeChatAccountActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mMoneyCodeIv = (ImageView) Utils.m21577a(view, R.id.money_code_iv, "field 'mMoneyCodeIv'", ImageView.class);
        t.mMoneyDesTv = (TextView) Utils.m21577a(view, R.id.money_des_tv, "field 'mMoneyDesTv'", TextView.class);
        View a2 = Utils.m21578a(view, R.id.code_fl, "method 'onClick'");
        this.f21686d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WeChatAccountActivity_ViewBinding.2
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
        T t = this.f21684b;
        if (t != null) {
            t.mWeChatAccountEt = null;
            t.mRealNameEt = null;
            t.mSubmitTv = null;
            t.mMoneyCodeIv = null;
            t.mMoneyDesTv = null;
            this.f21685c.setOnClickListener(null);
            this.f21685c = null;
            this.f21686d.setOnClickListener(null);
            this.f21686d = null;
            this.f21684b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
