package tencent.p694vj;

import com.qq.ssw.v2.nidongde.papa51.api.PaPa51ContentDetailWorker;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideoDetail;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.vj.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C5897a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5897a f22655a = new C5897a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        PaPaVideoDetail paPaVideoDetail;
        paPaVideoDetail = PaPa51ContentDetailWorker.m12657loadVideo$lambda0((PaPa51Response) obj);
        return paPaVideoDetail;
    }
}
