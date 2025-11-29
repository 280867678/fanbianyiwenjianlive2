package tencent.p511pm;

import com.qq.ssw.v2.nidongde.tom.api.model.response.TomResponse;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.pm.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C4358c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4358c f17274a = new C4358c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TomResponse tomResponse = (TomResponse) obj;
        int i = TomVideosFragment.f17283o0;
        C5964j.m2153e(tomResponse, "it");
        return ((TomVideosResponse) tomResponse.getData()).getCurrentMovies();
    }
}
