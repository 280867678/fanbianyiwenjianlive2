package tencent.p065be;

import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideoListResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.be.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1057a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1057a f6015a = new C1057a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        BLResponse bLResponse = (BLResponse) obj;
        int i = C1069n.f6027n0;
        C5964j.m2153e(bLResponse, "it");
        return ((BLVideoListResponse) bLResponse.getResult()).getData();
    }
}
