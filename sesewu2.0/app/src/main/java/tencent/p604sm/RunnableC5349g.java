package tencent.p604sm;

import android.widget.LinearLayout;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.g */
/* loaded from: classes.dex */
public class RunnableC5349g implements Runnable {
    public final /* synthetic */ VideoDetailsActivityV2 this$0;

    public RunnableC5349g(VideoDetailsActivityV2 videoDetailsActivityV2) {
        this.this$0 = videoDetailsActivityV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.f3008w.setLayoutParams(new LinearLayout.LayoutParams(this.this$0.f3004s.getWidth(), (int) (this.this$0.f3004s.getWidth() / 2.5d)));
    }
}
