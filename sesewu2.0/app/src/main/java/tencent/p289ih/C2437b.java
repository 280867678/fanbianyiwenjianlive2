package tencent.p289ih;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategoriesResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategoriesResponseType;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ih.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2437b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2437b f10882a = new C2437b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        int i = LSJCategoriesFragment.f10887m0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJCategoriesResponse) lSJEncryptResponse.deserialization(new LSJCategoriesResponseType())).getList();
    }
}
