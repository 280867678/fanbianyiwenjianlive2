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
import p006b.p007a.C0871a;
import p006b.p007a.C0876f;
import p006b.p007a.C0877g;
import p006b.p007a.C0880j;
import p006b.p028g.p038l.C1158w;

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
        this(context, attributeSet, C0871a.f4204E);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C0242g0 m26735v = C0242g0.m26735v(getContext(), attributeSet, C0880j.f4520Y1, i, 0);
        this.f441j = m26735v.m26750g(C0880j.f4531a2);
        this.f442k = m26735v.m26743n(C0880j.f4525Z1, -1);
        this.f444m = m26735v.m26756a(C0880j.f4537b2, false);
        this.f443l = context;
        this.f445n = m26735v.m26750g(C0880j.f4542c2);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, C0871a.f4201B, 0);
        this.f446o = obtainStyledAttributes.hasValue(0);
        m26735v.m26734w();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m27265a(View view) {
        m27264b(view, -1);
    }

    /* renamed from: b */
    private void m27264b(View view, int i) {
        LinearLayout linearLayout = this.f440i;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    /* renamed from: c */
    private void m27263c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C0877g.f4366j, (ViewGroup) this, false);
        this.f436e = checkBox;
        m27265a(checkBox);
    }

    /* renamed from: f */
    private void m27262f() {
        ImageView imageView = (ImageView) getInflater().inflate(C0877g.f4367k, (ViewGroup) this, false);
        this.f433b = imageView;
        m27264b(imageView, 0);
    }

    /* renamed from: g */
    private void m27261g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C0877g.f4369m, (ViewGroup) this, false);
        this.f434c = radioButton;
        m27265a(radioButton);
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
    public boolean mo10381d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: e */
    public void mo10380e(C0130i c0130i, int i) {
        this.f432a = c0130i;
        setVisibility(c0130i.isVisible() ? 0 : 8);
        setTitle(c0130i.m27169i(this));
        setCheckable(c0130i.isCheckable());
        m27260h(c0130i.m27177A(), c0130i.m27171g());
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
    public void m27260h(boolean z, char c) {
        int i = (!z || !this.f432a.m27177A()) ? 8 : 0;
        if (i == 0) {
            this.f437f.setText(this.f432a.m27170h());
        }
        if (this.f437f.getVisibility() != i) {
            this.f437f.setVisibility(i);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        C1158w.m22566r0(this, this.f441j);
        TextView textView = (TextView) findViewById(C0876f.f4327S);
        this.f435d = textView;
        int i = this.f442k;
        if (i != -1) {
            textView.setTextAppearance(this.f443l, i);
        }
        this.f437f = (TextView) findViewById(C0876f.f4320L);
        ImageView imageView = (ImageView) findViewById(C0876f.f4323O);
        this.f438g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f445n);
        }
        this.f439h = (ImageView) findViewById(C0876f.f4351u);
        this.f440i = (LinearLayout) findViewById(C0876f.f4343m);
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
        if (this.f432a.m27165m()) {
            if (this.f434c == null) {
                m27261g();
            }
            compoundButton = this.f434c;
            compoundButton2 = this.f436e;
        } else {
            if (this.f436e == null) {
                m27263c();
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
        if (this.f432a.m27165m()) {
            if (this.f434c == null) {
                m27261g();
            }
            compoundButton = this.f434c;
        } else {
            if (this.f436e == null) {
                m27263c();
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
        boolean z = this.f432a.m27152z() || this.f448q;
        if (z || this.f444m) {
            ImageView imageView = this.f433b;
            if (imageView == null && drawable == null && !this.f444m) {
                return;
            }
            if (imageView == null) {
                m27262f();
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
