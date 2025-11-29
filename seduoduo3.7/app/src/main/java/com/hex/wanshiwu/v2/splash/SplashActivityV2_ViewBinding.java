package com.hex.wanshiwu.v2.splash;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.widget.TimerCountdownView;

/* renamed from: com.hex.wanshiwu.v2.splash.SplashActivityV2_ViewBinding */
/* loaded from: classes2.dex */
public class SplashActivityV2_ViewBinding implements Unbinder {

    /* renamed from: a */
    public SplashActivityV2 f32287a;

    @UiThread
    public SplashActivityV2_ViewBinding(SplashActivityV2 splashActivityV2, View view) {
        this.f32287a = splashActivityV2;
        splashActivityV2.timerCountdownView = (TimerCountdownView) Utils.m36106b(view, R.id.timer_count_down, "field 'timerCountdownView'", TimerCountdownView.class);
        splashActivityV2.splashImgView = (ImageView) Utils.m36106b(view, R.id.splash_ad_view, "field 'splashImgView'", ImageView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        SplashActivityV2 splashActivityV2 = this.f32287a;
        if (splashActivityV2 != null) {
            this.f32287a = null;
            splashActivityV2.timerCountdownView = null;
            splashActivityV2.splashImgView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
