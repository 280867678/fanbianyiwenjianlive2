package tencent.p599sh;

import com.qq.ssw.v2.nidongde.lutube.api.model.LTCategoriesResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sh.o */
/* loaded from: classes.dex */
public final /* synthetic */ class C5324o implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5324o f20300a = new C5324o();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTResponse lTResponse = (LTResponse) obj;
        int i = LTCategoryListFragment.f20279o0;
        C5964j.m2153e(lTResponse, "it");
        return ((LTCategoriesResponse) lTResponse.getResponse()).getCategories();
    }
}
