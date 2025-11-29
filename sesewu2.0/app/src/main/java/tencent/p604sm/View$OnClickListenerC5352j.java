package tencent.p604sm;

import android.view.View;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.j */
/* loaded from: classes.dex */
public class View$OnClickListenerC5352j implements View.OnClickListener {
    public final /* synthetic */ VideoDetailsActivityV2 this$0;

    public View$OnClickListenerC5352j(VideoDetailsActivityV2 videoDetailsActivityV2) {
        this.this$0 = videoDetailsActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.this$0.f2986A.resolveByClick();
        VideoDetailsActivityV2 videoDetailsActivityV2 = this.this$0;
        videoDetailsActivityV2.f3001p.startWindowFullscreen(videoDetailsActivityV2, true, true);
    }
}
