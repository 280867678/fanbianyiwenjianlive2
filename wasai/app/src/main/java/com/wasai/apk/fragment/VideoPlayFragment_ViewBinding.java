package com.wasai.apk.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.pili.pldroid.player.widget.PLVideoTextureView;
import com.wasai.apk.R;
import com.wasai.apk.fragment.VideoPlayFragment;

/* loaded from: classes2.dex */
public class VideoPlayFragment_ViewBinding<T extends VideoPlayFragment> implements Unbinder {

    /* renamed from: b */
    protected T f22821b;

    /* renamed from: c */
    private View f22822c;

    /* renamed from: d */
    private View f22823d;

    /* renamed from: e */
    private View f22824e;

    /* renamed from: f */
    private View f22825f;

    /* renamed from: g */
    private View f22826g;

    /* renamed from: h */
    private View f22827h;

    /* renamed from: i */
    private View f22828i;

    public VideoPlayFragment_ViewBinding(final T t, View view) {
        this.f22821b = t;
        t.plv = (PLVideoTextureView) Utils.m21577a(view, R.id.plv, "field 'plv'", PLVideoTextureView.class);
        t.nickTv = (TextView) Utils.m21577a(view, R.id.nick_tv, "field 'nickTv'", TextView.class);
        t.ageTv = (TextView) Utils.m21577a(view, R.id.age_tv, "field 'ageTv'", TextView.class);
        t.onlineTv = (TextView) Utils.m21577a(view, R.id.online_tv, "field 'onlineTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.follow_tv, "field 'followTv' and method 'onClick'");
        t.followTv = (TextView) Utils.m21576b(a, R.id.follow_tv, "field 'followTv'", TextView.class);
        this.f22822c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.headImg = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'headImg'", ImageView.class);
        t.upView = Utils.m21578a(view, R.id.up_iv, "field 'upView'");
        t.infoView = Utils.m21578a(view, R.id.bottom_ll, "field 'infoView'");
        View a2 = Utils.m21578a(view, R.id.text_chat_btn, "method 'onClick'");
        this.f22823d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.video_chat_btn, "method 'onClick'");
        this.f22824e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.audio_chat_btn, "method 'onClick'");
        this.f22825f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.send_gift_btn, "method 'onClick'");
        this.f22826g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.back_iv, "method 'onClick'");
        this.f22827h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.complain_iv, "method 'onClick'");
        this.f22828i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment_ViewBinding.7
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
        T t = this.f22821b;
        if (t != null) {
            t.plv = null;
            t.nickTv = null;
            t.ageTv = null;
            t.onlineTv = null;
            t.followTv = null;
            t.headImg = null;
            t.upView = null;
            t.infoView = null;
            this.f22822c.setOnClickListener(null);
            this.f22822c = null;
            this.f22823d.setOnClickListener(null);
            this.f22823d = null;
            this.f22824e.setOnClickListener(null);
            this.f22824e = null;
            this.f22825f.setOnClickListener(null);
            this.f22825f = null;
            this.f22826g.setOnClickListener(null);
            this.f22826g = null;
            this.f22827h.setOnClickListener(null);
            this.f22827h = null;
            this.f22828i.setOnClickListener(null);
            this.f22828i = null;
            this.f22821b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
