package tencent.p604sm;

import android.view.View;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.recharge.RechargeActivity;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.h */
/* loaded from: classes.dex */
public class View$OnClickListenerC5350h implements View.OnClickListener {
    public final /* synthetic */ VideoDetailsActivityV2 this$0;

    public View$OnClickListenerC5350h(VideoDetailsActivityV2 videoDetailsActivityV2) {
        this.this$0 = videoDetailsActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.this$0.startActivity(RechargeActivity.m11365I(this.this$0));
        this.this$0.finish();
    }
}
