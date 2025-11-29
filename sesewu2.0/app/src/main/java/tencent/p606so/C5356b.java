package tencent.p606so;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.so.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C5356b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5356b f20361a = new C5356b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        int i = XiongMaoVideoListFragment.f20373r0;
        C5964j.m2153e(xiongMaoResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) xiongMaoResponse.getData()) {
            if (((XiongMaoVideo) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
