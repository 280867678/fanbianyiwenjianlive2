package tencent.p417ml;

import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoWrapper;
import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.SGVideo;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C3271b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3271b f13902a = new C3271b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<SGVideo> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgVideos");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (SGVideo dVar : list) {
            arrayList.add(new SGVideoWrapper(dVar.f11953a, dVar.f11954b, dVar.f11956d, null, 8, null));
        }
        return arrayList;
    }
}
