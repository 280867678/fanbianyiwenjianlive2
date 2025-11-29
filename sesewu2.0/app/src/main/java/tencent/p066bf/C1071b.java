package tencent.p066bf;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.bf.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1071b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1071b f6037a = new C1071b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = FGVideosListFragment.f6053p0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            boolean z = true;
            if (((FGVideo) obj2).getIsfree() != 1) {
                z = false;
            }
            if (z) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
