package tencent.p163eg;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHSearchedVideo;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import java.util.ArrayList;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.eg.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C1755h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1755h f8495a = new C1755h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = C1760n.f8500n0;
        C5964j.m2153e(kHResponse, "it");
        Iterable<KHSearchedVideo> iterable = (Iterable) kHResponse.getData();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(iterable, 10));
        for (KHSearchedVideo kHSearchedVideo : iterable) {
            arrayList.add(new KHVideo("", kHSearchedVideo.getProductCover(), "", kHSearchedVideo.getProductId(), kHSearchedVideo.getTimes(), kHSearchedVideo.getProductTitle(), String.valueOf(kHSearchedVideo.getVisits()), "", null));
        }
        return arrayList;
    }
}
