package tencent.p100ch;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ch.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C1371f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1371f f6846a = new C1371f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = C1378n.f6864t0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (C5964j.m2157a(((LaiLiaoVideo) obj2).is_ad(), "0")) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
