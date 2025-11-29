package tencent.p350kg;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTabResponse;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1543n;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* compiled from: lambda */
/* renamed from: tencent.kg.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2912b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2912b f12829a = new C2912b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = KSLaunchFragment.f12842h0;
        C5964j.m2153e(kSResponse, "it");
        SPRepo e = SPRepo.m1193e();
        String str = C1543n.f7652b;
        Objects.requireNonNull(e);
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putString("sp_ks_device_id", str);
        dVar.f6190b.apply();
        return ((KSTabResponse) kSResponse.getData()).getTab();
    }
}
