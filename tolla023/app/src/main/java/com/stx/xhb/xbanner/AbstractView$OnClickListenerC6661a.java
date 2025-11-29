package com.stx.xhb.xbanner;

import android.view.View;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.stx.xhb.xbanner.a */
/* loaded from: classes.dex */
public abstract class AbstractView$OnClickListenerC6661a implements View.OnClickListener {

    /* renamed from: a */
    private int f26213a = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: b */
    private long f26214b = 0;

    /* renamed from: a */
    public abstract void mo4969a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f26214b > this.f26213a) {
            this.f26214b = currentTimeMillis;
            mo4969a(view);
        }
    }
}
