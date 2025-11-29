package tencent.p569ri;

import com.qq.ssw.v2.nidongde.maomi.model.MMCollectionContentModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideo;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideoCollectionItem;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ri.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C5174e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5174e f19936a = new C5174e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MMResponse mMResponse = (MMResponse) obj;
        int i = MMCollectionContentFragment.f19943q0;
        C5964j.m2153e(mMResponse, "it");
        List<MMVideoCollectionItem> videos = ((MMCollectionContentModel) mMResponse.getData()).getVideos();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(videos, 10));
        for (MMVideoCollectionItem mMVideoCollectionItem : videos) {
            arrayList.add(new MMVideo(mMVideoCollectionItem.getId(), mMVideoCollectionItem.getVideo_id(), mMVideoCollectionItem.getImage(), mMVideoCollectionItem.getVideo_name(), mMVideoCollectionItem.getRate(), ""));
        }
        return arrayList;
    }
}
