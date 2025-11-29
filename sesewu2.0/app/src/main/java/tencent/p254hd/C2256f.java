package tencent.p254hd;

import com.qq.ssw.v2.api.model.AppApiResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.hd.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C2256f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2256f f10231a = new C2256f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = LiuYanFragment.f10242j0;
        C5964j.m2153e(appApiResponse, "it");
        return (List) appApiResponse.getData();
    }
}
