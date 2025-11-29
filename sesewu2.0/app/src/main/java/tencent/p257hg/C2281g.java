package tencent.p257hg;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import java.util.ArrayList;
import java.util.List;

import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.hg.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C2281g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2281g f10277a = new C2281g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        KSDSPVideoFragment.C2292a aVar = KSDSPVideoFragment.f10300t0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((KSVideo) obj2).is_ad() == 0) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
