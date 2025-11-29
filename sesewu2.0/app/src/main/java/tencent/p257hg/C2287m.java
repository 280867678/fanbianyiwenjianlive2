package tencent.p257hg;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.hg.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C2287m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2287m f10284a = new C2287m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        KSDSPVideoFragment.C2292a aVar = KSDSPVideoFragment.f10300t0;
        C5964j.m2153e(kSResponse, "it");
        return ((KSVideosResponse) kSResponse.getData()).getList();
    }
}
