package tencent.p317je;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJFangYingTingResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJFangYingTingResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.je.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C2703m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2703m f11858a = new C2703m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        int i = CLVideoWithCategoryFragment.f11870r0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJFangYingTingResponse) lSJEncryptResponse.deserialization(new LSJFangYingTingResponseType())).getData();
    }
}
