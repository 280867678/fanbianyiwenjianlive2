package tencent.p259hi;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHanManComicsResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.hi.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C2308i implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2308i f10330a = new C2308i();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = ManManLuComicsFragment.f10336q0;
        C5964j.m2153e(manManLuResponse, "it");
        return (ManManLuHanManComicsResponse) manManLuResponse.getSuccess();
    }
}
