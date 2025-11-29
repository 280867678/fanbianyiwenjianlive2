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
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.p380ut.device.AidConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@ViewPager.DecorView
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: a */
    public static final int f23634a = C3162R.C3169style.Widget_Design_TabLayout;

    /* renamed from: b */
    public static final Pools.Pool<Tab> f23635b = new Pools.SynchronizedPool(16);

    /* renamed from: A */
    public int f23636A;

    /* renamed from: B */
    public int f23637B;

    /* renamed from: C */
    public boolean f23638C;

    /* renamed from: D */
    public boolean f23639D;

    /* renamed from: E */
    public int f23640E;

    /* renamed from: F */
    public boolean f23641F;

    /* renamed from: G */
    public TabIndicatorInterpolator f23642G;
    @Nullable

    /* renamed from: H */
    public BaseOnTabSelectedListener f23643H;

    /* renamed from: I */
    public final ArrayList<BaseOnTabSelectedListener> f23644I;
    @Nullable

    /* renamed from: J */
    public BaseOnTabSelectedListener f23645J;

    /* renamed from: K */
    public ValueAnimator f23646K;
    @Nullable

    /* renamed from: L */
    public ViewPager f23647L;
    @Nullable

    /* renamed from: M */
    public PagerAdapter f23648M;

    /* renamed from: N */
    public DataSetObserver f23649N;

    /* renamed from: O */
    public TabLayoutOnPageChangeListener f23650O;

    /* renamed from: P */
    public AdapterChangeListener f23651P;

    /* renamed from: Q */
    public boolean f23652Q;

    /* renamed from: R */
    public final Pools.Pool<TabView> f23653R;

    /* renamed from: c */
    public final ArrayList<Tab> f23654c;
    @Nullable

    /* renamed from: d */
    public Tab f23655d;
    @NonNull

    /* renamed from: e */
    public final SlidingTabIndicator f23656e;

    /* renamed from: f */
    public int f23657f;

    /* renamed from: g */
    public int f23658g;

    /* renamed from: h */
    public int f23659h;

    /* renamed from: i */
    public int f23660i;

    /* renamed from: j */
    public int f23661j;

    /* renamed from: k */
    public ColorStateList f23662k;

    /* renamed from: l */
    public ColorStateList f23663l;

    /* renamed from: m */
    public ColorStateList f23664m;
    @NonNull

    /* renamed from: n */
    public Drawable f23665n;

    /* renamed from: o */
    public int f23666o;

    /* renamed from: p */
    public PorterDuff.Mode f23667p;

    /* renamed from: q */
    public float f23668q;

    /* renamed from: r */
    public float f23669r;

    /* renamed from: s */
    public final int f23670s;

    /* renamed from: t */
    public int f23671t;

    /* renamed from: u */
    public final int f23672u;

    /* renamed from: v */
    public final int f23673v;

    /* renamed from: w */
    public final int f23674w;

    /* renamed from: x */
    public int f23675x;

    /* renamed from: y */
    public int f23676y;

    /* renamed from: z */
    public int f23677z;

    @Deprecated
    /* loaded from: classes.dex */
    public interface BaseOnTabSelectedListener<T extends Tab> {
        /* renamed from: a */
        void mo19727a(T t);

        /* renamed from: b */
        void mo19726b(T t);

        /* renamed from: c */
        void mo19725c(T t);
    }

    /* loaded from: classes.dex */
    public @interface LabelVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* loaded from: classes.dex */
    public interface OnTabSelectedListener extends BaseOnTabSelectedListener<Tab> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PagerAdapterObserver extends DataSetObserver {
        public PagerAdapterObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m19789g();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m19789g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class SlidingTabIndicator extends LinearLayout {

        /* renamed from: a */
        public ValueAnimator f23679a;

        /* renamed from: c */
        public float f23681c;

        /* renamed from: b */
        public int f23680b = -1;

        /* renamed from: d */
        public int f23682d = -1;

        public SlidingTabIndicator(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* renamed from: b */
        public final void m19775b() {
            View childAt = getChildAt(this.f23680b);
            TabIndicatorInterpolator tabIndicatorInterpolator = TabLayout.this.f23642G;
            TabLayout tabLayout = TabLayout.this;
            tabIndicatorInterpolator.m19827a(tabLayout, childAt, tabLayout.f23665n);
        }

        @Override // android.view.View
        public void draw(@NonNull Canvas canvas) {
            int height = TabLayout.this.f23665n.getBounds().height();
            if (height < 0) {
                height = TabLayout.this.f23665n.getIntrinsicHeight();
            }
            int i = TabLayout.this.f23636A;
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
            if (TabLayout.this.f23665n.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f23665n.getBounds();
                TabLayout.this.f23665n.setBounds(bounds.left, i2, bounds.right, height);
                TabLayout tabLayout = TabLayout.this;
                Drawable drawable = tabLayout.f23665n;
                if (tabLayout.f23666o != 0) {
                    drawable = DrawableCompat.m39953i(drawable);
                    if (Build.VERSION.SDK_INT == 21) {
                        drawable.setColorFilter(TabLayout.this.f23666o, PorterDuff.Mode.SRC_IN);
                    } else {
                        DrawableCompat.m39960b(drawable, TabLayout.this.f23666o);
                    }
                }
                drawable.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.f23679a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m19775b();
            } else {
                m19776a(false, this.f23680b, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            boolean z;
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                TabLayout tabLayout = TabLayout.this;
                if (tabLayout.f23676y == 1 || tabLayout.f23637B == 2) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (((int) ViewUtils.m20481a(getContext(), 16)) * 2)) {
                            z = false;
                            for (int i5 = 0; i5 < childCount; i5++) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                                if (layoutParams.width != i3 || layoutParams.weight != 0.0f) {
                                    layoutParams.width = i3;
                                    layoutParams.weight = 0.0f;
                                    z = true;
                                }
                            }
                        } else {
                            TabLayout tabLayout2 = TabLayout.this;
                            tabLayout2.f23676y = 0;
                            tabLayout2.m19806a(false);
                            z = true;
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
            if (Build.VERSION.SDK_INT < 23 && this.f23682d != i) {
                requestLayout();
                this.f23682d = i;
            }
        }

        /* renamed from: a */
        public void m19781a(int i) {
            Rect bounds = TabLayout.this.f23665n.getBounds();
            TabLayout.this.f23665n.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        /* renamed from: a */
        public boolean m19782a() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public void m19780a(int i, float f) {
            ValueAnimator valueAnimator = this.f23679a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f23679a.cancel();
            }
            this.f23680b = i;
            this.f23681c = f;
            m19778a(getChildAt(this.f23680b), getChildAt(this.f23680b + 1), this.f23681c);
        }

        /* renamed from: a */
        public final void m19778a(View view, View view2, float f) {
            if (view != null && view.getWidth() > 0) {
                TabIndicatorInterpolator tabIndicatorInterpolator = TabLayout.this.f23642G;
                TabLayout tabLayout = TabLayout.this;
                tabIndicatorInterpolator.mo19826a(tabLayout, view, view2, f, tabLayout.f23665n);
            } else {
                Drawable drawable = TabLayout.this.f23665n;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f23665n.getBounds().bottom);
            }
            ViewCompat.m39662O(this);
        }

        /* renamed from: a */
        public void m19779a(int i, int i2) {
            ValueAnimator valueAnimator = this.f23679a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f23679a.cancel();
            }
            m19776a(true, i, i2);
        }

        /* renamed from: a */
        public final void m19776a(boolean z, final int i, int i2) {
            final View childAt = getChildAt(this.f23680b);
            final View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                m19775b();
                return;
            }
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.SlidingTabIndicator.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                    SlidingTabIndicator.this.m19778a(childAt, childAt2, valueAnimator.getAnimatedFraction());
                }
            };
            if (z) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f23679a = valueAnimator;
                valueAnimator.setInterpolator(AnimationUtils.f22133b);
                valueAnimator.setDuration(i2);
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.addUpdateListener(animatorUpdateListener);
                valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.tabs.TabLayout.SlidingTabIndicator.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SlidingTabIndicator.this.f23680b = i;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        SlidingTabIndicator.this.f23680b = i;
                    }
                });
                valueAnimator.start();
                return;
            }
            this.f23679a.removeAllUpdateListeners();
            this.f23679a.addUpdateListener(animatorUpdateListener);
        }
    }

    /* loaded from: classes.dex */
    public static class Tab {
        @Nullable

        /* renamed from: a */
        public Object f23686a;
        @Nullable

        /* renamed from: b */
        public Drawable f23687b;
        @Nullable

        /* renamed from: c */
        public CharSequence f23688c;
        @Nullable

        /* renamed from: d */
        public CharSequence f23689d;
        @Nullable

        /* renamed from: f */
        public View f23691f;
        @Nullable

        /* renamed from: h */
        public TabLayout f23693h;
        @NonNull

        /* renamed from: i */
        public TabView f23694i;

        /* renamed from: e */
        public int f23690e = -1;
        @LabelVisibility

        /* renamed from: g */
        public int f23692g = 1;

        /* renamed from: j */
        public int f23695j = -1;

        @Nullable
        /* renamed from: e */
        public CharSequence m19760e() {
            return this.f23688c;
        }

        /* renamed from: f */
        public boolean m19759f() {
            TabLayout tabLayout = this.f23693h;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f23690e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: g */
        public void m19758g() {
            this.f23693h = null;
            this.f23694i = null;
            this.f23686a = null;
            this.f23687b = null;
            this.f23695j = -1;
            this.f23688c = null;
            this.f23689d = null;
            this.f23690e = -1;
            this.f23691f = null;
        }

        /* renamed from: h */
        public void m19757h() {
            TabLayout tabLayout = this.f23693h;
            if (tabLayout != null) {
                tabLayout.m19786h(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: i */
        public void m19756i() {
            TabView tabView = this.f23694i;
            if (tabView != null) {
                tabView.m19733h();
            }
        }

        @Nullable
        /* renamed from: a */
        public View m19774a() {
            return this.f23691f;
        }

        @Nullable
        /* renamed from: b */
        public Drawable m19768b() {
            return this.f23687b;
        }

        /* renamed from: c */
        public int m19764c() {
            return this.f23690e;
        }

        @LabelVisibility
        /* renamed from: d */
        public int m19762d() {
            return this.f23692g;
        }

        @NonNull
        /* renamed from: a */
        public Tab m19771a(@Nullable View view) {
            this.f23691f = view;
            m19756i();
            return this;
        }

        /* renamed from: b */
        public void m19767b(int i) {
            this.f23690e = i;
        }

        @NonNull
        /* renamed from: b */
        public Tab m19765b(@Nullable CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f23689d) && !TextUtils.isEmpty(charSequence)) {
                this.f23694i.setContentDescription(charSequence);
            }
            this.f23688c = charSequence;
            m19756i();
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Tab m19773a(@LayoutRes int i) {
            return m19771a(LayoutInflater.from(this.f23694i.getContext()).inflate(i, (ViewGroup) this.f23694i, false));
        }

        @NonNull
        /* renamed from: a */
        public Tab m19772a(@Nullable Drawable drawable) {
            this.f23687b = drawable;
            TabLayout tabLayout = this.f23693h;
            if (tabLayout.f23676y == 1 || tabLayout.f23637B == 2) {
                this.f23693h.m19806a(true);
            }
            m19756i();
            if (BadgeUtils.f22289a && this.f23694i.m19743b() && this.f23694i.f23703e.isVisible()) {
                this.f23694i.invalidate();
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Tab m19769a(@Nullable CharSequence charSequence) {
            this.f23689d = charSequence;
            m19756i();
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TabGravity {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TabIndicatorAnimationMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TabIndicatorGravity {
    }

    /* loaded from: classes.dex */
    public final class TabView extends LinearLayout {

        /* renamed from: a */
        public Tab f23699a;

        /* renamed from: b */
        public TextView f23700b;

        /* renamed from: c */
        public ImageView f23701c;
        @Nullable

        /* renamed from: d */
        public View f23702d;
        @Nullable

        /* renamed from: e */
        public BadgeDrawable f23703e;
        @Nullable

        /* renamed from: f */
        public View f23704f;
        @Nullable

        /* renamed from: g */
        public TextView f23705g;
        @Nullable

        /* renamed from: h */
        public ImageView f23706h;
        @Nullable

        /* renamed from: i */
        public Drawable f23707i;

        /* renamed from: j */
        public int f23708j = 2;

        public TabView(@NonNull Context context) {
            super(context);
            m19753a(context);
            ViewCompat.m39623b(this, TabLayout.this.f23657f, TabLayout.this.f23658g, TabLayout.this.f23659h, TabLayout.this.f23660i);
            setGravity(17);
            setOrientation(!TabLayout.this.f23638C ? 1 : 0);
            setClickable(true);
            ViewCompat.m39639a(this, PointerIconCompat.m39679a(getContext(), AidConstants.EVENT_REQUEST_FAILED));
        }

        @Nullable
        private BadgeDrawable getBadge() {
            return this.f23703e;
        }

        @NonNull
        private BadgeDrawable getOrCreateBadge() {
            if (this.f23703e == null) {
                this.f23703e = BadgeDrawable.m21677a(getContext());
            }
            m19734g();
            BadgeDrawable badgeDrawable = this.f23703e;
            if (badgeDrawable != null) {
                return badgeDrawable;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public final void m19740c() {
            FrameLayout frameLayout;
            if (BadgeUtils.f22289a) {
                frameLayout = m19754a();
                addView(frameLayout, 0);
            } else {
                frameLayout = this;
            }
            this.f23701c = (ImageView) LayoutInflater.from(getContext()).inflate(C3162R.C3168layout.design_layout_tab_icon, (ViewGroup) frameLayout, false);
            frameLayout.addView(this.f23701c, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public final void m19738d() {
            FrameLayout frameLayout;
            if (BadgeUtils.f22289a) {
                frameLayout = m19754a();
                addView(frameLayout);
            } else {
                frameLayout = this;
            }
            this.f23700b = (TextView) LayoutInflater.from(getContext()).inflate(C3162R.C3168layout.design_layout_tab_text, (ViewGroup) frameLayout, false);
            frameLayout.addView(this.f23700b);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f23707i;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f23707i.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* renamed from: e */
        public void m19736e() {
            setTab(null);
            setSelected(false);
        }

        /* renamed from: f */
        public final void m19735f() {
            if (m19743b()) {
                m19744a(true);
                View view = this.f23702d;
                if (view != null) {
                    BadgeUtils.m21616a(this.f23703e, view);
                    this.f23702d = null;
                }
            }
        }

        /* renamed from: g */
        public final void m19734g() {
            Tab tab;
            Tab tab2;
            if (m19743b()) {
                if (this.f23704f != null) {
                    m19735f();
                } else if (this.f23701c != null && (tab2 = this.f23699a) != null && tab2.m19768b() != null) {
                    View view = this.f23702d;
                    ImageView imageView = this.f23701c;
                    if (view != imageView) {
                        m19735f();
                        m19739c(this.f23701c);
                        return;
                    }
                    m19737d(imageView);
                } else if (this.f23700b == null || (tab = this.f23699a) == null || tab.m19762d() != 1) {
                    m19735f();
                } else {
                    View view2 = this.f23702d;
                    TextView textView = this.f23700b;
                    if (view2 != textView) {
                        m19735f();
                        m19739c(this.f23700b);
                        return;
                    }
                    m19737d(textView);
                }
            }
        }

        public int getContentHeight() {
            View[] viewArr;
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (View view : new View[]{this.f23700b, this.f23701c, this.f23704f}) {
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getTop()) : view.getTop();
                    i = z ? Math.max(i, view.getBottom()) : view.getBottom();
                    z = true;
                }
            }
            return i - i2;
        }

        public int getContentWidth() {
            View[] viewArr;
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (View view : new View[]{this.f23700b, this.f23701c, this.f23704f}) {
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                    i = z ? Math.max(i, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return i - i2;
        }

        @Nullable
        public Tab getTab() {
            return this.f23699a;
        }

        /* renamed from: h */
        public final void m19733h() {
            Tab tab = this.f23699a;
            Drawable drawable = null;
            View a = tab != null ? tab.m19774a() : null;
            if (a != null) {
                ViewParent parent = a.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(a);
                    }
                    addView(a);
                }
                this.f23704f = a;
                TextView textView = this.f23700b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f23701c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f23701c.setImageDrawable(null);
                }
                this.f23705g = (TextView) a.findViewById(16908308);
                TextView textView2 = this.f23705g;
                if (textView2 != null) {
                    this.f23708j = TextViewCompat.m39179d(textView2);
                }
                this.f23706h = (ImageView) a.findViewById(16908294);
            } else {
                View view = this.f23704f;
                if (view != null) {
                    removeView(view);
                    this.f23704f = null;
                }
                this.f23705g = null;
                this.f23706h = null;
            }
            if (this.f23704f == null) {
                if (this.f23701c == null) {
                    m19740c();
                }
                if (!(tab == null || tab.m19768b() == null)) {
                    drawable = DrawableCompat.m39953i(tab.m19768b()).mutate();
                }
                if (drawable != null) {
                    DrawableCompat.m39966a(drawable, TabLayout.this.f23663l);
                    PorterDuff.Mode mode = TabLayout.this.f23667p;
                    if (mode != null) {
                        DrawableCompat.m39963a(drawable, mode);
                    }
                }
                if (this.f23700b == null) {
                    m19738d();
                    this.f23708j = TextViewCompat.m39179d(this.f23700b);
                }
                TextViewCompat.m39178d(this.f23700b, TabLayout.this.f23661j);
                ColorStateList colorStateList = TabLayout.this.f23662k;
                if (colorStateList != null) {
                    this.f23700b.setTextColor(colorStateList);
                }
                m19749a(this.f23700b, this.f23701c);
                m19734g();
                m19750a(this.f23701c);
                m19750a(this.f23700b);
            } else if (!(this.f23705g == null && this.f23706h == null)) {
                m19749a(this.f23705g, this.f23706h);
            }
            if (tab != null && !TextUtils.isEmpty(tab.f23689d)) {
                setContentDescription(tab.f23689d);
            }
            setSelected(tab != null && tab.m19759f());
        }

        /* renamed from: i */
        public final void m19732i() {
            setOrientation(!TabLayout.this.f23638C ? 1 : 0);
            if (this.f23705g == null && this.f23706h == null) {
                m19749a(this.f23700b, this.f23701c);
            } else {
                m19749a(this.f23705g, this.f23706h);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            BadgeDrawable badgeDrawable = this.f23703e;
            if (badgeDrawable != null && badgeDrawable.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(((Object) contentDescription) + ", " + ((Object) this.f23703e.m21662c()));
            }
            AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo);
            a.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(0, 1, this.f23699a.m19764c(), 1, false, isSelected()));
            if (isSelected()) {
                a.m39389e(false);
                a.m39410b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3722e);
            }
            a.m39378h(getResources().getString(C3162R.string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f23671t, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f23700b != null) {
                float f = TabLayout.this.f23668q;
                int i3 = this.f23708j;
                ImageView imageView = this.f23701c;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f23700b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.f23669r;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f23700b.getTextSize();
                int lineCount = this.f23700b.getLineCount();
                int d = TextViewCompat.m39179d(this.f23700b);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 != 0 || (d >= 0 && i3 != d)) {
                    if (TabLayout.this.f23637B == 1 && i4 > 0 && lineCount == 1 && ((layout = this.f23700b.getLayout()) == null || m19751a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.f23700b.setTextSize(0, f);
                        this.f23700b.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f23699a == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f23699a.m19757h();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f23700b;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f23701c;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f23704f;
            if (view != null) {
                view.setSelected(z);
            }
        }

        public void setTab(@Nullable Tab tab) {
            if (tab != this.f23699a) {
                this.f23699a = tab;
                m19733h();
            }
        }

        /* renamed from: b */
        public final boolean m19743b() {
            return this.f23703e != null;
        }

        @Nullable
        /* renamed from: b */
        public final FrameLayout m19742b(@NonNull View view) {
            if ((view == this.f23701c || view == this.f23700b) && BadgeUtils.f22289a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.drawable.RippleDrawable] */
        /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.drawable.LayerDrawable] */
        /* renamed from: a */
        public final void m19753a(Context context) {
            int i = TabLayout.this.f23670s;
            GradientDrawable gradientDrawable = null;
            if (i != 0) {
                this.f23707i = AppCompatResources.m42475c(context, i);
                Drawable drawable = this.f23707i;
                if (drawable != null && drawable.isStateful()) {
                    this.f23707i.setState(getDrawableState());
                }
            } else {
                this.f23707i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (TabLayout.this.f23664m != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList a = RippleUtils.m20231a(TabLayout.this.f23664m);
                if (Build.VERSION.SDK_INT >= 21) {
                    if (TabLayout.this.f23641F) {
                        gradientDrawable2 = null;
                    }
                    if (!TabLayout.this.f23641F) {
                        gradientDrawable = gradientDrawable3;
                    }
                    gradientDrawable2 = new RippleDrawable(a, gradientDrawable2, gradientDrawable);
                } else {
                    Drawable i2 = DrawableCompat.m39953i(gradientDrawable3);
                    DrawableCompat.m39966a(i2, a);
                    gradientDrawable2 = new LayerDrawable(new Drawable[]{gradientDrawable2, i2});
                }
            }
            ViewCompat.m39644a(this, gradientDrawable2);
            TabLayout.this.invalidate();
        }

        /* renamed from: c */
        public final void m19739c(@Nullable View view) {
            if (m19743b() && view != null) {
                m19744a(false);
                BadgeUtils.m21615a(this.f23703e, view, m19742b(view));
                this.f23702d = view;
            }
        }

        /* renamed from: d */
        public final void m19737d(@NonNull View view) {
            if (m19743b() && view == this.f23702d) {
                BadgeUtils.m21614b(this.f23703e, view, m19742b(view));
            }
        }

        /* renamed from: a */
        public final void m19752a(@NonNull Canvas canvas) {
            Drawable drawable = this.f23707i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f23707i.draw(canvas);
            }
        }

        @NonNull
        /* renamed from: a */
        public final FrameLayout m19754a() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* renamed from: a */
        public final void m19750a(@Nullable final View view) {
            if (view != null) {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.material.tabs.TabLayout.TabView.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        if (view.getVisibility() == 0) {
                            TabView.this.m19737d(view);
                        }
                    }
                });
            }
        }

        /* renamed from: a */
        public final void m19744a(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        /* renamed from: a */
        public final void m19749a(@Nullable TextView textView, @Nullable ImageView imageView) {
            Tab tab = this.f23699a;
            CharSequence charSequence = null;
            Drawable mutate = (tab == null || tab.m19768b() == null) ? null : DrawableCompat.m39953i(this.f23699a.m19768b()).mutate();
            Tab tab2 = this.f23699a;
            CharSequence e = tab2 != null ? tab2.m19760e() : null;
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
            boolean z = !TextUtils.isEmpty(e);
            if (textView != null) {
                if (z) {
                    textView.setText(e);
                    if (this.f23699a.f23692g == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int a = (!z || imageView.getVisibility() != 0) ? 0 : (int) ViewUtils.m20481a(getContext(), 8);
                if (TabLayout.this.f23638C) {
                    if (a != MarginLayoutParamsCompat.m39724a(marginLayoutParams)) {
                        MarginLayoutParamsCompat.m39723a(marginLayoutParams, a);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (a != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = a;
                    MarginLayoutParamsCompat.m39723a(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            Tab tab3 = this.f23699a;
            if (tab3 != null) {
                charSequence = tab3.f23689d;
            }
            int i = Build.VERSION.SDK_INT;
            if (i < 21 || i > 23) {
                if (z) {
                    charSequence = e;
                }
                TooltipCompat.m41589a(this, charSequence);
            }
        }

        /* renamed from: a */
        public final float m19751a(@NonNull Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    /* loaded from: classes.dex */
    public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {

        /* renamed from: a */
        public final ViewPager f23710a;

        public ViewPagerOnTabSelectedListener(ViewPager viewPager) {
            this.f23710a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* renamed from: a */
        public void mo19727a(@NonNull Tab tab) {
            this.f23710a.setCurrentItem(tab.m19764c());
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* renamed from: b */
        public void mo19726b(Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* renamed from: c */
        public void mo19725c(Tab tab) {
        }
    }

    public TabLayout(@NonNull Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        int size = this.f23654c.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Tab tab = this.f23654c.get(i);
                if (tab != null && tab.m19768b() != null && !TextUtils.isEmpty(tab.m19760e())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f23638C) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f23672u;
        if (i != -1) {
            return i;
        }
        int i2 = this.f23637B;
        if (i2 == 0 || i2 == 2) {
            return this.f23674w;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f23656e.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f23656e.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f23656e.getChildAt(i2);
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m19819a(view);
    }

    /* renamed from: c */
    public Tab m19799c() {
        Tab a = f23635b.mo32039a();
        return a == null ? new Tab() : a;
    }

    /* renamed from: d */
    public final void m19795d(int i) {
        TabView tabView = (TabView) this.f23656e.getChildAt(i);
        this.f23656e.removeViewAt(i);
        if (tabView != null) {
            tabView.m19736e();
            this.f23653R.mo32038a(tabView);
        }
        requestLayout();
    }

    /* renamed from: e */
    public boolean m19793e() {
        return this.f23639D;
    }

    @NonNull
    /* renamed from: f */
    public Tab m19791f() {
        Tab c = m19799c();
        c.f23693h = this;
        c.f23694i = m19797c(c);
        if (c.f23695j != -1) {
            c.f23694i.setId(c.f23695j);
        }
        return c;
    }

    /* renamed from: g */
    public boolean m19788g(Tab tab) {
        return f23635b.mo32038a(tab);
    }

    public int getSelectedTabPosition() {
        Tab tab = this.f23655d;
        if (tab != null) {
            return tab.m19764c();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f23654c.size();
    }

    public int getTabGravity() {
        return this.f23676y;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f23663l;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f23640E;
    }

    public int getTabIndicatorGravity() {
        return this.f23636A;
    }

    public int getTabMaxWidth() {
        return this.f23671t;
    }

    public int getTabMode() {
        return this.f23637B;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f23664m;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f23665n;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f23662k;
    }

    /* renamed from: h */
    public void m19787h() {
        for (int childCount = this.f23656e.getChildCount() - 1; childCount >= 0; childCount--) {
            m19795d(childCount);
        }
        Iterator<Tab> it = this.f23654c.iterator();
        while (it.hasNext()) {
            Tab next = it.next();
            it.remove();
            next.m19758g();
            m19788g(next);
        }
        this.f23655d = null;
    }

    /* renamed from: i */
    public final void m19785i() {
        int size = this.f23654c.size();
        for (int i = 0; i < size; i++) {
            this.f23654c.get(i).m19756i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20143a(this);
        if (this.f23647L == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m19815a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f23652Q) {
            setupWithViewPager(null);
            this.f23652Q = false;
        }
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        for (int i = 0; i < this.f23656e.getChildCount(); i++) {
            View childAt = this.f23656e.getChildAt(i);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m19752a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(1, getTabCount(), false, 1));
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
            float r0 = com.google.android.material.internal.ViewUtils.m20481a(r0, r1)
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
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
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
            int r1 = r6.f23673v
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.ViewUtils.m20481a(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f23671t = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Lad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.f23637B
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
            r4 = 1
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
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.widget.HorizontalScrollView.getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        MaterialShapeUtils.m20142a(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.f23638C != z) {
            this.f23638C = z;
            for (int i = 0; i < this.f23656e.getChildCount(); i++) {
                View childAt = this.f23656e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m19732i();
                }
            }
            m19825a();
        }
    }

    public void setInlineLabelResource(@BoolRes int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable OnTabSelectedListener onTabSelectedListener) {
        setOnTabSelectedListener((BaseOnTabSelectedListener) onTabSelectedListener);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m19796d();
        this.f23646K.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (this.f23665n != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f23665n = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i) {
        this.f23666o = i;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f23636A != i) {
            this.f23636A = i;
            ViewCompat.m39662O(this.f23656e);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f23656e.m19781a(i);
    }

    public void setTabGravity(int i) {
        if (this.f23676y != i) {
            this.f23676y = i;
            m19825a();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f23663l != colorStateList) {
            this.f23663l = colorStateList;
            m19785i();
        }
    }

    public void setTabIconTintResource(@ColorRes int i) {
        setTabIconTint(AppCompatResources.m42476b(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.f23640E = i;
        if (i == 0) {
            this.f23642G = new TabIndicatorInterpolator();
        } else if (i == 1) {
            this.f23642G = new ElasticTabIndicatorInterpolator();
        } else {
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f23639D = z;
        ViewCompat.m39662O(this.f23656e);
    }

    public void setTabMode(int i) {
        if (i != this.f23637B) {
            this.f23637B = i;
            m19825a();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f23664m != colorStateList) {
            this.f23664m = colorStateList;
            for (int i = 0; i < this.f23656e.getChildCount(); i++) {
                View childAt = this.f23656e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m19753a(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i) {
        setTabRippleColor(AppCompatResources.m42476b(getContext(), i));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f23662k != colorStateList) {
            this.f23662k = colorStateList;
            m19785i();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        m19817a(pagerAdapter, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f23641F != z) {
            this.f23641F = z;
            for (int i = 0; i < this.f23656e.getChildCount(); i++) {
                View childAt = this.f23656e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m19753a(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        m19816a(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class AdapterChangeListener implements ViewPager.OnAdapterChangeListener {

        /* renamed from: a */
        public boolean f23678a;

        public AdapterChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        /* renamed from: a */
        public void mo19784a(@NonNull ViewPager viewPager, @Nullable PagerAdapter pagerAdapter, @Nullable PagerAdapter pagerAdapter2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f23647L == viewPager) {
                tabLayout.m19817a(pagerAdapter2, this.f23678a);
            }
        }

        /* renamed from: a */
        public void m19783a(boolean z) {
            this.f23678a = z;
        }
    }

    /* loaded from: classes.dex */
    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {
        @NonNull

        /* renamed from: a */
        public final WeakReference<TabLayout> f23696a;

        /* renamed from: b */
        public int f23697b;

        /* renamed from: c */
        public int f23698c;

        public TabLayoutOnPageChangeListener(TabLayout tabLayout) {
            this.f23696a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: a */
        public void mo3499a(int i) {
            this.f23697b = this.f23698c;
            this.f23698c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: b */
        public void mo3497b(int i) {
            TabLayout tabLayout = this.f23696a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.f23698c;
                tabLayout.m19801b(tabLayout.m19798c(i), i2 == 0 || (i2 == 2 && this.f23697b == 0));
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: a */
        public void mo3498a(int i, float f, int i2) {
            TabLayout tabLayout = this.f23696a.get();
            if (tabLayout != null) {
                boolean z = false;
                boolean z2 = this.f23698c != 2 || this.f23697b == 1;
                if (!(this.f23698c == 2 && this.f23697b == 0)) {
                    z = true;
                }
                tabLayout.m19821a(i, f, z2, z);
            }
        }

        /* renamed from: a */
        public void m19755a() {
            this.f23698c = 0;
            this.f23697b = 0;
        }
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.tabStyle);
    }

    /* renamed from: a */
    public void m19822a(int i, float f, boolean z) {
        m19821a(i, f, z, true);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m19819a(view);
    }

    @Deprecated
    /* renamed from: b */
    public void m19803b(@Nullable BaseOnTabSelectedListener baseOnTabSelectedListener) {
        this.f23644I.remove(baseOnTabSelectedListener);
    }

    /* renamed from: e */
    public final void m19792e(@NonNull Tab tab) {
        for (int size = this.f23644I.size() - 1; size >= 0; size--) {
            this.f23644I.get(size).mo19727a(tab);
        }
    }

    /* renamed from: g */
    public void m19789g() {
        int currentItem;
        m19787h();
        PagerAdapter pagerAdapter = this.f23648M;
        if (pagerAdapter != null) {
            int a = pagerAdapter.mo8677a();
            for (int i = 0; i < a; i++) {
                m19808a(m19791f().m19765b(this.f23648M.mo31592c(i)), false);
            }
            ViewPager viewPager = this.f23647L;
            if (viewPager != null && a > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                m19786h(m19798c(currentItem));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable BaseOnTabSelectedListener baseOnTabSelectedListener) {
        BaseOnTabSelectedListener baseOnTabSelectedListener2 = this.f23643H;
        if (baseOnTabSelectedListener2 != null) {
            m19803b(baseOnTabSelectedListener2);
        }
        this.f23643H = baseOnTabSelectedListener;
        if (baseOnTabSelectedListener != null) {
            m19813a(baseOnTabSelectedListener);
        }
    }

    /* JADX WARN: Finally extract failed */
    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f23634a), attributeSet, i);
        this.f23654c = new ArrayList<>();
        this.f23665n = new GradientDrawable();
        this.f23666o = 0;
        this.f23671t = Integer.MAX_VALUE;
        this.f23644I = new ArrayList<>();
        this.f23653R = new Pools.SimplePool(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        this.f23656e = new SlidingTabIndicator(context2);
        super.addView(this.f23656e, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.TabLayout, i, f23634a, C3162R.styleable.TabLayout_tabTextAppearance);
        if (getBackground() instanceof ColorDrawable) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m20200a(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            materialShapeDrawable.m20202a(context2);
            materialShapeDrawable.m20185b(ViewCompat.m39596m(this));
            ViewCompat.m39644a(this, materialShapeDrawable);
        }
        setSelectedTabIndicator(MaterialResources.m20251b(context2, c, C3162R.styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(c.getColor(C3162R.styleable.TabLayout_tabIndicatorColor, 0));
        this.f23656e.m19781a(c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(c.getInt(C3162R.styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorFullWidth(c.getBoolean(C3162R.styleable.TabLayout_tabIndicatorFullWidth, true));
        setTabIndicatorAnimationMode(c.getInt(C3162R.styleable.TabLayout_tabIndicatorAnimationMode, 0));
        int dimensionPixelSize = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabPadding, 0);
        this.f23660i = dimensionPixelSize;
        this.f23659h = dimensionPixelSize;
        this.f23658g = dimensionPixelSize;
        this.f23657f = dimensionPixelSize;
        this.f23657f = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabPaddingStart, this.f23657f);
        this.f23658g = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabPaddingTop, this.f23658g);
        this.f23659h = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabPaddingEnd, this.f23659h);
        this.f23660i = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabPaddingBottom, this.f23660i);
        this.f23661j = c.getResourceId(C3162R.styleable.TabLayout_tabTextAppearance, C3162R.C3169style.TextAppearance_Design_Tab);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(this.f23661j, C0072R.styleable.TextAppearance);
        try {
            this.f23668q = obtainStyledAttributes.getDimensionPixelSize(C0072R.styleable.TextAppearance_android_textSize, 0);
            this.f23662k = MaterialResources.m20256a(context2, obtainStyledAttributes, C0072R.styleable.TextAppearance_android_textColor);
            obtainStyledAttributes.recycle();
            if (c.hasValue(C3162R.styleable.TabLayout_tabTextColor)) {
                this.f23662k = MaterialResources.m20256a(context2, c, C3162R.styleable.TabLayout_tabTextColor);
            }
            if (c.hasValue(C3162R.styleable.TabLayout_tabSelectedTextColor)) {
                this.f23662k = m19820a(this.f23662k.getDefaultColor(), c.getColor(C3162R.styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f23663l = MaterialResources.m20256a(context2, c, C3162R.styleable.TabLayout_tabIconTint);
            this.f23667p = ViewUtils.m20482a(c.getInt(C3162R.styleable.TabLayout_tabIconTintMode, -1), (PorterDuff.Mode) null);
            this.f23664m = MaterialResources.m20256a(context2, c, C3162R.styleable.TabLayout_tabRippleColor);
            this.f23677z = c.getInt(C3162R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f23672u = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabMinWidth, -1);
            this.f23673v = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabMaxWidth, -1);
            this.f23670s = c.getResourceId(C3162R.styleable.TabLayout_tabBackground, 0);
            this.f23675x = c.getDimensionPixelSize(C3162R.styleable.TabLayout_tabContentStart, 0);
            this.f23637B = c.getInt(C3162R.styleable.TabLayout_tabMode, 1);
            this.f23676y = c.getInt(C3162R.styleable.TabLayout_tabGravity, 0);
            this.f23638C = c.getBoolean(C3162R.styleable.TabLayout_tabInlineLabel, false);
            this.f23641F = c.getBoolean(C3162R.styleable.TabLayout_tabUnboundedRipple, false);
            c.recycle();
            Resources resources = getResources();
            this.f23669r = resources.getDimensionPixelSize(C3162R.dimen.design_tab_text_size_2line);
            this.f23674w = resources.getDimensionPixelSize(C3162R.dimen.design_tab_scrollable_min_width);
            m19825a();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: a */
    public void m19821a(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round >= 0 && round < this.f23656e.getChildCount()) {
            if (z2) {
                this.f23656e.m19780a(i, f);
            }
            ValueAnimator valueAnimator = this.f23646K;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f23646K.cancel();
            }
            scrollTo(m19823a(i, f), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m19819a(view);
    }

    /* renamed from: b */
    public final void m19802b(@NonNull Tab tab) {
        TabView tabView = tab.f23694i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f23656e.addView(tabView, tab.m19764c(), m19805b());
    }

    @Nullable
    /* renamed from: c */
    public Tab m19798c(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f23654c.get(i);
    }

    public void setSelectedTabIndicator(@DrawableRes int i) {
        if (i != 0) {
            setSelectedTabIndicator(AppCompatResources.m42475c(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m19819a(view);
    }

    @NonNull
    /* renamed from: c */
    public final TabView m19797c(@NonNull Tab tab) {
        Pools.Pool<TabView> pool = this.f23653R;
        TabView a = pool != null ? pool.mo32039a() : null;
        if (a == null) {
            a = new TabView(getContext());
        }
        a.setTab(tab);
        a.setFocusable(true);
        a.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(tab.f23689d)) {
            a.setContentDescription(tab.f23688c);
        } else {
            a.setContentDescription(tab.f23689d);
        }
        return a;
    }

    /* renamed from: d */
    public final void m19796d() {
        if (this.f23646K == null) {
            this.f23646K = new ValueAnimator();
            this.f23646K.setInterpolator(AnimationUtils.f22133b);
            this.f23646K.setDuration(this.f23677z);
            this.f23646K.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                    TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    /* renamed from: f */
    public final void m19790f(@NonNull Tab tab) {
        for (int size = this.f23644I.size() - 1; size >= 0; size--) {
            this.f23644I.get(size).mo19726b(tab);
        }
    }

    @NonNull
    /* renamed from: b */
    public final LinearLayout.LayoutParams m19805b() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m19818a(layoutParams);
        return layoutParams;
    }

    /* renamed from: b */
    public void m19801b(@Nullable Tab tab, boolean z) {
        Tab tab2 = this.f23655d;
        if (tab2 != tab) {
            int c = tab != null ? tab.m19764c() : -1;
            if (z) {
                if ((tab2 == null || tab2.m19764c() == -1) && c != -1) {
                    m19822a(c, 0.0f, true);
                } else {
                    m19824a(c);
                }
                if (c != -1) {
                    setSelectedTabView(c);
                }
            }
            this.f23655d = tab;
            if (tab2 != null) {
                m19790f(tab2);
            }
            if (tab != null) {
                m19792e(tab);
            }
        } else if (tab2 != null) {
            m19794d(tab);
            m19824a(tab.m19764c());
        }
    }

    /* renamed from: h */
    public void m19786h(@Nullable Tab tab) {
        m19801b(tab, true);
    }

    /* renamed from: a */
    public void mo19811a(@NonNull Tab tab) {
        m19808a(tab, this.f23654c.isEmpty());
    }

    /* renamed from: a */
    public void m19808a(@NonNull Tab tab, boolean z) {
        m19809a(tab, this.f23654c.size(), z);
    }

    /* renamed from: d */
    public final void m19794d(@NonNull Tab tab) {
        for (int size = this.f23644I.size() - 1; size >= 0; size--) {
            this.f23644I.get(size).mo19725c(tab);
        }
    }

    /* renamed from: a */
    public void m19809a(@NonNull Tab tab, int i, boolean z) {
        if (tab.f23693h == this) {
            m19810a(tab, i);
            m19802b(tab);
            if (z) {
                tab.m19757h();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: a */
    public final void m19814a(@NonNull TabItem tabItem) {
        Tab f = m19791f();
        CharSequence charSequence = tabItem.f23631a;
        if (charSequence != null) {
            f.m19765b(charSequence);
        }
        Drawable drawable = tabItem.f23632b;
        if (drawable != null) {
            f.m19772a(drawable);
        }
        int i = tabItem.f23633c;
        if (i != 0) {
            f.m19773a(i);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            f.m19769a(tabItem.getContentDescription());
        }
        mo19811a(f);
    }

    /* renamed from: b */
    public final void m19804b(int i) {
        if (i == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i == 1) {
            this.f23656e.setGravity(1);
            return;
        } else if (i != 2) {
            return;
        }
        this.f23656e.setGravity(8388611);
    }

    /* renamed from: a */
    public void m19812a(@NonNull OnTabSelectedListener onTabSelectedListener) {
        m19813a((BaseOnTabSelectedListener) onTabSelectedListener);
    }

    @Deprecated
    /* renamed from: a */
    public void m19813a(@Nullable BaseOnTabSelectedListener baseOnTabSelectedListener) {
        if (!this.f23644I.contains(baseOnTabSelectedListener)) {
            this.f23644I.add(baseOnTabSelectedListener);
        }
    }

    /* renamed from: a */
    public void m19816a(@Nullable ViewPager viewPager, boolean z) {
        m19815a(viewPager, z, false);
    }

    /* renamed from: a */
    public final void m19815a(@Nullable ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f23647L;
        if (viewPager2 != null) {
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.f23650O;
            if (tabLayoutOnPageChangeListener != null) {
                viewPager2.m36239b(tabLayoutOnPageChangeListener);
            }
            AdapterChangeListener adapterChangeListener = this.f23651P;
            if (adapterChangeListener != null) {
                this.f23647L.m36240b(adapterChangeListener);
            }
        }
        BaseOnTabSelectedListener baseOnTabSelectedListener = this.f23645J;
        if (baseOnTabSelectedListener != null) {
            m19803b(baseOnTabSelectedListener);
            this.f23645J = null;
        }
        if (viewPager != null) {
            this.f23647L = viewPager;
            if (this.f23650O == null) {
                this.f23650O = new TabLayoutOnPageChangeListener(this);
            }
            this.f23650O.m19755a();
            viewPager.m36247a(this.f23650O);
            this.f23645J = new ViewPagerOnTabSelectedListener(viewPager);
            m19813a(this.f23645J);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m19817a(adapter, z);
            }
            if (this.f23651P == null) {
                this.f23651P = new AdapterChangeListener();
            }
            this.f23651P.m19783a(z);
            viewPager.m36248a(this.f23651P);
            m19822a(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f23647L = null;
            m19817a((PagerAdapter) null, false);
        }
        this.f23652Q = z2;
    }

    /* renamed from: a */
    public void m19817a(@Nullable PagerAdapter pagerAdapter, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.f23648M;
        if (!(pagerAdapter2 == null || (dataSetObserver = this.f23649N) == null)) {
            pagerAdapter2.m36272c(dataSetObserver);
        }
        this.f23648M = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.f23649N == null) {
                this.f23649N = new PagerAdapterObserver();
            }
            pagerAdapter.mo8676a(this.f23649N);
        }
        m19789g();
    }

    /* renamed from: a */
    public final void m19810a(@NonNull Tab tab, int i) {
        tab.m19767b(i);
        this.f23654c.add(i, tab);
        int size = this.f23654c.size();
        while (true) {
            i++;
            if (i < size) {
                this.f23654c.get(i).m19767b(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public final void m19819a(View view) {
        if (view instanceof TabItem) {
            m19814a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: a */
    public final void m19818a(@NonNull LinearLayout.LayoutParams layoutParams) {
        if (this.f23637B == 1 && this.f23676y == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    /* renamed from: a */
    public final void m19824a(int i) {
        if (i != -1) {
            if (getWindowToken() == null || !ViewCompat.m39666K(this) || this.f23656e.m19782a()) {
                m19822a(i, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int a = m19823a(i, 0.0f);
            if (scrollX != a) {
                m19796d();
                this.f23646K.setIntValues(scrollX, a);
                this.f23646K.start();
            }
            this.f23656e.m19779a(i, this.f23677z);
        }
    }

    /* renamed from: a */
    public final int m19823a(int i, float f) {
        int i2 = this.f23637B;
        int i3 = 0;
        if (i2 != 0 && i2 != 2) {
            return 0;
        }
        View childAt = this.f23656e.getChildAt(i);
        int i4 = i + 1;
        View childAt2 = i4 < this.f23656e.getChildCount() ? this.f23656e.getChildAt(i4) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i3 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i5 = (int) ((width + i3) * 0.5f * f);
        return ViewCompat.m39591r(this) == 0 ? left + i5 : left - i5;
    }

    /* renamed from: a */
    public final void m19825a() {
        int i = this.f23637B;
        ViewCompat.m39623b(this.f23656e, (i == 0 || i == 2) ? Math.max(0, this.f23675x - this.f23657f) : 0, 0, 0, 0);
        int i2 = this.f23637B;
        if (i2 == 0) {
            m19804b(this.f23676y);
        } else if (i2 == 1 || i2 == 2) {
            if (this.f23676y == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f23656e.setGravity(1);
        }
        m19806a(true);
    }

    /* renamed from: a */
    public void m19806a(boolean z) {
        for (int i = 0; i < this.f23656e.getChildCount(); i++) {
            View childAt = this.f23656e.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m19818a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static ColorStateList m19820a(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }
}
