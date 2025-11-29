package tencent.p259hi;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComicDirectoryResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.hi.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C2302c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2302c f10324a = new C2302c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = ManManLuComicsFragment.f10336q0;
        C5964j.m2153e(manManLuResponse, "it");
        return ((ManManLuComicDirectoryResponse) manManLuResponse.getSuccess()).getData();
    }
}
