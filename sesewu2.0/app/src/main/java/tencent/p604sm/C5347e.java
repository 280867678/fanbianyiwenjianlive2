package tencent.p604sm;

import android.view.View;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p244h3.AbstractC2229c;
import tencent.p554r3.IVideo;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.e */
/* loaded from: classes.dex */
public class C5347e implements AbstractC2229c {
    public final /* synthetic */ VideoDetailsActivityV2 this$0;

    public C5347e(VideoDetailsActivityV2 videoDetailsActivityV2) {
        this.this$0 = videoDetailsActivityV2;
    }

    @Override // tencent.p244h3.AbstractC2229c
    /* renamed from: a */
    public void mo60a(BaseQuickAdapter<?, ?> bVar, View view, int i) {
        if (!this.this$0.f3009x.getTitle().equals(((IVideo) bVar.f8752a.get(i)).getTitle())) {
            VideoDetailsActivityV2 videoDetailsActivityV2 = this.this$0;
            if (!videoDetailsActivityV2.f2987B) {
                videoDetailsActivityV2.f3009x = (IVideo) bVar.f8752a.get(i);
                this.this$0.m11431z();
                this.this$0.f3002q.setExpanded(true);
            }
        }
    }
}
