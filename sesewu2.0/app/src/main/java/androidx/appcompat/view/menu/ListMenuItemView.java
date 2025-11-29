package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuView;
import tencent.p458o0.ViewCompat;
import tencent.p488p.TintTypedArray;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements MenuView.AbstractC3582a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a */
    public MenuItemImpl f134a;

    /* renamed from: b */
    public ImageView f135b;

    /* renamed from: c */
    public RadioButton f136c;

    /* renamed from: d */
    public TextView f137d;

    /* renamed from: e */
    public CheckBox f138e;

    /* renamed from: f */
    public TextView f139f;

    /* renamed from: g */
    public ImageView f140g;

    /* renamed from: h */
    public ImageView f141h;

    /* renamed from: i */
    public LinearLayout f142i;

    /* renamed from: j */
    public Drawable f143j;

    /* renamed from: k */
    public int f144k;

    /* renamed from: l */
    public Context f145l;

    /* renamed from: m */
    public boolean f146m;

    /* renamed from: n */
    public Drawable f147n;

    /* renamed from: o */
    public boolean f148o;

    /* renamed from: p */
    public LayoutInflater f149p;

    /* renamed from: q */
    public boolean f150q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f149p == null) {
            this.f149p = LayoutInflater.from(getContext());
        }
        return this.f149p;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f140g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: a */
    public final void m12539a() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f138e = checkBox;
        LinearLayout linearLayout = this.f142i;
        if (linearLayout != null) {
            linearLayout.addView(checkBox, -1);
        } else {
            addView(checkBox, -1);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f141h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f141h.getLayoutParams();
            rect.top = this.f141h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    /* renamed from: b */
    public final void m12538b() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f136c = radioButton;
        LinearLayout linearLayout = this.f142i;
        if (linearLayout != null) {
            linearLayout.addView(radioButton, -1);
        } else {
            addView(radioButton, -1);
        }
    }

    /* renamed from: c */
    public void m12537c(boolean z) {
        String str;
        int i = (!z || !this.f134a.m6638n()) ? 8 : 0;
        if (i == 0) {
            TextView textView = this.f139f;
            MenuItemImpl iVar = this.f134a;
            char e = iVar.m6647e();
            if (e == 0) {
                str = "";
            } else {
                Resources resources = iVar.f15170n.f15126a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(iVar.f15170n.f15126a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = iVar.f15170n.mo6608n() ? iVar.f15167k : iVar.f15165i;
                MenuItemImpl.m6649c(sb, i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                MenuItemImpl.m6649c(sb, i2, RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                MenuItemImpl.m6649c(sb, i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                MenuItemImpl.m6649c(sb, i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                MenuItemImpl.m6649c(sb, i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                MenuItemImpl.m6649c(sb, i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (e == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (e == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (e != ' ') {
                    sb.append(e);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                str = sb.toString();
            }
            textView.setText(str);
        }
        if (this.f139f.getVisibility() != i) {
            this.f139f.setVisibility(i);
        }
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    /* renamed from: d */
    public void mo6624d(MenuItemImpl iVar, int i) {
        this.f134a = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.f15161e);
        setCheckable(iVar.isCheckable());
        boolean n = iVar.m6638n();
        iVar.m6647e();
        m12537c(n);
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.f15173q);
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    public MenuItemImpl getItemData() {
        return this.f134a;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Drawable drawable = this.f143j;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setBackground(drawable);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f137d = textView;
        int i = this.f144k;
        if (i != -1) {
            textView.setTextAppearance(this.f145l, i);
        }
        this.f139f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f140g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f147n);
        }
        this.f141h = (ImageView) findViewById(R.id.group_divider);
        this.f142i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f135b != null && this.f146m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f135b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z || this.f136c != null || this.f138e != null) {
            if (this.f134a.m6644h()) {
                if (this.f136c == null) {
                    m12538b();
                }
                compoundButton2 = this.f136c;
                compoundButton = this.f138e;
            } else {
                if (this.f138e == null) {
                    m12539a();
                }
                compoundButton2 = this.f138e;
                compoundButton = this.f136c;
            }
            if (z) {
                compoundButton2.setChecked(this.f134a.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f138e;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f136c;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f134a.m6644h()) {
            if (this.f136c == null) {
                m12538b();
            }
            compoundButton = this.f136c;
        } else {
            if (this.f138e == null) {
                m12539a();
            }
            compoundButton = this.f138e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f150q = z;
        this.f146m = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f141h;
        if (imageView != null) {
            imageView.setVisibility((this.f148o || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        Objects.requireNonNull(this.f134a.f15170n);
        boolean z = this.f150q;
        if (z || this.f146m) {
            ImageView imageView = this.f135b;
            if (imageView != null || drawable != null || this.f146m) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                    this.f135b = imageView2;
                    LinearLayout linearLayout = this.f142i;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable != null || this.f146m) {
                    ImageView imageView3 = this.f135b;
                    if (!z) {
                        drawable = null;
                    }
                    imageView3.setImageDrawable(drawable);
                    if (this.f135b.getVisibility() != 0) {
                        this.f135b.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f135b.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f137d.setText(charSequence);
            if (this.f137d.getVisibility() != 0) {
                this.f137d.setVisibility(0);
            }
        } else if (this.f137d.getVisibility() != 8) {
            this.f137d.setVisibility(8);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        TintTypedArray r = TintTypedArray.m5157r(getContext(), attributeSet, C2348b.f10457r, i, 0);
        this.f143j = r.m5168g(5);
        this.f144k = r.m5162m(1, -1);
        this.f146m = r.m5174a(7, false);
        this.f145l = context;
        this.f147n = r.m5168g(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.f148o = obtainStyledAttributes.hasValue(0);
        r.f16731b.recycle();
        obtainStyledAttributes.recycle();
    }
}
