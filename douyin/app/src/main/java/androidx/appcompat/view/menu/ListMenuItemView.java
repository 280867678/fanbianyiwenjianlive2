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
import androidx.appcompat.R;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.f0;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {
    private static final String F0 = "ListMenuItemView";
    private boolean A0;
    private Drawable B0;
    private boolean C0;
    private LayoutInflater D0;
    private boolean E0;
    private i o0;
    private ImageView p0;
    private RadioButton q0;
    private TextView r0;
    private CheckBox s0;
    private TextView t0;
    private ImageView u0;
    private ImageView v0;
    private LinearLayout w0;
    private Drawable x0;
    private int y0;
    private Context z0;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private void c() {
        this.s0 = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        a(this.s0);
    }

    private void d() {
        this.p0 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        a(this.p0, 0);
    }

    private void e() {
        this.q0 = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        a(this.q0);
    }

    private LayoutInflater getInflater() {
        if (this.D0 == null) {
            this.D0 = LayoutInflater.from(getContext());
        }
        return this.D0;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.u0;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(i iVar, int i) {
        this.o0 = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.a(this));
        setCheckable(iVar.isCheckable());
        a(iVar.o(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean a() {
        return false;
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.v0;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.v0.getLayoutParams();
            rect.top += this.v0.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean b() {
        return this.E0;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.o0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.a(this, this.x0);
        this.r0 = (TextView) findViewById(R.id.title);
        int i = this.y0;
        if (i != -1) {
            this.r0.setTextAppearance(this.z0, i);
        }
        this.t0 = (TextView) findViewById(R.id.shortcut);
        this.u0 = (ImageView) findViewById(R.id.submenuarrow);
        ImageView imageView = this.u0;
        if (imageView != null) {
            imageView.setImageDrawable(this.B0);
        }
        this.v0 = (ImageView) findViewById(R.id.group_divider);
        this.w0 = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.p0 != null && this.A0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.p0.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z || this.q0 != null || this.s0 != null) {
            if (this.o0.l()) {
                if (this.q0 == null) {
                    e();
                }
                compoundButton2 = this.q0;
                compoundButton = this.s0;
            } else {
                if (this.s0 == null) {
                    c();
                }
                compoundButton2 = this.s0;
                compoundButton = this.q0;
            }
            if (z) {
                compoundButton2.setChecked(this.o0.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.s0;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.q0;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.o0.l()) {
            if (this.q0 == null) {
                e();
            }
            compoundButton = this.q0;
        } else {
            if (this.s0 == null) {
                c();
            }
            compoundButton = this.s0;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.E0 = z;
        this.A0 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.v0;
        if (imageView != null) {
            imageView.setVisibility((this.C0 || !z) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setIcon(Drawable drawable) {
        boolean z = this.o0.n() || this.E0;
        if (!z && !this.A0) {
            return;
        }
        if (this.p0 != null || drawable != null || this.A0) {
            if (this.p0 == null) {
                d();
            }
            if (drawable != null || this.A0) {
                ImageView imageView = this.p0;
                if (!z) {
                    drawable = null;
                }
                imageView.setImageDrawable(drawable);
                if (this.p0.getVisibility() != 0) {
                    this.p0.setVisibility(0);
                    return;
                }
                return;
            }
            this.p0.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.r0.setText(charSequence);
            if (this.r0.getVisibility() != 0) {
                this.r0.setVisibility(0);
            }
        } else if (this.r0.getVisibility() != 8) {
            this.r0.setVisibility(8);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        f0 a2 = f0.a(getContext(), attributeSet, R.styleable.MenuView, i, 0);
        this.x0 = a2.b(R.styleable.MenuView_android_itemBackground);
        this.y0 = a2.g(R.styleable.MenuView_android_itemTextAppearance, -1);
        this.A0 = a2.a(R.styleable.MenuView_preserveIconSpacing, false);
        this.z0 = context;
        this.B0 = a2.b(R.styleable.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.C0 = obtainStyledAttributes.hasValue(0);
        a2.g();
        obtainStyledAttributes.recycle();
    }

    private void a(View view) {
        a(view, -1);
    }

    private void a(View view, int i) {
        LinearLayout linearLayout = this.w0;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(boolean z, char c2) {
        int i = (!z || !this.o0.o()) ? 8 : 0;
        if (i == 0) {
            this.t0.setText(this.o0.h());
        }
        if (this.t0.getVisibility() != i) {
            this.t0.setVisibility(i);
        }
    }
}
