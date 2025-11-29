package android.support.design.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.support.design.C0101a;
import android.support.p025v4.content.p030a.ResourcesCompat;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p025v4.widget.TextViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuItemImpl;
import android.support.p036v7.view.menu.MenuView;
import android.support.p036v7.widget.LinearLayoutCompat;
import android.support.p036v7.widget.TooltipCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.AbstractC0615a {

    /* renamed from: d */
    private static final int[] f991d = {16842912};

    /* renamed from: c */
    boolean f992c;

    /* renamed from: e */
    private final int f993e;

    /* renamed from: f */
    private boolean f994f;

    /* renamed from: g */
    private final CheckedTextView f995g;

    /* renamed from: h */
    private FrameLayout f996h;

    /* renamed from: i */
    private MenuItemImpl f997i;

    /* renamed from: j */
    private ColorStateList f998j;

    /* renamed from: k */
    private boolean f999k;

    /* renamed from: l */
    private Drawable f1000l;

    /* renamed from: m */
    private final AccessibilityDelegateCompat f1001m;

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    /* renamed from: a */
    public boolean mo22908a() {
        return false;
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1001m = new AccessibilityDelegateCompat() { // from class: android.support.design.internal.NavigationMenuItemView.1
            @Override // android.support.p025v4.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
                super.mo3357a(view, cVar);
                cVar.m23808a(NavigationMenuItemView.this.f992c);
            }
        };
        setOrientation(0);
        LayoutInflater.from(context).inflate(C0101a.C0108g.design_navigation_menu_item, (ViewGroup) this, true);
        this.f993e = context.getResources().getDimensionPixelSize(C0101a.C0104c.design_navigation_icon_size);
        this.f995g = (CheckedTextView) findViewById(C0101a.C0106e.design_menu_item_text);
        this.f995g.setDuplicateParentStateEnabled(true);
        ViewCompat.m23690a(this.f995g, this.f1001m);
    }

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    /* renamed from: a */
    public void mo22907a(MenuItemImpl jVar, int i) {
        this.f997i = jVar;
        setVisibility(jVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.m23692a(this, m25472d());
        }
        setCheckable(jVar.isCheckable());
        setChecked(jVar.isChecked());
        setEnabled(jVar.isEnabled());
        setTitle(jVar.getTitle());
        setIcon(jVar.getIcon());
        setActionView(jVar.getActionView());
        setContentDescription(jVar.getContentDescription());
        TooltipCompat.m21946a(this, jVar.getTooltipText());
        m25473c();
    }

    /* renamed from: b */
    private boolean m25474b() {
        return this.f997i.getTitle() == null && this.f997i.getIcon() == null && this.f997i.getActionView() != null;
    }

    /* renamed from: c */
    private void m25473c() {
        if (m25474b()) {
            this.f995g.setVisibility(8);
            FrameLayout frameLayout = this.f996h;
            if (frameLayout != null) {
                LinearLayoutCompat.C0745a aVar = (LinearLayoutCompat.C0745a) frameLayout.getLayoutParams();
                aVar.width = -1;
                this.f996h.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f995g.setVisibility(0);
        FrameLayout frameLayout2 = this.f996h;
        if (frameLayout2 != null) {
            LinearLayoutCompat.C0745a aVar2 = (LinearLayoutCompat.C0745a) frameLayout2.getLayoutParams();
            aVar2.width = -2;
            this.f996h.setLayoutParams(aVar2);
        }
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f996h == null) {
                this.f996h = (FrameLayout) ((ViewStub) findViewById(C0101a.C0106e.design_menu_item_action_area_stub)).inflate();
            }
            this.f996h.removeAllViews();
            this.f996h.addView(view);
        }
    }

    /* renamed from: d */
    private StateListDrawable m25472d() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C0512a.C0513a.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f991d, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    public MenuItemImpl getItemData() {
        return this.f997i;
    }

    public void setTitle(CharSequence charSequence) {
        this.f995g.setText(charSequence);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f992c != z) {
            this.f992c = z;
            this.f1001m.m23761a(this.f995g, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f995g.setChecked(z);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f999k) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.m24188g(drawable).mutate();
                DrawableCompat.m24199a(drawable, this.f998j);
            }
            int i = this.f993e;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f994f) {
            if (this.f1000l == null) {
                this.f1000l = ResourcesCompat.m24420a(getResources(), C0101a.C0105d.navigation_empty_icon, getContext().getTheme());
                Drawable drawable2 = this.f1000l;
                if (drawable2 != null) {
                    int i2 = this.f993e;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f1000l;
        }
        TextViewCompat.m23464a(this.f995g, drawable, null, null, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl jVar = this.f997i;
        if (jVar != null && jVar.isCheckable() && this.f997i.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f991d);
        }
        return onCreateDrawableState;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f998j = colorStateList;
        this.f999k = this.f998j != null;
        MenuItemImpl jVar = this.f997i;
        if (jVar != null) {
            setIcon(jVar.getIcon());
        }
    }

    public void setTextAppearance(int i) {
        TextViewCompat.m23465a(this.f995g, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f995g.setTextColor(colorStateList);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f994f = z;
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIconPadding(int i) {
        this.f995g.setCompoundDrawablePadding(i);
    }
}
