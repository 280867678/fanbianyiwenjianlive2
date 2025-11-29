package com.wasai.apk.activity;

import android.support.constraint.ConstraintLayout;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.opensource.svgaplayer.SVGAImageView;
import com.wasai.apk.R;
import com.wasai.apk.activity.BigHouseActivity;

/* loaded from: classes2.dex */
public class BigHouseActivity_ViewBinding<T extends BigHouseActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20390b;

    /* renamed from: c */
    private View f20391c;

    /* renamed from: d */
    private View f20392d;

    /* renamed from: e */
    private View f20393e;

    /* renamed from: f */
    private View f20394f;

    /* renamed from: g */
    private View f20395g;

    /* renamed from: h */
    private View f20396h;

    /* renamed from: i */
    private View f20397i;

    /* renamed from: j */
    private View f20398j;

    /* renamed from: k */
    private View f20399k;

    /* renamed from: l */
    private View f20400l;

    /* renamed from: m */
    private View f20401m;

    /* renamed from: n */
    private View f20402n;

    /* renamed from: o */
    private View f20403o;

    /* renamed from: p */
    private View f20404p;

    /* renamed from: q */
    private View f20405q;

    /* renamed from: r */
    private View f20406r;

    /* renamed from: s */
    private View f20407s;

    /* renamed from: t */
    private View f20408t;

    /* renamed from: u */
    private View f20409u;

    public BigHouseActivity_ViewBinding(final T t, View view) {
        this.f20390b = t;
        t.mContentFl = (ConstraintLayout) Utils.m21577a(view, R.id.content_fl, "field 'mContentFl'", ConstraintLayout.class);
        t.mFurryCoverIv = (ImageView) Utils.m21577a(view, R.id.furry_cover_iv, "field 'mFurryCoverIv'", ImageView.class);
        t.mLiveEndTv = (TextView) Utils.m21577a(view, R.id.live_end_tv, "field 'mLiveEndTv'", TextView.class);
        t.mStartLiveFl = (FrameLayout) Utils.m21577a(view, R.id.start_live_fl, "field 'mStartLiveFl'", FrameLayout.class);
        View a = Utils.m21578a(view, R.id.living_layout_fl, "field 'mLivingLayoutFl' and method 'onClick'");
        t.mLivingLayoutFl = (FrameLayout) Utils.m21576b(a, R.id.living_layout_fl, "field 'mLivingLayoutFl'", FrameLayout.class);
        this.f20391c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mCoverIv = (ImageView) Utils.m21577a(view, R.id.cover_iv, "field 'mCoverIv'", ImageView.class);
        t.mStartBottomLl = (LinearLayout) Utils.m21577a(view, R.id.start_bottom_ll, "field 'mStartBottomLl'", LinearLayout.class);
        View a2 = Utils.m21578a(view, R.id.head_iv, "field 'mHeadIv' and method 'onClick'");
        t.mHeadIv = (ImageView) Utils.m21576b(a2, R.id.head_iv, "field 'mHeadIv'", ImageView.class);
        this.f20392d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.12
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mNickTv = (TextView) Utils.m21577a(view, R.id.nick_tv, "field 'mNickTv'", TextView.class);
        t.mFocusNumberTv = (TextView) Utils.m21577a(view, R.id.focus_number_tv, "field 'mFocusNumberTv'", TextView.class);
        View a3 = Utils.m21578a(view, R.id.focus_tv, "field 'mFocusTv' and method 'onClick'");
        t.mFocusTv = (TextView) Utils.m21576b(a3, R.id.focus_tv, "field 'mFocusTv'", TextView.class);
        this.f20393e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.13
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.total_number_tv, "field 'mTotalNumberTv' and method 'onClick'");
        t.mTotalNumberTv = (TextView) Utils.m21576b(a4, R.id.total_number_tv, "field 'mTotalNumberTv'", TextView.class);
        this.f20394f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.14
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mTopUserRv = (RecyclerView) Utils.m21577a(view, R.id.top_user_rv, "field 'mTopUserRv'", RecyclerView.class);
        View a5 = Utils.m21578a(view, R.id.camera_iv, "field 'mCameraIv' and method 'onClick'");
        t.mCameraIv = (ImageView) Utils.m21576b(a5, R.id.camera_iv, "field 'mCameraIv'", ImageView.class);
        this.f20395g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.15
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mMessageRv = (RecyclerView) Utils.m21577a(view, R.id.message_rv, "field 'mMessageRv'", RecyclerView.class);
        t.mGiftContainerLl = (LinearLayout) Utils.m21577a(view, R.id.gift_container_ll, "field 'mGiftContainerLl'", LinearLayout.class);
        t.mTopInfoLl = (LinearLayout) Utils.m21577a(view, R.id.top_info_ll, "field 'mTopInfoLl'", LinearLayout.class);
        t.mGifSv = (SVGAImageView) Utils.m21577a(view, R.id.gif_sv, "field 'mGifSv'", SVGAImageView.class);
        View a6 = Utils.m21578a(view, R.id.close_iv, "method 'onClick'");
        this.f20396h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.16
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.beauty_tv, "method 'onClick'");
        this.f20397i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.17
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a8 = Utils.m21578a(view, R.id.camera_tv, "method 'onClick'");
        this.f20398j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.18
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a9 = Utils.m21578a(view, R.id.start_live_tv, "method 'onClick'");
        this.f20399k = a9;
        a9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.19
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a10 = Utils.m21578a(view, R.id.live_close_iv, "method 'onClick'");
        this.f20400l = a10;
        a10.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a11 = Utils.m21578a(view, R.id.qq_iv, "method 'onClick'");
        this.f20401m = a11;
        a11.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a12 = Utils.m21578a(view, R.id.we_chat_iv, "method 'onClick'");
        this.f20402n = a12;
        a12.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a13 = Utils.m21578a(view, R.id.we_circle_iv, "method 'onClick'");
        this.f20403o = a13;
        a13.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a14 = Utils.m21578a(view, R.id.qzone_iv, "method 'onClick'");
        this.f20404p = a14;
        a14.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a15 = Utils.m21578a(view, R.id.share_iv, "method 'onClick'");
        this.f20405q = a15;
        a15.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.7
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a16 = Utils.m21578a(view, R.id.input_tv, "method 'onClick'");
        this.f20406r = a16;
        a16.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.8
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a17 = Utils.m21578a(view, R.id.gift_iv, "method 'onClick'");
        this.f20407s = a17;
        a17.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.9
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a18 = Utils.m21578a(view, R.id.deal_one_tv, "method 'onClick'");
        this.f20408t = a18;
        a18.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.10
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a19 = Utils.m21578a(view, R.id.connect_tv, "method 'onClick'");
        this.f20409u = a19;
        a19.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity_ViewBinding.11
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
        T t = this.f20390b;
        if (t != null) {
            t.mContentFl = null;
            t.mFurryCoverIv = null;
            t.mLiveEndTv = null;
            t.mStartLiveFl = null;
            t.mLivingLayoutFl = null;
            t.mCoverIv = null;
            t.mStartBottomLl = null;
            t.mHeadIv = null;
            t.mNickTv = null;
            t.mFocusNumberTv = null;
            t.mFocusTv = null;
            t.mTotalNumberTv = null;
            t.mTopUserRv = null;
            t.mCameraIv = null;
            t.mMessageRv = null;
            t.mGiftContainerLl = null;
            t.mTopInfoLl = null;
            t.mGifSv = null;
            this.f20391c.setOnClickListener(null);
            this.f20391c = null;
            this.f20392d.setOnClickListener(null);
            this.f20392d = null;
            this.f20393e.setOnClickListener(null);
            this.f20393e = null;
            this.f20394f.setOnClickListener(null);
            this.f20394f = null;
            this.f20395g.setOnClickListener(null);
            this.f20395g = null;
            this.f20396h.setOnClickListener(null);
            this.f20396h = null;
            this.f20397i.setOnClickListener(null);
            this.f20397i = null;
            this.f20398j.setOnClickListener(null);
            this.f20398j = null;
            this.f20399k.setOnClickListener(null);
            this.f20399k = null;
            this.f20400l.setOnClickListener(null);
            this.f20400l = null;
            this.f20401m.setOnClickListener(null);
            this.f20401m = null;
            this.f20402n.setOnClickListener(null);
            this.f20402n = null;
            this.f20403o.setOnClickListener(null);
            this.f20403o = null;
            this.f20404p.setOnClickListener(null);
            this.f20404p = null;
            this.f20405q.setOnClickListener(null);
            this.f20405q = null;
            this.f20406r.setOnClickListener(null);
            this.f20406r = null;
            this.f20407s.setOnClickListener(null);
            this.f20407s = null;
            this.f20408t.setOnClickListener(null);
            this.f20408t = null;
            this.f20409u.setOnClickListener(null);
            this.f20409u = null;
            this.f20390b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
