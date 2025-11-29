package tencent.p731wp;

import android.util.Log;
import com.qq.ssw.v2.api.model.BillingWayConfig;
import com.qq.ssw.v2.model.account.Account;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p149e2.StandardGifDecoder;
import tencent.p578rr.CompletableObserver;
import tencent.p640tr.Disposable;
import tencent.p703vs.C5964j;
import tencent.p703vs.Ref;
import tencent.p762xp.AccountRepo;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.wp.p */
/* loaded from: classes.dex */
public final class RechargeActivity implements CompletableObserver {

    /* renamed from: a */
    public final /* synthetic */ Ref<Disposable> f23912a;

    /* renamed from: b */
    public final /* synthetic */ BillingWayConfig f23913b;

    /* renamed from: c */
    public final /* synthetic */ String f23914c;
    public final /* synthetic */ com.qq.ssw.v2.recharge.RechargeActivity this$0;

    public RechargeActivity(Ref<Disposable> mVar, com.qq.ssw.v2.recharge.RechargeActivity rechargeActivity, BillingWayConfig billingWayConfig, String str) {
        this.f23912a = mVar;
        this.this$0 = rechargeActivity;
        this.f23913b = billingWayConfig;
        this.f23914c = str;
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        C5964j.m2153e(th, StandardGifDecoder.f8180u);
        if (th instanceof RechargeLoginFailedException) {
            Log.d(this.this$0.f3104o, "login with old account failed ,remove cache ,set no read account from old platform and redo make order");
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putBoolean("sp_need_read_account_from_old_platform", false);
            dVar.f6190b.apply();
            AccountRepo d = AccountRepo.m1210d();
            Objects.requireNonNull(d);
            d.m1211c(new Account("", "", ""));
            this.this$0.m11367G(this.f23913b, this.f23914c);
            return;
        }
        Log.d(this.this$0.f3104o, "login failed cuz network error. just show error info ");
        com.qq.ssw.v2.recharge.RechargeActivity.m11369E(this.this$0);
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        this.this$0.m11367G(this.f23913b, this.f23914c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: c */
    public void mo26c(Disposable bVar) {
        C5964j.m2153e(bVar, UMCommonContent.f4350am);
        this.f23912a.element = bVar;
        this.this$0.f3111v.mo1729c(bVar);
    }
}
