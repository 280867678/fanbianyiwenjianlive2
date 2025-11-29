package tencent.p316jd;

import android.content.Intent;
import tencent.p562rb.OkHttpUtils;
import tencent.p645u1.Closure;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.i0 */
/* loaded from: classes.dex */
public class C2659i0 implements Closure {

    /* renamed from: a */
    public final /* synthetic */ String f11790a;
    public final /* synthetic */ C2683x this$0;

    public C2659i0(C2683x xVar, String str) {
        this.this$0 = xVar;
        this.f11790a = str;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        C2683x xVar = this.this$0;
        String str = this.f11790a;
        String str2 = C2683x.f11823x0;
        Intent y = OkHttpUtils.m3770y(xVar.m950K0(), str);
        if (y == null) {
            AnimatorSetCompat.m2317s0("安装失败");
        } else {
            xVar.m926W0(y);
        }
    }
}
