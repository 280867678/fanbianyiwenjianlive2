package tencent.p631ti;

import com.qq.ssw.v2.nidongde.maomi.model.MMResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPResponse;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ti.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C5504g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5504g f20794a = new C5504g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MMResponse mMResponse = (MMResponse) obj;
        MaoMiDSPVideoFragment.C5508a aVar = MaoMiDSPVideoFragment.f20809v0;
        C5964j.m2153e(mMResponse, "it");
        return ((MaoMiDSPResponse) mMResponse.getData()).getData();
    }
}
