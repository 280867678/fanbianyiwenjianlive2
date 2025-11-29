package tencent.p607sp;

import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sp.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5371f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5371f f20385a = new C5371f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = C5379p.f20394n0;
        C5964j.m2153e(zYDResponse, "it");
        return ((ZYDCommonResponse) zYDResponse.getData()).getVideoList();
    }
}
