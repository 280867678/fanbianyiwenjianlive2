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
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.widget.C0231g0;
import p006b.p007a.C0845a;
import p006b.p007a.C0850f;
import p006b.p007a.C0851g;
import p006b.p007a.C0854j;
import p006b.p028g.p038l.C1132w;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements AbstractC0133n.AbstractC0134a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a */
    private C0120i f432a;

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
        this(context, attributeSet, C0845a.f4213E);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C0231g0 m1193v = C0231g0.m1193v(getContext(), attributeSet, C0854j.f4529Y1, i, 0);
        this.f441j = m1193v.mo1706g(C0854j.f4540a2);
        this.f442k = m1193v.mo1713n(C0854j.f4534Z1, -1);
        this.f444m = m1193v.mo1700a(C0854j.f4546b2, false);
        this.f443l = context;
        this.f445n = m1193v.mo1706g(C0854j.f4551c2);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, C0845a.f4210B, 0);
        this.f446o = obtainStyledAttributes.hasValue(0);
        m1193v.mo1719w();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m491a(View view) {
        m492b(view, -1);
    }

    /* renamed from: b */
    private void m492b(View view, int i) {
        LinearLayout linearLayout = this.f440i;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    /* renamed from: c */
    private void m493c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C0851g.f4375j, (ViewGroup) this, false);
        this.f436e = checkBox;
        m491a(checkBox);
    }

    /* renamed from: f */
    private void m494f() {
        ImageView imageView = (ImageView) getInflater().inflate(C0851g.f4376k, (ViewGroup) this, false);
        this.f433b = imageView;
        m492b(imageView, 0);
    }

    /* renamed from: g */
    private void m495g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C0851g.f4378m, (ViewGroup) this, false);
        this.f434c = radioButton;
        m491a(radioButton);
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

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: d */
    public boolean mo442d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: e */
    public void mo443e(C0120i c0120i, int i) {
        this.f432a = c0120i;
        setVisibility(c0120i.isVisible() ? 0 : 8);
        setTitle(c0120i.mo704i(this));
        setCheckable(c0120i.isCheckable());
        mo468h(c0120i.mo685A(), c0120i.mo689g());
        setIcon(c0120i.getIcon());
        setEnabled(c0120i.isEnabled());
        setSubMenuArrowVisible(c0120i.hasSubMenu());
        setContentDescription(c0120i.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    public C0120i getItemData() {
        return this.f432a;
    }

    /* renamed from: h */
    public void mo468h(boolean z, char c) {
        int i = (!z || !this.f432a.mo685A()) ? 8 : 0;
        if (i == 0) {
            this.f437f.setText(this.f432a.mo702h());
        }
        if (this.f437f.getVisibility() != i) {
            this.f437f.setVisibility(i);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        C1132w.m6327r0(this, this.f441j);
        TextView textView = (TextView) findViewById(C0850f.f4336S);
        this.f435d = textView;
        int i = this.f442k;
        if (i != -1) {
            textView.setTextAppearance(this.f443l, i);
        }
        this.f437f = (TextView) findViewById(C0850f.f4329L);
        ImageView imageView = (ImageView) findViewById(C0850f.f4332O);
        this.f438g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f445n);
        }
        this.f439h = (ImageView) findViewById(C0850f.f4360u);
        this.f440i = (LinearLayout) findViewById(C0850f.f4352m);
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
        if (this.f432a.mo712m()) {
            if (this.f434c == null) {
                m495g();
            }
            compoundButton = this.f434c;
            compoundButton2 = this.f436e;
        } else {
            if (this.f436e == null) {
                m493c();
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
        if (this.f432a.mo712m()) {
            if (this.f434c == null) {
                m495g();
            }
            compoundButton = this.f434c;
        } else {
            if (this.f436e == null) {
                m493c();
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
        boolean z = this.f432a.mo742z() || this.f448q;
        if (z || this.f444m) {
            ImageView imageView = this.f433b;
            if (imageView == null && drawable == null && !this.f444m) {
                return;
            }
            if (imageView == null) {
                m494f();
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
