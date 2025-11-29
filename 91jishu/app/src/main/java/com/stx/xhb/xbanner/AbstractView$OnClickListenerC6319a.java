package com.stx.xhb.xbanner;

import android.view.View;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.stx.xhb.xbanner.a */
/* loaded from: classes.dex */
public abstract class AbstractView$OnClickListenerC6319a implements View.OnClickListener {

    /* renamed from: a */
    private int f25455a = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: b */
    private long f25456b = 0;

    /* renamed from: a */
    public abstract void mo4840a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f25456b > this.f25455a) {
            this.f25456b = currentTimeMillis;
            mo4840a(view);
        }
    }
}
