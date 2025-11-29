package tencent.p614t1;

import android.view.View;
import tencent.p645u1.Closure;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.t1.d */
/* loaded from: classes.dex */
public final /* synthetic */ class View$OnClickListenerC5389d implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ Closure f20435a;

    /* renamed from: b */
    public final /* synthetic */ AwesomeTwoBtnDialog f20436b;

    public /* synthetic */ View$OnClickListenerC5389d(Closure aVar, AwesomeTwoBtnDialog jVar) {
        this.f20435a = aVar;
        this.f20436b = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Closure aVar = this.f20435a;
        AwesomeTwoBtnDialog jVar = this.f20436b;
        C5964j.m2153e(jVar, "this$0");
        if (aVar != null) {
            aVar.mo1747a();
        }
        jVar.m3423c();
    }
}
