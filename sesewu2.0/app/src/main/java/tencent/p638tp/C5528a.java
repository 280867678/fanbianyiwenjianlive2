package tencent.p638tp;

import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.tp.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C5528a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5528a f20861a = new C5528a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = ZYDVideosFragment.f20871o0;
        C5964j.m2153e(zYDResponse, "it");
        return ((ZYDCommonResponse) zYDResponse.getData()).getVideoList();
    }
}
