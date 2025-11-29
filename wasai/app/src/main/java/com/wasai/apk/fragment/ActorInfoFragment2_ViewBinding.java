package com.wasai.apk.fragment;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.fragment.ActorInfoFragment2;

/* loaded from: classes2.dex */
public class ActorInfoFragment2_ViewBinding<T extends ActorInfoFragment2> implements Unbinder {

    /* renamed from: b */
    protected T f22371b;

    /* renamed from: c */
    private View f22372c;

    /* renamed from: d */
    private View f22373d;

    /* renamed from: e */
    private View f22374e;

    /* renamed from: f */
    private View f22375f;

    /* renamed from: g */
    private View f22376g;

    /* renamed from: h */
    private View f22377h;

    public ActorInfoFragment2_ViewBinding(final T t, View view) {
        this.f22371b = t;
        View a = Utils.m21578a(view, R.id.follow_tv, "method 'onClick'");
        this.f22372c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment2_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.actor_protect, "method 'onClick'");
        this.f22373d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment2_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f22374e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment2_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.dian_black_iv, "method 'onClick'");
        this.f22375f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment2_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.chat_im, "method 'onClick'");
        this.f22376g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment2_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.chat_video, "method 'onClick'");
        this.f22377h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment2_ViewBinding.6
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
        if (this.f22371b != null) {
            this.f22372c.setOnClickListener(null);
            this.f22372c = null;
            this.f22373d.setOnClickListener(null);
            this.f22373d = null;
            this.f22374e.setOnClickListener(null);
            this.f22374e = null;
            this.f22375f.setOnClickListener(null);
            this.f22375f = null;
            this.f22376g.setOnClickListener(null);
            this.f22376g = null;
            this.f22377h.setOnClickListener(null);
            this.f22377h = null;
            this.f22371b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
