package tencent.p066bf;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGRecommend;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGRecommendType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bf.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C1077h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1077h f6043a = new C1077h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        int i = FGVideosListFragment.f6053p0;
        C5964j.m2153e(fGEncryptResponse, "it");
        return ((FGRecommend) ((FGDecryptResponse) fGEncryptResponse.deserialization(new FGRecommendType())).getData()).getList();
    }
}
