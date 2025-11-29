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
import com.wasai.apk.activity.VideoChatOneActivity2;

/* loaded from: classes2.dex */
public class VideoChatOneActivity2_ViewBinding<T extends VideoChatOneActivity2> implements Unbinder {

    /* renamed from: b */
    protected T f21543b;

    /* renamed from: c */
    private View f21544c;

    /* renamed from: d */
    private View f21545d;

    /* renamed from: e */
    private View f21546e;

    /* renamed from: f */
    private View f21547f;

    /* renamed from: g */
    private View f21548g;

    /* renamed from: h */
    private View f21549h;

    /* renamed from: i */
    private View f21550i;

    /* renamed from: j */
    private View f21551j;

    /* renamed from: k */
    private View f21552k;

    /* renamed from: l */
    private View f21553l;

    /* renamed from: m */
    private View f21554m;

    /* renamed from: n */
    private View f21555n;

    public VideoChatOneActivity2_ViewBinding(final T t, View view) {
        this.f21543b = t;
        t.mHeadLl = Utils.m21578a(view, R.id.head_ll, "field 'mHeadLl'");
        t.mHeadIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'mHeadIv'", ImageView.class);
        t.mNameTv = (TextView) Utils.m21577a(view, R.id.name_tv, "field 'mNameTv'", TextView.class);
        t.mDesTv = (TextView) Utils.m21577a(view, R.id.des_tv, "field 'mDesTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.close_micro_iv, "field 'mCloseMicroIv' and method 'onClick'");
        t.mCloseMicroIv = (ImageView) Utils.m21576b(a, R.id.close_micro_iv, "field 'mCloseMicroIv'", ImageView.class);
        this.f21544c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mGiftLl = (LinearLayout) Utils.m21577a(view, R.id.gift_ll, "field 'mGiftLl'", LinearLayout.class);
        t.mGiftHeadIv = (ImageView) Utils.m21577a(view, R.id.gift_head_iv, "field 'mGiftHeadIv'", ImageView.class);
        t.mGiftDesTv = (TextView) Utils.m21577a(view, R.id.gift_des_tv, "field 'mGiftDesTv'", TextView.class);
        t.mGiftIv = (ImageView) Utils.m21577a(view, R.id.gift_iv, "field 'mGiftIv'", ImageView.class);
        t.mGiftNumberTv = (TextView) Utils.m21577a(view, R.id.gift_number_tv, "field 'mGiftNumberTv'", TextView.class);
        View a2 = Utils.m21578a(view, R.id.remote_fl, "field 'mRemoteFl' and method 'onClick'");
        t.mRemoteFl = (ConstraintLayout) Utils.m21576b(a2, R.id.remote_fl, "field 'mRemoteFl'", ConstraintLayout.class);
        this.f21545d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.content_fl, "field 'mContentFl' and method 'onClick'");
        t.mContentFl = (ConstraintLayout) Utils.m21576b(a3, R.id.content_fl, "field 'mContentFl'", ConstraintLayout.class);
        this.f21546e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.close_video_iv, "field 'mCloseVideoIv' and method 'onClick'");
        t.mCloseVideoIv = (ImageView) Utils.m21576b(a4, R.id.close_video_iv, "field 'mCloseVideoIv'", ImageView.class);
        this.f21547f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.7
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mBigCoverBlackV = Utils.m21578a(view, R.id.big_cover_black_v, "field 'mBigCoverBlackV'");
        t.mSmallCoverBlackV = Utils.m21578a(view, R.id.small_cover_black_v, "field 'mSmallCoverBlackV'");
        t.mHaveOffCameraTv = (TextView) Utils.m21577a(view, R.id.have_off_camera_tv, "field 'mHaveOffCameraTv'", TextView.class);
        t.mInputLl = (LinearLayout) Utils.m21577a(view, R.id.input_ll, "field 'mInputLl'", LinearLayout.class);
        t.mInputEt = (EditText) Utils.m21577a(view, R.id.input_et, "field 'mInputEt'", EditText.class);
        t.mTextListRv = (RecyclerView) Utils.m21577a(view, R.id.text_list_rv, "field 'mTextListRv'", RecyclerView.class);
        t.mLittleLl = (LinearLayout) Utils.m21577a(view, R.id.little_ll, "field 'mLittleLl'", LinearLayout.class);
        View a5 = Utils.m21578a(view, R.id.hang_up_tv, "field 'mHangUpTv' and method 'onClick'");
        t.mHangUpTv = (TextView) Utils.m21576b(a5, R.id.hang_up_tv, "field 'mHangUpTv'", TextView.class);
        this.f21548g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.8
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.camera_ll, "field 'mCameraLl' and method 'onClick'");
        t.mCameraLl = (LinearLayout) Utils.m21576b(a6, R.id.camera_ll, "field 'mCameraLl'", LinearLayout.class);
        this.f21549h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.9
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mCameraIv = (ImageView) Utils.m21577a(view, R.id.camera_iv, "field 'mCameraIv'", ImageView.class);
        t.mCameraTv = (TextView) Utils.m21577a(view, R.id.camera_tv, "field 'mCameraTv'", TextView.class);
        t.mInfoLl = (LinearLayout) Utils.m21577a(view, R.id.info_ll, "field 'mInfoLl'", LinearLayout.class);
        t.mInfoHeadIv = (ImageView) Utils.m21577a(view, R.id.info_head_iv, "field 'mInfoHeadIv'", ImageView.class);
        t.mInfoNickTv = (TextView) Utils.m21577a(view, R.id.info_nick_tv, "field 'mInfoNickTv'", TextView.class);
        t.mInfoAgeTv = (TextView) Utils.m21577a(view, R.id.info_age_tv, "field 'mInfoAgeTv'", TextView.class);
        t.mLeftGoldTv = (TextView) Utils.m21577a(view, R.id.left_gold_tv, "field 'mLeftGoldTv'", TextView.class);
        t.mGifSv = (SVGAImageView) Utils.m21577a(view, R.id.gif_sv, "field 'mGifSv'", SVGAImageView.class);
        View a7 = Utils.m21578a(view, R.id.hang_up_iv, "method 'onClick'");
        this.f21550i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.10
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a8 = Utils.m21578a(view, R.id.reward_iv, "method 'onClick'");
        this.f21551j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.11
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a9 = Utils.m21578a(view, R.id.change_iv, "method 'onClick'");
        this.f21552k = a9;
        a9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.12
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a10 = Utils.m21578a(view, R.id.message_iv, "method 'onClick'");
        this.f21553l = a10;
        a10.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a11 = Utils.m21578a(view, R.id.btn_send, "method 'onClick'");
        this.f21554m = a11;
        a11.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a12 = Utils.m21578a(view, R.id.text_cover_v, "method 'onClick'");
        this.f21555n = a12;
        a12.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2_ViewBinding.4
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
        T t = this.f21543b;
        if (t != null) {
            t.mHeadLl = null;
            t.mHeadIv = null;
            t.mNameTv = null;
            t.mDesTv = null;
            t.mCloseMicroIv = null;
            t.mGiftLl = null;
            t.mGiftHeadIv = null;
            t.mGiftDesTv = null;
            t.mGiftIv = null;
            t.mGiftNumberTv = null;
            t.mRemoteFl = null;
            t.mContentFl = null;
            t.mCloseVideoIv = null;
            t.mBigCoverBlackV = null;
            t.mSmallCoverBlackV = null;
            t.mHaveOffCameraTv = null;
            t.mInputLl = null;
            t.mInputEt = null;
            t.mTextListRv = null;
            t.mLittleLl = null;
            t.mHangUpTv = null;
            t.mCameraLl = null;
            t.mCameraIv = null;
            t.mCameraTv = null;
            t.mInfoLl = null;
            t.mInfoHeadIv = null;
            t.mInfoNickTv = null;
            t.mInfoAgeTv = null;
            t.mLeftGoldTv = null;
            t.mGifSv = null;
            this.f21544c.setOnClickListener(null);
            this.f21544c = null;
            this.f21545d.setOnClickListener(null);
            this.f21545d = null;
            this.f21546e.setOnClickListener(null);
            this.f21546e = null;
            this.f21547f.setOnClickListener(null);
            this.f21547f = null;
            this.f21548g.setOnClickListener(null);
            this.f21548g = null;
            this.f21549h.setOnClickListener(null);
            this.f21549h = null;
            this.f21550i.setOnClickListener(null);
            this.f21550i = null;
            this.f21551j.setOnClickListener(null);
            this.f21551j = null;
            this.f21552k.setOnClickListener(null);
            this.f21552k = null;
            this.f21553l.setOnClickListener(null);
            this.f21553l = null;
            this.f21554m.setOnClickListener(null);
            this.f21554m = null;
            this.f21555n.setOnClickListener(null);
            this.f21555n = null;
            this.f21543b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
