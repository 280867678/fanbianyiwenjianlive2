package tencent.p134dj;

import com.qq.ssw.v2.nidongde.migu.api.model.MiGuResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dj.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1610c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1610c f7955a = new C1610c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MiGuResponse miGuResponse = (MiGuResponse) obj;
        int i = C1618l.f7963n0;
        C5964j.m2153e(miGuResponse, "it");
        return (List) miGuResponse.getData().getInfo();
    }
}
