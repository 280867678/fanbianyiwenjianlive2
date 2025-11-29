package tencent.p099cg;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.cg.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C1364h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1364h f6834a = new C1364h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = KHPDContentFragment.f6836p0;
        C5964j.m2153e(kHResponse, "it");
        return (List) kHResponse.getData();
    }
}
