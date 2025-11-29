package tencent.p568rh;

import com.qq.ssw.v2.nidongde.lutube.api.model.LTAvActorVideosResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.rh.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C5168e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5168e f19922a = new C5168e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTResponse lTResponse = (LTResponse) obj;
        int i = LTAVActorVideosFragment.f19924q0;
        C5964j.m2153e(lTResponse, "it");
        List<LTVideoModel> videos = ((LTAvActorVideosResponse) lTResponse.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : videos) {
            if (((LTVideoModel) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
