package cd;

import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.util.SparseArray;
import android.view.Menu;
import android.view.Window;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̖̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public interface AbstractC22697 {
    CharSequence getTitle();

    boolean hideOverflowMenu();

    boolean isOverflowMenuShowing();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setLogo(int i);

    void setUiOptions(int i);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    boolean showOverflowMenu();

    /* renamed from: ̖ */
    void m69177(SparseArray<Parcelable> sparseArray);

    /* renamed from: ̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    void m73077();

    /* renamed from: ̗ */
    void m69176(SparseArray<Parcelable> sparseArray);

    /* renamed from: ̗ */
    void m69175(Menu menu, AbstractC22756 r2);

    /* renamed from: ̗̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    void m73078();

    /* renamed from: ̗̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    boolean m73079();

    /* renamed from: ̗̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    boolean m73080();

    /* renamed from: ̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    boolean m73081();

    /* renamed from: ̙̖̙̖  reason: not valid java name and contains not printable characters */
    void m73082(int i);

    /* renamed from: ̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    boolean m73083();
}
