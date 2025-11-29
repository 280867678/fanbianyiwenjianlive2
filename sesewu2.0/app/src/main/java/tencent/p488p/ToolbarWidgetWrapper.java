package tencent.p488p;

import android.view.View;
import android.view.Window;
import tencent.p457o.ActionMenuItem;

/* renamed from: tencent.p.l0 */
/* loaded from: classes.dex */
public class ToolbarWidgetWrapper implements View.OnClickListener {

    /* renamed from: a */
    public final ActionMenuItem f16739a;
    public final /* synthetic */ C4239m0 this$0;

    public ToolbarWidgetWrapper(C4239m0 m0Var) {
        this.this$0 = m0Var;
        this.f16739a = new ActionMenuItem(m0Var.f16741a.getContext(), 0, 16908332, 0, m0Var.f16749i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C4239m0 m0Var = this.this$0;
        Window.Callback callback = m0Var.f16752l;
        if (callback != null && m0Var.f16753m) {
            callback.onMenuItemSelected(0, this.f16739a);
        }
    }
}
