package com.slzhibo.library.p018ui.view.widget.pop.widget;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.support.p001v4.app.Fragment;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BaseLazyPopupWindow;
import java.util.HashMap;
import java.util.Map;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.QuickPopupConfig;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p430d.OnQuickPopupClickListenerWrapper;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup */
/* loaded from: classes2.dex */
public class QuickPopup extends BaseLazyPopupWindow {

    /* renamed from: n */
    public QuickPopupConfig f9169n;

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2965a implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ Pair f9170b;

        public View$OnClickListenerC2965a(Pair pair) {
            this.f9170b = pair;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object obj = this.f9170b.first;
            if (obj != null) {
                if (obj instanceof OnQuickPopupClickListenerWrapper) {
                    ((OnQuickPopupClickListenerWrapper) obj).f20020b = QuickPopup.this;
                }
                ((View.OnClickListener) this.f9170b.first).onClick(view);
            }
            QuickPopup.this.m13596a();
        }
    }

    public QuickPopup(Fragment fragment, int i, int i2, QuickPopupConfig kVar) {
        super(fragment, i, i2);
        this.f9169n = kVar;
        if (this.f9169n == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }

    /* renamed from: a */
    public <C extends QuickPopupConfig> void m13475a(C c) {
        boolean z = false;
        if (c.m1741w() != null) {
            m13581a(c.m1741w());
        } else {
            m13575a((c.f19951g & 16384) != 0, c.m1745s());
        }
        m13539j((c.f19951g & 128) != 0);
        m13468s();
        m13536l(c.m1747q());
        m13535m(c.m1746r());
        m13551f(c.m1753k());
        m13548g(c.m1752l());
        m13553e((c.f19951g & 16) != 0);
        m13550f((c.f19951g & 1) != 0);
        m13547g((c.f19951g & 2) != 0);
        m13557d((c.f19951g & 4) != 0);
        m13528q(c.m1757g());
        m13567b((c.f19951g & 2048) != 0);
        m13565c(c.m1770a());
        m13562c((c.f19951g & 256) != 0);
        m13541i((c.f19951g & 8) != 0);
        if ((c.f19951g & 32) != 0) {
            z = true;
        }
        m13544h(z);
        m13532o(c.m1742v());
        m13534n(c.m1743u());
        m13568b(c.m1758f());
        m13590a(c.m1765b());
        m13570b(c.m1755i());
        m13538k(c.m1748p());
        m13542i(c.m1750n());
        m13540j(c.m1749o());
        m13545h(c.m1751m());
        m13580a(c.m1744t());
        m13583a(c.m1756h());
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: c */
    public void mo13474c(View view) {
        super.mo13474c(view);
        m13475a((QuickPopup) this.f9169n);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: j */
    public View mo13473j() {
        if (m13467t()) {
            return null;
        }
        return m13595a(this.f9169n.m1761c());
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: k */
    public Animation mo13472k() {
        if (m13467t()) {
            return null;
        }
        return this.f9169n.m1760d();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: l */
    public Animator mo13471l() {
        if (m13467t()) {
            return null;
        }
        return this.f9169n.m1759e();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: m */
    public Animation mo13470m() {
        if (m13467t()) {
            return null;
        }
        return this.f9169n.m1740x();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: n */
    public Animator mo13469n() {
        if (m13467t()) {
            return null;
        }
        return this.f9169n.m1739y();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    public void onDestroy() {
        QuickPopupConfig kVar = this.f9169n;
        if (kVar != null) {
            kVar.m1766a(true);
        }
        this.f9169n = null;
        super.onDestroy();
    }

    /* renamed from: s */
    public final void m13468s() {
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> j = this.f9169n.m1754j();
        if (!(j == null || j.isEmpty())) {
            for (Map.Entry<Integer, Pair<View.OnClickListener, Boolean>> entry : j.entrySet()) {
                int intValue = entry.getKey().intValue();
                Pair<View.OnClickListener, Boolean> value = entry.getValue();
                View b = m13573b(intValue);
                if (b != null) {
                    if (((Boolean) value.second).booleanValue()) {
                        b.setOnClickListener(new View$OnClickListenerC2965a(value));
                    } else {
                        b.setOnClickListener((View.OnClickListener) value.first);
                    }
                }
            }
        }
    }

    /* renamed from: t */
    public boolean m13467t() {
        QuickPopupConfig kVar = this.f9169n;
        return kVar == null || kVar.m1738z();
    }

    public QuickPopup(Dialog dialog, int i, int i2, QuickPopupConfig kVar) {
        super(dialog, i, i2);
        this.f9169n = kVar;
        if (this.f9169n == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }

    public QuickPopup(Context context, int i, int i2, QuickPopupConfig kVar) {
        super(context, i, i2);
        this.f9169n = kVar;
        if (this.f9169n == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }
}
