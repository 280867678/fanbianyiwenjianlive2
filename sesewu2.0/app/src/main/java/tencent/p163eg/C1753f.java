package tencent.p163eg;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHHotWord;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import java.util.ArrayList;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.eg.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C1753f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1753f f8493a = new C1753f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = C1760n.f8500n0;
        C5964j.m2153e(kHResponse, "it");
        Iterable<KHHotWord> iterable = (Iterable) kHResponse.getData();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(iterable, 10));
        for (KHHotWord kHHotWord : iterable) {
            arrayList.add(kHHotWord.getKeyWord());
        }
        return arrayList;
    }
}
