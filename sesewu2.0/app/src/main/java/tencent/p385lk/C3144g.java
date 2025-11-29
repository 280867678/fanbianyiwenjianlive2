package tencent.p385lk;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.lk.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C3144g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3144g f13468a = new C3144g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = C3151o.f13475n0;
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
