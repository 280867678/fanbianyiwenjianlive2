package p067e.slzhibo.library.ui.view.widget.pop.widget;

import android.view.View;
import com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup;

/* renamed from: e.t.a.h.f.k.y.d.a */
/* loaded from: classes2.dex */
public abstract class OnQuickPopupClickListenerWrapper implements View.OnClickListener {

    /* renamed from: b */
    public QuickPopup f20020b;

    /* renamed from: a */
    public abstract void m1641a(QuickPopup quickPopup, View view);

    @Override // android.view.View.OnClickListener
    @Deprecated
    public void onClick(View view) {
        m1641a(this.f20020b, view);
    }
}
