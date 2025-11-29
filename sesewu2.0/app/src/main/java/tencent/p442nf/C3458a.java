package tencent.p442nf;

import com.qq.ssw.v2.nidongde.p009hg.api.model.HGResponse;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nf.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C3458a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3458a f14832a = new C3458a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        HGResponse hGResponse = (HGResponse) obj;
        int i = HGVideosTabContentFragment.f14843p0;
        C5964j.m2153e(hGResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) hGResponse.getData()) {
            boolean z = true;
            if (((HGVideo) obj2).getMovPackageId() == 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
