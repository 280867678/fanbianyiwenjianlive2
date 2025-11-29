package tencent.p614t1;

import android.view.View;
import tencent.p645u1.Closure;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.t1.c */
/* loaded from: classes.dex */
public final /* synthetic */ class View$OnClickListenerC5388c implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ Closure f20433a;

    /* renamed from: b */
    public final /* synthetic */ AwesomeOneBtnDialog f20434b;

    public /* synthetic */ View$OnClickListenerC5388c(Closure aVar, AwesomeOneBtnDialog hVar) {
        this.f20433a = aVar;
        this.f20434b = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Closure aVar = this.f20433a;
        AwesomeOneBtnDialog hVar = this.f20434b;
        C5964j.m2153e(hVar, "this$0");
        if (aVar != null) {
            aVar.mo1747a();
        }
        hVar.m3423c();
    }
}
