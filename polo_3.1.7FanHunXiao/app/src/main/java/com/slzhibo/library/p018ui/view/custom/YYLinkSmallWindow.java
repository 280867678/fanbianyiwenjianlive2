package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import p067e.p304t.p305a.p432i.C5970b0;

/* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSmallWindow */
/* loaded from: classes2.dex */
public class YYLinkSmallWindow extends RelativeLayout {

    /* renamed from: b */
    public ImageView f6500b;

    /* renamed from: c */
    public ImageView f6501c;

    /* renamed from: d */
    public TextView f6502d;

    /* renamed from: e */
    public TextView f6503e;

    /* renamed from: f */
    public MicVoiceView f6504f;

    public YYLinkSmallWindow(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m15972a() {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_yy_link_small_window, this);
        setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_yy_shape_small_window_bg));
        this.f6504f = (MicVoiceView) findViewById(R$id.mic_view);
        this.f6500b = (ImageView) findViewById(R$id.iv_avatar);
        this.f6501c = (ImageView) findViewById(R$id.iv_mic_icon);
        this.f6502d = (TextView) findViewById(R$id.tv_nick_name);
        this.f6503e = (TextView) findViewById(R$id.tv_link_status);
    }

    /* renamed from: b */
    public void m15969b() {
        this.f6504f.m14356b();
    }

    /* renamed from: c */
    public void m15968c() {
        this.f6504f.m14355c();
    }

    public YYLinkSmallWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YYLinkSmallWindow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m15972a();
    }

    /* renamed from: a */
    public void m15971a(String str, String str2, String str3) {
        GlideUtils.loadAvatar(getContext(), this.f6500b, str, R$drawable.fq_ic_placeholder_avatar_white);
        this.f6502d.setText(C5970b0.m1622a(str2, 5));
        if (!TextUtils.isEmpty(str3)) {
            this.f6503e.setText(str3);
        }
    }

    /* renamed from: a */
    public void m15970a(boolean z) {
        GlideUtils.loadImage(getContext(), this.f6501c, z ? R$drawable.fq_ic_yy_link_mute : R$drawable.fq_ic_yy_link_mute_cancel);
    }
}
