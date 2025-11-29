package tencent.p099cg;

import android.net.Uri;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHActor;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHPD;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1541m;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.cg.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1358b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1358b f6828a = new C1358b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<KHActor> list = (List) obj;
        int i = KHPDContentFragment.f6836p0;
        C5964j.m2153e(list, "it");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (KHActor kHActor : list) {
            arrayList.add(new KHPD(kHActor.getActorId(), kHActor.getActorName(), C5964j.m2149i(C1541m.f7645e, Uri.parse(kHActor.getActorUrl()).getPath())));
        }
        return arrayList;
    }
}
