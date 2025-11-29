package cn.bingoogolapple.bgabanner;

import android.view.View;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: cn.bingoogolapple.bgabanner.d */
/* loaded from: classes.dex */
public abstract class AbstractView$OnClickListenerC3284d implements View.OnClickListener {

    /* renamed from: a */
    private int f13402a = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: b */
    private long f13403b = 0;

    /* renamed from: a */
    public abstract void mo15668a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f13403b > this.f13402a) {
            this.f13403b = currentTimeMillis;
            mo15668a(view);
        }
    }
}
