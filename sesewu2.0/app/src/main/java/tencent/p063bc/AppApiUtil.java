package tencent.p063bc;

import com.qq.ssw.v2.api.model.AppApiResponse;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.bc.e */
/* loaded from: classes.dex */
public final class AppApiUtil<T> implements AbstractC5960c {

    /* renamed from: a */
    public static final AppApiUtil<T> f6009a = new AppApiUtil<>();

    @Override // tencent.p702vr.AbstractC5960c
    public void accept(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        Objects.requireNonNull(SPRepo.m1193e());
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putBoolean("sp_upload_video_status", true);
        dVar.f6190b.apply();
    }
}
