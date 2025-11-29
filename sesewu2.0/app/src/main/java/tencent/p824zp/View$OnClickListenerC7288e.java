package tencent.p824zp;

import android.os.Message;
import android.view.View;
import com.qq.ssw.v2.splash.SplashActivityV2;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: SplashActivityV2.java */
/* renamed from: tencent.zp.e */
/* loaded from: classes.dex */
public class View$OnClickListenerC7288e implements View.OnClickListener {
    public final /* synthetic */ SplashActivityV2 this$0;

    public View$OnClickListenerC7288e(SplashActivityV2 splashActivityV2) {
        this.this$0 = splashActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.this$0.f3120n.m11357a();
        this.this$0.f3124r.sendEmptyMessageDelayed(IjkMediaCodecInfo.RANK_MAX, 100L);
        Message obtain = Message.obtain();
        obtain.what = 1001;
        SplashActivityV2 splashActivityV2 = this.this$0;
        obtain.obj = splashActivityV2.f3126t;
        splashActivityV2.f3124r.sendMessageDelayed(obtain, 500L);
    }
}
