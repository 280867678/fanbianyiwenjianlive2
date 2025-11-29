package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ModifyUserInfoActivity;

/* loaded from: classes2.dex */
public class ModifyUserInfoActivity_ViewBinding<T extends ModifyUserInfoActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20688b;

    /* renamed from: c */
    private View f20689c;

    /* renamed from: d */
    private View f20690d;

    /* renamed from: e */
    private View f20691e;

    /* renamed from: f */
    private View f20692f;

    /* renamed from: g */
    private View f20693g;

    /* renamed from: h */
    private View f20694h;

    /* renamed from: i */
    private View f20695i;

    /* renamed from: j */
    private View f20696j;

    /* renamed from: k */
    private View f20697k;

    /* renamed from: l */
    private View f20698l;

    /* renamed from: m */
    private View f20699m;

    /* renamed from: n */
    private View f20700n;

    /* renamed from: o */
    private View f20701o;

    /* renamed from: p */
    private View f20702p;

    /* renamed from: q */
    private View f20703q;

    public ModifyUserInfoActivity_ViewBinding(final T t, View view) {
        this.f20688b = t;
        t.mNickTv = (TextView) Utils.m21577a(view, R.id.nick_tv, "field 'mNickTv'", TextView.class);
        t.mJobTv = (TextView) Utils.m21577a(view, R.id.job_tv, "field 'mJobTv'", TextView.class);
        t.mMobileTv = (TextView) Utils.m21577a(view, R.id.mobile_tv, "field 'mMobileTv'", TextView.class);
        t.mWeChatTv = (TextView) Utils.m21577a(view, R.id.we_chat_tv, "field 'mWeChatTv'", TextView.class);
        t.mHighTv = (TextView) Utils.m21577a(view, R.id.high_tv, "field 'mHighTv'", TextView.class);
        t.mAgeTv = (TextView) Utils.m21577a(view, R.id.age_tv, "field 'mAgeTv'", TextView.class);
        t.mBodyTv = (TextView) Utils.m21577a(view, R.id.body_tv, "field 'mBodyTv'", TextView.class);
        t.mMarriageTv = (TextView) Utils.m21577a(view, R.id.marriage_tv, "field 'mMarriageTv'", TextView.class);
        t.mCityTv = (TextView) Utils.m21577a(view, R.id.city_tv, "field 'mCityTv'", TextView.class);
        t.mTagTv = (TextView) Utils.m21577a(view, R.id.tag_tv, "field 'mTagTv'", TextView.class);
        t.mSignTv = (TextView) Utils.m21577a(view, R.id.sign_tv, "field 'mSignTv'", TextView.class);
        t.mQqTv = (TextView) Utils.m21577a(view, R.id.qq_chat_tv, "field 'mQqTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.submit_tv, "field 'mSubmitTv' and method 'onClick'");
        t.mSubmitTv = (TextView) Utils.m21576b(a, R.id.submit_tv, "field 'mSubmitTv'", TextView.class);
        this.f20689c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mEvidenceRv = (RecyclerView) Utils.m21577a(view, R.id.evidence_rv, "field 'mEvidenceRv'", RecyclerView.class);
        View a2 = Utils.m21578a(view, R.id.upload_iv, "field 'mUploadIv' and method 'onClick'");
        t.mUploadIv = (ImageView) Utils.m21576b(a2, R.id.upload_iv, "field 'mUploadIv'", ImageView.class);
        this.f20690d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.8
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mTagLl = (LinearLayout) Utils.m21577a(view, R.id.tags_ll, "field 'mTagLl'", LinearLayout.class);
        t.mHeadImgIv = (ImageView) Utils.m21577a(view, R.id.head_img_iv, "field 'mHeadImgIv'", ImageView.class);
        t.mScrollView = (LinearLayout) Utils.m21577a(view, R.id.scrollView, "field 'mScrollView'", LinearLayout.class);
        View a3 = Utils.m21578a(view, R.id.tag_rl, "method 'onClick'");
        this.f20691e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.9
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.job_ll, "method 'onClick'");
        this.f20692f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.10
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.age_rl, "method 'onClick'");
        this.f20693g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.11
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.high_rl, "method 'onClick'");
        this.f20694h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.12
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.body_rl, "method 'onClick'");
        this.f20695i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.13
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a8 = Utils.m21578a(view, R.id.marriage_rl, "method 'onClick'");
        this.f20696j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.14
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a9 = Utils.m21578a(view, R.id.city_rl, "method 'onClick'");
        this.f20697k = a9;
        a9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.15
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a10 = Utils.m21578a(view, R.id.head_ll, "method 'onClick'");
        this.f20698l = a10;
        a10.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a11 = Utils.m21578a(view, R.id.phone_rl, "method 'onClick'");
        this.f20699m = a11;
        a11.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a12 = Utils.m21578a(view, R.id.nick_rl, "method 'onClick'");
        this.f20700n = a12;
        a12.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a13 = Utils.m21578a(view, R.id.we_chat_rl, "method 'onClick'");
        this.f20701o = a13;
        a13.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a14 = Utils.m21578a(view, R.id.sign_rl, "method 'onClick'");
        this.f20702p = a14;
        a14.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a15 = Utils.m21578a(view, R.id.qq_rl, "method 'onClick'");
        this.f20703q = a15;
        a15.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity_ViewBinding.7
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
        T t = this.f20688b;
        if (t != null) {
            t.mNickTv = null;
            t.mJobTv = null;
            t.mMobileTv = null;
            t.mWeChatTv = null;
            t.mHighTv = null;
            t.mAgeTv = null;
            t.mBodyTv = null;
            t.mMarriageTv = null;
            t.mCityTv = null;
            t.mTagTv = null;
            t.mSignTv = null;
            t.mQqTv = null;
            t.mSubmitTv = null;
            t.mEvidenceRv = null;
            t.mUploadIv = null;
            t.mTagLl = null;
            t.mHeadImgIv = null;
            t.mScrollView = null;
            this.f20689c.setOnClickListener(null);
            this.f20689c = null;
            this.f20690d.setOnClickListener(null);
            this.f20690d = null;
            this.f20691e.setOnClickListener(null);
            this.f20691e = null;
            this.f20692f.setOnClickListener(null);
            this.f20692f = null;
            this.f20693g.setOnClickListener(null);
            this.f20693g = null;
            this.f20694h.setOnClickListener(null);
            this.f20694h = null;
            this.f20695i.setOnClickListener(null);
            this.f20695i = null;
            this.f20696j.setOnClickListener(null);
            this.f20696j = null;
            this.f20697k.setOnClickListener(null);
            this.f20697k = null;
            this.f20698l.setOnClickListener(null);
            this.f20698l = null;
            this.f20699m.setOnClickListener(null);
            this.f20699m = null;
            this.f20700n.setOnClickListener(null);
            this.f20700n = null;
            this.f20701o.setOnClickListener(null);
            this.f20701o = null;
            this.f20702p.setOnClickListener(null);
            this.f20702p = null;
            this.f20703q.setOnClickListener(null);
            this.f20703q = null;
            this.f20688b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
