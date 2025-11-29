package tencent.p449nm;

import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideosResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nm.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C3519g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3519g f14948a = new C3519g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = C3522k.f14951n0;
        C5964j.m2153e(zYDResponse, "it");
        return ((TomVideosResponse) zYDResponse.getData()).getCurrentMovies();
    }
}
