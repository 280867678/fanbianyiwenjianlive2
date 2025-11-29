package tencent.p319jg;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.jg.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2712b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2712b f11885a = new C2712b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = KSDSPVideoListFragment.f11895r0;
        C5964j.m2153e(kSResponse, "it");
        return (List) kSResponse.getData();
    }
}
