package com.wasai.apk.activity;

import android.support.constraint.ConstraintLayout;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.opensource.svgaplayer.SVGAImageView;
import com.wasai.apk.R;
import com.wasai.apk.activity.QuickVideoChatActivity;

/* loaded from: classes2.dex */
public class QuickVideoChatActivity_ViewBinding<T extends QuickVideoChatActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20997b;

    /* renamed from: c */
    private View f20998c;

    /* renamed from: d */
    private View f20999d;

    /* renamed from: e */
    private View f21000e;

    /* renamed from: f */
    private View f21001f;

    /* renamed from: g */
    private View f21002g;

    /* renamed from: h */
    private View f21003h;

    /* renamed from: i */
    private View f21004i;

    /* renamed from: j */
    private View f21005j;

    /* renamed from: k */
    private View f21006k;

    /* renamed from: l */
    private View f21007l;

    /* renamed from: m */
    private View f21008m;

    /* renamed from: n */
    private View f21009n;

    /* renamed from: o */
    private View f21010o;

    /* renamed from: p */
    private View f21011p;

    /* renamed from: q */
    private View f21012q;

    public QuickVideoChatActivity_ViewBinding(final T t, View view) {
        this.f20997b = t;
        View a = Utils.m21578a(view, R.id.content_fl, "field 'mContentFl' and method 'onClick'");
        t.mContentFl = (ConstraintLayout) Utils.m21576b(a, R.id.content_fl, "field 'mContentFl'", ConstraintLayout.class);
        this.f20998c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.remote_fl, "field 'mRemoteFl' and method 'onClick'");
        t.mRemoteFl = (ConstraintLayout) Utils.m21576b(a2, R.id.remote_fl, "field 'mRemoteFl'", ConstraintLayout.class);
        this.f20999d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.8
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.start_quick_tv, "field 'mStartQuickTv' and method 'onClick'");
        t.mStartQuickTv = (TextView) Utils.m21576b(a3, R.id.start_quick_tv, "field 'mStartQuickTv'", TextView.class);
        this.f21000e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.9
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mBigCoverBlackV = Utils.m21578a(view, R.id.big_cover_black_v, "field 'mBigCoverBlackV'");
        t.mSmallCoverBlackV = Utils.m21578a(view, R.id.small_cover_black_v, "field 'mSmallCoverBlackV'");
        t.mHaveOffCameraTv = (TextView) Utils.m21577a(view, R.id.have_off_camera_tv, "field 'mHaveOffCameraTv'", TextView.class);
        t.mLittleLl = (LinearLayout) Utils.m21577a(view, R.id.little_ll, "field 'mLittleLl'", LinearLayout.class);
        View a4 = Utils.m21578a(view, R.id.close_video_iv, "field 'mCloseVideoIv' and method 'onClick'");
        t.mCloseVideoIv = (ImageView) Utils.m21576b(a4, R.id.close_video_iv, "field 'mCloseVideoIv'", ImageView.class);
        this.f21001f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.10
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.close_micro_iv, "field 'mCloseMicroIv' and method 'onClick'");
        t.mCloseMicroIv = (ImageView) Utils.m21576b(a5, R.id.close_micro_iv, "field 'mCloseMicroIv'", ImageView.class);
        this.f21002g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.11
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mInputLl = (LinearLayout) Utils.m21577a(view, R.id.input_ll, "field 'mInputLl'", LinearLayout.class);
        t.mInputEt = (EditText) Utils.m21577a(view, R.id.input_et, "field 'mInputEt'", EditText.class);
        t.mTextListRv = (RecyclerView) Utils.m21577a(view, R.id.text_list_rv, "field 'mTextListRv'", RecyclerView.class);
        t.mGiftLl = (LinearLayout) Utils.m21577a(view, R.id.gift_ll, "field 'mGiftLl'", LinearLayout.class);
        t.mGiftHeadIv = (ImageView) Utils.m21577a(view, R.id.gift_head_iv, "field 'mGiftHeadIv'", ImageView.class);
        t.mGiftDesTv = (TextView) Utils.m21577a(view, R.id.gift_des_tv, "field 'mGiftDesTv'", TextView.class);
        t.mGiftIv = (ImageView) Utils.m21577a(view, R.id.gift_iv, "field 'mGiftIv'", ImageView.class);
        t.mGiftNumberTv = (TextView) Utils.m21577a(view, R.id.gift_number_tv, "field 'mGiftNumberTv'", TextView.class);
        View a6 = Utils.m21578a(view, R.id.finish_iv, "field 'mFinishIv' and method 'onClick'");
        t.mFinishIv = (ImageView) Utils.m21576b(a6, R.id.finish_iv, "field 'mFinishIv'", ImageView.class);
        this.f21003h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.12
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mTimeTv = (TextView) Utils.m21577a(view, R.id.time_tv, "field 'mTimeTv'", TextView.class);
        t.mInfoLl = (LinearLayout) Utils.m21577a(view, R.id.info_ll, "field 'mInfoLl'", LinearLayout.class);
        t.mHeadIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'mHeadIv'", ImageView.class);
        t.mNickTv = (TextView) Utils.m21577a(view, R.id.nick_tv, "field 'mNickTv'", TextView.class);
        t.mGoldIv = (ImageView) Utils.m21577a(view, R.id.gold_iv, "field 'mGoldIv'", ImageView.class);
        t.mCityTv = (TextView) Utils.m21577a(view, R.id.city_tv, "field 'mCityTv'", TextView.class);
        View a7 = Utils.m21578a(view, R.id.focus_tv, "field 'mFocusTv' and method 'onClick'");
        t.mFocusTv = (TextView) Utils.m21576b(a7, R.id.focus_tv, "field 'mFocusTv'", TextView.class);
        this.f21004i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.13
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mVerifyIv = (ImageView) Utils.m21577a(view, R.id.verify_iv, "field 'mVerifyIv'", ImageView.class);
        t.mAgeTv = (TextView) Utils.m21577a(view, R.id.age_tv, "field 'mAgeTv'", TextView.class);
        t.mJobTv = (TextView) Utils.m21577a(view, R.id.job_tv, "field 'mJobTv'", TextView.class);
        View a8 = Utils.m21578a(view, R.id.micro_iv, "field 'mMicroIv' and method 'onClick'");
        t.mMicroIv = (ImageView) Utils.m21576b(a8, R.id.micro_iv, "field 'mMicroIv'", ImageView.class);
        this.f21005j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.14
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mTimeLl = (LinearLayout) Utils.m21577a(view, R.id.time_ll, "field 'mTimeLl'", LinearLayout.class);
        t.mTodayTimeTv = (TextView) Utils.m21577a(view, R.id.today_time_tv, "field 'mTodayTimeTv'", TextView.class);
        t.mMonthTimeTv = (TextView) Utils.m21577a(view, R.id.month_time_tv, "field 'mMonthTimeTv'", TextView.class);
        View a9 = Utils.m21578a(view, R.id.change_camera_iv, "field 'mChangeCameraIv' and method 'onClick'");
        t.mChangeCameraIv = (ImageView) Utils.m21576b(a9, R.id.change_camera_iv, "field 'mChangeCameraIv'", ImageView.class);
        this.f21006k = a9;
        a9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.15
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mHintTv = (TextView) Utils.m21577a(view, R.id.hint_tv, "field 'mHintTv'", TextView.class);
        t.mLeftGoldTv = (TextView) Utils.m21577a(view, R.id.left_gold_tv, "field 'mLeftGoldTv'", TextView.class);
        t.mGifSv = (SVGAImageView) Utils.m21577a(view, R.id.gif_sv, "field 'mGifSv'", SVGAImageView.class);
        View a10 = Utils.m21578a(view, R.id.hang_up_iv, "method 'onClick'");
        this.f21007l = a10;
        a10.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a11 = Utils.m21578a(view, R.id.change_iv, "method 'onClick'");
        this.f21008m = a11;
        a11.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a12 = Utils.m21578a(view, R.id.reward_iv, "method 'onClick'");
        this.f21009n = a12;
        a12.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a13 = Utils.m21578a(view, R.id.message_iv, "method 'onClick'");
        this.f21010o = a13;
        a13.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a14 = Utils.m21578a(view, R.id.btn_send, "method 'onClick'");
        this.f21011p = a14;
        a14.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a15 = Utils.m21578a(view, R.id.text_cover_v, "method 'onClick'");
        this.f21012q = a15;
        a15.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity_ViewBinding.7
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
        T t = this.f20997b;
        if (t != null) {
            t.mContentFl = null;
            t.mRemoteFl = null;
            t.mStartQuickTv = null;
            t.mBigCoverBlackV = null;
            t.mSmallCoverBlackV = null;
            t.mHaveOffCameraTv = null;
            t.mLittleLl = null;
            t.mCloseVideoIv = null;
            t.mCloseMicroIv = null;
            t.mInputLl = null;
            t.mInputEt = null;
            t.mTextListRv = null;
            t.mGiftLl = null;
            t.mGiftHeadIv = null;
            t.mGiftDesTv = null;
            t.mGiftIv = null;
            t.mGiftNumberTv = null;
            t.mFinishIv = null;
            t.mTimeTv = null;
            t.mInfoLl = null;
            t.mHeadIv = null;
            t.mNickTv = null;
            t.mGoldIv = null;
            t.mCityTv = null;
            t.mFocusTv = null;
            t.mVerifyIv = null;
            t.mAgeTv = null;
            t.mJobTv = null;
            t.mMicroIv = null;
            t.mTimeLl = null;
            t.mTodayTimeTv = null;
            t.mMonthTimeTv = null;
            t.mChangeCameraIv = null;
            t.mHintTv = null;
            t.mLeftGoldTv = null;
            t.mGifSv = null;
            this.f20998c.setOnClickListener(null);
            this.f20998c = null;
            this.f20999d.setOnClickListener(null);
            this.f20999d = null;
            this.f21000e.setOnClickListener(null);
            this.f21000e = null;
            this.f21001f.setOnClickListener(null);
            this.f21001f = null;
            this.f21002g.setOnClickListener(null);
            this.f21002g = null;
            this.f21003h.setOnClickListener(null);
            this.f21003h = null;
            this.f21004i.setOnClickListener(null);
            this.f21004i = null;
            this.f21005j.setOnClickListener(null);
            this.f21005j = null;
            this.f21006k.setOnClickListener(null);
            this.f21006k = null;
            this.f21007l.setOnClickListener(null);
            this.f21007l = null;
            this.f21008m.setOnClickListener(null);
            this.f21008m = null;
            this.f21009n.setOnClickListener(null);
            this.f21009n = null;
            this.f21010o.setOnClickListener(null);
            this.f21010o = null;
            this.f21011p.setOnClickListener(null);
            this.f21011p = null;
            this.f21012q.setOnClickListener(null);
            this.f21012q = null;
            this.f20997b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
