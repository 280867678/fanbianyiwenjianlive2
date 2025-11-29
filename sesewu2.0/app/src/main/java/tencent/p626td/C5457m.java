package tencent.p626td;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJTravelerResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.td.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C5457m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5457m f20624a = new C5457m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJTravelerResponse lSJTravelerResponse = (LSJTravelerResponse) obj;
        int i = AVFLaunchFragment.f20626i0;
        C5964j.m2153e(lSJTravelerResponse, "it");
        return lSJTravelerResponse.getData().getToken() == null ? "" : lSJTravelerResponse.getData().getToken();
    }
}
