package com.wasai.apk.activity;

import android.support.design.widget.TabLayout;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.InviteEarnActivity;

/* loaded from: classes2.dex */
public class InviteEarnActivity_ViewBinding<T extends InviteEarnActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20588b;

    /* renamed from: c */
    private View f20589c;

    /* renamed from: d */
    private View f20590d;

    /* renamed from: e */
    private View f20591e;

    /* renamed from: f */
    private View f20592f;

    /* renamed from: g */
    private View f20593g;

    public InviteEarnActivity_ViewBinding(final T t, View view) {
        this.f20588b = t;
        t.mEarnGoldTv = (TextView) Utils.m21577a(view, R.id.earn_gold_tv, "field 'mEarnGoldTv'", TextView.class);
        t.mInviteManTv = (TextView) Utils.m21577a(view, R.id.invite_man_tv, "field 'mInviteManTv'", TextView.class);
        t.mContentVp = (ViewPager) Utils.m21577a(view, R.id.content_vp, "field 'mContentVp'", ViewPager.class);
        t.mTabLayout = (TabLayout) Utils.m21577a(view, R.id.tabs, "field 'mTabLayout'", TabLayout.class);
        t.mWeekInviteManTv = (TextView) Utils.m21577a(view, R.id.week_invite_man_tv, "field 'mWeekInviteManTv'", TextView.class);
        t.mWeekShareTv = (TextView) Utils.m21577a(view, R.id.week_share_tv, "field 'mWeekShareTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.invite_man_l, "field 'i' and method 'onClick'");
        t.f20578i = (LinearLayout) Utils.m21576b(a, R.id.invite_man_l, "field 'i'", LinearLayout.class);
        this.f20589c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InviteEarnActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.week_invite_man_l, "field 'w' and method 'onClick'");
        t.f20579w = (LinearLayout) Utils.m21576b(a2, R.id.week_invite_man_l, "field 'w'", LinearLayout.class);
        this.f20590d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InviteEarnActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.rule_tv, "method 'onClick'");
        this.f20591e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InviteEarnActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.earn_tv, "method 'onClick'");
        this.f20592f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InviteEarnActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.back_black_iv, "method 'onClick'");
        this.f20593g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.InviteEarnActivity_ViewBinding.5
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
        T t = this.f20588b;
        if (t != null) {
            t.mEarnGoldTv = null;
            t.mInviteManTv = null;
            t.mContentVp = null;
            t.mTabLayout = null;
            t.mWeekInviteManTv = null;
            t.mWeekShareTv = null;
            t.f20578i = null;
            t.f20579w = null;
            this.f20589c.setOnClickListener(null);
            this.f20589c = null;
            this.f20590d.setOnClickListener(null);
            this.f20590d = null;
            this.f20591e.setOnClickListener(null);
            this.f20591e = null;
            this.f20592f.setOnClickListener(null);
            this.f20592f = null;
            this.f20593g.setOnClickListener(null);
            this.f20593g = null;
            this.f20588b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
