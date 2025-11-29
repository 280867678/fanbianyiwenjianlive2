package tencent.p288ig;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ig.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C2427c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2427c f10866a = new C2427c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = C2435l.f10874n0;
        C5964j.m2153e(kSResponse, "it");
        return ((KSVideosResponse) kSResponse.getData()).getList();
    }
}
