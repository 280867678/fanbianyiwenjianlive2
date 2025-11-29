package tencent.p263hm;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeCommonVideosResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.hm.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2324b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2324b f10365a = new C2324b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        int i = TianMeiFakeVideosFragment.f10371p0;
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return ((TianMeiFakeCommonVideosResponse) tianMeiFakeResponse.getData()).getVdieos();
    }
}
