package tencent.p192fd;

import com.qq.ssw.v2.api.model.AppApiResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fd.v */
/* loaded from: classes.dex */
public final /* synthetic */ class C1977v implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1977v f9253a = new C1977v();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = InviteUserListFragment.f9234m0;
        C5964j.m2153e(appApiResponse, "it");
        return (List) appApiResponse.getData();
    }
}
