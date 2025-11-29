package tencent.p197fi;

import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoListResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fi.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C2005e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2005e f9306a = new C2005e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MDResponse mDResponse = (MDResponse) obj;
        int i = MDVideoFragment.f9316o0;
        C5964j.m2153e(mDResponse, "it");
        return ((MDVideoListResponse) mDResponse.getData()).getVodlist();
    }
}
