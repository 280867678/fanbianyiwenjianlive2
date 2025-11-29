package android.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.widget.C0431f;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.widget.ViewGroupUtils;
import android.support.p022v7.widget.AppCompatImageHelper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

@CoordinatorLayout.AbstractC0390b(m71438a = Behavior.class)
/* loaded from: classes3.dex */
public class FloatingActionButton extends VisibilityAwareImageButton {

    /* renamed from: a */
    public static final int f1294a = 1;

    /* renamed from: b */
    public static final int f1295b = 0;

    /* renamed from: c */
    public static final int f1296c = -1;

    /* renamed from: d */
    public static final int f1297d = 0;

    /* renamed from: h */
    private static final String f1298h = "FloatingActionButton";

    /* renamed from: i */
    private static final int f1299i = 470;

    /* renamed from: e */
    int f1300e;

    /* renamed from: f */
    boolean f1301f;

    /* renamed from: g */
    final Rect f1302g;

    /* renamed from: j */
    private ColorStateList f1303j;

    /* renamed from: k */
    private PorterDuff.Mode f1304k;

    /* renamed from: l */
    private int f1305l;

    /* renamed from: m */
    private int f1306m;

    /* renamed from: n */
    private int f1307n;

    /* renamed from: o */
    private int f1308o;

    /* renamed from: p */
    private int f1309p;

    /* renamed from: q */
    private final Rect f1310q;

    /* renamed from: r */
    private AppCompatImageHelper f1311r;

    /* renamed from: s */
    private C0431f f1312s;

    /* renamed from: android.support.design.widget.FloatingActionButton$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0397a {
        /* renamed from: a */
        public void m71392a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void m71391b(FloatingActionButton floatingActionButton) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.design.widget.FloatingActionButton$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC0399c {
    }

    @Override // android.support.design.widget.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1302g = new Rect();
        this.f1310q = new Rect();
        C0451l.m71142a(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.FloatingActionButton, i, C0318R.style.Widget_Design_FloatingActionButton);
        this.f1303j = obtainStyledAttributes.getColorStateList(C0318R.styleable.FloatingActionButton_backgroundTint);
        this.f1304k = C0453n.m71133a(obtainStyledAttributes.getInt(C0318R.styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f1306m = obtainStyledAttributes.getColor(C0318R.styleable.FloatingActionButton_rippleColor, 0);
        this.f1307n = obtainStyledAttributes.getInt(C0318R.styleable.FloatingActionButton_fabSize, -1);
        this.f1308o = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.FloatingActionButton_fabCustomSize, 0);
        this.f1305l = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.FloatingActionButton_borderWidth, 0);
        float dimension = obtainStyledAttributes.getDimension(C0318R.styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(C0318R.styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.f1301f = obtainStyledAttributes.getBoolean(C0318R.styleable.FloatingActionButton_useCompatPadding, false);
        obtainStyledAttributes.recycle();
        this.f1311r = new AppCompatImageHelper(this);
        this.f1311r.loadFromAttributes(attributeSet, i);
        this.f1309p = (int) getResources().getDimension(C0318R.dimen.design_fab_image_size);
        getImpl().mo71195a(this.f1303j, this.f1304k, this.f1306m, this.f1305l);
        getImpl().m71221a(dimension);
        getImpl().m71215b(dimension2);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f1300e = (sizeDimension - this.f1309p) / 2;
        getImpl().m71211e();
        int min = Math.min(m71412a(sizeDimension, i), m71412a(sizeDimension, i2));
        setMeasuredDimension(this.f1302g.left + min + this.f1302g.right, min + this.f1302g.top + this.f1302g.bottom);
    }

    @AbstractC0237k
    public int getRippleColor() {
        return this.f1306m;
    }

    public void setRippleColor(@AbstractC0237k int i) {
        if (this.f1306m != i) {
            this.f1306m = i;
            getImpl().mo71196a(i);
        }
    }

    @Override // android.view.View
    @AbstractC0209ag
    public ColorStateList getBackgroundTintList() {
        return this.f1303j;
    }

    @Override // android.view.View
    public void setBackgroundTintList(@AbstractC0209ag ColorStateList colorStateList) {
        if (this.f1303j != colorStateList) {
            this.f1303j = colorStateList;
            getImpl().m71219a(colorStateList);
        }
    }

    @Override // android.view.View
    @AbstractC0209ag
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f1304k;
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@AbstractC0209ag PorterDuff.Mode mode) {
        if (this.f1304k != mode) {
            this.f1304k = mode;
            getImpl().m71218a(mode);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i(f1298h, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i(f1298h, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i(f1298h, "Setting a custom background is not supported.");
    }

    @Override // android.widget.ImageView
    public void setImageResource(@AbstractC0242p int i) {
        this.f1311r.setImageResource(i);
    }

    /* renamed from: a */
    public void m71414a() {
        show(null);
    }

    public void show(@AbstractC0209ag AbstractC0397a aVar) {
        m71409a(aVar, true);
    }

    /* renamed from: a */
    void m71409a(AbstractC0397a aVar, boolean z) {
        getImpl().m71213b(m71410a(aVar), z);
    }

    /* renamed from: b */
    public void m71407b() {
        hide(null);
    }

    public void hide(@AbstractC0209ag AbstractC0397a aVar) {
        m71406b(aVar, true);
    }

    /* renamed from: b */
    void m71406b(@AbstractC0209ag AbstractC0397a aVar, boolean z) {
        getImpl().m71217a(m71410a(aVar), z);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f1301f != z) {
            this.f1301f = z;
            getImpl().mo71190d();
        }
    }

    public boolean getUseCompatPadding() {
        return this.f1301f;
    }

    public void setSize(int i) {
        if (i != this.f1307n) {
            this.f1307n = i;
            requestLayout();
        }
    }

    public int getSize() {
        return this.f1307n;
    }

    @AbstractC0209ag
    /* renamed from: a */
    private C0431f.AbstractC0437c m71410a(@AbstractC0209ag final AbstractC0397a aVar) {
        if (aVar == null) {
            return null;
        }
        return new C0431f.AbstractC0437c() { // from class: android.support.design.widget.FloatingActionButton.1
            @Override // android.support.design.widget.C0431f.AbstractC0437c
            /* renamed from: a */
            public void mo71201a() {
                aVar.m71392a(FloatingActionButton.this);
            }

            @Override // android.support.design.widget.C0431f.AbstractC0437c
            /* renamed from: b */
            public void mo71200b() {
                aVar.m71391b(FloatingActionButton.this);
            }
        };
    }

    public void setCustomSize(int i) {
        if (i >= 0) {
            this.f1308o = i;
            return;
        }
        throw new IllegalArgumentException("Custom size should be non-negative.");
    }

    public int getCustomSize() {
        return this.f1308o;
    }

    int getSizeDimension() {
        return m71413a(this.f1307n);
    }

    /* renamed from: a */
    private int m71413a(int i) {
        Resources resources = getResources();
        int i2 = this.f1308o;
        if (i2 != 0) {
            return i2;
        }
        if (i != -1) {
            if (i != 1) {
                return resources.getDimensionPixelSize(C0318R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(C0318R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < f1299i) {
            return m71413a(1);
        } else {
            return m71413a(0);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m71210f();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m71209g();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo71193a(getDrawableState());
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo71192b();
    }

    /* renamed from: a */
    public boolean m71411a(@AbstractC0208af Rect rect) {
        if (!ViewCompat.isLaidOut(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        rect.left += this.f1302g.left;
        rect.top += this.f1302g.top;
        rect.right -= this.f1302g.right;
        rect.bottom -= this.f1302g.bottom;
        return true;
    }

    @AbstractC0208af
    public Drawable getContentBackground() {
        return getImpl().m71212c();
    }

    /* renamed from: a */
    private static int m71412a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return (mode == 0 || mode != 1073741824) ? i : size;
        }
        return Math.min(i, size);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && m71411a(this.f1310q) && !this.f1310q.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* loaded from: classes3.dex */
    public static class Behavior extends CoordinatorLayout.Behavior<FloatingActionButton> {

        /* renamed from: a */
        private static final boolean f1315a = true;

        /* renamed from: b */
        private Rect f1316b;

        /* renamed from: c */
        private AbstractC0397a f1317c;

        /* renamed from: d */
        private boolean f1318d;

        public Behavior() {
            this.f1318d = true;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.FloatingActionButton_Behavior_Layout);
            this.f1318d = obtainStyledAttributes.getBoolean(C0318R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m71394a(boolean z) {
            this.f1318d = z;
        }

        /* renamed from: a */
        public boolean m71404a() {
            return this.f1318d;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo71403a(@AbstractC0208af CoordinatorLayout.C0393e eVar) {
            if (eVar.f1282h == 0) {
                eVar.f1282h = 80;
            }
        }

        /* renamed from: a */
        public boolean mo42039b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m71402a(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m71396a(view)) {
                return false;
            } else {
                m71393b(view, floatingActionButton);
                return false;
            }
        }

        /* renamed from: a */
        private static boolean m71396a(@AbstractC0208af View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0393e) {
                return ((CoordinatorLayout.C0393e) layoutParams).m71427b() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @AbstractC0225au
        void setInternalAutoHideListener(AbstractC0397a aVar) {
            this.f1317c = aVar;
        }

        /* renamed from: a */
        private boolean m71395a(View view, FloatingActionButton floatingActionButton) {
            return this.f1318d && ((CoordinatorLayout.C0393e) floatingActionButton.getLayoutParams()).m71437a() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: a */
        private boolean m71402a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m71395a((View) appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f1316b == null) {
                this.f1316b = new Rect();
            }
            Rect rect = this.f1316b;
            ViewGroupUtils.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m71406b(this.f1317c, false);
                return true;
            }
            floatingActionButton.m71409a(this.f1317c, false);
            return true;
        }

        /* renamed from: b */
        private boolean m71393b(View view, FloatingActionButton floatingActionButton) {
            if (!m71395a(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((CoordinatorLayout.C0393e) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.m71406b(this.f1317c, false);
                return true;
            }
            floatingActionButton.m71409a(this.f1317c, false);
            return true;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo35614a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> c = coordinatorLayout.m71473c(floatingActionButton);
            int size = c.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = c.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m71396a(view) && m71393b(view, floatingActionButton)) {
                        break;
                    }
                } else if (m71402a(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m71495a(floatingActionButton, i);
            m71401a(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo71397a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af FloatingActionButton floatingActionButton, @AbstractC0208af Rect rect) {
            Rect rect2 = floatingActionButton.f1302g;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: a */
        private void m71401a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i;
            Rect rect = floatingActionButton.f1302g;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.C0393e eVar = (CoordinatorLayout.C0393e) floatingActionButton.getLayoutParams();
                int i2 = 0;
                if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - eVar.rightMargin) {
                    i = rect.right;
                } else {
                    i = floatingActionButton.getLeft() <= eVar.leftMargin ? -rect.left : 0;
                }
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - eVar.bottomMargin) {
                    i2 = rect.bottom;
                } else if (floatingActionButton.getTop() <= eVar.topMargin) {
                    i2 = -rect.top;
                }
                if (i2 != 0) {
                    ViewCompat.offsetTopAndBottom(floatingActionButton, i2);
                }
                if (i != 0) {
                    ViewCompat.offsetLeftAndRight(floatingActionButton, i);
                }
            }
        }
    }

    public float getCompatElevation() {
        return getImpl().mo71198a();
    }

    public void setCompatElevation(float f) {
        getImpl().m71221a(f);
    }

    private C0431f getImpl() {
        if (this.f1312s == null) {
            this.f1312s = m71405c();
        }
        return this.f1312s;
    }

    /* renamed from: c */
    private C0431f m71405c() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new C0440g(this, new C0398b());
        }
        return new C0431f(this, new C0398b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.FloatingActionButton$b */
    /* loaded from: classes3.dex */
    public class C0398b implements AbstractC0443i {
        C0398b() {
        }

        @Override // android.support.design.widget.AbstractC0443i
        /* renamed from: a */
        public float mo71169a() {
            return FloatingActionButton.this.getSizeDimension() / 2.0f;
        }

        @Override // android.support.design.widget.AbstractC0443i
        /* renamed from: a */
        public void mo71168a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f1302g.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f1300e, i2 + FloatingActionButton.this.f1300e, i3 + FloatingActionButton.this.f1300e, i4 + FloatingActionButton.this.f1300e);
        }

        @Override // android.support.design.widget.AbstractC0443i
        /* renamed from: a */
        public void mo71167a(Drawable drawable) {
            FloatingActionButton.super.setBackgroundDrawable(drawable);
        }

        @Override // android.support.design.widget.AbstractC0443i
        /* renamed from: b */
        public boolean mo71166b() {
            return FloatingActionButton.this.f1301f;
        }
    }
}
