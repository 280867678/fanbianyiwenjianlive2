package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.C0126g;
import p006b.p028g.p038l.C1085a0;

/* renamed from: androidx.appcompat.widget.q */
/* loaded from: classes.dex */
public interface AbstractC0267q {
    /* renamed from: a */
    void mo25569a(Menu menu, AbstractC0141m.AbstractC0142a abstractC0142a);

    /* renamed from: b */
    boolean mo25568b();

    /* renamed from: c */
    void mo25567c();

    void collapseActionView();

    /* renamed from: d */
    boolean mo25566d();

    /* renamed from: e */
    Context mo25565e();

    /* renamed from: f */
    boolean mo25564f();

    /* renamed from: g */
    boolean mo25563g();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo25562h();

    /* renamed from: i */
    void mo25561i();

    /* renamed from: j */
    void mo25560j(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: k */
    boolean mo25559k();

    /* renamed from: l */
    void mo25558l(int i);

    /* renamed from: m */
    Menu mo25557m();

    /* renamed from: n */
    void mo25556n(int i);

    /* renamed from: o */
    int mo25555o();

    /* renamed from: p */
    C1085a0 mo25554p(int i, long j);

    /* renamed from: q */
    void mo25553q(AbstractC0141m.AbstractC0142a abstractC0142a, C0126g.AbstractC0127a abstractC0127a);

    /* renamed from: r */
    void mo25552r(int i);

    /* renamed from: s */
    ViewGroup mo25551s();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    /* renamed from: t */
    void mo25550t(boolean z);

    /* renamed from: u */
    int mo25549u();

    /* renamed from: v */
    void mo25548v();

    /* renamed from: w */
    void mo25547w();

    /* renamed from: x */
    void mo25546x(boolean z);
}
