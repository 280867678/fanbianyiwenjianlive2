package tencent.p537qh;

import com.qq.ssw.v2.nidongde.lutube.api.LTContentDetailWorker;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoDetail;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.qh.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C4628e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4628e f18170a = new C4628e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTVideoDetail lTVideoDetail;
        lTVideoDetail = LTContentDetailWorker.m12613internalBuildVideoDetailRequest$lambda1((LTResponse) obj);
        return lTVideoDetail;
    }
}
