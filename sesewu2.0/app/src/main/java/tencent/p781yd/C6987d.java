package tencent.p781yd;

import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideoListResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.yd.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C6987d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6987d f26467a = new C6987d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        BLResponse bLResponse = (BLResponse) obj;
        int i = BLCategoryVideosFragment.f26476p0;
        C5964j.m2153e(bLResponse, "it");
        return ((BLVideoListResponse) bLResponse.getResult()).getData();
    }
}
