package tencent.p695vk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.vk.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C5909c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5909c f22670a = new C5909c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        int i = C5916k.f22677n0;
        C5964j.m2153e(reGouBaseResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) reGouBaseResponse.getData()) {
            if (((ReGouDSPVideo) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
