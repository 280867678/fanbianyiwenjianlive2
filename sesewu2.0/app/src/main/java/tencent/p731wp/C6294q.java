package tencent.p731wp;

import com.qq.ssw.v2.api.model.BillingWayConfig;
import com.qq.ssw.v2.recharge.RechargeActivity;
import com.umeng.commonsdk.proguard.UMCommonContent;
import tencent.p149e2.StandardGifDecoder;
import tencent.p578rr.CompletableObserver;
import tencent.p640tr.Disposable;
import tencent.p703vs.C5964j;
import tencent.p703vs.Ref;

/* compiled from: RechargeActivity.kt */
/* renamed from: tencent.wp.q */
/* loaded from: classes.dex */
public final class C6294q implements CompletableObserver {

    /* renamed from: a */
    public final /* synthetic */ Ref<Disposable> f23915a;

    /* renamed from: b */
    public final /* synthetic */ BillingWayConfig f23916b;

    /* renamed from: c */
    public final /* synthetic */ String f23917c;
    public final /* synthetic */ RechargeActivity this$0;

    public C6294q(Ref<Disposable> mVar, RechargeActivity rechargeActivity, BillingWayConfig billingWayConfig, String str) {
        this.f23915a = mVar;
        this.this$0 = rechargeActivity;
        this.f23916b = billingWayConfig;
        this.f23917c = str;
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        C5964j.m2153e(th, StandardGifDecoder.f8180u);
        RechargeActivity.m11369E(this.this$0);
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        this.this$0.m11367G(this.f23916b, this.f23917c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: c */
    public void mo26c(Disposable bVar) {
        C5964j.m2153e(bVar, UMCommonContent.f4350am);
        this.f23915a.element = bVar;
        this.this$0.f3111v.mo1729c(bVar);
    }
}
