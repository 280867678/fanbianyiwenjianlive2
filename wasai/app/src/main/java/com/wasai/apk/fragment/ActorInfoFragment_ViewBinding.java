package com.wasai.apk.fragment;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.fragment.ActorInfoFragment;

/* loaded from: classes2.dex */
public class ActorInfoFragment_ViewBinding<T extends ActorInfoFragment> implements Unbinder {

    /* renamed from: b */
    protected T f22390b;

    /* renamed from: c */
    private View f22391c;

    /* renamed from: d */
    private View f22392d;

    /* renamed from: e */
    private View f22393e;

    /* renamed from: f */
    private View f22394f;

    /* renamed from: g */
    private View f22395g;

    /* renamed from: h */
    private View f22396h;

    /* renamed from: i */
    private View f22397i;

    /* renamed from: j */
    private View f22398j;

    /* renamed from: k */
    private View f22399k;

    public ActorInfoFragment_ViewBinding(final T t, View view) {
        this.f22390b = t;
        View a = Utils.m21578a(view, R.id.follow_tv, "method 'onClick'");
        this.f22391c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.actor_greet, "method 'onClick'");
        this.f22392d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.actor_protect, "method 'onClick'");
        this.f22393e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f22394f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.dian_black_iv, "method 'onClick'");
        this.f22395g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.chat_im, "method 'onClick'");
        this.f22396h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.chat_gift, "method 'onClick'");
        this.f22397i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.7
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a8 = Utils.m21578a(view, R.id.chat_video, "method 'onClick'");
        this.f22398j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.8
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a9 = Utils.m21578a(view, R.id.chat_audio, "method 'onClick'");
        this.f22399k = a9;
        a9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment_ViewBinding.9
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
        if (this.f22390b != null) {
            this.f22391c.setOnClickListener(null);
            this.f22391c = null;
            this.f22392d.setOnClickListener(null);
            this.f22392d = null;
            this.f22393e.setOnClickListener(null);
            this.f22393e = null;
            this.f22394f.setOnClickListener(null);
            this.f22394f = null;
            this.f22395g.setOnClickListener(null);
            this.f22395g = null;
            this.f22396h.setOnClickListener(null);
            this.f22396h = null;
            this.f22397i.setOnClickListener(null);
            this.f22397i = null;
            this.f22398j.setOnClickListener(null);
            this.f22398j = null;
            this.f22399k.setOnClickListener(null);
            this.f22399k = null;
            this.f22390b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
