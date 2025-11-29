package android.support.p036v7.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuView;
import android.support.p036v7.widget.TintTypedArray;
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

/* renamed from: android.support.v7.view.menu.ListMenuItemView */
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements MenuView.AbstractC0615a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a */
    private MenuItemImpl f3122a;

    /* renamed from: b */
    private ImageView f3123b;

    /* renamed from: c */
    private RadioButton f3124c;

    /* renamed from: d */
    private TextView f3125d;

    /* renamed from: e */
    private CheckBox f3126e;

    /* renamed from: f */
    private TextView f3127f;

    /* renamed from: g */
    private ImageView f3128g;

    /* renamed from: h */
    private ImageView f3129h;

    /* renamed from: i */
    private LinearLayout f3130i;

    /* renamed from: j */
    private Drawable f3131j;

    /* renamed from: k */
    private int f3132k;

    /* renamed from: l */
    private Context f3133l;

    /* renamed from: m */
    private boolean f3134m;

    /* renamed from: n */
    private Drawable f3135n;

    /* renamed from: o */
    private boolean f3136o;

    /* renamed from: p */
    private int f3137p;

    /* renamed from: q */
    private LayoutInflater f3138q;

    /* renamed from: r */
    private boolean f3139r;

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    /* renamed from: a */
    public boolean mo22908a() {
        return false;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        TintTypedArray a = TintTypedArray.m22005a(getContext(), attributeSet, C0512a.C0522j.MenuView, i, 0);
        this.f3131j = a.m22012a(C0512a.C0522j.MenuView_android_itemBackground);
        this.f3132k = a.m21993g(C0512a.C0522j.MenuView_android_itemTextAppearance, -1);
        this.f3134m = a.m22008a(C0512a.C0522j.MenuView_preserveIconSpacing, false);
        this.f3133l = context;
        this.f3135n = a.m22012a(C0512a.C0522j.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, C0512a.C0513a.dropDownListViewStyle, 0);
        this.f3136o = obtainStyledAttributes.hasValue(0);
        a.m22013a();
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.m23692a(this, this.f3131j);
        this.f3125d = (TextView) findViewById(C0512a.C0518f.title);
        int i = this.f3132k;
        if (i != -1) {
            this.f3125d.setTextAppearance(this.f3133l, i);
        }
        this.f3127f = (TextView) findViewById(C0512a.C0518f.shortcut);
        this.f3128g = (ImageView) findViewById(C0512a.C0518f.submenuarrow);
        ImageView imageView = this.f3128g;
        if (imageView != null) {
            imageView.setImageDrawable(this.f3135n);
        }
        this.f3129h = (ImageView) findViewById(C0512a.C0518f.group_divider);
        this.f3130i = (LinearLayout) findViewById(C0512a.C0518f.content);
    }

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    /* renamed from: a */
    public void mo22907a(MenuItemImpl jVar, int i) {
        this.f3122a = jVar;
        this.f3137p = i;
        setVisibility(jVar.isVisible() ? 0 : 8);
        setTitle(jVar.m22965a((MenuView.AbstractC0615a) this));
        setCheckable(jVar.isCheckable());
        m23051a(jVar.m22948f(), jVar.m22952d());
        setIcon(jVar.getIcon());
        setEnabled(jVar.isEnabled());
        setSubMenuArrowVisible(jVar.hasSubMenu());
        setContentDescription(jVar.getContentDescription());
    }

    /* renamed from: a */
    private void m23053a(View view) {
        m23052a(view, -1);
    }

    /* renamed from: a */
    private void m23052a(View view, int i) {
        LinearLayout linearLayout = this.f3130i;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    public void setForceShowIcon(boolean z) {
        this.f3139r = z;
        this.f3134m = z;
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f3125d.setText(charSequence);
            if (this.f3125d.getVisibility() != 0) {
                this.f3125d.setVisibility(0);
            }
        } else if (this.f3125d.getVisibility() != 8) {
            this.f3125d.setVisibility(8);
        }
    }

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    public MenuItemImpl getItemData() {
        return this.f3122a;
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z || this.f3124c != null || this.f3126e != null) {
            if (this.f3122a.m22947g()) {
                if (this.f3124c == null) {
                    m23049c();
                }
                compoundButton2 = this.f3124c;
                compoundButton = this.f3126e;
            } else {
                if (this.f3126e == null) {
                    m23048d();
                }
                compoundButton2 = this.f3126e;
                compoundButton = this.f3124c;
            }
            if (z) {
                compoundButton2.setChecked(this.f3122a.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f3126e;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f3124c;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f3122a.m22947g()) {
            if (this.f3124c == null) {
                m23049c();
            }
            compoundButton = this.f3124c;
        } else {
            if (this.f3126e == null) {
                m23048d();
            }
            compoundButton = this.f3126e;
        }
        compoundButton.setChecked(z);
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f3128g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: a */
    public void m23051a(boolean z, char c) {
        int i = (!z || !this.f3122a.m22948f()) ? 8 : 0;
        if (i == 0) {
            this.f3127f.setText(this.f3122a.m22950e());
        }
        if (this.f3127f.getVisibility() != i) {
            this.f3127f.setVisibility(i);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f3122a.m22945i() || this.f3139r;
        if (!z && !this.f3134m) {
            return;
        }
        if (this.f3123b != null || drawable != null || this.f3134m) {
            if (this.f3123b == null) {
                m23050b();
            }
            if (drawable != null || this.f3134m) {
                ImageView imageView = this.f3123b;
                if (!z) {
                    drawable = null;
                }
                imageView.setImageDrawable(drawable);
                if (this.f3123b.getVisibility() != 0) {
                    this.f3123b.setVisibility(0);
                    return;
                }
                return;
            }
            this.f3123b.setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f3123b != null && this.f3134m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f3123b.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    /* renamed from: b */
    private void m23050b() {
        this.f3123b = (ImageView) getInflater().inflate(C0512a.C0519g.abc_list_menu_item_icon, (ViewGroup) this, false);
        m23052a(this.f3123b, 0);
    }

    /* renamed from: c */
    private void m23049c() {
        this.f3124c = (RadioButton) getInflater().inflate(C0512a.C0519g.abc_list_menu_item_radio, (ViewGroup) this, false);
        m23053a(this.f3124c);
    }

    /* renamed from: d */
    private void m23048d() {
        this.f3126e = (CheckBox) getInflater().inflate(C0512a.C0519g.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        m23053a(this.f3126e);
    }

    private LayoutInflater getInflater() {
        if (this.f3138q == null) {
            this.f3138q = LayoutInflater.from(getContext());
        }
        return this.f3138q;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f3129h;
        if (imageView != null) {
            imageView.setVisibility((this.f3136o || !z) ? 8 : 0);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f3129h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3129h.getLayoutParams();
            rect.top += this.f3129h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }
}
