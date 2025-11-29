package tencent.p317je;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.je.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C2697g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2697g f11851a = new C2697g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        int i = CLVideoFragment.f11864p0;
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJHotSearchVideosResponse) lSJEncryptResponse.deserialization(new LSJHotSearchVideosResponseType())).getData();
    }
}
