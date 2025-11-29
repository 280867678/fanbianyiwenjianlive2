package tencent.p634tl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVipVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.tl.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C5518g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5518g f20838a = new C5518g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = SMTVideoWithCategoryFragment.f20840p0;
        C5964j.m2153e(kSResponse, "it");
        return ((SMTVipVideosResponse) kSResponse.getData()).getList();
    }
}
