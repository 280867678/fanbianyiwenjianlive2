package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.view.menu.C0120i;
import androidx.appcompat.widget.C0237i0;
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.C0496i;
import p006b.p028g.p038l.C1128s;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2534e;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.p169n.C2553a;
import p063c.p118i.p119a.p166b.p169n.C2557b;

/* loaded from: classes.dex */
public class BottomNavigationItemView extends FrameLayout implements AbstractC0133n.AbstractC0134a {

    /* renamed from: a */
    private static final int[] f18125a = {16842912};

    /* renamed from: b */
    private final int f18126b;

    /* renamed from: c */
    private float f18127c;

    /* renamed from: d */
    private float f18128d;

    /* renamed from: e */
    private float f18129e;

    /* renamed from: f */
    private int f18130f;

    /* renamed from: g */
    private boolean f18131g;

    /* renamed from: h */
    private ImageView f18132h;

    /* renamed from: i */
    private final ViewGroup f18133i;

    /* renamed from: j */
    private final TextView f18134j;

    /* renamed from: k */
    private final TextView f18135k;

    /* renamed from: l */
    private int f18136l;

    /* renamed from: m */
    private C0120i f18137m;

    /* renamed from: n */
    private ColorStateList f18138n;

    /* renamed from: o */
    private Drawable f18139o;

    /* renamed from: p */
    private Drawable f18140p;

    /* renamed from: q */
    private C2553a f18141q;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationItemView$a */
    /* loaded from: classes.dex */
    class View$OnLayoutChangeListenerC4674a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC4674a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (BottomNavigationItemView.this.f18132h.getVisibility() == 0) {
                BottomNavigationItemView bottomNavigationItemView = BottomNavigationItemView.this;
                bottomNavigationItemView.m20601m(bottomNavigationItemView.f18132h);
            }
        }
    }

    public BottomNavigationItemView(Context context) {
        this(context, null);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18136l = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(C2537h.f11078a, (ViewGroup) this, true);
        setBackgroundResource(C2534e.f11002a);
        this.f18126b = resources.getDimensionPixelSize(C2533d.f10971h);
        this.f18132h = (ImageView) findViewById(C2535f.f11052i);
        ViewGroup viewGroup = (ViewGroup) findViewById(C2535f.f11054j);
        this.f18133i = viewGroup;
        TextView textView = (TextView) findViewById(C2535f.f11033X);
        this.f18134j = textView;
        TextView textView2 = (TextView) findViewById(C2535f.f11055k);
        this.f18135k = textView2;
        viewGroup.setTag(C2535f.f11030U, Integer.valueOf(viewGroup.getPaddingBottom()));
        C1132w.m6341y0(textView, 2);
        C1132w.m6341y0(textView2, 2);
        setFocusable(true);
        m20594c(textView.getTextSize(), textView2.getTextSize());
        ImageView imageView = this.f18132h;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC4674a());
        }
    }

    /* renamed from: c */
    private void m20594c(float f, float f2) {
        this.f18127c = f - f2;
        this.f18128d = (f2 * 1.0f) / f;
        this.f18129e = (f * 1.0f) / f2;
    }

    /* renamed from: f */
    private FrameLayout m20595f(View view) {
        ImageView imageView = this.f18132h;
        if (view != imageView || !C2557b.f11780a) {
            return null;
        }
        return (FrameLayout) imageView.getParent();
    }

    /* renamed from: g */
    private boolean m20596g() {
        return this.f18141q != null;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < indexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof BottomNavigationItemView) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: i */
    private static void m20597i(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: j */
    private static void m20598j(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    /* renamed from: k */
    private void m20599k(View view) {
        if (m20596g() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            C2557b.m12731a(this.f18141q, view, m20595f(view));
        }
    }

    /* renamed from: l */
    private void m20600l(View view) {
        if (!m20596g()) {
            return;
        }
        if (view != null) {
            setClipChildren(true);
            setClipToPadding(true);
            C2557b.m12734d(this.f18141q, view);
        }
        this.f18141q = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m20601m(View view) {
        if (!m20596g()) {
            return;
        }
        C2557b.m12735e(this.f18141q, view, m20595f(view));
    }

    /* renamed from: n */
    private static void m20602n(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: d */
    public boolean mo442d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: e */
    public void mo443e(C0120i c0120i, int i) {
        this.f18137m = c0120i;
        setCheckable(c0120i.isCheckable());
        setChecked(c0120i.isChecked());
        setEnabled(c0120i.isEnabled());
        setIcon(c0120i.getIcon());
        setTitle(c0120i.getTitle());
        setId(c0120i.getItemId());
        if (!TextUtils.isEmpty(c0120i.getContentDescription())) {
            setContentDescription(c0120i.getContentDescription());
        }
        C0237i0.m1265a(this, !TextUtils.isEmpty(c0120i.getTooltipText()) ? c0120i.getTooltipText() : c0120i.getTitle());
        setVisibility(c0120i.isVisible() ? 0 : 8);
    }

    C2553a getBadge() {
        return this.f18141q;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    public C0120i getItemData() {
        return this.f18137m;
    }

    public int getItemPosition() {
        return this.f18136l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo16356h() {
        m20600l(this.f18132h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0120i c0120i = this.f18137m;
        if (c0120i != null && c0120i.isCheckable() && this.f18137m.isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18125a);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2553a c2553a = this.f18141q;
        if (c2553a != null && c2553a.isVisible()) {
            CharSequence title = this.f18137m.getTitle();
            if (!TextUtils.isEmpty(this.f18137m.getContentDescription())) {
                title = this.f18137m.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f18141q.mo9209h()));
        }
        C1098c m6090H0 = C1098c.m6090H0(accessibilityNodeInfo);
        m6090H0.mo6024f0(C1098c.C1101c.m6181a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            m6090H0.mo6020d0(false);
            m6090H0.mo6008T(C1098c.C1099a.f5731e);
        }
        m6090H0.mo6053w0(getResources().getString(C2539j.f11116h));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBadge(C2553a c2553a) {
        this.f18141q = c2553a;
        ImageView imageView = this.f18132h;
        if (imageView != null) {
            m20599k(imageView);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0067, code lost:
        if (r9 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0069, code lost:
        m20597i(r8.f18132h, (int) (r8.f18126b + r8.f18127c), 49);
        m20598j(r8.f18135k, 1.0f, 1.0f, 0);
        r0 = r8.f18134j;
        r1 = r8.f18128d;
        m20598j(r0, r1, r1, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0082, code lost:
        m20597i(r8.f18132h, r8.f18126b, 49);
        r0 = r8.f18135k;
        r1 = r8.f18129e;
        m20598j(r0, r1, r1, 4);
        m20598j(r8.f18134j, 1.0f, 1.0f, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009a, code lost:
        if (r9 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009c, code lost:
        m20597i(r0, r1, 49);
        r0 = r8.f18133i;
        m20602n(r0, ((java.lang.Integer) r0.getTag(p063c.p118i.p119a.p166b.C2535f.f11030U)).intValue());
        r8.f18135k.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c3, code lost:
        r8.f18134j.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b6, code lost:
        m20597i(r0, r1, 17);
        m20602n(r8.f18133i, 0);
        r8.f18135k.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d1, code lost:
        if (r9 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e5, code lost:
        if (r9 != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setChecked(boolean z) {
        ImageView imageView;
        int i;
        TextView textView = this.f18135k;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f18135k;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f18134j;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f18134j;
        textView4.setPivotY(textView4.getBaseline());
        int i2 = this.f18130f;
        if (i2 != -1) {
            if (i2 == 0) {
                imageView = this.f18132h;
                i = this.f18126b;
            } else if (i2 == 1) {
                ViewGroup viewGroup = this.f18133i;
                m20602n(viewGroup, ((Integer) viewGroup.getTag(C2535f.f11030U)).intValue());
            } else if (i2 == 2) {
                m20597i(this.f18132h, this.f18126b, 17);
                this.f18135k.setVisibility(8);
                this.f18134j.setVisibility(8);
            }
        } else if (this.f18131g) {
            imageView = this.f18132h;
            i = this.f18126b;
        } else {
            ViewGroup viewGroup2 = this.f18133i;
            m20602n(viewGroup2, ((Integer) viewGroup2.getTag(C2535f.f11030U)).intValue());
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f18134j.setEnabled(z);
        this.f18135k.setEnabled(z);
        this.f18132h.setEnabled(z);
        C1132w.m6258F0(this, z ? C1128s.m6244b(getContext(), 1002) : null);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f18139o) {
            return;
        }
        this.f18139o = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = C0474a.m2578r(drawable).mutate();
            this.f18140p = drawable;
            ColorStateList colorStateList = this.f18138n;
            if (colorStateList != null) {
                C0474a.m2575o(drawable, colorStateList);
            }
        }
        this.f18132h.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18132h.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f18132h.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f18138n = colorStateList;
        if (this.f18137m == null || (drawable = this.f18140p) == null) {
            return;
        }
        C0474a.m2575o(drawable, colorStateList);
        this.f18140p.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : C0453b.m2468d(getContext(), i));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        C1132w.m6327r0(this, drawable);
    }

    public void setItemPosition(int i) {
        this.f18136l = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f18130f != i) {
            this.f18130f = i;
            C0120i c0120i = this.f18137m;
            if (!(c0120i != null)) {
                return;
            }
            setChecked(c0120i.isChecked());
        }
    }

    public void setShifting(boolean z) {
        if (this.f18131g != z) {
            this.f18131g = z;
            C0120i c0120i = this.f18137m;
            if (!(c0120i != null)) {
                return;
            }
            setChecked(c0120i.isChecked());
        }
    }

    public void setTextAppearanceActive(int i) {
        C0496i.m2708q(this.f18135k, i);
        m20594c(this.f18134j.getTextSize(), this.f18135k.getTextSize());
    }

    public void setTextAppearanceInactive(int i) {
        C0496i.m2708q(this.f18134j, i);
        m20594c(this.f18134j.getTextSize(), this.f18135k.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f18134j.setTextColor(colorStateList);
            this.f18135k.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f18134j.setText(charSequence);
        this.f18135k.setText(charSequence);
        C0120i c0120i = this.f18137m;
        if (c0120i == null || TextUtils.isEmpty(c0120i.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C0120i c0120i2 = this.f18137m;
        if (c0120i2 != null && !TextUtils.isEmpty(c0120i2.getTooltipText())) {
            charSequence = this.f18137m.getTooltipText();
        }
        C0237i0.m1265a(this, charSequence);
    }
}
