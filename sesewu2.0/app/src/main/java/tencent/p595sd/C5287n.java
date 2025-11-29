package tencent.p595sd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponseType;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sd.n */
/* loaded from: classes.dex */
public final /* synthetic */ class C5287n implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5287n f20235a = new C5287n();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = C5294v.f20236r0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        return ((AVFCommonVideosResponse) aVFEncryptResponse.deserialization(new AVFCommonVideosResponseType())).getData();
    }
}
