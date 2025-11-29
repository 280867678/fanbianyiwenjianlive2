package tencent.p757xk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.xk.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C6802g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6802g f25503a = new C6802g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = ReGouVideoListFragment.f25505p0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((ReGouDSPVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
