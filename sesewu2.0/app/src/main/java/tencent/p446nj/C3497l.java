package tencent.p446nj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.nj.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C3497l implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3497l f14900a = new C3497l();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = NingMengVideosListFragment.f14908p0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((NingMengVideo) obj2).getId() != null) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
