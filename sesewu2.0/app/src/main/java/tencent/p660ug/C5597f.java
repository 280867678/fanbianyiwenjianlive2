package tencent.p660ug;

import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouSearchItem;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouSearchResponse;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ug.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5597f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5597f f21387a = new C5597f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KuaiGouSearchResponse kuaiGouSearchResponse = (KuaiGouSearchResponse) obj;
        int i = C5601k.f21391n0;
        C5964j.m2153e(kuaiGouSearchResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (KuaiGouSearchItem kuaiGouSearchItem : kuaiGouSearchResponse.getData()) {
            arrayList.add(new KuaiGouVideo(kuaiGouSearchItem.getName(), kuaiGouSearchItem.getPic(), kuaiGouSearchItem.getVideo_url()));
        }
        return arrayList;
    }
}
