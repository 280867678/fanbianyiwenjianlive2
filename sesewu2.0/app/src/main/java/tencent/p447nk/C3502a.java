package tencent.p447nk;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nk.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C3502a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3502a f14914a = new C3502a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = QiYouVideosFragment.f14923q0;
        C5964j.m2153e(kSResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) kSResponse.getData()) {
            if (((QiYouVideo) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
