package android.support.p036v7.widget;

import android.support.p036v7.view.menu.MenuPresenter;
import android.view.Menu;
import android.view.Window;

/* renamed from: android.support.v7.widget.ah */
/* loaded from: classes.dex */
public interface DecorContentParent {
    /* renamed from: a */
    void mo22327a(int i);

    /* renamed from: a */
    void mo22326a(Menu menu, MenuPresenter.AbstractC0614a aVar);

    /* renamed from: e */
    boolean mo22325e();

    /* renamed from: f */
    boolean mo22324f();

    /* renamed from: g */
    boolean mo22323g();

    /* renamed from: h */
    boolean mo22322h();

    /* renamed from: i */
    boolean mo22321i();

    /* renamed from: j */
    void mo22320j();

    /* renamed from: k */
    void mo22319k();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
