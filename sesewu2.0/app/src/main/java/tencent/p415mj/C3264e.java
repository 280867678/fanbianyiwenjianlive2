package tencent.p415mj;

import com.qq.ssw.v2.nidongde.ningmeng.api.NingMengContentDetailWorker;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetailInfo;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.mj.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C3264e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3264e f13891a = new C3264e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        NingMengVideoDetailInfo ningMengVideoDetailInfo;
        ningMengVideoDetailInfo = NingMengContentDetailWorker.m12649loadVideo$lambda0((NMResponse) obj);
        return ningMengVideoDetailInfo;
    }
}
