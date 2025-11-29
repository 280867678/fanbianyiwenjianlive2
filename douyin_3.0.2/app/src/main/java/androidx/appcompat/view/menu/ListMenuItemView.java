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
public class ListMenuItemView extends LinearLayout implements AbsListView.SelectionBoundsAdjuster, MenuView.AbstractC0160a {

    /* renamed from: a */
    private static final String f695a = "ListMenuItemView";

    /* renamed from: b */
    private MenuItemImpl f696b;

    /* renamed from: c */
    private ImageView f697c;

    /* renamed from: d */
    private RadioButton f698d;

    /* renamed from: e */
    private TextView f699e;

    /* renamed from: f */
    private CheckBox f700f;

    /* renamed from: g */
    private TextView f701g;

    /* renamed from: h */
    private ImageView f702h;

    /* renamed from: i */
    private ImageView f703i;

    /* renamed from: j */
    private LinearLayout f704j;

    /* renamed from: k */
    private Drawable f705k;

    /* renamed from: l */
    private int f706l;

    /* renamed from: m */
    private Context f707m;

    /* renamed from: n */
    private boolean f708n;

    /* renamed from: o */
    private Drawable f709o;

    /* renamed from: p */
    private boolean f710p;

    /* renamed from: q */
    private int f711q;

    /* renamed from: r */
    private LayoutInflater f712r;

    /* renamed from: s */
    private boolean f713s;

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public boolean mo14769a() {
        return false;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        TintTypedArray a = TintTypedArray.m37787a(getContext(), attributeSet, C0060R.styleable.MenuView, i, 0);
        this.f705k = a.m37797a(C0060R.styleable.MenuView_android_itemBackground);
        this.f706l = a.m37769g(C0060R.styleable.MenuView_android_itemTextAppearance, -1);
        this.f708n = a.m37790a(C0060R.styleable.MenuView_preserveIconSpacing, false);
        this.f707m = context;
        this.f709o = a.m37797a(C0060R.styleable.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, C0060R.attr.dropDownListViewStyle, 0);
        this.f710p = obtainStyledAttributes.hasValue(0);
        a.m37776e();
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.m35300a(this, this.f705k);
        this.f699e = (TextView) findViewById(C0060R.C0062id.title);
        int i = this.f706l;
        if (i != -1) {
            this.f699e.setTextAppearance(this.f707m, i);
        }
        this.f701g = (TextView) findViewById(C0060R.C0062id.shortcut);
        this.f702h = (ImageView) findViewById(C0060R.C0062id.submenuarrow);
        ImageView imageView = this.f702h;
        if (imageView != null) {
            imageView.setImageDrawable(this.f709o);
        }
        this.f703i = (ImageView) findViewById(C0060R.C0062id.group_divider);
        this.f704j = (LinearLayout) findViewById(C0060R.C0062id.content);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14768a(MenuItemImpl iVar, int i) {
        this.f696b = iVar;
        this.f711q = i;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.m38250a((MenuView.AbstractC0160a) this));
        setCheckable(iVar.isCheckable());
        mo14767a(iVar.m38236i(), iVar.m38238g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    /* renamed from: a */
    private void m38344a(View view) {
        m38343a(view, -1);
    }

    /* renamed from: a */
    private void m38343a(View view, int i) {
        LinearLayout linearLayout = this.f704j;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    public void setForceShowIcon(boolean z) {
        this.f713s = z;
        this.f708n = z;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f699e.setText(charSequence);
            if (this.f699e.getVisibility() != 0) {
                this.f699e.setVisibility(0);
            }
        } else if (this.f699e.getVisibility() != 8) {
            this.f699e.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public MenuItemImpl getItemData() {
        return this.f696b;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z || this.f698d != null || this.f700f != null) {
            if (this.f696b.m38235j()) {
                if (this.f698d == null) {
                    m38341d();
                }
                compoundButton2 = this.f698d;
                compoundButton = this.f700f;
            } else {
                if (this.f700f == null) {
                    m38340e();
                }
                compoundButton2 = this.f700f;
                compoundButton = this.f698d;
            }
            if (z) {
                compoundButton2.setChecked(this.f696b.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f700f;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f698d;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f696b.m38235j()) {
            if (this.f698d == null) {
                m38341d();
            }
            compoundButton = this.f698d;
        } else {
            if (this.f700f == null) {
                m38340e();
            }
            compoundButton = this.f700f;
        }
        compoundButton.setChecked(z);
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f702h;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14767a(boolean z, char c) {
        int i = (!z || !this.f696b.m38236i()) ? 8 : 0;
        if (i == 0) {
            this.f701g.setText(this.f696b.m38237h());
        }
        if (this.f701g.getVisibility() != i) {
            this.f701g.setVisibility(i);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setIcon(Drawable drawable) {
        boolean z = this.f696b.m38233l() || this.f713s;
        if (!z && !this.f708n) {
            return;
        }
        if (this.f697c != null || drawable != null || this.f708n) {
            if (this.f697c == null) {
                m38342b();
            }
            if (drawable != null || this.f708n) {
                ImageView imageView = this.f697c;
                if (!z) {
                    drawable = null;
                }
                imageView.setImageDrawable(drawable);
                if (this.f697c.getVisibility() != 0) {
                    this.f697c.setVisibility(0);
                    return;
                }
                return;
            }
            this.f697c.setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f697c != null && this.f708n) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f697c.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    /* renamed from: b */
    private void m38342b() {
        this.f697c = (ImageView) getInflater().inflate(C0060R.C0063layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        m38343a(this.f697c, 0);
    }

    /* renamed from: d */
    private void m38341d() {
        this.f698d = (RadioButton) getInflater().inflate(C0060R.C0063layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        m38344a(this.f698d);
    }

    /* renamed from: e */
    private void m38340e() {
        this.f700f = (CheckBox) getInflater().inflate(C0060R.C0063layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        m38344a(this.f700f);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: c */
    public boolean mo14765c() {
        return this.f713s;
    }

    private LayoutInflater getInflater() {
        if (this.f712r == null) {
            this.f712r = LayoutInflater.from(getContext());
        }
        return this.f712r;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f703i;
        if (imageView != null) {
            imageView.setVisibility((this.f710p || !z) ? 8 : 0);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f703i;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f703i.getLayoutParams();
            rect.top += this.f703i.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }
}
