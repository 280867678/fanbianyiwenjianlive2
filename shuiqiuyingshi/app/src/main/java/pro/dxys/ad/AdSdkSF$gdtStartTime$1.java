package pro.dxys.ad;

import android.os.Handler;
import android.widget.TextView;
import java.util.TimerTask;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"pro/dxys/ad/AdSdkSF$gdtStartTime$1", "Ljava/util/TimerTask;", "", "run", "()V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSF$gdtStartTime$1 extends TimerTask {
    public final /* synthetic */ AdSdkSF this$0;

    public AdSdkSF$gdtStartTime$1(AdSdkSF adSdkSF) {
        this.this$0 = adSdkSF;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        Handler handler;
        handler = this.this$0.handler;
        handler.post(new Runnable() { // from class: pro.dxys.ad.AdSdkSF$gdtStartTime$1$run$1
            @Override // java.lang.Runnable
            public final void run() {
                int i;
                int i2;
                TextView textView;
                int i3;
                AdSdkSF adSdkSF = AdSdkSF$gdtStartTime$1.this.this$0;
                i = adSdkSF.timeRemain;
                adSdkSF.timeRemain = i - 1;
                i2 = AdSdkSF$gdtStartTime$1.this.this$0.timeRemain;
                if (i2 < 0) {
                    AdSdkSF$gdtStartTime$1.this.this$0.onComplete();
                    return;
                }
                textView = AdSdkSF$gdtStartTime$1.this.this$0.tv_jump_gdt;
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("跳过 ");
                i3 = AdSdkSF$gdtStartTime$1.this.this$0.timeRemain;
                sb.append(i3);
                textView.setText(sb.toString());
            }
        });
    }
}
