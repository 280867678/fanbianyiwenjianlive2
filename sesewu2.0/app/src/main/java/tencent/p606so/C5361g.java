package tencent.p606so;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.so.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C5361g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5361g f20366a = new C5361g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        int i = XiongMaoVideoListFragment.f20373r0;
        C5964j.m2153e(xiongMaoResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (XiongMaoDailyVideoResponse xiongMaoDailyVideoResponse : (Iterable) xiongMaoResponse.getData()) {
            arrayList.addAll(xiongMaoDailyVideoResponse.getVideo_list());
        }
        return arrayList;
    }
}
