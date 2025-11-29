package tencent.p824zp;

import android.view.View;
import com.qq.ssw.v2.splash.SplashActivityV2;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: SplashActivityV2.java */
/* renamed from: tencent.zp.f */
/* loaded from: classes.dex */
public class View$OnClickListenerC7289f implements View.OnClickListener {
    public final /* synthetic */ SplashActivityV2 this$0;

    public View$OnClickListenerC7289f(SplashActivityV2 splashActivityV2) {
        this.this$0 = splashActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.this$0.f3120n.m11357a();
        this.this$0.f3124r.sendEmptyMessage(IjkMediaCodecInfo.RANK_MAX);
        this.this$0.f3120n.setClickable(false);
    }
}
