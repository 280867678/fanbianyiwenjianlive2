package tencent.p607sp;

import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDSearchHotResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sp.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C5377l implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5377l f20391a = new C5377l();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = C5379p.f20394n0;
        C5964j.m2153e(zYDResponse, "it");
        return (ZYDSearchHotResponse) zYDResponse.getData();
    }
}
