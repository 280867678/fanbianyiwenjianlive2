package tencent.p688vd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWordsResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWordsResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.vd.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5862f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5862f f22577a = new C5862f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = C5870o.f22585o0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        return ((LSJHotWordsResponse) aVFEncryptResponse.deserialization(new LSJHotWordsResponseType())).getList();
    }
}
