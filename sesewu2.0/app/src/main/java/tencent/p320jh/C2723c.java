package tencent.p320jh;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJTravelerResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.jh.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C2723c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2723c f11905a = new C2723c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJTravelerResponse lSJTravelerResponse = (LSJTravelerResponse) obj;
        int i = LSJLaunchFragment.f11912i0;
        C5964j.m2153e(lSJTravelerResponse, "it");
        return lSJTravelerResponse.getData().getToken() == null ? "" : lSJTravelerResponse.getData().getToken();
    }
}
