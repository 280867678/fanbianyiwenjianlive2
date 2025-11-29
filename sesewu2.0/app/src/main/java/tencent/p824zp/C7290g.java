package tencent.p824zp;

import android.content.Intent;
import android.text.TextUtils;
import com.qq.ssw.v2.main.MainActivityV2;
import com.qq.ssw.v2.splash.SplashActivityV2;
import com.qq.ssw.v2.widget.TimerCountdownView;
import com.umeng.analytics.pro.UContent;
import java.util.Objects;
import tencent.p703vs.C5964j;

/* compiled from: SplashActivityV2.java */
/* renamed from: tencent.zp.g */
/* loaded from: classes.dex */
public class C7290g implements TimerCountdownView.AbstractC0541b {
    public final /* synthetic */ SplashActivityV2 this$0;

    public C7290g(SplashActivityV2 splashActivityV2) {
        this.this$0 = splashActivityV2;
    }

    /* renamed from: a */
    public void m34a(boolean z) {
        if (z) {
            TimerCountdownView timerCountdownView = this.this$0.f3120n;
            if (timerCountdownView != null) {
                timerCountdownView.m11357a();
            }
            if (TextUtils.isEmpty(this.this$0.f3126t)) {
                SplashActivityV2 splashActivityV2 = this.this$0;
                Objects.requireNonNull(splashActivityV2);
                C5964j.m2153e(splashActivityV2, UContent.f3484Q);
                splashActivityV2.startActivity(new Intent(splashActivityV2, MainActivityV2.class));
                splashActivityV2.finish();
            }
        }
    }
}
