package tencent.p817zi;

import com.qq.ssw.v2.nidongde.miehuoguan.api.model.MieHuoGuanResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.zi.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C7235b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7235b f27505a = new C7235b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MieHuoGuanResponse mieHuoGuanResponse = (MieHuoGuanResponse) obj;
        int i = MieHuoGuanVideoFragment.f27511q0;
        C5964j.m2153e(mieHuoGuanResponse, "it");
        return (List) mieHuoGuanResponse.getData();
    }
}
