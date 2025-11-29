package tencent.p544qo;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import java.util.ArrayList;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qo.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C4698e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4698e f18371a = new C4698e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        XiongMaoDSPVideoFragment.C4710a aVar = XiongMaoDSPVideoFragment.f18394t0;
        C5964j.m2153e(xiongMaoResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) xiongMaoResponse.getData()) {
            if (((XiongMaoVideo) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
