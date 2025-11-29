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
import p006b.p028g.p038l.C1146s;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2552e;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.p169n.C2571a;
import p063c.p118i.p119a.p166b.p169n.C2575b;

/* loaded from: classes.dex */
public class BottomNavigationItemView extends FrameLayout implements AbstractC0143n.AbstractC0144a {

    /* renamed from: a */
    private static final int[] f18138a = {16842912};

    /* renamed from: b */
    private final int f18139b;

    /* renamed from: c */
    private float f18140c;

    /* renamed from: d */
    private float f18141d;

    /* renamed from: e */
    private float f18142e;

    /* renamed from: f */
    private int f18143f;

    /* renamed from: g */
    private boolean f18144g;

    /* renamed from: h */
    private ImageView f18145h;

    /* renamed from: i */
    private final ViewGroup f18146i;

    /* renamed from: j */
    private final TextView f18147j;

    /* renamed from: k */
    private final TextView f18148k;

    /* renamed from: l */
    private int f18149l;

    /* renamed from: m */
    private C0130i f18150m;

    /* renamed from: n */
    private ColorStateList f18151n;

    /* renamed from: o */
    private Drawable f18152o;

    /* renamed from: p */
    private Drawable f18153p;

    /* renamed from: q */
    private C2571a f18154q;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationItemView$a */
    /* loaded from: classes.dex */
    class View$OnLayoutChangeListenerC4696a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC4696a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (BottomNavigationItemView.this.f18145h.getVisibility() == 0) {
                BottomNavigationItemView bottomNavigationItemView = BottomNavigationItemView.this;
                bottomNavigationItemView.m10300m(bottomNavigationItemView.f18145h);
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
        this.f18149l = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(C2555h.f11084a, (ViewGroup) this, true);
        setBackgroundResource(C2552e.f11008a);
        this.f18139b = resources.getDimensionPixelSize(C2551d.f10977h);
        this.f18145h = (ImageView) findViewById(C2553f.f11058i);
        ViewGroup viewGroup = (ViewGroup) findViewById(C2553f.f11060j);
        this.f18146i = viewGroup;
        TextView textView = (TextView) findViewById(C2553f.f11039X);
        this.f18147j = textView;
        TextView textView2 = (TextView) findViewById(C2553f.f11061k);
        this.f18148k = textView2;
        viewGroup.setTag(C2553f.f11036U, Integer.valueOf(viewGroup.getPaddingBottom()));
        C1150w.m21507y0(textView, 2);
        C1150w.m21507y0(textView2, 2);
        setFocusable(true);
        m10308c(textView.getTextSize(), textView2.getTextSize());
        ImageView imageView = this.f18145h;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC4696a());
        }
    }

    /* renamed from: c */
    private void m10308c(float f, float f2) {
        this.f18140c = f - f2;
        this.f18141d = (f2 * 1.0f) / f;
        this.f18142e = (f * 1.0f) / f2;
    }

    /* renamed from: f */
    private FrameLayout m10307f(View view) {
        ImageView imageView = this.f18145h;
        if (view != imageView || !C2575b.f11786a) {
            return null;
        }
        return (FrameLayout) imageView.getParent();
    }

    /* renamed from: g */
    private boolean m10306g() {
        return this.f18154q != null;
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
    private static void m10304i(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: j */
    private static void m10303j(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    /* renamed from: k */
    private void m10302k(View view) {
        if (m10306g() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            C2575b.m16685a(this.f18154q, view, m10307f(view));
        }
    }

    /* renamed from: l */
    private void m10301l(View view) {
        if (!m10306g()) {
            return;
        }
        if (view != null) {
            setClipChildren(true);
            setClipToPadding(true);
            C2575b.m16682d(this.f18154q, view);
        }
        this.f18154q = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m10300m(View view) {
        if (!m10306g()) {
            return;
        }
        C2575b.m16681e(this.f18154q, view, m10307f(view));
    }

    /* renamed from: n */
    private static void m10299n(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: d */
    public boolean mo9471d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: e */
    public void mo9470e(C0130i c0130i, int i) {
        this.f18150m = c0130i;
        setCheckable(c0130i.isCheckable());
        setChecked(c0130i.isChecked());
        setEnabled(c0130i.isEnabled());
        setIcon(c0130i.getIcon());
        setTitle(c0130i.getTitle());
        setId(c0130i.getItemId());
        if (!TextUtils.isEmpty(c0130i.getContentDescription())) {
            setContentDescription(c0130i.getContentDescription());
        }
        C0248i0.m25674a(this, !TextUtils.isEmpty(c0130i.getTooltipText()) ? c0130i.getTooltipText() : c0130i.getTitle());
        setVisibility(c0130i.isVisible() ? 0 : 8);
    }

    C2571a getBadge() {
        return this.f18154q;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    public C0130i getItemData() {
        return this.f18150m;
    }

    public int getItemPosition() {
        return this.f18149l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m10305h() {
        m10301l(this.f18145h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0130i c0130i = this.f18150m;
        if (c0130i != null && c0130i.isCheckable() && this.f18150m.isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18138a);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2571a c2571a = this.f18154q;
        if (c2571a != null && c2571a.isVisible()) {
            CharSequence title = this.f18150m.getTitle();
            if (!TextUtils.isEmpty(this.f18150m.getContentDescription())) {
                title = this.f18150m.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f18154q.m16727h()));
        }
        C1116c m21739H0 = C1116c.m21739H0(accessibilityNodeInfo);
        m21739H0.m21709f0(C1116c.C1119c.m21662a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            m21739H0.m21713d0(false);
            m21739H0.m21727T(C1116c.C1117a.f5737e);
        }
        m21739H0.m21675w0(getResources().getString(C2557j.f11122h));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBadge(C2571a c2571a) {
        this.f18154q = c2571a;
        ImageView imageView = this.f18145h;
        if (imageView != null) {
            m10302k(imageView);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0067, code lost:
        if (r9 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0069, code lost:
        m10304i(r8.f18145h, (int) (r8.f18139b + r8.f18140c), 49);
        m10303j(r8.f18148k, 1.0f, 1.0f, 0);
        r0 = r8.f18147j;
        r1 = r8.f18141d;
        m10303j(r0, r1, r1, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0082, code lost:
        m10304i(r8.f18145h, r8.f18139b, 49);
        r0 = r8.f18148k;
        r1 = r8.f18142e;
        m10303j(r0, r1, r1, 4);
        m10303j(r8.f18147j, 1.0f, 1.0f, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009a, code lost:
        if (r9 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009c, code lost:
        m10304i(r0, r1, 49);
        r0 = r8.f18146i;
        m10299n(r0, ((java.lang.Integer) r0.getTag(p063c.p118i.p119a.p166b.C2553f.f11036U)).intValue());
        r8.f18148k.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c3, code lost:
        r8.f18147j.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b6, code lost:
        m10304i(r0, r1, 17);
        m10299n(r8.f18146i, 0);
        r8.f18148k.setVisibility(4);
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
        TextView textView = this.f18148k;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f18148k;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f18147j;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f18147j;
        textView4.setPivotY(textView4.getBaseline());
        int i2 = this.f18143f;
        if (i2 != -1) {
            if (i2 == 0) {
                imageView = this.f18145h;
                i = this.f18139b;
            } else if (i2 == 1) {
                ViewGroup viewGroup = this.f18146i;
                m10299n(viewGroup, ((Integer) viewGroup.getTag(C2553f.f11036U)).intValue());
            } else if (i2 == 2) {
                m10304i(this.f18145h, this.f18139b, 17);
                this.f18148k.setVisibility(8);
                this.f18147j.setVisibility(8);
            }
        } else if (this.f18144g) {
            imageView = this.f18145h;
            i = this.f18139b;
        } else {
            ViewGroup viewGroup2 = this.f18146i;
            m10299n(viewGroup2, ((Integer) viewGroup2.getTag(C2553f.f11036U)).intValue());
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f18147j.setEnabled(z);
        this.f18148k.setEnabled(z);
        this.f18145h.setEnabled(z);
        C1150w.m21590F0(this, z ? C1146s.m21603b(getContext(), 1002) : null);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f18152o) {
            return;
        }
        this.f18152o = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = C0485a.m24537r(drawable).mutate();
            this.f18153p = drawable;
            ColorStateList colorStateList = this.f18151n;
            if (colorStateList != null) {
                C0485a.m24540o(drawable, colorStateList);
            }
        }
        this.f18145h.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18145h.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f18145h.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f18151n = colorStateList;
        if (this.f18150m == null || (drawable = this.f18153p) == null) {
            return;
        }
        C0485a.m24540o(drawable, colorStateList);
        this.f18153p.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : C0464b.m24645d(getContext(), i));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        C1150w.m21521r0(this, drawable);
    }

    public void setItemPosition(int i) {
        this.f18149l = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f18143f != i) {
            this.f18143f = i;
            C0130i c0130i = this.f18150m;
            if (!(c0130i != null)) {
                return;
            }
            setChecked(c0130i.isChecked());
        }
    }

    public void setShifting(boolean z) {
        if (this.f18144g != z) {
            this.f18144g = z;
            C0130i c0130i = this.f18150m;
            if (!(c0130i != null)) {
                return;
            }
            setChecked(c0130i.isChecked());
        }
    }

    public void setTextAppearanceActive(int i) {
        C0507i.m24422q(this.f18148k, i);
        m10308c(this.f18147j.getTextSize(), this.f18148k.getTextSize());
    }

    public void setTextAppearanceInactive(int i) {
        C0507i.m24422q(this.f18147j, i);
        m10308c(this.f18147j.getTextSize(), this.f18148k.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f18147j.setTextColor(colorStateList);
            this.f18148k.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f18147j.setText(charSequence);
        this.f18148k.setText(charSequence);
        C0130i c0130i = this.f18150m;
        if (c0130i == null || TextUtils.isEmpty(c0130i.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C0130i c0130i2 = this.f18150m;
        if (c0130i2 != null && !TextUtils.isEmpty(c0130i2.getTooltipText())) {
            charSequence = this.f18150m.getTooltipText();
        }
        C0248i0.m25674a(this, charSequence);
    }
}
