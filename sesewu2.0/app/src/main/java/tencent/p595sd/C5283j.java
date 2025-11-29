package tencent.p595sd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFTagResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFTagResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sd.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C5283j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5283j f20230a = new C5283j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = C5294v.f20236r0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        return (AVFTagResponse) aVFEncryptResponse.deserialization(new AVFTagResponseType());
    }
}
