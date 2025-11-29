package tencent.p488p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.ScrollingTabContainerView;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuPresenter;
import tencent.p458o0.ViewPropertyAnimatorCompat;

/* renamed from: tencent.p.s */
/* loaded from: classes.dex */
public interface DecorToolbar {
    /* renamed from: a */
    void mo5107a(Menu menu, MenuPresenter.AbstractC3581a aVar);

    /* renamed from: b */
    boolean mo5106b();

    /* renamed from: c */
    Context mo5105c();

    void collapseActionView();

    /* renamed from: d */
    void mo5104d();

    /* renamed from: e */
    boolean mo5103e();

    /* renamed from: f */
    boolean mo5102f();

    /* renamed from: g */
    boolean mo5101g();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo5100h();

    /* renamed from: i */
    void mo5099i();

    /* renamed from: j */
    void mo5098j(MenuPresenter.AbstractC3581a aVar, MenuBuilder.AbstractC3572a aVar2);

    /* renamed from: k */
    void mo5097k(int i);

    /* renamed from: l */
    void mo5096l(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: m */
    ViewGroup mo5095m();

    /* renamed from: n */
    void mo5094n(boolean z);

    /* renamed from: o */
    boolean mo5093o();

    /* renamed from: p */
    void mo5092p(int i);

    /* renamed from: q */
    int mo5091q();

    /* renamed from: r */
    Menu mo5090r();

    /* renamed from: s */
    void mo5089s(int i);

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    /* renamed from: t */
    int mo5088t();

    /* renamed from: u */
    ViewPropertyAnimatorCompat mo5087u(int i, long j);

    /* renamed from: v */
    void mo5086v();

    /* renamed from: w */
    void mo5085w();

    /* renamed from: x */
    void mo5084x(boolean z);
}
