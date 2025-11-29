package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.C0116g;
import p006b.p028g.p038l.C1067a0;

/* renamed from: androidx.appcompat.widget.q */
/* loaded from: classes.dex */
public interface AbstractC0256q {
    /* renamed from: a */
    void mo1727a(Menu menu, AbstractC0131m.AbstractC0132a abstractC0132a);

    /* renamed from: b */
    boolean mo1728b();

    /* renamed from: c */
    void mo1729c();

    void collapseActionView();

    /* renamed from: d */
    boolean mo1731d();

    /* renamed from: e */
    Context mo1732e();

    /* renamed from: f */
    boolean mo1733f();

    /* renamed from: g */
    boolean mo1734g();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo1736h();

    /* renamed from: i */
    void mo1737i();

    /* renamed from: j */
    void mo1738j(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: k */
    boolean mo1739k();

    /* renamed from: l */
    void mo1740l(int i);

    /* renamed from: m */
    Menu mo1741m();

    /* renamed from: n */
    void mo1742n(int i);

    /* renamed from: o */
    int mo1743o();

    /* renamed from: p */
    C1067a0 mo1744p(int i, long j);

    /* renamed from: q */
    void mo1745q(AbstractC0131m.AbstractC0132a abstractC0132a, C0116g.AbstractC0117a abstractC0117a);

    /* renamed from: r */
    void mo1746r(int i);

    /* renamed from: s */
    ViewGroup mo1747s();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    /* renamed from: t */
    void mo1752t(boolean z);

    /* renamed from: u */
    int mo1753u();

    /* renamed from: v */
    void mo1754v();

    /* renamed from: w */
    void mo1755w();

    /* renamed from: x */
    void mo1756x(boolean z);
}
