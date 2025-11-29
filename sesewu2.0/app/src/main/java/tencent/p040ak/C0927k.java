package tencent.p040ak;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaHotWordsResponse;
import java.util.LinkedHashSet;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ak.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C0927k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0927k f5553a = new C0927k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        PaPa51Response paPa51Response = (PaPa51Response) obj;
        int i = C0930o.f5556n0;
        C5964j.m2153e(paPa51Response, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(((PaPaHotWordsResponse) paPa51Response.getData()).getRows());
        return linkedHashSet;
    }
}
