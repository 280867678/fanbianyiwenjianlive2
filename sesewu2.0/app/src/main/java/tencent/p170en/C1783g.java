package tencent.p170en;

import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.en.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1783g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1783g f8551a = new C1783g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        WQSQResponse wQSQResponse = (WQSQResponse) obj;
        int i = C1786k.f8554o0;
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
