package tencent.p544qo;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import java.util.ArrayList;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qo.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C4704k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4704k f18378a = new C4704k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        XiongMaoDSPVideoFragment.C4710a aVar = XiongMaoDSPVideoFragment.f18394t0;
        C5964j.m2153e(xiongMaoResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (XiongMaoDailyVideoResponse xiongMaoDailyVideoResponse : (Iterable) xiongMaoResponse.getData()) {
            arrayList.addAll(xiongMaoDailyVideoResponse.getVideo_list());
        }
        return arrayList;
    }
}
