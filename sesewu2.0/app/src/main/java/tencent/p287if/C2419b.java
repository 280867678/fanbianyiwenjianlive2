package tencent.p287if;

import com.qq.ssw.v2.nidongde.p009hg.api.model.HGResponse;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.if.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2419b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2419b f10850a = new C2419b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        HGResponse hGResponse = (HGResponse) obj;
        int i = HGCollectionContentFragment.f10857r0;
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
