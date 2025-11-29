package tencent.p390lp;

import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJianVideoBlock;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.lp.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C3191j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3191j f13545a = new C3191j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YouShouResponse youShouResponse = (YouShouResponse) obj;
        int i = C3195o.f13549n0;
        C5964j.m2153e(youShouResponse, "it");
        List<YouShouVideo> content = ((YouShouTuiJianVideoBlock) youShouResponse.getData()).getContent();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : content) {
            if (((YouShouVideo) obj2).isNotAd()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
