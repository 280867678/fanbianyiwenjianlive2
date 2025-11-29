package p006b.p059r.p060a.p061a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.core.content.p005d.C0484g;
import androidx.core.graphics.drawable.C0485a;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import p006b.p020d.C0934a;

/* renamed from: b.r.a.a.c */
/* loaded from: classes.dex */
public class C1352c extends AbstractC1361h implements Animatable {

    /* renamed from: b */
    private C1354b f6319b;

    /* renamed from: c */
    private Context f6320c;

    /* renamed from: d */
    private ArgbEvaluator f6321d;

    /* renamed from: e */
    private Animator.AnimatorListener f6322e;

    /* renamed from: f */
    ArrayList<AbstractC1351b> f6323f;

    /* renamed from: g */
    final Drawable.Callback f6324g;

    /* renamed from: b.r.a.a.c$a */
    /* loaded from: classes.dex */
    class C1353a implements Drawable.Callback {
        C1353a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C1352c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            C1352c.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C1352c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.r.a.a.c$b */
    /* loaded from: classes.dex */
    public static class C1354b extends Drawable.ConstantState {

        /* renamed from: a */
        int f6326a;

        /* renamed from: b */
        C1362i f6327b;

        /* renamed from: c */
        AnimatorSet f6328c;

        /* renamed from: d */
        ArrayList<Animator> f6329d;

        /* renamed from: e */
        C0934a<Animator, String> f6330e;

        public C1354b(Context context, C1354b c1354b, Drawable.Callback callback, Resources resources) {
            if (c1354b != null) {
                this.f6326a = c1354b.f6326a;
                C1362i c1362i = c1354b.f6327b;
                if (c1362i != null) {
                    Drawable.ConstantState constantState = c1362i.getConstantState();
                    this.f6327b = (C1362i) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    C1362i c1362i2 = (C1362i) this.f6327b.mutate();
                    this.f6327b = c1362i2;
                    c1362i2.setCallback(callback);
                    this.f6327b.setBounds(c1354b.f6327b.getBounds());
                    this.f6327b.m21944h(false);
                }
                ArrayList<Animator> arrayList = c1354b.f6329d;
                if (arrayList == null) {
                    return;
                }
                int size = arrayList.size();
                this.f6329d = new ArrayList<>(size);
                this.f6330e = new C0934a<>(size);
                for (int i = 0; i < size; i++) {
                    Animator animator = c1354b.f6329d.get(i);
                    Animator clone = animator.clone();
                    String str = c1354b.f6330e.get(animator);
                    clone.setTarget(this.f6327b.m21948d(str));
                    this.f6329d.add(clone);
                    this.f6330e.put(clone, str);
                }
                m21979a();
            }
        }

        /* renamed from: a */
        public void m21979a() {
            if (this.f6328c == null) {
                this.f6328c = new AnimatorSet();
            }
            this.f6328c.playTogether(this.f6329d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6326a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* renamed from: b.r.a.a.c$c */
    /* loaded from: classes.dex */
    private static class C1355c extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f6331a;

        public C1355c(Drawable.ConstantState constantState) {
            this.f6331a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6331a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6331a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1352c c1352c = new C1352c();
            Drawable newDrawable = this.f6331a.newDrawable();
            c1352c.f6336a = newDrawable;
            newDrawable.setCallback(c1352c.f6324g);
            return c1352c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1352c c1352c = new C1352c();
            Drawable newDrawable = this.f6331a.newDrawable(resources);
            c1352c.f6336a = newDrawable;
            newDrawable.setCallback(c1352c.f6324g);
            return c1352c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1352c c1352c = new C1352c();
            Drawable newDrawable = this.f6331a.newDrawable(resources, theme);
            c1352c.f6336a = newDrawable;
            newDrawable.setCallback(c1352c.f6324g);
            return c1352c;
        }
    }

    C1352c() {
        this(null, null, null);
    }

    private C1352c(Context context) {
        this(context, null, null);
    }

    private C1352c(Context context, C1354b c1354b, Resources resources) {
        this.f6321d = null;
        this.f6322e = null;
        this.f6323f = null;
        C1353a c1353a = new C1353a();
        this.f6324g = c1353a;
        this.f6320c = context;
        if (c1354b != null) {
            this.f6319b = c1354b;
        } else {
            this.f6319b = new C1354b(context, c1354b, c1353a, resources);
        }
    }

    /* renamed from: a */
    public static C1352c m21982a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1352c c1352c = new C1352c(context);
        c1352c.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1352c;
    }

    /* renamed from: b */
    private void m21981b(String str, Animator animator) {
        animator.setTarget(this.f6319b.f6327b.m21948d(str));
        if (Build.VERSION.SDK_INT < 21) {
            m21980c(animator);
        }
        C1354b c1354b = this.f6319b;
        if (c1354b.f6329d == null) {
            c1354b.f6329d = new ArrayList<>();
            this.f6319b.f6330e = new C0934a<>();
        }
        this.f6319b.f6329d.add(animator);
        this.f6319b.f6330e.put(animator, str);
    }

    /* renamed from: c */
    private void m21980c(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m21980c(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if (!"fillColor".equals(propertyName) && !"strokeColor".equals(propertyName)) {
                return;
            }
            if (this.f6321d == null) {
                this.f6321d = new ArgbEvaluator();
            }
            objectAnimator.setEvaluator(this.f6321d);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25589a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            return C0485a.m25588b(drawable);
        }
        return false;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f6319b.f6327b.draw(canvas);
        if (!this.f6319b.f6328c.isStarted()) {
            return;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6336a;
        return drawable != null ? C0485a.m25586d(drawable) : this.f6319b.f6327b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f6319b.f6326a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6336a;
        return drawable != null ? C0485a.m25585e(drawable) : this.f6319b.f6327b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f6336a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C1355c(this.f6336a.getConstantState());
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f6319b.f6327b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f6319b.f6327b.getIntrinsicWidth();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.getOpacity() : this.f6319b.f6327b.getOpacity();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray obtainAttributes;
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25583g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    obtainAttributes = C0484g.m25607k(resources, theme, attributeSet, C1350a.f6311e);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C1362i m21950b = C1362i.m21950b(resources, resourceId, theme);
                        m21950b.m21944h(false);
                        m21950b.setCallback(this.f6324g);
                        C1362i c1362i = this.f6319b.f6327b;
                        if (c1362i != null) {
                            c1362i.setCallback(null);
                        }
                        this.f6319b.f6327b = m21950b;
                    }
                } else if ("target".equals(name)) {
                    obtainAttributes = resources.obtainAttributes(attributeSet, C1350a.f6312f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f6320c;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m21981b(string, C1357e.m21968i(context, resourceId2));
                    }
                } else {
                    continue;
                }
                obtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
        this.f6319b.m21979a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6336a;
        return drawable != null ? C0485a.m25582h(drawable) : this.f6319b.f6327b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f6336a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f6319b.f6328c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.isStateful() : this.f6319b.f6327b.isStateful();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f6319b.f6327b.setBounds(rect);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.setLevel(i) : this.f6319b.f6327b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.setState(iArr) : this.f6319b.f6327b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f6319b.f6327b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25580j(drawable, z);
        } else {
            this.f6319b.f6327b.setAutoMirrored(z);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6319b.f6327b.setColorFilter(colorFilter);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25576n(drawable, i);
        } else {
            this.f6319b.f6327b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25575o(drawable, colorStateList);
        } else {
            this.f6319b.f6327b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25574p(drawable, mode);
        } else {
            this.f6319b.f6327b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f6319b.f6327b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (this.f6319b.f6328c.isStarted()) {
        } else {
            this.f6319b.f6328c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f6319b.f6328c.end();
        }
    }
}
