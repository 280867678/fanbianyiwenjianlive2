package tencent.p452np;

import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.np.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C3552d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3552d f15006a = new C3552d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = YouShouVideosFragment.f15012o0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((YouShouVideo) obj2).isNotAd()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
