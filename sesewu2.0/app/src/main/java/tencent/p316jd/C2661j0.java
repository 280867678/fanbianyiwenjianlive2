package tencent.p316jd;

import android.content.Intent;
import android.net.Uri;
import tencent.p109cq.VAppData;
import tencent.p645u1.Closure;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.j0 */
/* loaded from: classes.dex */
public class C2661j0 implements Closure {

    /* renamed from: a */
    public final /* synthetic */ VAppData f11792a;
    public final /* synthetic */ C2683x this$0;

    public C2661j0(C2683x xVar, VAppData dVar) {
        this.this$0 = xVar;
        this.f11792a = dVar;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        this.this$0.m926W0(new Intent("android.intent.action.DELETE", Uri.fromParts("package", this.f11792a.appPkg, null)));
    }
}
