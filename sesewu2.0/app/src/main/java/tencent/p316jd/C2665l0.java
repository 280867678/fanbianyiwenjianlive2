package tencent.p316jd;

import android.content.Intent;
import android.net.Uri;
import tencent.p583s1.outline;
import tencent.p645u1.Closure;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.l0 */
/* loaded from: classes.dex */
public class C2665l0 implements Closure {
    public final /* synthetic */ C2683x this$0;

    public C2665l0(C2683x xVar) {
        this.this$0 = xVar;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        StringBuilder T = outline.m3646T("package:");
        T.append(this.this$0.m946M0().getPackageName());
        this.this$0.m950K0().startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse(T.toString())));
    }
}
