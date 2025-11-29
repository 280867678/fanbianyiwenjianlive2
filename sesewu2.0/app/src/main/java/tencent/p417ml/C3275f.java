package tencent.p417ml;

import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoWrapper;
import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.XRKVideo;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C3275f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3275f f13906a = new C3275f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<XRKVideo> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgVideos");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (XRKVideo fVar : list) {
            arrayList.add(new SGVideoWrapper(fVar.f11959a, fVar.f11960b, fVar.f11962d, null, 8, null));
        }
        return arrayList;
    }
}
