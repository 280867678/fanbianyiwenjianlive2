package com.wasai.apk.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.fragment.OrderFragment;

/* loaded from: classes2.dex */
public class OrderFragment_ViewBinding<T extends OrderFragment> implements Unbinder {

    /* renamed from: b */
    protected T f22691b;

    /* renamed from: c */
    private View f22692c;

    public OrderFragment_ViewBinding(final T t, View view) {
        this.f22691b = t;
        View a = Utils.m21578a(view, R.id.call_tv, "field 'callTv' and method 'onClick'");
        t.callTv = (TextView) Utils.m21576b(a, R.id.call_tv, "field 'callTv'", TextView.class);
        this.f22692c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.OrderFragment_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick();
            }
        });
        t.imgIv = (ImageView) Utils.m21577a(view, R.id.img_iv, "field 'imgIv'", ImageView.class);
        t.overImgIv = (ImageView) Utils.m21577a(view, R.id.overimg_iv, "field 'overImgIv'", ImageView.class);
        t.videoRb = (RadioButton) Utils.m21577a(view, R.id.video_rb, "field 'videoRb'", RadioButton.class);
        t.audioRb = (RadioButton) Utils.m21577a(view, R.id.audio_rb, "field 'audioRb'", RadioButton.class);
        t.actorTv = Utils.m21578a(view, R.id.actor_tv, "field 'actorTv'");
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f22691b;
        if (t != null) {
            t.callTv = null;
            t.imgIv = null;
            t.overImgIv = null;
            t.videoRb = null;
            t.audioRb = null;
            t.actorTv = null;
            this.f22692c.setOnClickListener(null);
            this.f22692c = null;
            this.f22691b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
