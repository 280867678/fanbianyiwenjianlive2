package tencent.p824zp;

import android.util.Log;
import java.io.IOException;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.C2793i0;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.zp.a */
/* loaded from: classes.dex */
public class SplashActivityV2 implements AbstractC2795j {
    public SplashActivityV2(com.qq.ssw.v2.splash.SplashActivityV2 splashActivityV2) {
    }

    @Override // tencent.p332jt.AbstractC2795j
    /* renamed from: c */
    public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
        try {
            int i = new JSONObject(i0Var.f12177g.m7634W()).getInt("data");
            String str = com.qq.ssw.v2.splash.SplashActivityV2.f3119w;
            String str2 = com.qq.ssw.v2.splash.SplashActivityV2.f3119w;
            Log.d(str2, "time is -> " + i);
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putInt("sp_not_show_ad_time_duration", i);
            dVar.f6190b.apply();
            i0Var.close();
        } catch (Exception unused) {
        }
    }

    @Override // tencent.p332jt.AbstractC2795j
    /* renamed from: d */
    public void mo35d(AbstractC2791i iVar, IOException iOException) {
    }
}
