package tencent.p814zf;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabelsResponse;
import com.qq.ssw.v2.nidongde.p010kh.label.KHLabelsActivity;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.zf.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C7218h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7218h f27472a = new C7218h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = KHLabelsActivity.f2775w;
        C5964j.m2153e(kHResponse, "it");
        return ((KHZQLabelsResponse) kHResponse.getData()).getRecords();
    }
}
