package tencent.p413mh;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWordsResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWordsResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.mh.p */
/* loaded from: classes.dex */
public final /* synthetic */ class C3258p implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3258p f13876a = new C3258p();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        int i = C3259s.f13879o0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJHotWordsResponse) lSJEncryptResponse.deserialization(new LSJHotWordsResponseType())).getList();
    }
}
