package androidx.appcompat.view.menu;

import a.b.b;
import a.b.h.i.i;
import a.b.h.i.n;
import a.b.i.x0;
import a.h.j.m;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.junge.algorithmAide.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: b  reason: collision with root package name */
    public i f1592b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f1593c;

    /* renamed from: d  reason: collision with root package name */
    public RadioButton f1594d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f1595e;

    /* renamed from: f  reason: collision with root package name */
    public CheckBox f1596f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f1597g;
    public ImageView h;
    public ImageView i;
    public LinearLayout j;
    public Drawable k;
    public int l;
    public Context m;
    public boolean n;
    public Drawable o;
    public boolean p;
    public LayoutInflater q;
    public boolean r;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        x0 q = x0.q(getContext(), attributeSet, b.s, R.attr.listMenuViewStyle, 0);
        this.k = q.g(5);
        this.l = q.l(1, -1);
        this.n = q.a(7, false);
        this.m = context;
        this.o = q.g(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.p = obtainStyledAttributes.hasValue(0);
        q.f490b.recycle();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.q == null) {
            this.q = LayoutInflater.from(getContext());
        }
        return this.q;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public final void a() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f1596f = checkBox;
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.addView(checkBox, -1);
        } else {
            addView(checkBox, -1);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.i;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.i.getLayoutParams();
            rect.top = this.i.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    public final void b() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f1594d = radioButton;
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.addView(radioButton, -1);
        } else {
            addView(radioButton, -1);
        }
    }

    public void c(boolean z) {
        String str;
        int i;
        int i2 = (!z || !this.f1592b.n()) ? 8 : 0;
        if (i2 == 0) {
            TextView textView = this.f1597g;
            i iVar = this.f1592b;
            char e2 = iVar.e();
            if (e2 == 0) {
                str = "";
            } else {
                Resources resources = iVar.n.f243a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(iVar.n.f243a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i3 = iVar.n.n() ? iVar.k : iVar.i;
                i.c(sb, i3, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                i.c(sb, i3, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                i.c(sb, i3, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                i.c(sb, i3, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                i.c(sb, i3, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                i.c(sb, i3, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (e2 == '\b') {
                    i = R.string.abc_menu_delete_shortcut_label;
                } else if (e2 == '\n') {
                    i = R.string.abc_menu_enter_shortcut_label;
                } else if (e2 != ' ') {
                    sb.append(e2);
                    str = sb.toString();
                } else {
                    i = R.string.abc_menu_space_shortcut_label;
                }
                sb.append(resources.getString(i));
                str = sb.toString();
            }
            textView.setText(str);
        }
        if (this.f1597g.getVisibility() != i2) {
            this.f1597g.setVisibility(i2);
        }
    }

    @Override // a.b.h.i.n.a
    public void d(i iVar, int i) {
        this.f1592b = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.f257e);
        setCheckable(iVar.isCheckable());
        boolean n = iVar.n();
        iVar.e();
        c(n);
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.q);
    }

    @Override // a.b.h.i.n.a
    public i getItemData() {
        return this.f1592b;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Drawable drawable = this.k;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        setBackground(drawable);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f1595e = textView;
        int i = this.l;
        if (i != -1) {
            textView.setTextAppearance(this.m, i);
        }
        this.f1597g = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.h = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.o);
        }
        this.i = (ImageView) findViewById(R.id.group_divider);
        this.j = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f1593c != null && this.n) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1593c.getLayoutParams();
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
        if (z || this.f1594d != null || this.f1596f != null) {
            if (this.f1592b.h()) {
                if (this.f1594d == null) {
                    b();
                }
                compoundButton2 = this.f1594d;
                compoundButton = this.f1596f;
            } else {
                if (this.f1596f == null) {
                    a();
                }
                compoundButton2 = this.f1596f;
                compoundButton = this.f1594d;
            }
            if (z) {
                compoundButton2.setChecked(this.f1592b.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f1596f;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f1594d;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f1592b.h()) {
            if (this.f1594d == null) {
                b();
            }
            compoundButton = this.f1594d;
        } else {
            if (this.f1596f == null) {
                a();
            }
            compoundButton = this.f1596f;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.r = z;
        this.n = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setVisibility((this.p || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1592b.n.getClass();
        boolean z = this.r;
        if (z || this.n) {
            ImageView imageView = this.f1593c;
            if (imageView != null || drawable != null || this.n) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                    this.f1593c = imageView2;
                    LinearLayout linearLayout = this.j;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable != null || this.n) {
                    ImageView imageView3 = this.f1593c;
                    if (!z) {
                        drawable = null;
                    }
                    imageView3.setImageDrawable(drawable);
                    if (this.f1593c.getVisibility() != 0) {
                        this.f1593c.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f1593c.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView;
        int i;
        if (charSequence != null) {
            this.f1595e.setText(charSequence);
            if (this.f1595e.getVisibility() != 0) {
                textView = this.f1595e;
                i = 0;
            } else {
                return;
            }
        } else {
            i = 8;
            if (this.f1595e.getVisibility() != 8) {
                textView = this.f1595e;
            } else {
                return;
            }
        }
        textView.setVisibility(i);
    }
}
