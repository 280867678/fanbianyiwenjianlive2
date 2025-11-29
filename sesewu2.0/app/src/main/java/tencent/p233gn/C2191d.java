package tencent.p233gn;

import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.gn.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C2191d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2191d f9947a = new C2191d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        WQSQResponse wQSQResponse = (WQSQResponse) obj;
        int i = WQSQVideosFragment.f9950p0;
        C5964j.m2153e(wQSQResponse, "it");
        List<WQSQVideo> lists = ((WQSQCommonVideoResponse) wQSQResponse.getData()).getLists();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : lists) {
            if (((WQSQVideo) obj2).getNick_name() != null) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
