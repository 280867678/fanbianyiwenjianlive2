package tencent.p784yg;

import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoActorsResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.yg.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C7004c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7004c f26502a = new C7004c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KuaiGouZhiBoActorsResponse kuaiGouZhiBoActorsResponse = (KuaiGouZhiBoActorsResponse) obj;
        KuaiGouZhiBoVideoFragment.C7008a aVar = KuaiGouZhiBoVideoFragment.f26518s0;
        C5964j.m2153e(kuaiGouZhiBoActorsResponse, "it");
        if (kuaiGouZhiBoActorsResponse.getData().size() > 3) {
            return kuaiGouZhiBoActorsResponse.getData().subList(3, kuaiGouZhiBoActorsResponse.getData().size());
        }
        return kuaiGouZhiBoActorsResponse.getData();
    }
}
