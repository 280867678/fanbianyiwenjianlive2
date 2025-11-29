package android.support.design.widget;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.support.design.C0101a;
import android.support.design.p015a.MotionSpec;
import android.support.design.p019d.AbstractC0125a;
import android.support.design.p019d.ExpandableWidgetHelper;
import android.support.design.p024i.ExtendableSavedState;
import android.support.design.widget.CoordinatorLayout;
import android.support.design.widget.FloatingActionButtonImpl;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.widget.TintableImageSourceView;
import android.support.p036v7.widget.AppCompatDrawableManager;
import android.support.p036v7.widget.AppCompatImageHelper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

@CoordinatorLayout.AbstractC0177c(m25252a = Behavior.class)
/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements AbstractC0125a, TintableBackgroundView, TintableImageSourceView {

    /* renamed from: a */
    boolean f1210a;

    /* renamed from: b */
    final Rect f1211b;

    /* renamed from: c */
    private ColorStateList f1212c;

    /* renamed from: d */
    private PorterDuff.Mode f1213d;

    /* renamed from: e */
    private ColorStateList f1214e;

    /* renamed from: f */
    private PorterDuff.Mode f1215f;

    /* renamed from: g */
    private ColorStateList f1216g;

    /* renamed from: h */
    private int f1217h;

    /* renamed from: i */
    private int f1218i;

    /* renamed from: j */
    private int f1219j;

    /* renamed from: k */
    private int f1220k;

    /* renamed from: l */
    private final Rect f1221l;

    /* renamed from: m */
    private final AppCompatImageHelper f1222m;

    /* renamed from: n */
    private final ExpandableWidgetHelper f1223n;

    /* renamed from: o */
    private FloatingActionButtonImpl f1224o;

    /* renamed from: android.support.design.widget.FloatingActionButton$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0185a {
        /* renamed from: a */
        public void m25199a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void m25198b(FloatingActionButton floatingActionButton) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f1219j = (sizeDimension - this.f1220k) / 2;
        getImpl().m25029j();
        int min = Math.min(m25225a(sizeDimension, i), m25225a(sizeDimension, i2));
        setMeasuredDimension(this.f1211b.left + min + this.f1211b.right, min + this.f1211b.top + this.f1211b.bottom);
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f1216g;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f1216g;
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f1216g != colorStateList) {
            this.f1216g = colorStateList;
            getImpl().mo25010b(this.f1216g);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f1212c;
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f1212c != colorStateList) {
            this.f1212c = colorStateList;
            getImpl().m25049a(colorStateList);
        }
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f1213d;
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f1213d != mode) {
            this.f1213d = mode;
            getImpl().m25048a(mode);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f1214e != colorStateList) {
            this.f1214e = colorStateList;
            m25214c();
        }
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public ColorStateList getSupportImageTintList() {
        return this.f1214e;
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f1215f != mode) {
            this.f1215f = mode;
            m25214c();
        }
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f1215f;
    }

    /* renamed from: c */
    private void m25214c() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f1214e;
            if (colorStateList == null) {
                DrawableCompat.m24189f(drawable);
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f1215f;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(AppCompatDrawableManager.m21778a(colorForState, mode));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f1222m.m21744a(i);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        getImpl().m25035d();
    }

    /* renamed from: a */
    void m25221a(AbstractC0185a aVar, boolean z) {
        getImpl().m25039b(m25222a(aVar), z);
    }

    /* renamed from: a */
    public void m25224a(Animator.AnimatorListener animatorListener) {
        getImpl().m25050a(animatorListener);
    }

    /* renamed from: b */
    public void m25217b(Animator.AnimatorListener animatorListener) {
        getImpl().m25041b(animatorListener);
    }

    /* renamed from: b */
    void m25215b(AbstractC0185a aVar, boolean z) {
        getImpl().m25045a(m25222a(aVar), z);
    }

    /* renamed from: c */
    public void m25213c(Animator.AnimatorListener animatorListener) {
        getImpl().m25036c(animatorListener);
    }

    /* renamed from: d */
    public void m25210d(Animator.AnimatorListener animatorListener) {
        getImpl().m25033d(animatorListener);
    }

    @Override // android.support.design.p019d.ExpandableWidget
    /* renamed from: a */
    public boolean mo25227a() {
        return this.f1223n.m25520a();
    }

    public void setExpandedComponentIdHint(int i) {
        this.f1223n.m25519a(i);
    }

    public int getExpandedComponentIdHint() {
        return this.f1223n.m25516c();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f1210a != z) {
            this.f1210a = z;
            getImpl().mo25007i();
        }
    }

    public boolean getUseCompatPadding() {
        return this.f1210a;
    }

    public void setSize(int i) {
        this.f1218i = 0;
        if (i != this.f1217h) {
            this.f1217h = i;
            requestLayout();
        }
    }

    public int getSize() {
        return this.f1217h;
    }

    /* renamed from: a */
    private FloatingActionButtonImpl.AbstractC0213d m25222a(final AbstractC0185a aVar) {
        if (aVar == null) {
            return null;
        }
        return new FloatingActionButtonImpl.AbstractC0213d() { // from class: android.support.design.widget.FloatingActionButton.1
            @Override // android.support.design.widget.FloatingActionButtonImpl.AbstractC0213d
            /* renamed from: a */
            public void mo25018a() {
                aVar.m25199a(FloatingActionButton.this);
            }

            @Override // android.support.design.widget.FloatingActionButtonImpl.AbstractC0213d
            /* renamed from: b */
            public void mo25017b() {
                aVar.m25198b(FloatingActionButton.this);
            }
        };
    }

    /* renamed from: b */
    public boolean m25218b() {
        return getImpl().m25025o();
    }

    public void setCustomSize(int i) {
        if (i >= 0) {
            this.f1218i = i;
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    public int getCustomSize() {
        return this.f1218i;
    }

    int getSizeDimension() {
        return m25226a(this.f1217h);
    }

    /* renamed from: a */
    private int m25226a(int i) {
        int i2 = this.f1218i;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            if (i != 1) {
                return resources.getDimensionPixelSize(C0101a.C0104c.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(C0101a.C0104c.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return m25226a(1);
        } else {
            return m25226a(0);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m25028k();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m25027l();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo25011a(getDrawableState());
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo25008g();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        ExtendableSavedState aVar = new ExtendableSavedState(super.onSaveInstanceState());
        aVar.f989a.put("expandableWidgetHelper", this.f1223n.m25517b());
        return aVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState aVar = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(aVar.m23825a());
        this.f1223n.m25518a(aVar.f989a.get("expandableWidgetHelper"));
    }

    @Deprecated
    /* renamed from: a */
    public boolean m25223a(Rect rect) {
        if (!ViewCompat.m23651w(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m25212c(rect);
        return true;
    }

    /* renamed from: b */
    public void m25216b(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m25212c(rect);
    }

    /* renamed from: c */
    private void m25212c(Rect rect) {
        rect.left += this.f1211b.left;
        rect.top += this.f1211b.top;
        rect.right -= this.f1211b.right;
        rect.bottom -= this.f1211b.bottom;
    }

    public Drawable getContentBackground() {
        return getImpl().m25030h();
    }

    /* renamed from: a */
    private static int m25225a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i, size);
        }
        if (mode == 0) {
            return i;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !m25223a(this.f1221l) || this.f1221l.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        @Override // android.support.design.widget.FloatingActionButton.BaseBehavior, android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25203a(CoordinatorLayout.C0179e eVar) {
            super.mo25203a(eVar);
        }

        @Override // android.support.design.widget.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo25202a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo24943a(coordinatorLayout, floatingActionButton, i);
        }

        @Override // android.support.design.widget.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo25201a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo25207a(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // android.support.design.widget.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo25200a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo3534b(coordinatorLayout, floatingActionButton, view);
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes.dex */
    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0176b<T> {

        /* renamed from: a */
        private Rect f1227a;

        /* renamed from: b */
        private AbstractC0185a f1228b;

        /* renamed from: c */
        private boolean f1229c;

        public BaseBehavior() {
            this.f1229c = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.FloatingActionButton_Behavior_Layout);
            this.f1229c = obtainStyledAttributes.getBoolean(C0101a.C0110i.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }

        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public void mo25203a(CoordinatorLayout.C0179e eVar) {
            if (eVar.f1197h == 0) {
                eVar.f1197h = 80;
            }
        }

        /* renamed from: a */
        public boolean mo3534b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m25209a(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m25206a(view)) {
                return false;
            } else {
                m25204b(view, floatingActionButton);
                return false;
            }
        }

        /* renamed from: a */
        private static boolean m25206a(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0179e) {
                return ((CoordinatorLayout.C0179e) layoutParams).m25241b() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: a */
        private boolean m25205a(View view, FloatingActionButton floatingActionButton) {
            return this.f1229c && ((CoordinatorLayout.C0179e) floatingActionButton.getLayoutParams()).m25251a() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: a */
        private boolean m25209a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m25205a(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f1227a == null) {
                this.f1227a = new Rect();
            }
            Rect rect = this.f1227a;
            DescendantOffsetUtils.m25053b(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m25215b(this.f1228b, false);
                return true;
            }
            floatingActionButton.m25221a(this.f1228b, false);
            return true;
        }

        /* renamed from: b */
        private boolean m25204b(View view, FloatingActionButton floatingActionButton) {
            if (!m25205a(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((CoordinatorLayout.C0179e) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.m25215b(this.f1228b, false);
                return true;
            }
            floatingActionButton.m25221a(this.f1228b, false);
            return true;
        }

        /* renamed from: a */
        public boolean mo24943a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> c = coordinatorLayout.m25286c(floatingActionButton);
            int size = c.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = c.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m25206a(view) && m25204b(view, floatingActionButton)) {
                        break;
                    }
                } else if (m25209a(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m25307a(floatingActionButton, i);
            m25208a(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo25207a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f1211b;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: a */
        private void m25208a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i;
            Rect rect = floatingActionButton.f1211b;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.C0179e eVar = (CoordinatorLayout.C0179e) floatingActionButton.getLayoutParams();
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
                    ViewCompat.m23672e(floatingActionButton, i2);
                }
                if (i != 0) {
                    ViewCompat.m23670f(floatingActionButton, i);
                }
            }
        }
    }

    public float getCompatElevation() {
        return getImpl().mo25015a();
    }

    public void setCompatElevation(float f) {
        getImpl().m25052a(f);
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m25043b();
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        getImpl().m25042b(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m25038c();
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().m25037c(f);
    }

    public void setCompatPressedTranslationZResource(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public MotionSpec getShowMotionSpec() {
        return getImpl().m25032e();
    }

    public void setShowMotionSpec(MotionSpec hVar) {
        getImpl().m25047a(hVar);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(MotionSpec.m25639a(getContext(), i));
    }

    public MotionSpec getHideMotionSpec() {
        return getImpl().m25031f();
    }

    public void setHideMotionSpec(MotionSpec hVar) {
        getImpl().m25040b(hVar);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(MotionSpec.m25639a(getContext(), i));
    }

    private FloatingActionButtonImpl getImpl() {
        if (this.f1224o == null) {
            this.f1224o = m25211d();
        }
        return this.f1224o;
    }

    /* renamed from: d */
    private FloatingActionButtonImpl m25211d() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new FloatingActionButtonImplLollipop(this, new C0186b());
        }
        return new FloatingActionButtonImpl(this, new C0186b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.FloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C0186b implements ShadowViewDelegate {
        C0186b() {
        }

        @Override // android.support.design.widget.ShadowViewDelegate
        /* renamed from: a */
        public float mo24969a() {
            return FloatingActionButton.this.getSizeDimension() / 2.0f;
        }

        @Override // android.support.design.widget.ShadowViewDelegate
        /* renamed from: a */
        public void mo24968a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f1211b.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f1219j, i2 + FloatingActionButton.this.f1219j, i3 + FloatingActionButton.this.f1219j, i4 + FloatingActionButton.this.f1219j);
        }

        @Override // android.support.design.widget.ShadowViewDelegate
        /* renamed from: a */
        public void mo24967a(Drawable drawable) {
            FloatingActionButton.super.setBackgroundDrawable(drawable);
        }

        @Override // android.support.design.widget.ShadowViewDelegate
        /* renamed from: b */
        public boolean mo24966b() {
            return FloatingActionButton.this.f1210a;
        }
    }
}
