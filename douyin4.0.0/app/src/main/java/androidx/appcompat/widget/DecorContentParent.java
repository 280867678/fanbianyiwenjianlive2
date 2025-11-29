package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuPresenter;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.n */
/* loaded from: classes.dex */
public interface DecorContentParent {
    /* renamed from: a */
    void mo42504a(int i);

    /* renamed from: a */
    void mo42503a(SparseArray<Parcelable> sparseArray);

    /* renamed from: a */
    void mo42502a(Menu menu, MenuPresenter.AbstractC0163a aVar);

    /* renamed from: b */
    void mo42501b(SparseArray<Parcelable> sparseArray);

    /* renamed from: f */
    boolean mo42500f();

    /* renamed from: g */
    boolean mo42499g();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo42498h();

    /* renamed from: i */
    boolean mo42497i();

    /* renamed from: j */
    boolean mo42496j();

    /* renamed from: k */
    boolean mo42495k();

    /* renamed from: l */
    boolean mo42494l();

    /* renamed from: m */
    void mo42493m();

    /* renamed from: n */
    void mo42492n();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setLogo(int i);

    void setUiOptions(int i);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
