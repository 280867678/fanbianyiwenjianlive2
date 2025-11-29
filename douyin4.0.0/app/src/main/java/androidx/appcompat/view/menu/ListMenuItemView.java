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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements AbsListView.SelectionBoundsAdjuster, MenuView.AbstractC0164a {

    /* renamed from: a */
    private static final String f693a = "ListMenuItemView";

    /* renamed from: b */
    private MenuItemImpl f694b;

    /* renamed from: c */
    private ImageView f695c;

    /* renamed from: d */
    private RadioButton f696d;

    /* renamed from: e */
    private TextView f697e;

    /* renamed from: f */
    private CheckBox f698f;

    /* renamed from: g */
    private TextView f699g;

    /* renamed from: h */
    private ImageView f700h;

    /* renamed from: i */
    private ImageView f701i;

    /* renamed from: j */
    private LinearLayout f702j;

    /* renamed from: k */
    private Drawable f703k;

    /* renamed from: l */
    private int f704l;

    /* renamed from: m */
    private Context f705m;

    /* renamed from: n */
    private boolean f706n;

    /* renamed from: o */
    private Drawable f707o;

    /* renamed from: p */
    private boolean f708p;

    /* renamed from: q */
    private LayoutInflater f709q;

    /* renamed from: r */
    private boolean f710r;

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public boolean mo17354a() {
        return false;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        TintTypedArray a = TintTypedArray.m42708a(getContext(), attributeSet, C0060R.styleable.MenuView, i, 0);
        this.f703k = a.m42718a(C0060R.styleable.MenuView_android_itemBackground);
        this.f704l = a.m42689g(C0060R.styleable.MenuView_android_itemTextAppearance, -1);
        this.f706n = a.m42711a(C0060R.styleable.MenuView_preserveIconSpacing, false);
        this.f705m = context;
        this.f707o = a.m42718a(C0060R.styleable.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, C0060R.attr.dropDownListViewStyle, 0);
        this.f708p = obtainStyledAttributes.hasValue(0);
        a.m42694f();
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.m39067a(this, this.f703k);
        this.f697e = (TextView) findViewById(C0060R.C0062id.title);
        int i = this.f704l;
        if (i != -1) {
            this.f697e.setTextAppearance(this.f705m, i);
        }
        this.f699g = (TextView) findViewById(C0060R.C0062id.shortcut);
        this.f700h = (ImageView) findViewById(C0060R.C0062id.submenuarrow);
        ImageView imageView = this.f700h;
        if (imageView != null) {
            imageView.setImageDrawable(this.f707o);
        }
        this.f701i = (ImageView) findViewById(C0060R.C0062id.group_divider);
        this.f702j = (LinearLayout) findViewById(C0060R.C0062id.content);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17353a(MenuItemImpl iVar, int i) {
        this.f694b = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.m43174a((MenuView.AbstractC0164a) this));
        setCheckable(iVar.isCheckable());
        mo17352a(iVar.m43160i(), iVar.m43162g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    /* renamed from: a */
    private void m43268a(View view) {
        m43267a(view, -1);
    }

    /* renamed from: a */
    private void m43267a(View view, int i) {
        LinearLayout linearLayout = this.f702j;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    public void setForceShowIcon(boolean z) {
        this.f710r = z;
        this.f706n = z;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f697e.setText(charSequence);
            if (this.f697e.getVisibility() != 0) {
                this.f697e.setVisibility(0);
            }
        } else if (this.f697e.getVisibility() != 8) {
            this.f697e.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public MenuItemImpl getItemData() {
        return this.f694b;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z || this.f696d != null || this.f698f != null) {
            if (this.f694b.m43159j()) {
                if (this.f696d == null) {
                    m43265d();
                }
                compoundButton2 = this.f696d;
                compoundButton = this.f698f;
            } else {
                if (this.f698f == null) {
                    m43264e();
                }
                compoundButton2 = this.f698f;
                compoundButton = this.f696d;
            }
            if (z) {
                compoundButton2.setChecked(this.f694b.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f698f;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f696d;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f694b.m43159j()) {
            if (this.f696d == null) {
                m43265d();
            }
            compoundButton = this.f696d;
        } else {
            if (this.f698f == null) {
                m43264e();
            }
            compoundButton = this.f698f;
        }
        compoundButton.setChecked(z);
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f700h;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17352a(boolean z, char c) {
        int i = (!z || !this.f694b.m43160i()) ? 8 : 0;
        if (i == 0) {
            this.f699g.setText(this.f694b.m43161h());
        }
        if (this.f699g.getVisibility() != i) {
            this.f699g.setVisibility(i);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setIcon(Drawable drawable) {
        boolean z = this.f694b.m43157l() || this.f710r;
        if (!z && !this.f706n) {
            return;
        }
        if (this.f695c != null || drawable != null || this.f706n) {
            if (this.f695c == null) {
                m43266b();
            }
            if (drawable != null || this.f706n) {
                ImageView imageView = this.f695c;
                if (!z) {
                    drawable = null;
                }
                imageView.setImageDrawable(drawable);
                if (this.f695c.getVisibility() != 0) {
                    this.f695c.setVisibility(0);
                    return;
                }
                return;
            }
            this.f695c.setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f695c != null && this.f706n) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f695c.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    /* renamed from: b */
    private void m43266b() {
        this.f695c = (ImageView) getInflater().inflate(C0060R.C0063layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        m43267a(this.f695c, 0);
    }

    /* renamed from: d */
    private void m43265d() {
        this.f696d = (RadioButton) getInflater().inflate(C0060R.C0063layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        m43268a(this.f696d);
    }

    /* renamed from: e */
    private void m43264e() {
        this.f698f = (CheckBox) getInflater().inflate(C0060R.C0063layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        m43268a(this.f698f);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: c */
    public boolean mo17350c() {
        return this.f710r;
    }

    private LayoutInflater getInflater() {
        if (this.f709q == null) {
            this.f709q = LayoutInflater.from(getContext());
        }
        return this.f709q;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f701i;
        if (imageView != null) {
            imageView.setVisibility((this.f708p || !z) ? 8 : 0);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f701i;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f701i.getLayoutParams();
            rect.top += this.f701i.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }
}
