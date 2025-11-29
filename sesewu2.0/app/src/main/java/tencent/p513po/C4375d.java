package tencent.p513po;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.po.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C4375d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4375d f17307a = new C4375d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        int i = XiongMaoAVZhuanTiFragment.f17309n0;
        C5964j.m2153e(xiongMaoResponse, "it");
        return ((XiongMaoVideoClassifyResponse) xiongMaoResponse.getData()).getList();
    }
}
