package tencent.p571rk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.rk.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5193f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5193f f19976a = new C5193f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = ReGouDSPVideoListFragment.f19981r0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((ReGouDSPVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
