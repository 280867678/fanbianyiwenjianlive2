package tencent.p316jd;

import android.util.Log;
import tencent.p109cq.VAppData;
import tencent.p583s1.outline;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.n0 */
/* loaded from: classes.dex */
public class RunnableC2669n0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f11800a;
    public final /* synthetic */ C2683x this$0;

    public RunnableC2669n0(C2683x xVar, String str) {
        this.this$0 = xVar;
        this.f11800a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        VAppData a = this.this$0.f11831m0.m9330a(this.f11800a);
        if (a != null) {
            String str = C2683x.f11823x0;
            String str2 = C2683x.f11823x0;
            StringBuilder T = outline.m3646T("receive app changed ");
            T.append(a.toString());
            Log.d(str2, T.toString());
            return;
        }
        throw new IllegalArgumentException("changed app is not in heikeji list, ignore it ");
    }
}
