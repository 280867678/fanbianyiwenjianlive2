package tencent.p604sm;

import android.view.View;
import tencent.p200fl.SearchOption;

/* renamed from: tencent.sm.c */
/* loaded from: classes.dex */
public class VideoDetailsActivityV2 implements View.OnClickListener {
    public final /* synthetic */ com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2 this$0;

    public VideoDetailsActivityV2(com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2 videoDetailsActivityV2) {
        this.this$0 = videoDetailsActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2 videoDetailsActivityV2 = this.this$0;
        VideoDetailPresenterV2 bVar = videoDetailsActivityV2.f2993R;
        SearchOption aVar = videoDetailsActivityV2.f2994S;
        bVar.f20355e = 1;
        bVar.f20357g.search(1, aVar.f9342a);
    }
}
