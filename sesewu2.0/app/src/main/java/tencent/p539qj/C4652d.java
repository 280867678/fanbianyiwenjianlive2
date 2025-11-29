package tencent.p539qj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qj.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C4652d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4652d f18204a = new C4652d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        NMResponse nMResponse = (NMResponse) obj;
        int i = C4660m.f18212n0;
        C5964j.m2153e(nMResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (NingMengLabel ningMengLabel : (Iterable) nMResponse.getData()) {
            arrayList.add(new YaBoHotWord(ningMengLabel.getVlName()));
        }
        return arrayList;
    }
}
