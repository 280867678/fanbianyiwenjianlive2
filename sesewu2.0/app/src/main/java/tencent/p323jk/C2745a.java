package tencent.p323jk;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouSystemConfig;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.jk.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C2745a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2745a f11939a = new C2745a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = QiYouLaunchFragment.f11942g0;
        C5964j.m2153e(kSResponse, "it");
        return ((QiYouSystemConfig) kSResponse.getData()).getNav_list();
    }
}
