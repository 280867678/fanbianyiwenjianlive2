package tencent.p388ln;

import com.qq.ssw.v2.nidongde.xiangjiao.api.XJContentDetailWorker;
import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoUrlResponse;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.ln.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C3168f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3168f f13508a = new C3168f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XJVideoUrlResponse xJVideoUrlResponse;
        xJVideoUrlResponse = XJContentDetailWorker.m12731loadVideo$lambda0((XJResponse) obj);
        return xJVideoUrlResponse;
    }
}
