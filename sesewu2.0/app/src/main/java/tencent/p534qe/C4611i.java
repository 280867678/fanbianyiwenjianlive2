package tencent.p534qe;

import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJSearchResult;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.qe.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C4611i implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4611i f18138a = new C4611i();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<DXJSearchResult> list = (List) obj;
        int i = C4613l.f18140n0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (DXJSearchResult dXJSearchResult : list) {
            Y.add(new DXJVideo(dXJSearchResult.getId(), dXJSearchResult.getImgurl(), "", dXJSearchResult.getTitle()));
        }
        return Y;
    }
}
