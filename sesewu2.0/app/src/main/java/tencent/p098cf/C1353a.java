package tencent.p098cf;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGToken;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGTokenType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.cf.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1353a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1353a f6819a = new C1353a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        int i = FGLaunchFragment.f6824h0;
        C5964j.m2153e(fGEncryptResponse, "it");
        return (FGToken) ((FGDecryptResponse) fGEncryptResponse.deserialization(new FGTokenType())).getData();
    }
}
