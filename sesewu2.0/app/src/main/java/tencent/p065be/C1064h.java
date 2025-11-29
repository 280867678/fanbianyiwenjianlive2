package tencent.p065be;

import com.qq.ssw.v2.nidongde.bale.api.model.BLHotWordsResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import java.util.LinkedHashSet;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.be.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C1064h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1064h f6022a = new C1064h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        BLResponse bLResponse = (BLResponse) obj;
        int i = C1069n.f6027n0;
        C5964j.m2153e(bLResponse, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(((BLHotWordsResponse) bLResponse.getResult()).getHot());
        linkedHashSet.addAll(((BLHotWordsResponse) bLResponse.getResult()).getRecommend());
        return linkedHashSet;
    }
}
