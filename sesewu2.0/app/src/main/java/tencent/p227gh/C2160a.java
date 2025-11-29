package tencent.p227gh;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJActorsResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJActorsResponseType;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.gh.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C2160a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2160a f9891a = new C2160a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        int i = LSJActorsFragment.f9897m0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJActorsResponse) lSJEncryptResponse.deserialization(new LSJActorsResponseType())).getData();
    }
}
