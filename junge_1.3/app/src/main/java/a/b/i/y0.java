package a.b.i;

import a.b.h.i.a;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final a f504b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ z0 f505c;

    public y0(z0 z0Var) {
        this.f505c = z0Var;
        this.f504b = new a(z0Var.f510a.getContext(), 0, 16908332, 0, 0, z0Var.i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        z0 z0Var = this.f505c;
        Window.Callback callback = z0Var.l;
        if (callback != null && z0Var.m) {
            callback.onMenuItemSelected(0, this.f504b);
        }
    }
}
