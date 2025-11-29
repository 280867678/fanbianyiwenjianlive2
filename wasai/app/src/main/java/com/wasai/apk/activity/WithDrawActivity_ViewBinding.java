package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.WithDrawActivity;

/* loaded from: classes2.dex */
public class WithDrawActivity_ViewBinding<T extends WithDrawActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21708b;

    /* renamed from: c */
    private View f21709c;

    /* renamed from: d */
    private View f21710d;

    /* renamed from: e */
    private View f21711e;

    /* renamed from: f */
    private View f21712f;

    /* renamed from: g */
    private View f21713g;

    public WithDrawActivity_ViewBinding(final T t, View view) {
        this.f21708b = t;
        t.mGoldTv = (TextView) Utils.m21577a(view, R.id.gold_tv, "field 'mGoldTv'", TextView.class);
        t.mAlipayIv = (ImageView) Utils.m21577a(view, R.id.alipay_iv, "field 'mAlipayIv'", ImageView.class);
        t.mAlipayV = Utils.m21578a(view, R.id.alipay_v, "field 'mAlipayV'");
        t.mWeChatIv = (ImageView) Utils.m21577a(view, R.id.we_chat_iv, "field 'mWeChatIv'", ImageView.class);
        t.mWeChatV = Utils.m21578a(view, R.id.we_chat_v, "field 'mWeChatV'");
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mNeedGoldTv = (TextView) Utils.m21577a(view, R.id.need_gold_tv, "field 'mNeedGoldTv'", TextView.class);
        t.mNoAccountTv = (TextView) Utils.m21577a(view, R.id.no_account_tv, "field 'mNoAccountTv'", TextView.class);
        t.mNickNameTv = (TextView) Utils.m21577a(view, R.id.nick_name_tv, "field 'mNickNameTv'", TextView.class);
        t.mRealNameTv = (TextView) Utils.m21577a(view, R.id.real_name_tv, "field 'mRealNameTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.alipay_ll, "method 'onClick'");
        this.f21709c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WithDrawActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.we_chat_ll, "method 'onClick'");
        this.f21710d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WithDrawActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.with_draw_tv, "method 'onClick'");
        this.f21711e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WithDrawActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.bind_tv, "method 'onClick'");
        this.f21712f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WithDrawActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.right_text, "method 'onClick'");
        this.f21713g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WithDrawActivity_ViewBinding.5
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
        T t = this.f21708b;
        if (t != null) {
            t.mGoldTv = null;
            t.mAlipayIv = null;
            t.mAlipayV = null;
            t.mWeChatIv = null;
            t.mWeChatV = null;
            t.mContentRv = null;
            t.mNeedGoldTv = null;
            t.mNoAccountTv = null;
            t.mNickNameTv = null;
            t.mRealNameTv = null;
            this.f21709c.setOnClickListener(null);
            this.f21709c = null;
            this.f21710d.setOnClickListener(null);
            this.f21710d = null;
            this.f21711e.setOnClickListener(null);
            this.f21711e = null;
            this.f21712f.setOnClickListener(null);
            this.f21712f = null;
            this.f21713g.setOnClickListener(null);
            this.f21713g = null;
            this.f21708b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
