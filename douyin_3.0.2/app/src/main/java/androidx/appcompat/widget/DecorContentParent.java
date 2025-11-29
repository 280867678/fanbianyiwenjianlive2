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
    void mo37584a(int i);

    /* renamed from: a */
    void mo37583a(SparseArray<Parcelable> sparseArray);

    /* renamed from: a */
    void mo37582a(Menu menu, MenuPresenter.AbstractC0159a aVar);

    /* renamed from: b */
    void mo37581b(SparseArray<Parcelable> sparseArray);

    /* renamed from: f */
    boolean mo37580f();

    /* renamed from: g */
    boolean mo37579g();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo37578h();

    /* renamed from: i */
    boolean mo37577i();

    /* renamed from: j */
    boolean mo37576j();

    /* renamed from: k */
    boolean mo37575k();

    /* renamed from: l */
    boolean mo37574l();

    /* renamed from: m */
    void mo37573m();

    /* renamed from: n */
    void mo37572n();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setLogo(int i);

    void setUiOptions(int i);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
