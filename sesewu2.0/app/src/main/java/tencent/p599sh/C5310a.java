package tencent.p599sh;

import com.qq.ssw.v2.nidongde.lutube.api.model.LTAvActorsModel;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sh.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C5310a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5310a f20275a = new C5310a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTResponse lTResponse = (LTResponse) obj;
        int i = LTAVActorListFragment.f20305p0;
        C5964j.m2153e(lTResponse, "it");
        return ((LTAvActorsModel) lTResponse.getResponse()).getActors();
    }
}
