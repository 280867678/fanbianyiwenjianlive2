package tencent.p196fh;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fh.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C1996e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1996e f9287a = new C1996e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = LaiLiaoDSPVideoListFragment.f9293r0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (C5964j.m2157a(((LaiLiaoVideo) obj2).is_ad(), "0")) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
