package com.wasai.apk.activity;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.YoungModePasswordActivity;
import com.wasai.apk.view.PwdEditText;

/* loaded from: classes2.dex */
public class YoungModePasswordActivity_ViewBinding<T extends YoungModePasswordActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21748b;

    /* renamed from: c */
    private View f21749c;

    public YoungModePasswordActivity_ViewBinding(final T t, View view) {
        this.f21748b = t;
        t.mTitlePasswordTv = (TextView) Utils.m21577a(view, R.id.title_password_tv, "field 'mTitlePasswordTv'", TextView.class);
        t.mPassCodeEt = (PwdEditText) Utils.m21577a(view, R.id.pass_code_et, "field 'mPassCodeEt'", PwdEditText.class);
        View a = Utils.m21578a(view, R.id.option_tv, "field 'mOptionTv' and method 'onClick'");
        t.mOptionTv = (TextView) Utils.m21576b(a, R.id.option_tv, "field 'mOptionTv'", TextView.class);
        this.f21749c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.YoungModePasswordActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mDesTv = (TextView) Utils.m21577a(view, R.id.des_tv, "field 'mDesTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21748b;
        if (t != null) {
            t.mTitlePasswordTv = null;
            t.mPassCodeEt = null;
            t.mOptionTv = null;
            t.mDesTv = null;
            this.f21749c.setOnClickListener(null);
            this.f21749c = null;
            this.f21748b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
