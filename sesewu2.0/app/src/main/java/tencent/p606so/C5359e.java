package tencent.p606so;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.so.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C5359e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5359e f20364a = new C5359e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = XiongMaoVideoListFragment.f20373r0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((XiongMaoVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
