package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* loaded from: classes.dex */
public interface DecorToolbar {
    /* renamed from: a */
    ViewPropertyAnimatorCompat mo41623a(int i, long j);

    /* renamed from: a */
    void mo41624a(int i);

    /* renamed from: a */
    void mo41621a(Menu menu, MenuPresenter.Callback callback);

    /* renamed from: a */
    void mo41619a(MenuPresenter.Callback callback, MenuBuilder.Callback callback2);

    /* renamed from: a */
    void mo41618a(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: a */
    void mo41616a(boolean z);

    /* renamed from: a */
    boolean mo41625a();

    /* renamed from: b */
    void mo41614b(int i);

    /* renamed from: b */
    void mo41611b(boolean z);

    /* renamed from: b */
    boolean mo41615b();

    /* renamed from: c */
    Context mo41610c();

    /* renamed from: c */
    void mo41609c(int i);

    void collapseActionView();

    /* renamed from: d */
    boolean mo41607d();

    /* renamed from: e */
    boolean mo41604e();

    /* renamed from: f */
    void mo41603f();

    /* renamed from: g */
    boolean mo41602g();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo41601h();

    /* renamed from: i */
    Menu mo41600i();

    /* renamed from: j */
    int mo41599j();

    /* renamed from: k */
    ViewGroup mo41598k();

    /* renamed from: l */
    void mo41597l();

    /* renamed from: m */
    void mo41596m();

    /* renamed from: n */
    int mo41595n();

    /* renamed from: o */
    void mo41594o();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setVisibility(int i);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
