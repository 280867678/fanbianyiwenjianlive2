package com.wasai.apk.activity;

import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.UserViewQuickActivity;

/* loaded from: classes2.dex */
public class UserViewQuickActivity_ViewBinding<T extends UserViewQuickActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21379b;

    /* renamed from: c */
    private View f21380c;

    /* renamed from: d */
    private View f21381d;

    /* renamed from: e */
    private View f21382e;

    /* renamed from: f */
    private View f21383f;

    public UserViewQuickActivity_ViewBinding(final T t, View view) {
        this.f21379b = t;
        t.mVideoSv = (SurfaceView) Utils.m21577a(view, R.id.video_sv, "field 'mVideoSv'", SurfaceView.class);
        t.mHeadIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'mHeadIv'", ImageView.class);
        t.mNickTv = (TextView) Utils.m21577a(view, R.id.nick_tv, "field 'mNickTv'", TextView.class);
        t.mIdTv = (TextView) Utils.m21577a(view, R.id.id_tv, "field 'mIdTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.focus_tv, "field 'mFocusTv' and method 'onClick'");
        t.mFocusTv = (TextView) Utils.m21576b(a, R.id.focus_tv, "field 'mFocusTv'", TextView.class);
        this.f21380c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UserViewQuickActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mCityTv = (TextView) Utils.m21577a(view, R.id.city_tv, "field 'mCityTv'", TextView.class);
        t.mAgeTv = (TextView) Utils.m21577a(view, R.id.age_tv, "field 'mAgeTv'", TextView.class);
        t.mSignTv = (TextView) Utils.m21577a(view, R.id.sign_tv, "field 'mSignTv'", TextView.class);
        t.mAnimFl = (FrameLayout) Utils.m21577a(view, R.id.anim_fl, "field 'mAnimFl'", FrameLayout.class);
        t.mTimeTv = (TextView) Utils.m21577a(view, R.id.time_tv, "field 'mTimeTv'", TextView.class);
        View a2 = Utils.m21578a(view, R.id.switch_iv, "field 'mSwitchIv' and method 'onClick'");
        t.mSwitchIv = (ImageView) Utils.m21576b(a2, R.id.switch_iv, "field 'mSwitchIv'", ImageView.class);
        this.f21381d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UserViewQuickActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mCoverIv = (ImageView) Utils.m21577a(view, R.id.cover_iv, "field 'mCoverIv'", ImageView.class);
        View a3 = Utils.m21578a(view, R.id.chat_iv, "field 'mChatIv' and method 'onClick'");
        t.mChatIv = (ImageView) Utils.m21576b(a3, R.id.chat_iv, "field 'mChatIv'", ImageView.class);
        this.f21382e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UserViewQuickActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mNoticeTv = (TextView) Utils.m21577a(view, R.id.notice_tv, "field 'mNoticeTv'", TextView.class);
        t.mInfoRl = (RelativeLayout) Utils.m21577a(view, R.id.info_rl, "field 'mInfoRl'", RelativeLayout.class);
        t.mNoAnchorTv = (TextView) Utils.m21577a(view, R.id.no_anchor_tv, "field 'mNoAnchorTv'", TextView.class);
        t.mLineV = Utils.m21578a(view, R.id.line_v, "field 'mLineV'");
        t.mDownInfoLl = (LinearLayout) Utils.m21577a(view, R.id.down_info_ll, "field 'mDownInfoLl'", LinearLayout.class);
        View a4 = Utils.m21578a(view, R.id.close_iv, "method 'onClick'");
        this.f21383f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UserViewQuickActivity_ViewBinding.4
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
        T t = this.f21379b;
        if (t != null) {
            t.mVideoSv = null;
            t.mHeadIv = null;
            t.mNickTv = null;
            t.mIdTv = null;
            t.mFocusTv = null;
            t.mCityTv = null;
            t.mAgeTv = null;
            t.mSignTv = null;
            t.mAnimFl = null;
            t.mTimeTv = null;
            t.mSwitchIv = null;
            t.mCoverIv = null;
            t.mChatIv = null;
            t.mNoticeTv = null;
            t.mInfoRl = null;
            t.mNoAnchorTv = null;
            t.mLineV = null;
            t.mDownInfoLl = null;
            this.f21380c.setOnClickListener(null);
            this.f21380c = null;
            this.f21381d.setOnClickListener(null);
            this.f21381d = null;
            this.f21382e.setOnClickListener(null);
            this.f21382e = null;
            this.f21383f.setOnClickListener(null);
            this.f21383f = null;
            this.f21379b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
