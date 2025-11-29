package tencent.p824zp;

import android.util.Log;
import com.qq.ssw.v2.splash.SplashActivityV2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p686vb.GsonUtil;
import tencent.p762xp.SPRepo;

/* compiled from: SplashActivityV2.java */
/* renamed from: tencent.zp.d */
/* loaded from: classes.dex */
public class RunnableC7287d implements Runnable {
    public final /* synthetic */ SplashActivityV2 this$0;

    public RunnableC7287d(SplashActivityV2 splashActivityV2) {
        this.this$0 = splashActivityV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            SPRepo e = SPRepo.m1193e();
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            List<String> list = (List) GsonUtil.m2231a(dVar.f6189a.getString("sp_key_domain_list", GsonUtil.m2229c(e.f25593a)), new ArrayList().getClass());
            Collections.shuffle(list);
            for (String str : list) {
                String str2 = SplashActivityV2.f3119w;
                String str3 = SplashActivityV2.f3119w;
                Log.d(str3, "start check " + str);
                boolean A = SplashActivityV2.m11360A(this.this$0, str);
                Log.d(str3, "end check " + str + " connective " + A);
                if (A) {
                    Log.d(str3, "final use host " + str);
                    Objects.requireNonNull(SPRepo.m1193e());
                    SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                    dVar2.f6190b.putString("sp_key_available_domain", str);
                    dVar2.f6190b.commit();
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }
}
