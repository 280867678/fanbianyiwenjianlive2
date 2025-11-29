package tencent.p389lo;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.lo.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C3177e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3177e f13522a = new C3177e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        int i = C3181k.f13532k0;
        C5964j.m2153e(xiongMaoResponse, "it");
        return ((XiongMaoVideoClassifyResponse) xiongMaoResponse.getData()).getList();
    }
}
