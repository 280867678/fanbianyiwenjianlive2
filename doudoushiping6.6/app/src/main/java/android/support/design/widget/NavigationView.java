package android.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0221aq;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0248v;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.internal.NavigationMenu;
import android.support.design.internal.NavigationMenuPresenter;
import android.support.design.internal.ScrimInsetsFrameLayout;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.AbsSavedState;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.support.p022v7.appcompat.C0865R;
import android.support.p022v7.content.res.AppCompatResources;
import android.support.p022v7.view.SupportMenuInflater;
import android.support.p022v7.view.menu.MenuBuilder;
import android.support.p022v7.view.menu.MenuItemImpl;
import android.support.p022v7.widget.TintTypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes3.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: d */
    private static final int[] f1335d = {16842912};

    /* renamed from: e */
    private static final int[] f1336e = {-16842910};

    /* renamed from: f */
    private static final int f1337f = 1;

    /* renamed from: c */
    AbstractC0403a f1338c;

    /* renamed from: g */
    private final NavigationMenu f1339g;

    /* renamed from: h */
    private final NavigationMenuPresenter f1340h;

    /* renamed from: i */
    private int f1341i;

    /* renamed from: j */
    private MenuInflater f1342j;

    /* renamed from: android.support.design.widget.NavigationView$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0403a {
        /* renamed from: a */
        boolean m71362a(@AbstractC0208af MenuItem menuItem);
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        boolean z;
        this.f1340h = new NavigationMenuPresenter();
        C0451l.m71142a(context);
        this.f1339g = new NavigationMenu(context);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0318R.styleable.NavigationView, i, C0318R.style.Widget_Design_NavigationView);
        ViewCompat.setBackground(this, obtainStyledAttributes.getDrawable(C0318R.styleable.NavigationView_android_background));
        if (obtainStyledAttributes.hasValue(C0318R.styleable.NavigationView_elevation)) {
            ViewCompat.setElevation(this, obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.NavigationView_elevation, 0));
        }
        ViewCompat.setFitsSystemWindows(this, obtainStyledAttributes.getBoolean(C0318R.styleable.NavigationView_android_fitsSystemWindows, false));
        this.f1341i = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.NavigationView_android_maxWidth, 0);
        if (obtainStyledAttributes.hasValue(C0318R.styleable.NavigationView_itemIconTint)) {
            colorStateList = obtainStyledAttributes.getColorStateList(C0318R.styleable.NavigationView_itemIconTint);
        } else {
            colorStateList = m71366d(16842808);
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.NavigationView_itemTextAppearance)) {
            i2 = obtainStyledAttributes.getResourceId(C0318R.styleable.NavigationView_itemTextAppearance, 0);
            z = true;
        } else {
            z = false;
            i2 = 0;
        }
        ColorStateList colorStateList2 = obtainStyledAttributes.hasValue(C0318R.styleable.NavigationView_itemTextColor) ? obtainStyledAttributes.getColorStateList(C0318R.styleable.NavigationView_itemTextColor) : null;
        if (!z && colorStateList2 == null) {
            colorStateList2 = m71366d(16842806);
        }
        Drawable drawable = obtainStyledAttributes.getDrawable(C0318R.styleable.NavigationView_itemBackground);
        this.f1339g.setCallback(new MenuBuilder.Callback() { // from class: android.support.design.widget.NavigationView.1
            @Override // android.support.p022v7.view.menu.MenuBuilder.Callback
            public void onMenuModeChange(MenuBuilder menuBuilder) {
            }

            @Override // android.support.p022v7.view.menu.MenuBuilder.Callback
            public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
                return NavigationView.this.f1338c != null && NavigationView.this.f1338c.m71362a(menuItem);
            }
        });
        this.f1340h.m71664a(1);
        this.f1340h.initForMenu(context, this.f1339g);
        this.f1340h.m71663a(colorStateList);
        if (z) {
            this.f1340h.m71650d(i2);
        }
        this.f1340h.m71655b(colorStateList2);
        this.f1340h.m71662a(drawable);
        this.f1339g.addMenuPresenter(this.f1340h);
        addView((View) this.f1340h.getMenuView(this));
        if (obtainStyledAttributes.hasValue(C0318R.styleable.NavigationView_menu)) {
            m71372a(obtainStyledAttributes.getResourceId(C0318R.styleable.NavigationView_menu, 0));
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.NavigationView_headerLayout)) {
            m71369b(obtainStyledAttributes.getResourceId(C0318R.styleable.NavigationView_headerLayout, 0));
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1344a = new Bundle();
        this.f1339g.savePresenterStates(savedState.f1344a);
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
        this.f1339g.restorePresenterStates(savedState.f1344a);
    }

    public void setNavigationItemSelectedListener(@AbstractC0209ag AbstractC0403a aVar) {
        this.f1338c = aVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.f1341i), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.f1341i, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.support.design.internal.ScrimInsetsFrameLayout
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    protected void mo71371a(WindowInsetsCompat windowInsetsCompat) {
        this.f1340h.m71661a(windowInsetsCompat);
    }

    /* renamed from: a */
    public void m71372a(int i) {
        this.f1340h.m71658a(true);
        getMenuInflater().inflate(i, this.f1339g);
        this.f1340h.m71658a(false);
        this.f1340h.updateMenuView(false);
    }

    public Menu getMenu() {
        return this.f1339g;
    }

    /* renamed from: b */
    public View m71369b(@AbstractC0203aa int i) {
        return this.f1340h.m71656b(i);
    }

    /* renamed from: a */
    public void m71370a(@AbstractC0208af View view) {
        this.f1340h.m71659a(view);
    }

    /* renamed from: b */
    public void m71368b(@AbstractC0208af View view) {
        this.f1340h.m71654b(view);
    }

    public int getHeaderCount() {
        return this.f1340h.m71665a();
    }

    /* renamed from: c */
    public View m71367c(int i) {
        return this.f1340h.m71652c(i);
    }

    @AbstractC0209ag
    public ColorStateList getItemIconTintList() {
        return this.f1340h.m71657b();
    }

    public void setItemIconTintList(@AbstractC0209ag ColorStateList colorStateList) {
        this.f1340h.m71663a(colorStateList);
    }

    @AbstractC0209ag
    public ColorStateList getItemTextColor() {
        return this.f1340h.m71653c();
    }

    public void setItemTextColor(@AbstractC0209ag ColorStateList colorStateList) {
        this.f1340h.m71655b(colorStateList);
    }

    @AbstractC0209ag
    public Drawable getItemBackground() {
        return this.f1340h.m71651d();
    }

    public void setItemBackgroundResource(@AbstractC0242p int i) {
        setItemBackground(ContextCompat.getDrawable(getContext(), i));
    }

    public void setItemBackground(@AbstractC0209ag Drawable drawable) {
        this.f1340h.m71662a(drawable);
    }

    public void setCheckedItem(@AbstractC0248v int i) {
        MenuItem findItem = this.f1339g.findItem(i);
        if (findItem != null) {
            this.f1340h.m71660a((MenuItemImpl) findItem);
        }
    }

    public void setItemTextAppearance(@AbstractC0221aq int i) {
        this.f1340h.m71650d(i);
    }

    private MenuInflater getMenuInflater() {
        if (this.f1342j == null) {
            this.f1342j = new SupportMenuInflater(getContext());
        }
        return this.f1342j;
    }

    /* renamed from: d */
    private ColorStateList m71366d(int i) {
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
        return new ColorStateList(new int[][]{f1336e, f1335d, EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(f1336e, defaultColor), i2, defaultColor});
    }

    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.NavigationView.SavedState.1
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
        public Bundle f1344a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1344a = parcel.readBundle(classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@AbstractC0208af Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f1344a);
        }
    }
}
