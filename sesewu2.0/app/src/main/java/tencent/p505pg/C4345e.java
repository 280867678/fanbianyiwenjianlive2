package tencent.p505pg;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.pg.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C4345e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4345e f17245a = new C4345e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = KSVideoFragment.f17246p0;
        C5964j.m2153e(kSResponse, "it");
        return ((KSVideosResponse) kSResponse.getData()).getList();
    }
}
