package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p430d;

import android.view.View;
import com.slzhibo.library.p018ui.view.widget.pop.widget.QuickPopup;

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
