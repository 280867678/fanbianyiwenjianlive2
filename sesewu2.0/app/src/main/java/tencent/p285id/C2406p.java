package tencent.p285id;

import com.qq.ssw.v2.api.model.ADResponse;
import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.main.MainActivityV2;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.id.p */
/* loaded from: classes.dex */
public final /* synthetic */ class C2406p implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2406p f10832a = new C2406p();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = MainActivityV2.f2680x;
        C5964j.m2153e(appApiResponse, "it");
        return (ADResponse) appApiResponse.getData();
    }
}
