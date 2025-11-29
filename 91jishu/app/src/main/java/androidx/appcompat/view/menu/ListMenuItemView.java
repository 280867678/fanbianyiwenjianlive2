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
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.widget.C0242g0;
import p006b.p007a.C0863a;
import p006b.p007a.C0868f;
import p006b.p007a.C0869g;
import p006b.p007a.C0872j;
import p006b.p028g.p038l.C1150w;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements AbstractC0143n.AbstractC0144a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a */
    private C0130i f432a;

    /* renamed from: b */
    private ImageView f433b;

    /* renamed from: c */
    private RadioButton f434c;

    /* renamed from: d */
    private TextView f435d;

    /* renamed from: e */
    private CheckBox f436e;

    /* renamed from: f */
    private TextView f437f;

    /* renamed from: g */
    private ImageView f438g;

    /* renamed from: h */
    private ImageView f439h;

    /* renamed from: i */
    private LinearLayout f440i;

    /* renamed from: j */
    private Drawable f441j;

    /* renamed from: k */
    private int f442k;

    /* renamed from: l */
    private Context f443l;

    /* renamed from: m */
    private boolean f444m;

    /* renamed from: n */
    private Drawable f445n;

    /* renamed from: o */
    private boolean f446o;

    /* renamed from: p */
    private LayoutInflater f447p;

    /* renamed from: q */
    private boolean f448q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0863a.f4219E);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C0242g0 m25700v = C0242g0.m25700v(getContext(), attributeSet, C0872j.f4535Y1, i, 0);
        this.f441j = m25700v.m25715g(C0872j.f4546a2);
        this.f442k = m25700v.m25708n(C0872j.f4540Z1, -1);
        this.f444m = m25700v.m25721a(C0872j.f4552b2, false);
        this.f443l = context;
        this.f445n = m25700v.m25715g(C0872j.f4557c2);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, C0863a.f4216B, 0);
        this.f446o = obtainStyledAttributes.hasValue(0);
        m25700v.m25699w();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m26230a(View view) {
        m26229b(view, -1);
    }

    /* renamed from: b */
    private void m26229b(View view, int i) {
        LinearLayout linearLayout = this.f440i;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    /* renamed from: c */
    private void m26228c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C0869g.f4381j, (ViewGroup) this, false);
        this.f436e = checkBox;
        m26230a(checkBox);
    }

    /* renamed from: f */
    private void m26227f() {
        ImageView imageView = (ImageView) getInflater().inflate(C0869g.f4382k, (ViewGroup) this, false);
        this.f433b = imageView;
        m26229b(imageView, 0);
    }

    /* renamed from: g */
    private void m26226g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C0869g.f4384m, (ViewGroup) this, false);
        this.f434c = radioButton;
        m26230a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f447p == null) {
            this.f447p = LayoutInflater.from(getContext());
        }
        return this.f447p;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f438g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f439h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f439h.getLayoutParams();
        rect.top += this.f439h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: d */
    public boolean mo9471d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: e */
    public void mo9470e(C0130i c0130i, int i) {
        this.f432a = c0130i;
        setVisibility(c0130i.isVisible() ? 0 : 8);
        setTitle(c0130i.m26134i(this));
        setCheckable(c0130i.isCheckable());
        m26225h(c0130i.m26142A(), c0130i.m26136g());
        setIcon(c0130i.getIcon());
        setEnabled(c0130i.isEnabled());
        setSubMenuArrowVisible(c0130i.hasSubMenu());
        setContentDescription(c0130i.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    public C0130i getItemData() {
        return this.f432a;
    }

    /* renamed from: h */
    public void m26225h(boolean z, char c) {
        int i = (!z || !this.f432a.m26142A()) ? 8 : 0;
        if (i == 0) {
            this.f437f.setText(this.f432a.m26135h());
        }
        if (this.f437f.getVisibility() != i) {
            this.f437f.setVisibility(i);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        C1150w.m21521r0(this, this.f441j);
        TextView textView = (TextView) findViewById(C0868f.f4342S);
        this.f435d = textView;
        int i = this.f442k;
        if (i != -1) {
            textView.setTextAppearance(this.f443l, i);
        }
        this.f437f = (TextView) findViewById(C0868f.f4335L);
        ImageView imageView = (ImageView) findViewById(C0868f.f4338O);
        this.f438g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f445n);
        }
        this.f439h = (ImageView) findViewById(C0868f.f4366u);
        this.f440i = (LinearLayout) findViewById(C0868f.f4358m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f433b != null && this.f444m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f433b.getLayoutParams();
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
        if (!z && this.f434c == null && this.f436e == null) {
            return;
        }
        if (this.f432a.m26130m()) {
            if (this.f434c == null) {
                m26226g();
            }
            compoundButton = this.f434c;
            compoundButton2 = this.f436e;
        } else {
            if (this.f436e == null) {
                m26228c();
            }
            compoundButton = this.f436e;
            compoundButton2 = this.f434c;
        }
        if (z) {
            compoundButton.setChecked(this.f432a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f436e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f434c;
        if (radioButton == null) {
            return;
        }
        radioButton.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f432a.m26130m()) {
            if (this.f434c == null) {
                m26226g();
            }
            compoundButton = this.f434c;
        } else {
            if (this.f436e == null) {
                m26228c();
            }
            compoundButton = this.f436e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f448q = z;
        this.f444m = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f439h;
        if (imageView != null) {
            imageView.setVisibility((this.f446o || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f432a.m26117z() || this.f448q;
        if (z || this.f444m) {
            ImageView imageView = this.f433b;
            if (imageView == null && drawable == null && !this.f444m) {
                return;
            }
            if (imageView == null) {
                m26227f();
            }
            if (drawable == null && !this.f444m) {
                this.f433b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f433b;
            if (!z) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f433b.getVisibility() == 0) {
                return;
            }
            this.f433b.setVisibility(0);
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i;
        TextView textView;
        if (charSequence != null) {
            this.f435d.setText(charSequence);
            if (this.f435d.getVisibility() == 0) {
                return;
            }
            textView = this.f435d;
            i = 0;
        } else {
            i = 8;
            if (this.f435d.getVisibility() == 8) {
                return;
            }
            textView = this.f435d;
        }
        textView.setVisibility(i);
    }
}
