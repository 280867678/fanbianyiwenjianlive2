package tencent.p719wd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangResponseType;
import tencent.p455ns.Tuples;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wd.o */
/* loaded from: classes.dex */
public final /* synthetic */ class C6201o implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6201o f23717a = new C6201o();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = AVFYuanChuangFragment.f23727n0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        AVFYuanChuangResponse aVFYuanChuangResponse = (AVFYuanChuangResponse) aVFEncryptResponse.deserialization(new AVFYuanChuangResponseType());
        return new Tuples(aVFYuanChuangResponse.getData(), aVFYuanChuangResponse.getDomain());
    }
}
