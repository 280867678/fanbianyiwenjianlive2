package tencent.p599sh;

import com.qq.ssw.v2.nidongde.lutube.api.model.LTCommonVideosResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sh.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C5321l implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5321l f20297a = new C5321l();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTResponse lTResponse = (LTResponse) obj;
        int i = LTCategoryDetailVideosFragment.f20324s0;
        C5964j.m2153e(lTResponse, "it");
        List<LTVideoModel> videos = ((LTCommonVideosResponse) lTResponse.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : videos) {
            if (((LTVideoModel) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
