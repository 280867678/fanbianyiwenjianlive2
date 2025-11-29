package tencent.p445ni;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComicDirectoryResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ni.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C3479b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3479b f14874a = new C3479b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        C5964j.m2153e(manManLuResponse, "it");
        return ((ManManLuComicDirectoryResponse) manManLuResponse.getSuccess()).getData();
    }
}
