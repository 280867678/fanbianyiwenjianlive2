package tencent.p417ml;

import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoWrapper;
import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.QKVideo;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C3270a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3270a f13901a = new C3270a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<QKVideo> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgVideos");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (QKVideo bVar : list) {
            arrayList.add(new SGVideoWrapper(bVar.f11946a, bVar.f11947b, bVar.f11949d, bVar.f11950e));
        }
        return arrayList;
    }
}
