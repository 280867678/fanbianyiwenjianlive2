package e.t.a.h.f.k.y.d;

import android.view.View;
import com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup;

/* compiled from: OnQuickPopupClickListenerWrapper.java */
/* loaded from: classes2.dex */
public abstract class a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public QuickPopup f13819b;

    public abstract void a(QuickPopup quickPopup, View view);

    @Override // android.view.View.OnClickListener
    @Deprecated
    public void onClick(View view) {
        a(this.f13819b, view);
    }
}
