package tencent.p789yl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.yl.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C7050c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7050c f26589a = new C7050c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = SMTVideoFragment.f26596o0;
        C5964j.m2153e(kSResponse, "it");
        return ((SMTVideosResponse) kSResponse.getData()).getList();
    }
}
