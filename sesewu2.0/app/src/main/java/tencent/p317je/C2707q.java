package tencent.p317je;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJNewVideoCategoryResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJNewVideoCategoryResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.je.q */
/* loaded from: classes.dex */
public final /* synthetic */ class C2707q implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2707q f11862a = new C2707q();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        int i = CLVideoWithCategoryFragment.f11870r0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJNewVideoCategoryResponse) lSJEncryptResponse.deserialization(new LSJNewVideoCategoryResponseType())).getData();
    }
}
