package tencent.p109cq;

import android.widget.TextView;
import tencent.p316jd.C2651e0;
import tencent.p316jd.C2653f0;
import tencent.p316jd.C2683x;
import tencent.p578rr.CompletableObserver;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5389d;
import tencent.p614t1.View$OnClickListenerC5390e;
import tencent.p640tr.Disposable;
import tencent.p703vs.C5964j;

/* renamed from: tencent.cq.e */
/* loaded from: classes.dex */
public class VAppLaunchPresenter implements CompletableObserver {

    /* renamed from: a */
    public final /* synthetic */ VAppData f7042a;
    public final /* synthetic */ C1437g this$0;

    public VAppLaunchPresenter(C1437g gVar, VAppData dVar) {
        this.this$0 = gVar;
        this.f7042a = dVar;
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        C1437g gVar = this.this$0;
        VAppData dVar = this.f7042a;
        VAppLaunchUI hVar = gVar.f7044a;
        if (hVar != null) {
            C2683x xVar = (C2683x) hVar;
            AwesomeTwoBtnDialog jVar = new AwesomeTwoBtnDialog(xVar.m946M0());
            jVar.m3420f("下载提醒");
            jVar.m3421e("当前网络不是wifi环境，会产生流量\n确定要下载吗？ ");
            jVar.m3415i("好的");
            C2653f0 f0Var = new C2653f0(xVar, dVar);
            TextView textView = jVar.f20449f;
            C5964j.m2155c(textView);
            textView.setOnClickListener(new View$OnClickListenerC5389d(f0Var, jVar));
            jVar.m3416h("不了");
            C2651e0 e0Var = new C2651e0(xVar);
            TextView textView2 = jVar.f20450g;
            C5964j.m2155c(textView2);
            textView2.setOnClickListener(new View$OnClickListenerC5390e(e0Var, jVar));
            jVar.m3419g();
        }
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        this.this$0.m9329a(this.f7042a);
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: c */
    public void mo26c(Disposable bVar) {
    }
}
