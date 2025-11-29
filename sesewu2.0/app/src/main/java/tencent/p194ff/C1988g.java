package tencent.p194ff;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStylesType;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ff.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1988g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1988g f9267a = new C1988g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        int i = C1991m.f9272m0;
        C5964j.m2153e(fGEncryptResponse, "it");
        return (List) ((FGDecryptResponse) fGEncryptResponse.deserialization(new FGStylesType())).getData();
    }
}
