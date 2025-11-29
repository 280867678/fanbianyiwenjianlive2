package tencent.p076bp;

import com.qq.ssw.v2.nidongde.yaojing.api.response.YJCategoryVideoResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bp.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1150d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1150d f6176a = new C1150d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YJResponse yJResponse = (YJResponse) obj;
        int i = YJVideoFragment.f6179r0;
        C5964j.m2153e(yJResponse, "it");
        return ((YJCategoryVideoResponse) yJResponse.getExt()).getVodList();
    }
}
