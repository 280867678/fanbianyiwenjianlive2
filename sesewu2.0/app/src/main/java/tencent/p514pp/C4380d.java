package tencent.p514pp;

import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCatesResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.pp.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C4380d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4380d f17317a = new C4380d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = ZYDCategoryFragment.f17319n0;
        C5964j.m2153e(zYDResponse, "it");
        return ((ZYDCatesResponse) zYDResponse.getData()).getCateList();
    }
}
