package tencent.p604sm;

import android.os.Bundle;
import com.qq.ssw.v2.analytics.QclAnalytics;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.umeng.commonsdk.UMLHelper;
import java.util.Objects;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p762xp.AccountRepo;
import tencent.p763xq.GSYSampleCallBack;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.i */
/* loaded from: classes.dex */
public class C5351i extends GSYSampleCallBack {
    public final /* synthetic */ VideoDetailsActivityV2 this$0;

    public C5351i(VideoDetailsActivityV2 videoDetailsActivityV2) {
        this.this$0 = videoDetailsActivityV2;
    }

    /* renamed from: a */
    public void m3487a(String str, Object... objArr) {
        VideoDetailsActivityV2 videoDetailsActivityV2 = this.this$0;
        int i = VideoDetailsActivityV2.f2985Y;
        Objects.requireNonNull(videoDetailsActivityV2);
        AnimatorSetCompat.m2317s0("播放失败,请更换其他影片");
        VideoDetailsActivityV2 videoDetailsActivityV22 = this.this$0;
        videoDetailsActivityV22.f2987B = false;
        Bundle bundle = new Bundle();
        bundle.putString(QclAnalytics.Params.QCL_USER_ID, UMLHelper.getDevId());
        bundle.putBoolean(QclAnalytics.Params.QCL_IS_VIP, AccountRepo.m1210d().m1205i());
        bundle.putBoolean(QclAnalytics.Params.QCL_VIDEO_IS_FREE_CHANNEL, videoDetailsActivityV22.f2996U);
        bundle.putString(QclAnalytics.Params.QCL_VIDEO_SERVICE, videoDetailsActivityV22.f3009x.mo4439u());
        bundle.putString(QclAnalytics.Params.QCL_VIDEO_TITLE, videoDetailsActivityV22.f3009x.getTitle());
        AbstractApplicationC3661k.f15442a.m11633a(QclAnalytics.Event.QCL_ON_PLAY_VIDEO_ERROR, bundle);
    }

    /* renamed from: b */
    public void m3486b(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.this$0.f2986A;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }
}
