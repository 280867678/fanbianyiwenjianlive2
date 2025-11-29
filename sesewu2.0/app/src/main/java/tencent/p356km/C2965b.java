package tencent.p356km;

import com.qq.ssw.v2.nidongde.tom.api.TomContentDetailWorker;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideo;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.km.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2965b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2965b f12917a = new C2965b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TomVideo tomVideo;
        tomVideo = TomContentDetailWorker.m12711loadVideo$lambda0((ZYDResponse) obj);
        return tomVideo;
    }
}
