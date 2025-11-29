package tencent.p754xh;

import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoListModel;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xh.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C6776a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6776a f25439a = new C6776a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTResponse lTResponse = (LTResponse) obj;
        int i = LTVideosFragment.f25450q0;
        C5964j.m2153e(lTResponse, "it");
        List<LTVideoModel> videos = ((LTVideoListModel) lTResponse.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : videos) {
            if (((LTVideoModel) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
