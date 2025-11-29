package tencent.p665ul;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ul.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C5625b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5625b f21510a = new C5625b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = SMTLaunchFragment.f21517h0;
        C5964j.m2153e(kSResponse, "it");
        return (List) kSResponse.getData();
    }
}
