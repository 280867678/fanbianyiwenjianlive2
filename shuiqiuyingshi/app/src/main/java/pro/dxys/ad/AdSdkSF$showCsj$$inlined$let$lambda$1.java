package pro.dxys.ad;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.util.AdSdkBigDecimalUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "run", "()V", "pro/dxys/ad/AdSdkSF$showCsj$1$1", "<anonymous>"}, k = 3, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSF$showCsj$$inlined$let$lambda$1 implements Runnable {
    public final /* synthetic */ AdSdkSF this$0;

    public AdSdkSF$showCsj$$inlined$let$lambda$1(AdSdkSF adSdkSF) {
        this.this$0 = adSdkSF;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0095  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ViewGroup viewGroup;
        float f;
        View view;
        View view2;
        float f2;
        ViewGroup viewGroup2;
        ImageView imageView;
        RelativeLayout relativeLayout;
        TextView textView;
        Timer timer;
        View view3;
        ViewGroup adContainer = this.this$0.getAdContainer();
        Intrinsics.checkNotNull(adContainer);
        viewGroup = this.this$0.csjInflateView;
        adContainer.addView(viewGroup, new ViewGroup.LayoutParams(-1, -1));
        AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
        Context context = this.this$0.getContext();
        f = this.this$0.csjAdHeightDp;
        int dp2px = adSdkUnitUtil.dp2px(context, f);
        ViewGroup adContainer2 = this.this$0.getAdContainer();
        Intrinsics.checkNotNull(adContainer2);
        int height = adContainer2.getHeight();
        double d = height;
        double div$default = AdSdkBigDecimalUtil.div$default(AdSdkBigDecimalUtil.INSTANCE, d, dp2px, 0, 4, null);
        if (height <= dp2px) {
            if (dp2px - height <= d * 0.1d) {
                view = this.this$0.csjAdView;
                Intrinsics.checkNotNull(view);
                view.setPivotY(dp2px);
                view2 = this.this$0.csjAdView;
                Intrinsics.checkNotNull(view2);
                f2 = 1.1f;
            }
            viewGroup2 = this.this$0.rl_clickAd_csj;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            imageView = this.this$0.iv_logo_csj;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            relativeLayout = this.this$0.rl_jumpParent_csj;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            textView = this.this$0.tv_jump_csj;
            if (textView != null) {
                textView.setVisibility(0);
            }
            this.this$0.timer = new Timer();
            timer = this.this$0.timer;
            Intrinsics.checkNotNull(timer);
            timer.schedule(new TimerTask() { // from class: pro.dxys.ad.AdSdkSF$showCsj$$inlined$let$lambda$1.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Handler handler;
                    handler = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.handler;
                    handler.post(new Runnable() { // from class: pro.dxys.ad.AdSdkSF$showCsj$.inlined.let.lambda.1.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            int i2;
                            TextView textView2;
                            int i3;
                            AdSdkSF adSdkSF = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0;
                            i = adSdkSF.timeRemain;
                            adSdkSF.timeRemain = i - 1;
                            i2 = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.timeRemain;
                            if (i2 < 0) {
                                AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.onComplete();
                                return;
                            }
                            textView2 = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.tv_jump_csj;
                            if (textView2 == null) {
                                return;
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("跳过 ");
                            i3 = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.timeRemain;
                            sb.append(i3);
                            textView2.setText(sb.toString());
                        }
                    });
                }
            }, 1000L, 1000L);
        }
        view3 = this.this$0.csjAdView;
        Intrinsics.checkNotNull(view3);
        view3.setPivotY(dp2px);
        view2 = this.this$0.csjAdView;
        Intrinsics.checkNotNull(view2);
        f2 = ((float) div$default) + 0.1f;
        view2.setScaleY(f2);
        viewGroup2 = this.this$0.rl_clickAd_csj;
        if (viewGroup2 != null) {
        }
        imageView = this.this$0.iv_logo_csj;
        if (imageView != null) {
        }
        relativeLayout = this.this$0.rl_jumpParent_csj;
        if (relativeLayout != null) {
        }
        textView = this.this$0.tv_jump_csj;
        if (textView != null) {
        }
        this.this$0.timer = new Timer();
        timer = this.this$0.timer;
        Intrinsics.checkNotNull(timer);
        timer.schedule(new TimerTask() { // from class: pro.dxys.ad.AdSdkSF$showCsj$$inlined$let$lambda$1.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Handler handler;
                handler = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.handler;
                handler.post(new Runnable() { // from class: pro.dxys.ad.AdSdkSF$showCsj$.inlined.let.lambda.1.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        TextView textView2;
                        int i3;
                        AdSdkSF adSdkSF = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0;
                        i = adSdkSF.timeRemain;
                        adSdkSF.timeRemain = i - 1;
                        i2 = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.timeRemain;
                        if (i2 < 0) {
                            AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.onComplete();
                            return;
                        }
                        textView2 = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.tv_jump_csj;
                        if (textView2 == null) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("跳过 ");
                        i3 = AdSdkSF$showCsj$$inlined$let$lambda$1.this.this$0.timeRemain;
                        sb.append(i3);
                        textView2.setText(sb.toString());
                    }
                });
            }
        }, 1000L, 1000L);
    }
}
