package androidx.appcompat.widget;

import android.view.Menu;
import android.view.Window;
import androidx.appcompat.view.menu.MenuPresenter;

/* loaded from: classes.dex */
public interface DecorContentParent {
    /* renamed from: a */
    void mo41928a(int i);

    /* renamed from: a */
    void mo41927a(Menu menu, MenuPresenter.Callback callback);

    /* renamed from: a */
    boolean mo41929a();

    /* renamed from: b */
    boolean mo41926b();

    /* renamed from: d */
    boolean mo41925d();

    /* renamed from: e */
    boolean mo41924e();

    /* renamed from: f */
    void mo41923f();

    /* renamed from: g */
    boolean mo41922g();

    /* renamed from: h */
    void mo41921h();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
