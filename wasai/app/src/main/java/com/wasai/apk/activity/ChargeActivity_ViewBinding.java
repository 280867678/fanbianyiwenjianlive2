package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ChargeActivity;

/* loaded from: classes2.dex */
public class ChargeActivity_ViewBinding<T extends ChargeActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20475b;

    /* renamed from: c */
    private View f20476c;

    /* renamed from: d */
    private View f20477d;

    /* renamed from: e */
    private View f20478e;

    public ChargeActivity_ViewBinding(final T t, View view) {
        this.f20475b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mGoldNumberTv = (TextView) Utils.m21577a(view, R.id.gold_number_tv, "field 'mGoldNumberTv'", TextView.class);
        t.mPayOptionRv = (RecyclerView) Utils.m21577a(view, R.id.pay_option_rv, "field 'mPayOptionRv'", RecyclerView.class);
        View a = Utils.m21578a(view, R.id.account_detail_tv, "method 'onClick'");
        this.f20476c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ChargeActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.right_text, "method 'onClick'");
        this.f20477d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ChargeActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.go_pay_tv, "method 'onClick'");
        this.f20478e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ChargeActivity_ViewBinding.3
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
        T t = this.f20475b;
        if (t != null) {
            t.mContentRv = null;
            t.mGoldNumberTv = null;
            t.mPayOptionRv = null;
            this.f20476c.setOnClickListener(null);
            this.f20476c = null;
            this.f20477d.setOnClickListener(null);
            this.f20477d = null;
            this.f20478e.setOnClickListener(null);
            this.f20478e = null;
            this.f20475b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
