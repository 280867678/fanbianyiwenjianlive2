package tencent.p789yl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.yl.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C7051d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7051d f26590a = new C7051d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = SMTVideoFragment.f26596o0;
        C5964j.m2153e(kSResponse, "it");
        return ((SMTVideosResponse) kSResponse.getData()).getList();
    }
}
