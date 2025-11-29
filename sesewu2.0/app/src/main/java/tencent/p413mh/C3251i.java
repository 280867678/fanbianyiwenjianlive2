package tencent.p413mh;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.mh.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C3251i implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3251i f13869a = new C3251i();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        int i = C3259s.f13879o0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJHotSearchVideosResponse) lSJEncryptResponse.deserialization(new LSJHotSearchVideosResponseType())).getData();
    }
}
