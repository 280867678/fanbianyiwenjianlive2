package tencent.p417ml;

import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoWrapper;
import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.YTBVideo;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C3277h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3277h f13908a = new C3277h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<YTBVideo> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgVideos");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (YTBVideo hVar : list) {
            arrayList.add(new SGVideoWrapper(hVar.f11965a, hVar.f11966b, hVar.f11968d, hVar.f11969e));
        }
        return arrayList;
    }
}
