package tencent.p319jg;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.jg.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C2715e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2715e f11889a = new C2715e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = KSDSPVideoListFragment.f11895r0;
        C5964j.m2153e(kSResponse, "it");
        return ((KSVideosResponse) kSResponse.getData()).getList();
    }
}
