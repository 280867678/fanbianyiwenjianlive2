package com.stx.xhb.xbanner;

import android.view.View;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.stx.xhb.xbanner.a */
/* loaded from: classes.dex */
public abstract class AbstractView$OnClickListenerC6292a implements View.OnClickListener {

    /* renamed from: a */
    private int f23298a = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: b */
    private long f23299b = 0;

    /* renamed from: a */
    public abstract void mo23226a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f23299b > this.f23298a) {
            this.f23299b = currentTimeMillis;
            mo23226a(view);
        }
    }
}
