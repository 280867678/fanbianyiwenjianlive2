package tencent.p198fj;

import com.qq.ssw.v2.nidongde.migu.api.model.MiGuResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fj.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2015b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2015b f9330a = new C2015b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MiGuResponse miGuResponse = (MiGuResponse) obj;
        int i = MiGuVideoListFragment.f9336o0;
        C5964j.m2153e(miGuResponse, "it");
        return (List) miGuResponse.getData().getInfo();
    }
}
