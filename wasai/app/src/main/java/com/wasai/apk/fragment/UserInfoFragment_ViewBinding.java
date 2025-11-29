package com.wasai.apk.fragment;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.fragment.UserInfoFragment;

/* loaded from: classes2.dex */
public class UserInfoFragment_ViewBinding<T extends UserInfoFragment> implements Unbinder {

    /* renamed from: b */
    protected T f22780b;

    /* renamed from: c */
    private View f22781c;

    /* renamed from: d */
    private View f22782d;

    /* renamed from: e */
    private View f22783e;

    /* renamed from: f */
    private View f22784f;

    /* renamed from: g */
    private View f22785g;

    /* renamed from: h */
    private View f22786h;

    /* renamed from: i */
    private View f22787i;

    /* renamed from: j */
    private View f22788j;

    /* renamed from: k */
    private View f22789k;

    public UserInfoFragment_ViewBinding(final T t, View view) {
        this.f22780b = t;
        View a = Utils.m21578a(view, R.id.follow_tv, "method 'onClick'");
        this.f22781c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.actor_greet, "method 'onClick'");
        this.f22782d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.actor_protect, "method 'onClick'");
        this.f22783e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f22784f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.dian_black_iv, "method 'onClick'");
        this.f22785g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.chat_im, "method 'onClick'");
        this.f22786h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.chat_gift, "method 'onClick'");
        this.f22787i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.7
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a8 = Utils.m21578a(view, R.id.chat_video, "method 'onClick'");
        this.f22788j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.8
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a9 = Utils.m21578a(view, R.id.chat_audio, "method 'onClick'");
        this.f22789k = a9;
        a9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.UserInfoFragment_ViewBinding.9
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
        if (this.f22780b != null) {
            this.f22781c.setOnClickListener(null);
            this.f22781c = null;
            this.f22782d.setOnClickListener(null);
            this.f22782d = null;
            this.f22783e.setOnClickListener(null);
            this.f22783e = null;
            this.f22784f.setOnClickListener(null);
            this.f22784f = null;
            this.f22785g.setOnClickListener(null);
            this.f22785g = null;
            this.f22786h.setOnClickListener(null);
            this.f22786h = null;
            this.f22787i.setOnClickListener(null);
            this.f22787i = null;
            this.f22788j.setOnClickListener(null);
            this.f22788j = null;
            this.f22789k.setOnClickListener(null);
            this.f22789k = null;
            this.f22780b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
