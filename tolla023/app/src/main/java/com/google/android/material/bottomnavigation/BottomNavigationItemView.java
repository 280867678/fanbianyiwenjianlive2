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
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.widget.C0248i0;
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.C0507i;
import p006b.p028g.p038l.C1154s;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2576e;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.p171n.C2595a;
import p063c.p120j.p121a.p168b.p171n.C2599b;

/* loaded from: classes.dex */
public class BottomNavigationItemView extends FrameLayout implements AbstractC0143n.AbstractC0144a {

    /* renamed from: a */
    private static final int[] f18311a = {16842912};

    /* renamed from: b */
    private final int f18312b;

    /* renamed from: c */
    private float f18313c;

    /* renamed from: d */
    private float f18314d;

    /* renamed from: e */
    private float f18315e;

    /* renamed from: f */
    private int f18316f;

    /* renamed from: g */
    private boolean f18317g;

    /* renamed from: h */
    private ImageView f18318h;

    /* renamed from: i */
    private final ViewGroup f18319i;

    /* renamed from: j */
    private final TextView f18320j;

    /* renamed from: k */
    private final TextView f18321k;

    /* renamed from: l */
    private int f18322l;

    /* renamed from: m */
    private C0130i f18323m;

    /* renamed from: n */
    private ColorStateList f18324n;

    /* renamed from: o */
    private Drawable f18325o;

    /* renamed from: p */
    private Drawable f18326p;

    /* renamed from: q */
    private C2595a f18327q;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationItemView$a */
    /* loaded from: classes.dex */
    class View$OnLayoutChangeListenerC4769a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC4769a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (BottomNavigationItemView.this.f18318h.getVisibility() == 0) {
                BottomNavigationItemView bottomNavigationItemView = BottomNavigationItemView.this;
                bottomNavigationItemView.m11210m(bottomNavigationItemView.f18318h);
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
        this.f18322l = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(C2579h.f11112a, (ViewGroup) this, true);
        setBackgroundResource(C2576e.f11036a);
        this.f18312b = resources.getDimensionPixelSize(C2575d.f11005h);
        this.f18318h = (ImageView) findViewById(C2577f.f11086i);
        ViewGroup viewGroup = (ViewGroup) findViewById(C2577f.f11088j);
        this.f18319i = viewGroup;
        TextView textView = (TextView) findViewById(C2577f.f11067X);
        this.f18320j = textView;
        TextView textView2 = (TextView) findViewById(C2577f.f11089k);
        this.f18321k = textView2;
        viewGroup.setTag(C2577f.f11064U, Integer.valueOf(viewGroup.getPaddingBottom()));
        C1158w.m22552y0(textView, 2);
        C1158w.m22552y0(textView2, 2);
        setFocusable(true);
        m11218c(textView.getTextSize(), textView2.getTextSize());
        ImageView imageView = this.f18318h;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC4769a());
        }
    }

    /* renamed from: c */
    private void m11218c(float f, float f2) {
        this.f18313c = f - f2;
        this.f18314d = (f2 * 1.0f) / f;
        this.f18315e = (f * 1.0f) / f2;
    }

    /* renamed from: f */
    private FrameLayout m11217f(View view) {
        ImageView imageView = this.f18318h;
        if (view != imageView || !C2599b.f11814a) {
            return null;
        }
        return (FrameLayout) imageView.getParent();
    }

    /* renamed from: g */
    private boolean m11216g() {
        return this.f18327q != null;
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
    private static void m11214i(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: j */
    private static void m11213j(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    /* renamed from: k */
    private void m11212k(View view) {
        if (m11216g() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            C2599b.m17692a(this.f18327q, view, m11217f(view));
        }
    }

    /* renamed from: l */
    private void m11211l(View view) {
        if (!m11216g()) {
            return;
        }
        if (view != null) {
            setClipChildren(true);
            setClipToPadding(true);
            C2599b.m17689d(this.f18327q, view);
        }
        this.f18327q = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m11210m(View view) {
        if (!m11216g()) {
            return;
        }
        C2599b.m17688e(this.f18327q, view, m11217f(view));
    }

    /* renamed from: n */
    private static void m11209n(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: d */
    public boolean mo10381d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: e */
    public void mo10380e(C0130i c0130i, int i) {
        this.f18323m = c0130i;
        setCheckable(c0130i.isCheckable());
        setChecked(c0130i.isChecked());
        setEnabled(c0130i.isEnabled());
        setIcon(c0130i.getIcon());
        setTitle(c0130i.getTitle());
        setId(c0130i.getItemId());
        if (!TextUtils.isEmpty(c0130i.getContentDescription())) {
            setContentDescription(c0130i.getContentDescription());
        }
        C0248i0.m26709a(this, !TextUtils.isEmpty(c0130i.getTooltipText()) ? c0130i.getTooltipText() : c0130i.getTitle());
        setVisibility(c0130i.isVisible() ? 0 : 8);
    }

    C2595a getBadge() {
        return this.f18327q;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    public C0130i getItemData() {
        return this.f18323m;
    }

    public int getItemPosition() {
        return this.f18322l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m11215h() {
        m11211l(this.f18318h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0130i c0130i = this.f18323m;
        if (c0130i != null && c0130i.isCheckable() && this.f18323m.isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18311a);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2595a c2595a = this.f18327q;
        if (c2595a != null && c2595a.isVisible()) {
            CharSequence title = this.f18323m.getTitle();
            if (!TextUtils.isEmpty(this.f18323m.getContentDescription())) {
                title = this.f18323m.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f18327q.m17734h()));
        }
        C1124c m22784H0 = C1124c.m22784H0(accessibilityNodeInfo);
        m22784H0.m22754f0(C1124c.C1127c.m22707a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            m22784H0.m22758d0(false);
            m22784H0.m22772T(C1124c.C1125a.f5722e);
        }
        m22784H0.m22720w0(getResources().getString(C2581j.f11150h));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBadge(C2595a c2595a) {
        this.f18327q = c2595a;
        ImageView imageView = this.f18318h;
        if (imageView != null) {
            m11212k(imageView);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0067, code lost:
        if (r9 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0069, code lost:
        m11214i(r8.f18318h, (int) (r8.f18312b + r8.f18313c), 49);
        m11213j(r8.f18321k, 1.0f, 1.0f, 0);
        r0 = r8.f18320j;
        r1 = r8.f18314d;
        m11213j(r0, r1, r1, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0082, code lost:
        m11214i(r8.f18318h, r8.f18312b, 49);
        r0 = r8.f18321k;
        r1 = r8.f18315e;
        m11213j(r0, r1, r1, 4);
        m11213j(r8.f18320j, 1.0f, 1.0f, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009a, code lost:
        if (r9 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009c, code lost:
        m11214i(r0, r1, 49);
        r0 = r8.f18319i;
        m11209n(r0, ((java.lang.Integer) r0.getTag(p063c.p120j.p121a.p168b.C2577f.f11064U)).intValue());
        r8.f18321k.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c3, code lost:
        r8.f18320j.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b6, code lost:
        m11214i(r0, r1, 17);
        m11209n(r8.f18319i, 0);
        r8.f18321k.setVisibility(4);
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
        TextView textView = this.f18321k;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f18321k;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f18320j;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f18320j;
        textView4.setPivotY(textView4.getBaseline());
        int i2 = this.f18316f;
        if (i2 != -1) {
            if (i2 == 0) {
                imageView = this.f18318h;
                i = this.f18312b;
            } else if (i2 == 1) {
                ViewGroup viewGroup = this.f18319i;
                m11209n(viewGroup, ((Integer) viewGroup.getTag(C2577f.f11064U)).intValue());
            } else if (i2 == 2) {
                m11214i(this.f18318h, this.f18312b, 17);
                this.f18321k.setVisibility(8);
                this.f18320j.setVisibility(8);
            }
        } else if (this.f18317g) {
            imageView = this.f18318h;
            i = this.f18312b;
        } else {
            ViewGroup viewGroup2 = this.f18319i;
            m11209n(viewGroup2, ((Integer) viewGroup2.getTag(C2577f.f11064U)).intValue());
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f18320j.setEnabled(z);
        this.f18321k.setEnabled(z);
        this.f18318h.setEnabled(z);
        C1158w.m22635F0(this, z ? C1154s.m22648b(getContext(), 1002) : null);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f18325o) {
            return;
        }
        this.f18325o = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = C0485a.m25572r(drawable).mutate();
            this.f18326p = drawable;
            ColorStateList colorStateList = this.f18324n;
            if (colorStateList != null) {
                C0485a.m25575o(drawable, colorStateList);
            }
        }
        this.f18318h.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18318h.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f18318h.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f18324n = colorStateList;
        if (this.f18323m == null || (drawable = this.f18326p) == null) {
            return;
        }
        C0485a.m25575o(drawable, colorStateList);
        this.f18326p.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : C0464b.m25680d(getContext(), i));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        C1158w.m22566r0(this, drawable);
    }

    public void setItemPosition(int i) {
        this.f18322l = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f18316f != i) {
            this.f18316f = i;
            C0130i c0130i = this.f18323m;
            if (!(c0130i != null)) {
                return;
            }
            setChecked(c0130i.isChecked());
        }
    }

    public void setShifting(boolean z) {
        if (this.f18317g != z) {
            this.f18317g = z;
            C0130i c0130i = this.f18323m;
            if (!(c0130i != null)) {
                return;
            }
            setChecked(c0130i.isChecked());
        }
    }

    public void setTextAppearanceActive(int i) {
        C0507i.m25457q(this.f18321k, i);
        m11218c(this.f18320j.getTextSize(), this.f18321k.getTextSize());
    }

    public void setTextAppearanceInactive(int i) {
        C0507i.m25457q(this.f18320j, i);
        m11218c(this.f18320j.getTextSize(), this.f18321k.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f18320j.setTextColor(colorStateList);
            this.f18321k.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f18320j.setText(charSequence);
        this.f18321k.setText(charSequence);
        C0130i c0130i = this.f18323m;
        if (c0130i == null || TextUtils.isEmpty(c0130i.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C0130i c0130i2 = this.f18323m;
        if (c0130i2 != null && !TextUtils.isEmpty(c0130i2.getTooltipText())) {
            charSequence = this.f18323m.getTooltipText();
        }
        C0248i0.m26709a(this, charSequence);
    }
}
