package tencent.p197fi;

import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoWithCategoryResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fi.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C2013m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2013m f9315a = new C2013m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MDResponse mDResponse = (MDResponse) obj;
        int i = MDVideoWithCategoryFragment.f9321p0;
        C5964j.m2153e(mDResponse, "it");
        return ((MDVideoWithCategoryResponse) mDResponse.getData()).getStart();
    }
}
