package tencent.p443ng;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ng.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C3468a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3468a f14853a = new C3468a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = C3477k.f14862o0;
        C5964j.m2153e(kSResponse, "it");
        return ((KSVideosResponse) kSResponse.getData()).getList();
    }
}
