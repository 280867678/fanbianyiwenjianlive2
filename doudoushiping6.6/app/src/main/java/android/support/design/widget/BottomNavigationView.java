package android.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0248v;
import android.support.design.C0318R;
import android.support.design.internal.BottomNavigationMenu;
import android.support.design.internal.BottomNavigationMenuView;
import android.support.design.internal.BottomNavigationPresenter;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.AbsSavedState;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.appcompat.C0865R;
import android.support.p022v7.content.res.AppCompatResources;
import android.support.p022v7.view.SupportMenuInflater;
import android.support.p022v7.view.menu.MenuBuilder;
import android.support.p022v7.widget.TintTypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: a */
    private static final int[] f1148a = {16842912};

    /* renamed from: b */
    private static final int[] f1149b = {-16842910};

    /* renamed from: c */
    private static final int f1150c = 1;

    /* renamed from: d */
    private final MenuBuilder f1151d;

    /* renamed from: e */
    private final BottomNavigationMenuView f1152e;

    /* renamed from: f */
    private final BottomNavigationPresenter f1153f;

    /* renamed from: g */
    private MenuInflater f1154g;

    /* renamed from: h */
    private AbstractC0371b f1155h;

    /* renamed from: i */
    private AbstractC0370a f1156i;

    /* renamed from: android.support.design.widget.BottomNavigationView$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0370a {
        /* renamed from: a */
        void m71549a(@AbstractC0208af MenuItem menuItem);
    }

    /* renamed from: android.support.design.widget.BottomNavigationView$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0371b {
        /* renamed from: a */
        boolean mo26101a(@AbstractC0208af MenuItem menuItem);
    }

    public int getMaxItemCount() {
        return 5;
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1153f = new BottomNavigationPresenter();
        C0451l.m71142a(context);
        this.f1151d = new BottomNavigationMenu(context);
        this.f1152e = new BottomNavigationMenuView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.f1152e.setLayoutParams(layoutParams);
        this.f1153f.m71673a(this.f1152e);
        this.f1153f.m71674a(1);
        this.f1152e.setPresenter(this.f1153f);
        this.f1151d.addMenuPresenter(this.f1153f);
        this.f1153f.initForMenu(getContext(), this.f1151d);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0318R.styleable.BottomNavigationView, i, C0318R.style.Widget_Design_BottomNavigationView);
        if (obtainStyledAttributes.hasValue(C0318R.styleable.BottomNavigationView_itemIconTint)) {
            this.f1152e.setIconTintList(obtainStyledAttributes.getColorStateList(C0318R.styleable.BottomNavigationView_itemIconTint));
        } else {
            this.f1152e.setIconTintList(m71555b(16842808));
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.BottomNavigationView_itemTextColor)) {
            this.f1152e.setItemTextColor(obtainStyledAttributes.getColorStateList(C0318R.styleable.BottomNavigationView_itemTextColor));
        } else {
            this.f1152e.setItemTextColor(m71555b(16842808));
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.BottomNavigationView_elevation)) {
            ViewCompat.setElevation(this, obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.BottomNavigationView_elevation, 0));
        }
        this.f1152e.setItemBackgroundRes(obtainStyledAttributes.getResourceId(C0318R.styleable.BottomNavigationView_itemBackground, 0));
        if (obtainStyledAttributes.hasValue(C0318R.styleable.BottomNavigationView_menu)) {
            m71558a(obtainStyledAttributes.getResourceId(C0318R.styleable.BottomNavigationView_menu, 0));
        }
        obtainStyledAttributes.recycle();
        addView(this.f1152e, layoutParams);
        if (Build.VERSION.SDK_INT < 21) {
            m71557a(context);
        }
        this.f1151d.setCallback(new MenuBuilder.Callback() { // from class: android.support.design.widget.BottomNavigationView.1
            @Override // android.support.p022v7.view.menu.MenuBuilder.Callback
            public void onMenuModeChange(MenuBuilder menuBuilder) {
            }

            @Override // android.support.p022v7.view.menu.MenuBuilder.Callback
            public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
                if (BottomNavigationView.this.f1156i == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                    return BottomNavigationView.this.f1155h != null && !BottomNavigationView.this.f1155h.mo26101a(menuItem);
                }
                BottomNavigationView.this.f1156i.m71549a(menuItem);
                return true;
            }
        });
    }

    public void setOnNavigationItemSelectedListener(@AbstractC0209ag AbstractC0371b bVar) {
        this.f1155h = bVar;
    }

    public void setOnNavigationItemReselectedListener(@AbstractC0209ag AbstractC0370a aVar) {
        this.f1156i = aVar;
    }

    @AbstractC0208af
    public Menu getMenu() {
        return this.f1151d;
    }

    /* renamed from: a */
    public void m71558a(int i) {
        this.f1153f.m71672a(true);
        getMenuInflater().inflate(i, this.f1151d);
        this.f1153f.m71672a(false);
        this.f1153f.updateMenuView(true);
    }

    @AbstractC0209ag
    public ColorStateList getItemIconTintList() {
        return this.f1152e.getIconTintList();
    }

    public void setItemIconTintList(@AbstractC0209ag ColorStateList colorStateList) {
        this.f1152e.setIconTintList(colorStateList);
    }

    @AbstractC0209ag
    public ColorStateList getItemTextColor() {
        return this.f1152e.getItemTextColor();
    }

    public void setItemTextColor(@AbstractC0209ag ColorStateList colorStateList) {
        this.f1152e.setItemTextColor(colorStateList);
    }

    @AbstractC0242p
    public int getItemBackgroundResource() {
        return this.f1152e.getItemBackgroundRes();
    }

    public void setItemBackgroundResource(@AbstractC0242p int i) {
        this.f1152e.setItemBackgroundRes(i);
    }

    @AbstractC0248v
    public int getSelectedItemId() {
        return this.f1152e.getSelectedItemId();
    }

    public void setSelectedItemId(@AbstractC0248v int i) {
        MenuItem findItem = this.f1151d.findItem(i);
        if (findItem != null && !this.f1151d.performItemAction(findItem, this.f1153f, 0)) {
            findItem.setChecked(true);
        }
    }

    /* renamed from: a */
    private void m71557a(Context context) {
        View view = new View(context);
        view.setBackgroundColor(ContextCompat.getColor(context, C0318R.color.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    private MenuInflater getMenuInflater() {
        if (this.f1154g == null) {
            this.f1154g = new SupportMenuInflater(getContext());
        }
        return this.f1154g;
    }

    /* renamed from: b */
    private ColorStateList m71555b(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0865R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        return new ColorStateList(new int[][]{f1149b, f1148a, EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(f1149b, defaultColor), i2, defaultColor});
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1158a = new Bundle();
        this.f1151d.savePresenterStates(savedState.f1158a);
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1151d.restorePresenterStates(savedState.f1158a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.BottomNavigationView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        Bundle f1158a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m71553a(parcel, classLoader);
        }

        @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@AbstractC0208af Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f1158a);
        }

        /* renamed from: a */
        private void m71553a(Parcel parcel, ClassLoader classLoader) {
            this.f1158a = parcel.readBundle(classLoader);
        }
    }
}
