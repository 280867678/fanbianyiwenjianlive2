package tencent.p475oh;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCommonVideosResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCommonVideosResponseType;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.oh.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C4141g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4141g f16431a = new C4141g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        LSJVideosFragment.C4147a aVar = LSJVideosFragment.f16443q0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJCommonVideosResponse) lSJEncryptResponse.deserialization(new LSJCommonVideosResponseType())).getList();
    }
}
