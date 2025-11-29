package tencent.p758xl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTFilterAVResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xl.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C6803a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6803a f25511a = new C6803a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = C6812l.f25521q0;
        C5964j.m2153e(kSResponse, "it");
        return (SMTFilterAVResponse) kSResponse.getData();
    }
}
