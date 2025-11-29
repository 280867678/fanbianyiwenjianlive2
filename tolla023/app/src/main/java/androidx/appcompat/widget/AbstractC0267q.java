package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.C0126g;
import p006b.p028g.p038l.C1093a0;

/* renamed from: androidx.appcompat.widget.q */
/* loaded from: classes.dex */
public interface AbstractC0267q {
    /* renamed from: a */
    void mo26604a(Menu menu, AbstractC0141m.AbstractC0142a abstractC0142a);

    /* renamed from: b */
    boolean mo26603b();

    /* renamed from: c */
    void mo26602c();

    void collapseActionView();

    /* renamed from: d */
    boolean mo26601d();

    /* renamed from: e */
    Context mo26600e();

    /* renamed from: f */
    boolean mo26599f();

    /* renamed from: g */
    boolean mo26598g();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo26597h();

    /* renamed from: i */
    void mo26596i();

    /* renamed from: j */
    void mo26595j(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: k */
    boolean mo26594k();

    /* renamed from: l */
    void mo26593l(int i);

    /* renamed from: m */
    Menu mo26592m();

    /* renamed from: n */
    void mo26591n(int i);

    /* renamed from: o */
    int mo26590o();

    /* renamed from: p */
    C1093a0 mo26589p(int i, long j);

    /* renamed from: q */
    void mo26588q(AbstractC0141m.AbstractC0142a abstractC0142a, C0126g.AbstractC0127a abstractC0127a);

    /* renamed from: r */
    void mo26587r(int i);

    /* renamed from: s */
    ViewGroup mo26586s();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    /* renamed from: t */
    void mo26585t(boolean z);

    /* renamed from: u */
    int mo26584u();

    /* renamed from: v */
    void mo26583v();

    /* renamed from: w */
    void mo26582w();

    /* renamed from: x */
    void mo26581x(boolean z);
}
