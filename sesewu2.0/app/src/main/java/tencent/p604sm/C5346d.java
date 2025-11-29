package tencent.p604sm;

import android.widget.ImageView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import java.util.Objects;
import tencent.p077bq.ImageLoaderHelper;
import tencent.p085c2.Glide;
import tencent.p345kb.L;
import tencent.p686vb.GlideUtil;
import tencent.p801z2.RequestOptions;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.d */
/* loaded from: classes.dex */
public class C5346d implements ImageLoaderHelper {
    public final /* synthetic */ VideoDetailsActivityV2 this$0;

    public C5346d(VideoDetailsActivityV2 videoDetailsActivityV2) {
        this.this$0 = videoDetailsActivityV2;
    }

    @Override // tencent.p077bq.ImageLoaderHelper
    /* renamed from: a */
    public void mo3488a(ImageView imageView, String str) {
        VideoDetailsActivityV2 videoDetailsActivityV2 = this.this$0;
        RequestOptions fVar = GlideUtil.f22555b;
        try {
            Objects.requireNonNull(videoDetailsActivityV2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
            Glide.m9552b(videoDetailsActivityV2).f6422f.m1917b(videoDetailsActivityV2).mo8288m().mo8291I(str).mo436a(fVar).m9535G(imageView);
        } catch (Exception e) {
            L.m7373a(e.getMessage());
        }
    }
}
