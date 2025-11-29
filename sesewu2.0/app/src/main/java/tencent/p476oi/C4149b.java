package tencent.p476oi;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComicDirectoryResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.oi.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C4149b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4149b f16451a = new C4149b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = C4163q.f16465o0;
        C5964j.m2153e(manManLuResponse, "it");
        return ((ManManLuComicDirectoryResponse) manManLuResponse.getSuccess()).getData();
    }
}
