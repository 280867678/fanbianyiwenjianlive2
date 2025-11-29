package tencent.p074bn;

import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bn.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1126b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1126b f6122a = new C1126b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        WQSQResponse wQSQResponse = (WQSQResponse) obj;
        int i = WQSQLaunchFragment.f6124g0;
        C5964j.m2153e(wQSQResponse, "it");
        return (List) wQSQResponse.getData();
    }
}
