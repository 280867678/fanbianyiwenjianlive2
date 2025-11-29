package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.ThemeEnforcement;
import tencent.p427n0.C3330d;
import tencent.p427n0.C3331e;
import tencent.p427n0.Pools;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p497p8.RippleUtils;
import tencent.p552r1.PagerAdapter;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p683v8.ElasticTabIndicatorInterpolator;
import tencent.p683v8.TabIndicatorInterpolator;
import tencent.p744x7.BadgeDrawable;
import tencent.p744x7.BadgeUtils;
import tencent.p745x8.MaterialThemeOverlay;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@ViewPager.AbstractC0225e
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: d0 */
    public static final Pools<C0431g> f2386d0 = new C3331e(16);

    /* renamed from: A */
    public boolean f2387A;

    /* renamed from: B */
    public boolean f2388B;

    /* renamed from: C */
    public int f2389C;

    /* renamed from: D */
    public boolean f2390D;

    /* renamed from: O */
    public TabIndicatorInterpolator f2391O;

    /* renamed from: P */
    public AbstractC0425c f2392P;

    /* renamed from: Q */
    public final ArrayList<AbstractC0425c> f2393Q;

    /* renamed from: R */
    public AbstractC0425c f2394R;

    /* renamed from: S */
    public ValueAnimator f2395S;

    /* renamed from: T */
    public ViewPager f2396T;

    /* renamed from: U */
    public PagerAdapter f2397U;

    /* renamed from: V */
    public DataSetObserver f2398V;

    /* renamed from: W */
    public C0432h f2399W;

    /* renamed from: a */
    public final ArrayList<C0431g> f2400a;

    /* renamed from: a0 */
    public C0424b f2401a0;

    /* renamed from: b */
    public C0431g f2402b;

    /* renamed from: b0 */
    public boolean f2403b0;

    /* renamed from: c */
    public final C0428f f2404c;

    /* renamed from: c0 */
    public final Pools<TabView> f2405c0;

    /* renamed from: d */
    public int f2406d;

    /* renamed from: e */
    public int f2407e;

    /* renamed from: f */
    public int f2408f;

    /* renamed from: g */
    public int f2409g;

    /* renamed from: h */
    public int f2410h;

    /* renamed from: i */
    public ColorStateList f2411i;

    /* renamed from: j */
    public ColorStateList f2412j;

    /* renamed from: k */
    public ColorStateList f2413k;

    /* renamed from: l */
    public Drawable f2414l;

    /* renamed from: m */
    public int f2415m;

    /* renamed from: n */
    public PorterDuff.Mode f2416n;

    /* renamed from: o */
    public float f2417o;

    /* renamed from: p */
    public float f2418p;

    /* renamed from: q */
    public final int f2419q;

    /* renamed from: r */
    public int f2420r;

    /* renamed from: s */
    public final int f2421s;

    /* renamed from: t */
    public final int f2422t;

    /* renamed from: u */
    public final int f2423u;

    /* renamed from: v */
    public int f2424v;

    /* renamed from: w */
    public int f2425w;

    /* renamed from: x */
    public int f2426x;

    /* renamed from: y */
    public int f2427y;

    /* renamed from: z */
    public int f2428z;

    /* loaded from: classes.dex */
    public final class TabView extends LinearLayout {

        /* renamed from: k */
        public static final /* synthetic */ int f2429k = 0;

        /* renamed from: a */
        public C0431g f2430a;

        /* renamed from: b */
        public TextView f2431b;

        /* renamed from: c */
        public ImageView f2432c;

        /* renamed from: d */
        public View f2433d;

        /* renamed from: e */
        public BadgeDrawable f2434e;

        /* renamed from: f */
        public View f2435f;

        /* renamed from: g */
        public TextView f2436g;

        /* renamed from: h */
        public ImageView f2437h;

        /* renamed from: i */
        public Drawable f2438i;

        /* renamed from: j */
        public int f2439j = 2;

        public TabView(Context context) {
            super(context);
            m11708g(context);
            int i = TabLayout.this.f2406d;
            int i2 = TabLayout.this.f2407e;
            int i3 = TabLayout.this.f2408f;
            int i4 = TabLayout.this.f2409g;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setPaddingRelative(i, i2, i3, i4);
            setGravity(17);
            setOrientation(!TabLayout.this.f2387A ? 1 : 0);
            setClickable(true);
            setPointerIcon(PointerIcon.getSystemIcon(getContext(), 1002));
        }

        private BadgeDrawable getBadge() {
            return this.f2434e;
        }

        private BadgeDrawable getOrCreateBadge() {
            if (this.f2434e == null) {
                Context context = getContext();
                BadgeDrawable aVar = new BadgeDrawable(context);
                int[] iArr = C5582a.f21241c;
                ThemeEnforcement.m7404a(context, null, R.attr.badgeStyle, 2131755736);
                ThemeEnforcement.m7403b(context, null, iArr, R.attr.badgeStyle, 2131755736, new int[0]);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.badgeStyle, 2131755736);
                aVar.m1267j(obtainStyledAttributes.getInt(4, 4));
                if (obtainStyledAttributes.hasValue(5)) {
                    aVar.m1266k(obtainStyledAttributes.getInt(5, 0));
                }
                aVar.m1270g(AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 0).getDefaultColor());
                if (obtainStyledAttributes.hasValue(2)) {
                    aVar.m1268i(AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 2).getDefaultColor());
                }
                aVar.m1269h(obtainStyledAttributes.getInt(1, 8388661));
                aVar.f25327h.f25346k = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
                aVar.m1264m();
                aVar.f25327h.f25347l = obtainStyledAttributes.getDimensionPixelOffset(6, 0);
                aVar.m1264m();
                obtainStyledAttributes.recycle();
                this.f2434e = aVar;
            }
            m11711d();
            BadgeDrawable aVar2 = this.f2434e;
            if (aVar2 != null) {
                return aVar2;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* renamed from: a */
        public final boolean m11714a() {
            return this.f2434e != null;
        }

        /* renamed from: b */
        public final void m11713b(View view) {
            if (m11714a() && view != null) {
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                }
                BadgeUtils.m1263a(this.f2434e, view, null);
                this.f2433d = view;
            }
        }

        /* renamed from: c */
        public final void m11712c() {
            if (m11714a()) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.f2433d;
                if (view != null) {
                    BadgeUtils.m1262b(this.f2434e, view);
                    this.f2433d = null;
                }
            }
        }

        /* renamed from: d */
        public final void m11711d() {
            C0431g gVar;
            C0431g gVar2;
            if (m11714a()) {
                if (this.f2435f != null) {
                    m11712c();
                    return;
                }
                ImageView imageView = this.f2432c;
                if (imageView == null || (gVar2 = this.f2430a) == null || gVar2.f2448a == null) {
                    if (this.f2431b == null || (gVar = this.f2430a) == null) {
                        m11712c();
                        return;
                    }
                    Objects.requireNonNull(gVar);
                    View view = this.f2433d;
                    TextView textView = this.f2431b;
                    if (view != textView) {
                        m11712c();
                        m11713b(this.f2431b);
                        return;
                    }
                    m11710e(textView);
                } else if (this.f2433d != imageView) {
                    m11712c();
                    m11713b(this.f2432c);
                } else {
                    m11710e(imageView);
                }
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f2438i;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f2438i.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* renamed from: e */
        public final void m11710e(View view) {
            if (m11714a() && view == this.f2433d) {
                BadgeUtils.m1261c(this.f2434e, view, null);
            }
        }

        /* renamed from: f */
        public final void m11709f() {
            Drawable drawable;
            C0431g gVar = this.f2430a;
            Drawable drawable2 = null;
            View view = gVar != null ? gVar.f2452e : null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(view);
                    }
                    addView(view);
                }
                this.f2435f = view;
                TextView textView = this.f2431b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f2432c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f2432c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(16908308);
                this.f2436g = textView2;
                if (textView2 != null) {
                    this.f2439j = textView2.getMaxLines();
                }
                this.f2437h = (ImageView) view.findViewById(16908294);
            } else {
                View view2 = this.f2435f;
                if (view2 != null) {
                    removeView(view2);
                    this.f2435f = null;
                }
                this.f2436g = null;
                this.f2437h = null;
            }
            boolean z = false;
            if (this.f2435f == null) {
                if (this.f2432c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f2432c = imageView2;
                    addView(imageView2, 0);
                }
                if (!(gVar == null || (drawable = gVar.f2448a) == null)) {
                    drawable2 = drawable.mutate();
                }
                if (drawable2 != null) {
                    drawable2.setTintList(TabLayout.this.f2412j);
                    PorterDuff.Mode mode = TabLayout.this.f2416n;
                    if (mode != null) {
                        drawable2.setTintMode(mode);
                    }
                }
                if (this.f2431b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f2431b = textView3;
                    addView(textView3);
                    this.f2439j = this.f2431b.getMaxLines();
                }
                this.f2431b.setTextAppearance(TabLayout.this.f2410h);
                ColorStateList colorStateList = TabLayout.this.f2411i;
                if (colorStateList != null) {
                    this.f2431b.setTextColor(colorStateList);
                }
                m11707h(this.f2431b, this.f2432c);
                m11711d();
                ImageView imageView3 = this.f2432c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new tencent.p683v8.TabLayout(this, imageView3));
                }
                TextView textView4 = this.f2431b;
                if (textView4 != null) {
                    textView4.addOnLayoutChangeListener(new tencent.p683v8.TabLayout(this, textView4));
                }
            } else {
                TextView textView5 = this.f2436g;
                if (!(textView5 == null && this.f2437h == null)) {
                    m11707h(textView5, this.f2437h);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f2450c)) {
                setContentDescription(gVar.f2450c);
            }
            if (gVar != null) {
                TabLayout tabLayout = gVar.f2453f;
                if (tabLayout != null) {
                    if (tabLayout.getSelectedTabPosition() == gVar.f2451d) {
                        z = true;
                    }
                } else {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
            }
            setSelected(z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        /* JADX WARN: Type inference failed for: r5v0, types: [android.widget.LinearLayout, android.view.View, com.google.android.material.tabs.TabLayout$TabView] */
        /* renamed from: g */
        public final void m11708g(Context context) {
            int i = TabLayout.this.f2419q;
            GradientDrawable gradientDrawable = null;
            if (i != 0) {
                Drawable a = AppCompatResources.m7561a(context, i);
                this.f2438i = a;
                if (a != null && a.isStateful()) {
                    this.f2438i.setState(getDrawableState());
                }
            } else {
                this.f2438i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (TabLayout.this.f2413k != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList a2 = RippleUtils.m4941a(TabLayout.this.f2413k);
                boolean z = TabLayout.this.f2390D;
                if (z) {
                    gradientDrawable2 = null;
                }
                if (!z) {
                    gradientDrawable = gradientDrawable3;
                }
                gradientDrawable2 = new RippleDrawable(a2, gradientDrawable2, gradientDrawable);
            }
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setBackground(gradientDrawable2);
            TabLayout.this.invalidate();
        }

        public int getContentHeight() {
            View[] viewArr = {this.f2431b, this.f2432c, this.f2435f};
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getTop()) : view.getTop();
                    i = z ? Math.max(i, view.getBottom()) : view.getBottom();
                    z = true;
                }
            }
            return i - i2;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f2431b, this.f2432c, this.f2435f};
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                    i = z ? Math.max(i, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return i - i2;
        }

        public C0431g getTab() {
            return this.f2430a;
        }

        /* renamed from: h */
        public final void m11707h(TextView textView, ImageView imageView) {
            Drawable drawable;
            C0431g gVar = this.f2430a;
            CharSequence charSequence = null;
            Drawable mutate = (gVar == null || (drawable = gVar.f2448a) == null) ? null : drawable.mutate();
            C0431g gVar2 = this.f2430a;
            CharSequence charSequence2 = gVar2 != null ? gVar2.f2449b : null;
            if (imageView != null) {
                if (mutate != null) {
                    imageView.setImageDrawable(mutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(charSequence2);
            if (textView != null) {
                if (z) {
                    textView.setText(charSequence2);
                    Objects.requireNonNull(this.f2430a);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int A = (!z || imageView.getVisibility() != 0) ? 0 : (int) AnimatorSetCompat.m2380A(getContext(), 8);
                if (TabLayout.this.f2387A) {
                    if (A != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(A);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (A != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = A;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C0431g gVar3 = this.f2430a;
            if (gVar3 != null) {
                charSequence = gVar3.f2450c;
            }
            if (!z) {
                charSequence2 = charSequence;
            }
            setTooltipText(charSequence2);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            BadgeDrawable aVar = this.f2434e;
            if (aVar != null && aVar.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(((Object) contentDescription) + ", " + ((Object) this.f2434e.m1274c()));
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) AccessibilityNodeInfoCompat.C4259c.m5035a(0, 1, this.f2430a.f2451d, 1, false, isSelected()).f16873a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) AccessibilityNodeInfoCompat.C4257a.f16859g.f16868a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R.string.item_view_role_description));
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0093, code lost:
            if (((r0 / r2.getPaint().getTextSize()) * r2.getLineWidth(0)) > ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) goto L31;
         */
        @Override // android.widget.LinearLayout, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onMeasure(int r8, int r9) {
            /*
                r7 = this;
                int r0 = android.view.View.MeasureSpec.getSize(r8)
                int r1 = android.view.View.MeasureSpec.getMode(r8)
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                int r2 = r2.getTabMaxWidth()
                if (r2 <= 0) goto L1e
                if (r1 == 0) goto L14
                if (r0 <= r2) goto L1e
            L14:
                com.google.android.material.tabs.TabLayout r8 = com.google.android.material.tabs.TabLayout.this
                int r8 = r8.f2420r
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r0)
            L1e:
                super.onMeasure(r8, r9)
                android.widget.TextView r0 = r7.f2431b
                if (r0 == 0) goto La5
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                float r0 = r0.f2417o
                int r1 = r7.f2439j
                android.widget.ImageView r2 = r7.f2432c
                r3 = 1
                if (r2 == 0) goto L38
                int r2 = r2.getVisibility()
                if (r2 != 0) goto L38
                r1 = r3
                goto L46
            L38:
                android.widget.TextView r2 = r7.f2431b
                if (r2 == 0) goto L46
                int r2 = r2.getLineCount()
                if (r2 <= r3) goto L46
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                float r0 = r0.f2418p
            L46:
                android.widget.TextView r2 = r7.f2431b
                float r2 = r2.getTextSize()
                android.widget.TextView r4 = r7.f2431b
                int r4 = r4.getLineCount()
                android.widget.TextView r5 = r7.f2431b
                int r5 = r5.getMaxLines()
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L60
                if (r5 < 0) goto La5
                if (r1 == r5) goto La5
            L60:
                com.google.android.material.tabs.TabLayout r5 = com.google.android.material.tabs.TabLayout.this
                int r5 = r5.f2428z
                r6 = 0
                if (r5 != r3) goto L96
                if (r2 <= 0) goto L96
                if (r4 != r3) goto L96
                android.widget.TextView r2 = r7.f2431b
                android.text.Layout r2 = r2.getLayout()
                if (r2 == 0) goto L95
                float r4 = r2.getLineWidth(r6)
                android.text.TextPaint r2 = r2.getPaint()
                float r2 = r2.getTextSize()
                float r2 = r0 / r2
                float r2 = r2 * r4
                int r4 = r7.getMeasuredWidth()
                int r5 = r7.getPaddingLeft()
                int r4 = r4 - r5
                int r5 = r7.getPaddingRight()
                int r4 = r4 - r5
                float r4 = (float) r4
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 <= 0) goto L96
            L95:
                r3 = r6
            L96:
                if (r3 == 0) goto La5
                android.widget.TextView r2 = r7.f2431b
                r2.setTextSize(r6, r0)
                android.widget.TextView r0 = r7.f2431b
                r0.setMaxLines(r1)
                super.onMeasure(r8, r9)
            La5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.TabView.onMeasure(int, int):void");
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f2430a == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            C0431g gVar = this.f2430a;
            TabLayout tabLayout = gVar.f2453f;
            if (tabLayout != null) {
                tabLayout.m11721j(gVar, true);
                return true;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            if (isSelected() != z) {
            }
            super.setSelected(z);
            TextView textView = this.f2431b;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f2432c;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f2435f;
            if (view != null) {
                view.setSelected(z);
            }
        }

        public void setTab(C0431g gVar) {
            if (gVar != this.f2430a) {
                this.f2430a = gVar;
                m11709f();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    /* loaded from: classes.dex */
    public class C0423a implements ValueAnimator.AnimatorUpdateListener {
        public C0423a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    /* loaded from: classes.dex */
    public class C0424b implements ViewPager.AbstractC0229i {

        /* renamed from: a */
        public boolean f2440a;

        public C0424b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0229i
        /* renamed from: a */
        public void mo11706a(ViewPager viewPager, PagerAdapter aVar, PagerAdapter aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f2396T == viewPager) {
                tabLayout.m11720k(aVar2, this.f2440a);
            }
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC0425c<T extends C0431g> {
        /* renamed from: a */
        void mo11699a(T t);

        /* renamed from: b */
        void mo11698b(T t);

        /* renamed from: c */
        void mo11697c(T t);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0426d extends AbstractC0425c<C0431g> {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    /* loaded from: classes.dex */
    public class C0427e extends DataSetObserver {
        public C0427e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m11722i();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m11722i();
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    /* loaded from: classes.dex */
    public class C0428f extends LinearLayout {

        /* renamed from: a */
        public ValueAnimator f2441a;

        /* renamed from: c */
        public float f2443c;

        /* renamed from: b */
        public int f2442b = -1;

        /* renamed from: d */
        public int f2444d = -1;

        /* renamed from: com.google.android.material.tabs.TabLayout$f$a */
        /* loaded from: classes.dex */
        public class C0429a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            public final /* synthetic */ View f2445a;

            /* renamed from: b */
            public final /* synthetic */ View f2446b;

            public C0429a(View view, View view2) {
                this.f2445a = view;
                this.f2446b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C0428f.this.m11703c(this.f2445a, this.f2446b, valueAnimator.getAnimatedFraction());
            }
        }

        /* renamed from: com.google.android.material.tabs.TabLayout$f$b */
        /* loaded from: classes.dex */
        public class C0430b extends AnimatorListenerAdapter {

            /* renamed from: a */
            public final /* synthetic */ int f2447a;

            public C0430b(int i) {
                this.f2447a = i;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C0428f.this.f2442b = this.f2447a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                C0428f.this.f2442b = this.f2447a;
            }
        }

        public C0428f(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* renamed from: a */
        public final void m11705a() {
            View childAt = getChildAt(this.f2442b);
            TabLayout tabLayout = TabLayout.this;
            TabIndicatorInterpolator bVar = tabLayout.f2391O;
            Drawable drawable = tabLayout.f2414l;
            Objects.requireNonNull(bVar);
            RectF a = TabIndicatorInterpolator.m2292a(tabLayout, childAt);
            drawable.setBounds((int) a.left, drawable.getBounds().top, (int) a.right, drawable.getBounds().bottom);
        }

        /* renamed from: b */
        public void m11704b(int i) {
            Rect bounds = TabLayout.this.f2414l.getBounds();
            TabLayout.this.f2414l.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        /* renamed from: c */
        public final void m11703c(View view, View view2, float f) {
            if (view != null && view.getWidth() > 0) {
                TabLayout tabLayout = TabLayout.this;
                tabLayout.f2391O.mo2291b(tabLayout, view, view2, f, tabLayout.f2414l);
            } else {
                Drawable drawable = TabLayout.this.f2414l;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f2414l.getBounds().bottom);
            }
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }

        /* renamed from: d */
        public final void m11702d(boolean z, int i, int i2) {
            View childAt = getChildAt(this.f2442b);
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                m11705a();
                return;
            }
            C0429a aVar = new C0429a(childAt, childAt2);
            if (z) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f2441a = valueAnimator;
                valueAnimator.setInterpolator(AnimationUtils.f22476b);
                valueAnimator.setDuration(i2);
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.addUpdateListener(aVar);
                valueAnimator.addListener(new C0430b(i));
                valueAnimator.start();
                return;
            }
            this.f2441a.removeAllUpdateListeners();
            this.f2441a.addUpdateListener(aVar);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height = TabLayout.this.f2414l.getBounds().height();
            if (height < 0) {
                height = TabLayout.this.f2414l.getIntrinsicHeight();
            }
            int i = TabLayout.this.f2427y;
            int i2 = 0;
            if (i == 0) {
                i2 = getHeight() - height;
                height = getHeight();
            } else if (i == 1) {
                i2 = (getHeight() - height) / 2;
                height = (getHeight() + height) / 2;
            } else if (i != 2) {
                height = i != 3 ? 0 : getHeight();
            }
            if (TabLayout.this.f2414l.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f2414l.getBounds();
                TabLayout.this.f2414l.setBounds(bounds.left, i2, bounds.right, height);
                TabLayout tabLayout = TabLayout.this;
                Drawable drawable = tabLayout.f2414l;
                int i3 = tabLayout.f2415m;
                if (i3 != 0) {
                    drawable.setTint(i3);
                }
                drawable.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.f2441a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m11705a();
            } else {
                m11702d(false, this.f2442b, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                TabLayout tabLayout = TabLayout.this;
                boolean z = true;
                if (tabLayout.f2425w == 1 || tabLayout.f2428z == 2) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (((int) AnimatorSetCompat.m2380A(getContext(), 16)) * 2)) {
                            boolean z2 = false;
                            for (int i5 = 0; i5 < childCount; i5++) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                                if (layoutParams.width != i3 || layoutParams.weight != 0.0f) {
                                    layoutParams.width = i3;
                                    layoutParams.weight = 0.0f;
                                    z2 = true;
                                }
                            }
                            z = z2;
                        } else {
                            TabLayout tabLayout2 = TabLayout.this;
                            tabLayout2.f2425w = 0;
                            tabLayout2.m11715p(false);
                        }
                        if (z) {
                            super.onMeasure(i, i2);
                        }
                    }
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    /* loaded from: classes.dex */
    public static class C0431g {

        /* renamed from: a */
        public Drawable f2448a;

        /* renamed from: b */
        public CharSequence f2449b;

        /* renamed from: c */
        public CharSequence f2450c;

        /* renamed from: e */
        public View f2452e;

        /* renamed from: f */
        public TabLayout f2453f;

        /* renamed from: g */
        public TabView f2454g;

        /* renamed from: d */
        public int f2451d = -1;

        /* renamed from: h */
        public int f2455h = -1;

        /* renamed from: a */
        public C0431g m11701a(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f2450c) && !TextUtils.isEmpty(charSequence)) {
                this.f2454g.setContentDescription(charSequence);
            }
            this.f2449b = charSequence;
            m11700b();
            return this;
        }

        /* renamed from: b */
        public void m11700b() {
            TabView tabView = this.f2454g;
            if (tabView != null) {
                tabView.m11709f();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    /* loaded from: classes.dex */
    public static class C0432h implements ViewPager.AbstractC0230j {

        /* renamed from: a */
        public final WeakReference<TabLayout> f2456a;

        /* renamed from: b */
        public int f2457b;

        /* renamed from: c */
        public int f2458c;

        public C0432h(TabLayout tabLayout) {
            this.f2456a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
        public void onPageScrollStateChanged(int i) {
            this.f2457b = this.f2458c;
            this.f2458c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
        public void onPageScrolled(int i, float f, int i2) {
            TabLayout tabLayout = this.f2456a.get();
            if (tabLayout != null) {
                int i3 = this.f2458c;
                boolean z = false;
                boolean z2 = i3 != 2 || this.f2457b == 1;
                if (!(i3 == 2 && this.f2457b == 0)) {
                    z = true;
                }
                tabLayout.m11719l(i, f, z2, z);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
        public void onPageSelected(int i) {
            TabLayout tabLayout = this.f2456a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.f2458c;
                tabLayout.m11721j(tabLayout.m11724g(i), i2 == 0 || (i2 == 2 && this.f2457b == 0));
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    /* loaded from: classes.dex */
    public static class C0433i implements AbstractC0426d {

        /* renamed from: a */
        public final ViewPager f2459a;

        public C0433i(ViewPager viewPager) {
            this.f2459a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC0425c
        /* renamed from: a */
        public void mo11699a(C0431g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC0425c
        /* renamed from: b */
        public void mo11698b(C0431g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC0425c
        /* renamed from: c */
        public void mo11697c(C0431g gVar) {
            this.f2459a.setCurrentItem(gVar.f2451d);
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        int size = this.f2400a.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C0431g gVar = this.f2400a.get(i);
                if (gVar != null && gVar.f2448a != null && !TextUtils.isEmpty(gVar.f2449b)) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f2387A) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f2421s;
        if (i != -1) {
            return i;
        }
        int i2 = this.f2428z;
        if (i2 == 0 || i2 == 2) {
            return this.f2423u;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f2404c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f2404c.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f2404c.getChildAt(i2);
                boolean z = true;
                childAt.setSelected(i2 == i);
                if (i2 != i) {
                    z = false;
                }
                childAt.setActivated(z);
                i2++;
            }
        }
    }

    /* renamed from: a */
    public void m11730a(C0431g gVar, boolean z) {
        int size = this.f2400a.size();
        if (gVar.f2453f == this) {
            gVar.f2451d = size;
            this.f2400a.add(size, gVar);
            int size2 = this.f2400a.size();
            while (true) {
                size++;
                if (size >= size2) {
                    break;
                }
                this.f2400a.get(size).f2451d = size;
            }
            TabView tabView = gVar.f2454g;
            tabView.setSelected(false);
            tabView.setActivated(false);
            C0428f fVar = this.f2404c;
            int i = gVar.f2451d;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            m11716o(layoutParams);
            fVar.addView(tabView, i, layoutParams);
            if (z) {
                TabLayout tabLayout = gVar.f2453f;
                if (tabLayout != null) {
                    tabLayout.m11721j(gVar, true);
                    return;
                }
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m11729b(view);
    }

    /* renamed from: b */
    public final void m11729b(View view) {
        if (view instanceof TabItem) {
            TabItem tabItem = (TabItem) view;
            C0431g h = m11723h();
            CharSequence charSequence = tabItem.f2383a;
            if (charSequence != null) {
                h.m11701a(charSequence);
            }
            Drawable drawable = tabItem.f2384b;
            if (drawable != null) {
                h.f2448a = drawable;
                TabLayout tabLayout = h.f2453f;
                if (tabLayout.f2425w == 1 || tabLayout.f2428z == 2) {
                    tabLayout.m11715p(true);
                }
                h.m11700b();
            }
            int i = tabItem.f2385c;
            if (i != 0) {
                h.f2452e = LayoutInflater.from(h.f2454g.getContext()).inflate(i, (ViewGroup) h.f2454g, false);
                h.m11700b();
            }
            if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
                h.f2450c = tabItem.getContentDescription();
                h.m11700b();
            }
            m11730a(h, this.f2400a.isEmpty());
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: c */
    public final void m11728c(int i) {
        boolean z;
        if (i != -1) {
            if (getWindowToken() != null) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (isLaidOut()) {
                    C0428f fVar = this.f2404c;
                    int childCount = fVar.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            z = false;
                            break;
                        } else if (fVar.getChildAt(i2).getWidth() <= 0) {
                            z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (!z) {
                        int scrollX = getScrollX();
                        int e = m11726e(i, 0.0f);
                        if (scrollX != e) {
                            m11725f();
                            this.f2395S.setIntValues(scrollX, e);
                            this.f2395S.start();
                        }
                        C0428f fVar2 = this.f2404c;
                        int i3 = this.f2426x;
                        ValueAnimator valueAnimator = fVar2.f2441a;
                        if (valueAnimator != null && valueAnimator.isRunning()) {
                            fVar2.f2441a.cancel();
                        }
                        fVar2.m11702d(true, i, i3);
                        return;
                    }
                }
            }
            m11719l(i, 0.0f, true, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        if (r0 != 2) goto L22;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11727d() {
        /*
            r5 = this;
            int r0 = r5.f2428z
            r1 = 2
            r2 = 0
            if (r0 == 0) goto Lb
            if (r0 != r1) goto L9
            goto Lb
        L9:
            r0 = r2
            goto L14
        Lb:
            int r0 = r5.f2424v
            int r3 = r5.f2406d
            int r0 = r0 - r3
            int r0 = java.lang.Math.max(r2, r0)
        L14:
            com.google.android.material.tabs.TabLayout$f r3 = r5.f2404c
            java.util.concurrent.atomic.AtomicInteger r4 = tencent.p458o0.ViewCompat.f15283a
            r3.setPaddingRelative(r0, r2, r2, r2)
            int r0 = r5.f2428z
            java.lang.String r2 = "TabLayout"
            r3 = 1
            if (r0 == 0) goto L36
            if (r0 == r3) goto L27
            if (r0 == r1) goto L27
            goto L52
        L27:
            int r0 = r5.f2425w
            if (r0 != r1) goto L30
            java.lang.String r0 = "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead"
            android.util.Log.w(r2, r0)
        L30:
            com.google.android.material.tabs.TabLayout$f r0 = r5.f2404c
            r0.setGravity(r3)
            goto L52
        L36:
            int r0 = r5.f2425w
            if (r0 == 0) goto L45
            if (r0 == r3) goto L3f
            if (r0 == r1) goto L4a
            goto L52
        L3f:
            com.google.android.material.tabs.TabLayout$f r0 = r5.f2404c
            r0.setGravity(r3)
            goto L52
        L45:
            java.lang.String r0 = "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead"
            android.util.Log.w(r2, r0)
        L4a:
            com.google.android.material.tabs.TabLayout$f r0 = r5.f2404c
            r1 = 8388611(0x800003, float:1.1754948E-38)
            r0.setGravity(r1)
        L52:
            r5.m11715p(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.m11727d():void");
    }

    /* renamed from: e */
    public final int m11726e(int i, float f) {
        int i2 = this.f2428z;
        int i3 = 0;
        if (i2 != 0 && i2 != 2) {
            return 0;
        }
        View childAt = this.f2404c.getChildAt(i);
        int i4 = i + 1;
        View childAt2 = i4 < this.f2404c.getChildCount() ? this.f2404c.getChildAt(i4) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i3 = childAt2.getWidth();
        }
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i5 = (int) ((width + i3) * 0.5f * f);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return getLayoutDirection() == 0 ? left + i5 : left - i5;
    }

    /* renamed from: f */
    public final void m11725f() {
        if (this.f2395S == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f2395S = valueAnimator;
            valueAnimator.setInterpolator(AnimationUtils.f22476b);
            this.f2395S.setDuration(this.f2426x);
            this.f2395S.addUpdateListener(new C0423a());
        }
    }

    /* renamed from: g */
    public C0431g m11724g(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f2400a.get(i);
    }

    public int getSelectedTabPosition() {
        C0431g gVar = this.f2402b;
        if (gVar != null) {
            return gVar.f2451d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f2400a.size();
    }

    public int getTabGravity() {
        return this.f2425w;
    }

    public ColorStateList getTabIconTint() {
        return this.f2412j;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f2389C;
    }

    public int getTabIndicatorGravity() {
        return this.f2427y;
    }

    public int getTabMaxWidth() {
        return this.f2420r;
    }

    public int getTabMode() {
        return this.f2428z;
    }

    public ColorStateList getTabRippleColor() {
        return this.f2413k;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f2414l;
    }

    public ColorStateList getTabTextColors() {
        return this.f2411i;
    }

    /* renamed from: h */
    public C0431g m11723h() {
        C0431g b = f2386d0.mo6910b();
        if (b == null) {
            b = new C0431g();
        }
        b.f2453f = this;
        Pools<TabView> cVar = this.f2405c0;
        TabView b2 = cVar != null ? cVar.mo6910b() : null;
        if (b2 == null) {
            b2 = new TabView(getContext());
        }
        b2.setTab(b);
        b2.setFocusable(true);
        b2.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(b.f2450c)) {
            b2.setContentDescription(b.f2449b);
        } else {
            b2.setContentDescription(b.f2450c);
        }
        b.f2454g = b2;
        int i = b.f2455h;
        if (i != -1) {
            b2.setId(i);
        }
        return b;
    }

    /* renamed from: i */
    public void m11722i() {
        int currentItem;
        for (int childCount = this.f2404c.getChildCount() - 1; childCount >= 0; childCount--) {
            TabView tabView = (TabView) this.f2404c.getChildAt(childCount);
            this.f2404c.removeViewAt(childCount);
            if (tabView != null) {
                tabView.setTab(null);
                tabView.setSelected(false);
                this.f2405c0.mo6911a(tabView);
            }
            requestLayout();
        }
        Iterator<C0431g> it = this.f2400a.iterator();
        while (it.hasNext()) {
            C0431g next = it.next();
            it.remove();
            next.f2453f = null;
            next.f2454g = null;
            next.f2448a = null;
            next.f2455h = -1;
            next.f2449b = null;
            next.f2450c = null;
            next.f2451d = -1;
            next.f2452e = null;
            f2386d0.mo6911a(next);
        }
        this.f2402b = null;
        PagerAdapter aVar = this.f2397U;
        if (aVar != null) {
            int b = aVar.mo4449b();
            for (int i = 0; i < b; i++) {
                C0431g h = m11723h();
                Objects.requireNonNull(this.f2397U);
                h.m11701a(null);
                m11730a(h, false);
            }
            ViewPager viewPager = this.f2396T;
            if (viewPager != null && b > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                m11721j(m11724g(currentItem), true);
            }
        }
    }

    /* renamed from: j */
    public void m11721j(C0431g gVar, boolean z) {
        C0431g gVar2 = this.f2402b;
        if (gVar2 != gVar) {
            int i = gVar != null ? gVar.f2451d : -1;
            if (z) {
                if ((gVar2 == null || gVar2.f2451d == -1) && i != -1) {
                    m11719l(i, 0.0f, true, true);
                } else {
                    m11728c(i);
                }
                if (i != -1) {
                    setSelectedTabView(i);
                }
            }
            this.f2402b = gVar;
            if (gVar2 != null) {
                for (int size = this.f2393Q.size() - 1; size >= 0; size--) {
                    this.f2393Q.get(size).mo11698b(gVar2);
                }
            }
            if (gVar != null) {
                for (int size2 = this.f2393Q.size() - 1; size2 >= 0; size2--) {
                    this.f2393Q.get(size2).mo11697c(gVar);
                }
            }
        } else if (gVar2 != null) {
            for (int size3 = this.f2393Q.size() - 1; size3 >= 0; size3--) {
                this.f2393Q.get(size3).mo11699a(gVar);
            }
            m11728c(gVar.f2451d);
        }
    }

    /* renamed from: k */
    public void m11720k(PagerAdapter aVar, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter aVar2 = this.f2397U;
        if (!(aVar2 == null || (dataSetObserver = this.f2398V) == null)) {
            aVar2.f18483a.unregisterObserver(dataSetObserver);
        }
        this.f2397U = aVar;
        if (z && aVar != null) {
            if (this.f2398V == null) {
                this.f2398V = new C0427e();
            }
            aVar.mo4445f(this.f2398V);
        }
        m11722i();
    }

    /* renamed from: l */
    public void m11719l(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round >= 0 && round < this.f2404c.getChildCount()) {
            if (z2) {
                C0428f fVar = this.f2404c;
                ValueAnimator valueAnimator = fVar.f2441a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    fVar.f2441a.cancel();
                }
                fVar.f2442b = i;
                fVar.f2443c = f;
                fVar.m11703c(fVar.getChildAt(i), fVar.getChildAt(fVar.f2442b + 1), fVar.f2443c);
            }
            ValueAnimator valueAnimator2 = this.f2395S;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f2395S.cancel();
            }
            scrollTo(m11726e(i, f), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    /* renamed from: m */
    public final void m11718m(ViewPager viewPager, boolean z, boolean z2) {
        List<ViewPager.AbstractC0229i> list;
        List<ViewPager.AbstractC0230j> list2;
        ViewPager viewPager2 = this.f2396T;
        if (viewPager2 != null) {
            C0432h hVar = this.f2399W;
            if (!(hVar == null || (list2 = viewPager2.f1254e0) == null)) {
                list2.remove(hVar);
            }
            C0424b bVar = this.f2401a0;
            if (!(bVar == null || (list = this.f2396T.f1260h0) == null)) {
                list.remove(bVar);
            }
        }
        AbstractC0425c cVar = this.f2394R;
        if (cVar != null) {
            this.f2393Q.remove(cVar);
            this.f2394R = null;
        }
        if (viewPager != null) {
            this.f2396T = viewPager;
            if (this.f2399W == null) {
                this.f2399W = new C0432h(this);
            }
            C0432h hVar2 = this.f2399W;
            hVar2.f2458c = 0;
            hVar2.f2457b = 0;
            if (viewPager.f1254e0 == null) {
                viewPager.f1254e0 = new ArrayList();
            }
            viewPager.f1254e0.add(hVar2);
            C0433i iVar = new C0433i(viewPager);
            this.f2394R = iVar;
            if (!this.f2393Q.contains(iVar)) {
                this.f2393Q.add(iVar);
            }
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m11720k(adapter, z);
            }
            if (this.f2401a0 == null) {
                this.f2401a0 = new C0424b();
            }
            C0424b bVar2 = this.f2401a0;
            bVar2.f2440a = z;
            if (viewPager.f1260h0 == null) {
                viewPager.f1260h0 = new ArrayList();
            }
            viewPager.f1260h0.add(bVar2);
            m11719l(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.f2396T = null;
            m11720k(null, false);
        }
        this.f2403b0 = z2;
    }

    /* renamed from: n */
    public final void m11717n() {
        int size = this.f2400a.size();
        for (int i = 0; i < size; i++) {
            this.f2400a.get(i).m11700b();
        }
    }

    /* renamed from: o */
    public final void m11716o(LinearLayout.LayoutParams layoutParams) {
        if (this.f2428z == 1 && this.f2425w == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof MaterialShapeDrawable) {
            AnimatorSetCompat.m2321q0(this, (MaterialShapeDrawable) background);
        }
        if (this.f2396T == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m11718m((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f2403b0) {
            setupWithViewPager(null);
            this.f2403b0 = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        TabView tabView;
        Drawable drawable;
        for (int i = 0; i < this.f2404c.getChildCount(); i++) {
            View childAt = this.f2404c.getChildAt(i);
            if ((childAt instanceof TabView) && (drawable = (tabView = (TabView) childAt).f2438i) != null) {
                drawable.setBounds(tabView.getLeft(), tabView.getTop(), tabView.getRight(), tabView.getBottom());
                tabView.f2438i.draw(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) AccessibilityNodeInfoCompat.C4258b.m5036a(1, getTabCount(), false, 1).f16872a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
        if (r0 != 2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L26;
     */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = tencent.p682v7.AnimatorSetCompat.m2380A(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r4)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f2422t
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = tencent.p682v7.AnimatorSetCompat.m2380A(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f2420r = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Lad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.f2428z
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto L8d
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L8d
        L80:
            r4 = r5
            goto L8d
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto L8d
            goto L80
        L8d:
            if (r4 == 0) goto Lad
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.widget.HorizontalScrollView.getChildMeasureSpec(r8, r1, r0)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    /* renamed from: p */
    public void m11715p(boolean z) {
        for (int i = 0; i < this.f2404c.getChildCount(); i++) {
            View childAt = this.f2404c.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m11716o((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        AnimatorSetCompat.m2323p0(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.f2387A != z) {
            this.f2387A = z;
            for (int i = 0; i < this.f2404c.getChildCount(); i++) {
                View childAt = this.f2404c.getChildAt(i);
                if (childAt instanceof TabView) {
                    TabView tabView = (TabView) childAt;
                    tabView.setOrientation(!TabLayout.this.f2387A ? 1 : 0);
                    TextView textView = tabView.f2436g;
                    if (textView == null && tabView.f2437h == null) {
                        tabView.m11707h(tabView.f2431b, tabView.f2432c);
                    } else {
                        tabView.m11707h(textView, tabView.f2437h);
                    }
                }
            }
            m11727d();
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC0426d dVar) {
        setOnTabSelectedListener((AbstractC0425c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m11725f();
        this.f2395S.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f2414l != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f2414l = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.f2415m = i;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f2427y != i) {
            this.f2427y = i;
            C0428f fVar = this.f2404c;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            fVar.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f2404c.m11704b(i);
    }

    public void setTabGravity(int i) {
        if (this.f2425w != i) {
            this.f2425w = i;
            m11727d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f2412j != colorStateList) {
            this.f2412j = colorStateList;
            m11717n();
        }
    }

    public void setTabIconTintResource(int i) {
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        setTabIconTint(context.getColorStateList(i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.f2389C = i;
        if (i == 0) {
            this.f2391O = new TabIndicatorInterpolator();
        } else if (i == 1) {
            this.f2391O = new ElasticTabIndicatorInterpolator();
        } else {
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f2388B = z;
        C0428f fVar = this.f2404c;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        fVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i) {
        if (i != this.f2428z) {
            this.f2428z = i;
            m11727d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f2413k != colorStateList) {
            this.f2413k = colorStateList;
            for (int i = 0; i < this.f2404c.getChildCount(); i++) {
                View childAt = this.f2404c.getChildAt(i);
                if (childAt instanceof TabView) {
                    Context context = getContext();
                    int i2 = TabView.f2429k;
                    ((TabView) childAt).m11708g(context);
                }
            }
        }
    }

    public void setTabRippleColorResource(int i) {
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        setTabRippleColor(context.getColorStateList(i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f2411i != colorStateList) {
            this.f2411i = colorStateList;
            m11717n();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(PagerAdapter aVar) {
        m11720k(aVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f2390D != z) {
            this.f2390D = z;
            for (int i = 0; i < this.f2404c.getChildCount(); i++) {
                View childAt = this.f2404c.getChildAt(i);
                if (childAt instanceof TabView) {
                    Context context = getContext();
                    int i2 = TabView.f2429k;
                    ((TabView) childAt).m11708g(context);
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m11718m(viewPager, true, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m11729b(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC0425c cVar) {
        AbstractC0425c cVar2 = this.f2392P;
        if (cVar2 != null) {
            this.f2393Q.remove(cVar2);
        }
        this.f2392P = cVar;
        if (cVar != null && !this.f2393Q.contains(cVar)) {
            this.f2393Q.add(cVar);
        }
    }

    /* JADX WARN: Finally extract failed */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755722), attributeSet, i);
        this.f2400a = new ArrayList<>();
        this.f2414l = new GradientDrawable();
        this.f2415m = 0;
        this.f2420r = Integer.MAX_VALUE;
        this.f2393Q = new ArrayList<>();
        this.f2405c0 = new C3330d(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C0428f fVar = new C0428f(context2);
        this.f2404c = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21233W, i, 2131755722, 23);
        if (getBackground() instanceof ColorDrawable) {
            MaterialShapeDrawable hVar = new MaterialShapeDrawable();
            hVar.m3862q(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            hVar.f19615a.f19638b = new ElevationOverlayProvider(context2);
            hVar.m3878B();
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            hVar.m3863p(getElevation());
            setBackground(hVar);
        }
        setSelectedTabIndicator(AnimatorSetCompat.m2363R(context2, d, 5));
        setSelectedTabIndicatorColor(d.getColor(8, 0));
        fVar.m11704b(d.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(d.getInt(10, 0));
        setTabIndicatorFullWidth(d.getBoolean(9, true));
        setTabIndicatorAnimationMode(d.getInt(7, 0));
        int dimensionPixelSize = d.getDimensionPixelSize(16, 0);
        this.f2409g = dimensionPixelSize;
        this.f2408f = dimensionPixelSize;
        this.f2407e = dimensionPixelSize;
        this.f2406d = dimensionPixelSize;
        this.f2406d = d.getDimensionPixelSize(19, dimensionPixelSize);
        this.f2407e = d.getDimensionPixelSize(20, this.f2407e);
        this.f2408f = d.getDimensionPixelSize(18, this.f2408f);
        this.f2409g = d.getDimensionPixelSize(17, this.f2409g);
        int resourceId = d.getResourceId(23, 2131755491);
        this.f2410h = resourceId;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, C2348b.f10463x);
        try {
            this.f2417o = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f2411i = AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, 3);
            obtainStyledAttributes.recycle();
            if (d.hasValue(24)) {
                this.f2411i = AnimatorSetCompat.m2368M(context2, d, 24);
            }
            if (d.hasValue(22)) {
                this.f2411i = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{d.getColor(22, 0), this.f2411i.getDefaultColor()});
            }
            this.f2412j = AnimatorSetCompat.m2368M(context2, d, 3);
            this.f2416n = AnimatorSetCompat.m2335j0(d.getInt(4, -1), null);
            this.f2413k = AnimatorSetCompat.m2368M(context2, d, 21);
            this.f2426x = d.getInt(6, IjkMediaCodecInfo.RANK_SECURE);
            this.f2421s = d.getDimensionPixelSize(14, -1);
            this.f2422t = d.getDimensionPixelSize(13, -1);
            this.f2419q = d.getResourceId(0, 0);
            this.f2424v = d.getDimensionPixelSize(1, 0);
            this.f2428z = d.getInt(15, 1);
            this.f2425w = d.getInt(2, 0);
            this.f2387A = d.getBoolean(12, false);
            this.f2390D = d.getBoolean(25, false);
            d.recycle();
            Resources resources = getResources();
            this.f2418p = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.f2423u = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            m11727d();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m11729b(view);
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(AppCompatResources.m7561a(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m11729b(view);
    }
}
