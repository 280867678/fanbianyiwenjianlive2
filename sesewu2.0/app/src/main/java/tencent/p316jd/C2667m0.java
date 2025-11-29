package tencent.p316jd;

import android.content.Intent;
import android.util.Log;
import tencent.p578rr.CompletableObserver;
import tencent.p605sn.XJUtil;
import tencent.p640tr.Disposable;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.m0 */
/* loaded from: classes.dex */
public class C2667m0 implements CompletableObserver {

    /* renamed from: a */
    public final /* synthetic */ String f11797a;

    /* renamed from: b */
    public final /* synthetic */ String f11798b;
    public final /* synthetic */ C2683x this$0;

    public C2667m0(C2683x xVar, String str, String str2) {
        this.this$0 = xVar;
        this.f11797a = str;
        this.f11798b = str2;
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        String str = C2683x.f11823x0;
        Log.d(C2683x.f11823x0, "CompletableObserver onError");
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        String str = C2683x.f11823x0;
        Log.d(C2683x.f11823x0, "CompletableObserver onComplete");
        if (!this.f11797a.isEmpty() && (this.f11797a.equals("android.intent.action.PACKAGE_ADDED") || this.f11797a.equals("android.intent.action.PACKAGE_REPLACED"))) {
            Intent s = XJUtil.m3459s(this.f11798b);
            if (s != null) {
                this.this$0.m950K0().startActivity(s);
            } else {
                AnimatorSetCompat.m2317s0("打开失败,请联系客服");
            }
        }
        this.this$0.m7711i1();
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: c */
    public void mo26c(Disposable bVar) {
        String str = C2683x.f11823x0;
        Log.d(C2683x.f11823x0, "CompletableObserver onSubscribe");
    }
}
