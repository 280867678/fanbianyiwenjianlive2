package tencent.p043an;

import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.an.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0938a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0938a f5592a = new C0938a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        WQSQResponse wQSQResponse = (WQSQResponse) obj;
        int i = WQSQCategoryListFragment.f5597m0;
        C5964j.m2153e(wQSQResponse, "it");
        return (List) wQSQResponse.getData();
    }
}
