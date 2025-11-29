package tencent.p752xf;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHHeJiCategoryResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xf.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C6767d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6767d f25421a = new C6767d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = KHHeJiListFragment.f25425n0;
        C5964j.m2153e(kHResponse, "it");
        return ((KHHeJiCategoryResponse) kHResponse.getData()).getRecords();
    }
}
