package tencent.p688vd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.vd.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C5858b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5858b f22573a = new C5858b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = C5870o.f22585o0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        return ((AVFYuanChuangVideosResponse) aVFEncryptResponse.deserialization(new AVFYuanChuangVideosResponseType())).getList();
    }
}
