package cd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.support.p019v4.view.ViewPropertyAnimatorCompat;
import android.support.p022v7.widget.ScrollingTabContainerView;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̖̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public interface AbstractC22696 {
    void collapseActionView();

    void dismissPopupMenus();

    Context getContext();

    View getCustomView();

    int getDisplayOptions();

    int getHeight();

    Menu getMenu();

    int getNavigationMode();

    CharSequence getSubtitle();

    CharSequence getTitle();

    int getVisibility();

    boolean hasExpandedActionView();

    boolean hideOverflowMenu();

    boolean isOverflowMenuShowing();

    void restoreHierarchyState(SparseArray<Parcelable> sparseArray);

    void saveHierarchyState(SparseArray<Parcelable> sparseArray);

    void setBackgroundDrawable(Drawable drawable);

    void setCollapsible(boolean z);

    void setCustomView(View view);

    void setDisplayOptions(int i);

    void setHomeButtonEnabled(boolean z);

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setLogo(int i);

    void setLogo(Drawable drawable);

    void setNavigationContentDescription(int i);

    void setNavigationContentDescription(CharSequence charSequence);

    void setNavigationIcon(int i);

    void setNavigationIcon(Drawable drawable);

    void setNavigationMode(int i);

    void setSubtitle(CharSequence charSequence);

    void setTitle(CharSequence charSequence);

    void setVisibility(int i);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    boolean showOverflowMenu();

    /* renamed from: ̖̙̖̗̗ */
    boolean mo72939();

    /* renamed from: ̖̙̗̗ */
    void mo72940(int i);

    /* renamed from: ̗ */
    ViewPropertyAnimatorCompat mo69182(int i, long j);

    /* renamed from: ̗ */
    void mo69181(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: ̗ */
    void mo69180(Menu menu, AbstractC22756 r2);

    /* renamed from: ̗ */
    void mo69179(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener);

    /* renamed from: ̗ */
    void mo69178(AbstractC22756 r1, AbstractC22814 r2);

    /* renamed from: ̗̖̖̖̗̖ */
    void mo72941();

    /* renamed from: ̗̖̖̗̖̖ */
    int mo72942();

    /* renamed from: ̗̖̖̙̗̗ */
    void mo72943();

    /* renamed from: ̗̖̖̙̗̙ */
    boolean mo72944();

    /* renamed from: ̗̖̙̗̖̖ */
    void mo72945();

    /* renamed from: ̗̙̖̗̗̗ */
    int mo72946();

    /* renamed from: ̗̙̖̙̗̗ */
    boolean mo72947();

    /* renamed from: ̗̙̗ */
    void mo72948(Drawable drawable);

    /* renamed from: ̗̙̙̙̖̖ */
    ViewGroup mo72949();

    /* renamed from: ̙̖̖̖̖ */
    boolean mo72950();

    /* renamed from: ̙̖̗̖̖ */
    boolean mo72951();

    /* renamed from: ̙̗̖̖ */
    void mo72952(int i);

    /* renamed from: ̙̗̗̙ */
    void mo72953(int i);

    /* renamed from: ̙̙̗̙̗ */
    boolean mo72954();
}
