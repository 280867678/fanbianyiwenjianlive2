package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements MenuView.ItemView, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a */
    public MenuItemImpl f646a;

    /* renamed from: b */
    public ImageView f647b;

    /* renamed from: c */
    public RadioButton f648c;

    /* renamed from: d */
    public TextView f649d;

    /* renamed from: e */
    public CheckBox f650e;

    /* renamed from: f */
    public TextView f651f;

    /* renamed from: g */
    public ImageView f652g;

    /* renamed from: h */
    public ImageView f653h;

    /* renamed from: i */
    public LinearLayout f654i;

    /* renamed from: j */
    public Drawable f655j;

    /* renamed from: k */
    public int f656k;

    /* renamed from: l */
    public Context f657l;

    /* renamed from: m */
    public boolean f658m;

    /* renamed from: n */
    public Drawable f659n;

    /* renamed from: o */
    public boolean f660o;

    /* renamed from: p */
    public LayoutInflater f661p;

    /* renamed from: q */
    public boolean f662q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0072R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f661p == null) {
            this.f661p = LayoutInflater.from(getContext());
        }
        return this.f661p;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f652g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public void mo20458a(MenuItemImpl menuItemImpl, int i) {
        this.f646a = menuItemImpl;
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        setTitle(menuItemImpl.m42256a(this));
        setCheckable(menuItemImpl.isCheckable());
        m42321a(menuItemImpl.m42237m(), menuItemImpl.m42248d());
        setIcon(menuItemImpl.getIcon());
        setEnabled(menuItemImpl.isEnabled());
        setSubMenuArrowVisible(menuItemImpl.hasSubMenu());
        setContentDescription(menuItemImpl.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public boolean mo20464a() {
        return false;
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f653h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f653h.getLayoutParams();
            rect.top += this.f653h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }

    /* renamed from: b */
    public final void m42320b() {
        this.f650e = (CheckBox) getInflater().inflate(C0072R.C0078layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        m42323a(this.f650e);
    }

    /* renamed from: c */
    public final void m42319c() {
        this.f647b = (ImageView) getInflater().inflate(C0072R.C0078layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        m42322a(this.f647b, 0);
    }

    /* renamed from: d */
    public final void m42318d() {
        this.f648c = (RadioButton) getInflater().inflate(C0072R.C0078layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        m42323a(this.f648c);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f646a;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.m39644a(this, this.f655j);
        this.f649d = (TextView) findViewById(C0072R.C0076id.title);
        int i = this.f656k;
        if (i != -1) {
            this.f649d.setTextAppearance(this.f657l, i);
        }
        this.f651f = (TextView) findViewById(C0072R.C0076id.shortcut);
        this.f652g = (ImageView) findViewById(C0072R.C0076id.submenuarrow);
        ImageView imageView = this.f652g;
        if (imageView != null) {
            imageView.setImageDrawable(this.f659n);
        }
        this.f653h = (ImageView) findViewById(C0072R.C0076id.group_divider);
        this.f654i = (LinearLayout) findViewById(C0072R.C0076id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f647b != null && this.f658m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f647b.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z || this.f648c != null || this.f650e != null) {
            if (this.f646a.m42241i()) {
                if (this.f648c == null) {
                    m42318d();
                }
                compoundButton2 = this.f648c;
                compoundButton = this.f650e;
            } else {
                if (this.f650e == null) {
                    m42320b();
                }
                compoundButton2 = this.f650e;
                compoundButton = this.f648c;
            }
            if (z) {
                compoundButton2.setChecked(this.f646a.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f650e;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f648c;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f646a.m42241i()) {
            if (this.f648c == null) {
                m42318d();
            }
            compoundButton = this.f648c;
        } else {
            if (this.f650e == null) {
                m42320b();
            }
            compoundButton = this.f650e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f662q = z;
        this.f658m = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f653h;
        if (imageView != null) {
            imageView.setVisibility((this.f660o || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f646a.m42238l() || this.f662q;
        if (!z && !this.f658m) {
            return;
        }
        if (this.f647b != null || drawable != null || this.f658m) {
            if (this.f647b == null) {
                m42319c();
            }
            if (drawable != null || this.f658m) {
                ImageView imageView = this.f647b;
                if (!z) {
                    drawable = null;
                }
                imageView.setImageDrawable(drawable);
                if (this.f647b.getVisibility() != 0) {
                    this.f647b.setVisibility(0);
                    return;
                }
                return;
            }
            this.f647b.setVisibility(8);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f649d.setText(charSequence);
            if (this.f649d.getVisibility() != 0) {
                this.f649d.setVisibility(0);
            }
        } else if (this.f649d.getVisibility() != 8) {
            this.f649d.setVisibility(8);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        TintTypedArray a = TintTypedArray.m41679a(getContext(), attributeSet, C0072R.styleable.MenuView, i, 0);
        this.f655j = a.m41677b(C0072R.styleable.MenuView_android_itemBackground);
        this.f656k = a.m41665g(C0072R.styleable.MenuView_android_itemTextAppearance, -1);
        this.f658m = a.m41682a(C0072R.styleable.MenuView_preserveIconSpacing, false);
        this.f657l = context;
        this.f659n = a.m41677b(C0072R.styleable.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, C0072R.attr.dropDownListViewStyle, 0);
        this.f660o = obtainStyledAttributes.hasValue(0);
        a.m41678b();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m42323a(View view) {
        m42322a(view, -1);
    }

    /* renamed from: a */
    public final void m42322a(View view, int i) {
        LinearLayout linearLayout = this.f654i;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    /* renamed from: a */
    public void m42321a(boolean z, char c) {
        int i = (!z || !this.f646a.m42237m()) ? 8 : 0;
        if (i == 0) {
            this.f651f.setText(this.f646a.m42246e());
        }
        if (this.f651f.getVisibility() != i) {
            this.f651f.setVisibility(i);
        }
    }
}
