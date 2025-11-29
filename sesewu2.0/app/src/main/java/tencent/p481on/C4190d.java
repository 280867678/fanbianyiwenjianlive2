package tencent.p481on;

import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import java.util.ArrayList;
import java.util.List;
import tencent.p605sn.XJUtil;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.on.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C4190d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4190d f16510a = new C4190d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XJResponse response = (XJResponse) obj;
        int i = XJHotListFragment.f16515o0;
        C5964j.m2153e(response, "it");
        List<XJVideoModel> vodrows = ((XJHotListModel) response.getData()).getVodrows();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : vodrows) {
            if (!XJUtil.m3483C((XJVideoModel) obj2)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
