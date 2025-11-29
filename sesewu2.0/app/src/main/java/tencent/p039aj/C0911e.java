package tencent.p039aj;

import com.qq.ssw.v2.nidongde.migu.api.MiGuContentDetailWorker;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuResponse;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVideoDetail;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.aj.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C0911e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0911e f5534a = new C0911e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MiGuVideoDetail miGuVideoDetail;
        miGuVideoDetail = MiGuContentDetailWorker.m12637loadVideo$lambda0((MiGuResponse) obj);
        return miGuVideoDetail;
    }
}
