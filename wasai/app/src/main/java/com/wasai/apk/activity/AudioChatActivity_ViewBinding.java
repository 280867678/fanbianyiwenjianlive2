package com.wasai.apk.activity;

import android.view.View;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.opensource.svgaplayer.SVGAImageView;
import com.wasai.apk.R;
import com.wasai.apk.activity.AudioChatActivity;

/* loaded from: classes2.dex */
public class AudioChatActivity_ViewBinding<T extends AudioChatActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20305b;

    /* renamed from: c */
    private View f20306c;

    /* renamed from: d */
    private View f20307d;

    /* renamed from: e */
    private View f20308e;

    /* renamed from: f */
    private View f20309f;

    /* renamed from: g */
    private View f20310g;

    /* renamed from: h */
    private View f20311h;

    /* renamed from: i */
    private View f20312i;

    /* renamed from: j */
    private View f20313j;

    /* renamed from: k */
    private View f20314k;

    public AudioChatActivity_ViewBinding(final T t, View view) {
        this.f20305b = t;
        t.headIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'headIv'", ImageView.class);
        t.nameTv = (TextView) Utils.m21577a(view, R.id.name_tv, "field 'nameTv'", TextView.class);
        t.mSignTv = (TextView) Utils.m21577a(view, R.id.sign_tv, "field 'mSignTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.middle_hang_up_tv, "field 'mMiddleHangUpTv' and method 'onClick'");
        t.mMiddleHangUpTv = (TextView) Utils.m21576b(a, R.id.middle_hang_up_tv, "field 'mMiddleHangUpTv'", TextView.class);
        this.f20306c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.left_hang_up_tv, "field 'mLeftHangUpTv' and method 'onClick'");
        t.mLeftHangUpTv = (TextView) Utils.m21576b(a2, R.id.left_hang_up_tv, "field 'mLeftHangUpTv'", TextView.class);
        this.f20307d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.answer_tv, "field 'mAnswerTv' and method 'onClick'");
        t.mAnswerTv = (TextView) Utils.m21576b(a3, R.id.answer_tv, "field 'mAnswerTv'", TextView.class);
        this.f20308e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mMiddleActionLl = (LinearLayout) Utils.m21577a(view, R.id.middle_action_ll, "field 'mMiddleActionLl'", LinearLayout.class);
        t.timeCh = (Chronometer) Utils.m21577a(view, R.id.time_ch, "field 'timeCh'", Chronometer.class);
        View a4 = Utils.m21578a(view, R.id.mute_tv, "field 'muteTv' and method 'onClick'");
        t.muteTv = (TextView) Utils.m21576b(a4, R.id.mute_tv, "field 'muteTv'", TextView.class);
        this.f20309f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.speaker_tv, "field 'speakerTv' and method 'onClick'");
        t.speakerTv = (TextView) Utils.m21576b(a5, R.id.speaker_tv, "field 'speakerTv'", TextView.class);
        this.f20310g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.focus_tv, "field 'mFocusTv' and method 'onClick'");
        t.mFocusTv = (TextView) Utils.m21576b(a6, R.id.focus_tv, "field 'mFocusTv'", TextView.class);
        this.f20311h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mCallingDesTv = (TextView) Utils.m21577a(view, R.id.calling_des_tv, "field 'mCallingDesTv'", TextView.class);
        t.mGifSv = (SVGAImageView) Utils.m21577a(view, R.id.gif_sv, "field 'mGifSv'", SVGAImageView.class);
        t.mGiftLl = (LinearLayout) Utils.m21577a(view, R.id.gift_ll, "field 'mGiftLl'", LinearLayout.class);
        t.mGiftHeadIv = (ImageView) Utils.m21577a(view, R.id.gift_head_iv, "field 'mGiftHeadIv'", ImageView.class);
        t.mGiftDesTv = (TextView) Utils.m21577a(view, R.id.gift_des_tv, "field 'mGiftDesTv'", TextView.class);
        t.mGiftIv = (ImageView) Utils.m21577a(view, R.id.gift_iv, "field 'mGiftIv'", ImageView.class);
        t.mGiftNumberTv = (TextView) Utils.m21577a(view, R.id.gift_number_tv, "field 'mGiftNumberTv'", TextView.class);
        View a7 = Utils.m21578a(view, R.id.report_tv, "method 'onClick'");
        this.f20312i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.7
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a8 = Utils.m21578a(view, R.id.charge_tv, "method 'onClick'");
        this.f20313j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.8
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a9 = Utils.m21578a(view, R.id.gift_tv, "method 'onClick'");
        this.f20314k = a9;
        a9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity_ViewBinding.9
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
        T t = this.f20305b;
        if (t != null) {
            t.headIv = null;
            t.nameTv = null;
            t.mSignTv = null;
            t.mMiddleHangUpTv = null;
            t.mLeftHangUpTv = null;
            t.mAnswerTv = null;
            t.mMiddleActionLl = null;
            t.timeCh = null;
            t.muteTv = null;
            t.speakerTv = null;
            t.mFocusTv = null;
            t.mCallingDesTv = null;
            t.mGifSv = null;
            t.mGiftLl = null;
            t.mGiftHeadIv = null;
            t.mGiftDesTv = null;
            t.mGiftIv = null;
            t.mGiftNumberTv = null;
            this.f20306c.setOnClickListener(null);
            this.f20306c = null;
            this.f20307d.setOnClickListener(null);
            this.f20307d = null;
            this.f20308e.setOnClickListener(null);
            this.f20308e = null;
            this.f20309f.setOnClickListener(null);
            this.f20309f = null;
            this.f20310g.setOnClickListener(null);
            this.f20310g = null;
            this.f20311h.setOnClickListener(null);
            this.f20311h = null;
            this.f20312i.setOnClickListener(null);
            this.f20312i = null;
            this.f20313j.setOnClickListener(null);
            this.f20313j = null;
            this.f20314k.setOnClickListener(null);
            this.f20314k = null;
            this.f20305b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
