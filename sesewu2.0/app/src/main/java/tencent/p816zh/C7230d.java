package tencent.p816zh;

import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import java.util.ArrayList;
import tencent.p049at.C0969e;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.zh.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C7230d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7230d f27494a = new C7230d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MDResponse mDResponse = (MDResponse) obj;
        int i = MDCollectionContentFragment.f27498q0;
        C5964j.m2153e(mDResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) mDResponse.getData()) {
            MDVideo mDVideo = (MDVideo) obj2;
            boolean z = false;
            if (!C0969e.m9850b(mDVideo.getVod_name(), "更多", false, 2) || !C0969e.m9850b(mDVideo.getVod_name(), "精彩", false, 2) || !C0969e.m9850b(mDVideo.getVod_name(), "网址", false, 2)) {
                z = true;
            }
            if (z) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
