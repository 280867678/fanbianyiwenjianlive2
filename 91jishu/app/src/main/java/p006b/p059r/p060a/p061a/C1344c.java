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
import p006b.p020d.C0926a;

/* renamed from: b.r.a.a.c */
/* loaded from: classes.dex */
public class C1344c extends AbstractC1353h implements Animatable {

    /* renamed from: b */
    private C1346b f6332b;

    /* renamed from: c */
    private Context f6333c;

    /* renamed from: d */
    private ArgbEvaluator f6334d;

    /* renamed from: e */
    private Animator.AnimatorListener f6335e;

    /* renamed from: f */
    ArrayList<AbstractC1343b> f6336f;

    /* renamed from: g */
    final Drawable.Callback f6337g;

    /* renamed from: b.r.a.a.c$a */
    /* loaded from: classes.dex */
    class C1345a implements Drawable.Callback {
        C1345a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C1344c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            C1344c.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C1344c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.r.a.a.c$b */
    /* loaded from: classes.dex */
    public static class C1346b extends Drawable.ConstantState {

        /* renamed from: a */
        int f6339a;

        /* renamed from: b */
        C1354i f6340b;

        /* renamed from: c */
        AnimatorSet f6341c;

        /* renamed from: d */
        ArrayList<Animator> f6342d;

        /* renamed from: e */
        C0926a<Animator, String> f6343e;

        public C1346b(Context context, C1346b c1346b, Drawable.Callback callback, Resources resources) {
            if (c1346b != null) {
                this.f6339a = c1346b.f6339a;
                C1354i c1354i = c1346b.f6340b;
                if (c1354i != null) {
                    Drawable.ConstantState constantState = c1354i.getConstantState();
                    this.f6340b = (C1354i) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    C1354i c1354i2 = (C1354i) this.f6340b.mutate();
                    this.f6340b = c1354i2;
                    c1354i2.setCallback(callback);
                    this.f6340b.setBounds(c1346b.f6340b.getBounds());
                    this.f6340b.m20899h(false);
                }
                ArrayList<Animator> arrayList = c1346b.f6342d;
                if (arrayList == null) {
                    return;
                }
                int size = arrayList.size();
                this.f6342d = new ArrayList<>(size);
                this.f6343e = new C0926a<>(size);
                for (int i = 0; i < size; i++) {
                    Animator animator = c1346b.f6342d.get(i);
                    Animator clone = animator.clone();
                    String str = c1346b.f6343e.get(animator);
                    clone.setTarget(this.f6340b.m20903d(str));
                    this.f6342d.add(clone);
                    this.f6343e.put(clone, str);
                }
                m20934a();
            }
        }

        /* renamed from: a */
        public void m20934a() {
            if (this.f6341c == null) {
                this.f6341c = new AnimatorSet();
            }
            this.f6341c.playTogether(this.f6342d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6339a;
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
    private static class C1347c extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f6344a;

        public C1347c(Drawable.ConstantState constantState) {
            this.f6344a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6344a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6344a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1344c c1344c = new C1344c();
            Drawable newDrawable = this.f6344a.newDrawable();
            c1344c.f6349a = newDrawable;
            newDrawable.setCallback(c1344c.f6337g);
            return c1344c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1344c c1344c = new C1344c();
            Drawable newDrawable = this.f6344a.newDrawable(resources);
            c1344c.f6349a = newDrawable;
            newDrawable.setCallback(c1344c.f6337g);
            return c1344c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1344c c1344c = new C1344c();
            Drawable newDrawable = this.f6344a.newDrawable(resources, theme);
            c1344c.f6349a = newDrawable;
            newDrawable.setCallback(c1344c.f6337g);
            return c1344c;
        }
    }

    C1344c() {
        this(null, null, null);
    }

    private C1344c(Context context) {
        this(context, null, null);
    }

    private C1344c(Context context, C1346b c1346b, Resources resources) {
        this.f6334d = null;
        this.f6335e = null;
        this.f6336f = null;
        C1345a c1345a = new C1345a();
        this.f6337g = c1345a;
        this.f6333c = context;
        if (c1346b != null) {
            this.f6332b = c1346b;
        } else {
            this.f6332b = new C1346b(context, c1346b, c1345a, resources);
        }
    }

    /* renamed from: a */
    public static C1344c m20937a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1344c c1344c = new C1344c(context);
        c1344c.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1344c;
    }

    /* renamed from: b */
    private void m20936b(String str, Animator animator) {
        animator.setTarget(this.f6332b.f6340b.m20903d(str));
        if (Build.VERSION.SDK_INT < 21) {
            m20935c(animator);
        }
        C1346b c1346b = this.f6332b;
        if (c1346b.f6342d == null) {
            c1346b.f6342d = new ArrayList<>();
            this.f6332b.f6343e = new C0926a<>();
        }
        this.f6332b.f6342d.add(animator);
        this.f6332b.f6343e.put(animator, str);
    }

    /* renamed from: c */
    private void m20935c(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m20935c(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if (!"fillColor".equals(propertyName) && !"strokeColor".equals(propertyName)) {
                return;
            }
            if (this.f6334d == null) {
                this.f6334d = new ArgbEvaluator();
            }
            objectAnimator.setEvaluator(this.f6334d);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24554a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            return C0485a.m24553b(drawable);
        }
        return false;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f6332b.f6340b.draw(canvas);
        if (!this.f6332b.f6341c.isStarted()) {
            return;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6349a;
        return drawable != null ? C0485a.m24551d(drawable) : this.f6332b.f6340b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f6332b.f6339a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6349a;
        return drawable != null ? C0485a.m24550e(drawable) : this.f6332b.f6340b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f6349a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C1347c(this.f6349a.getConstantState());
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f6332b.f6340b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f6332b.f6340b.getIntrinsicWidth();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.getOpacity() : this.f6332b.f6340b.getOpacity();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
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
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24548g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    obtainAttributes = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6324e);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C1354i m20905b = C1354i.m20905b(resources, resourceId, theme);
                        m20905b.m20899h(false);
                        m20905b.setCallback(this.f6337g);
                        C1354i c1354i = this.f6332b.f6340b;
                        if (c1354i != null) {
                            c1354i.setCallback(null);
                        }
                        this.f6332b.f6340b = m20905b;
                    }
                } else if ("target".equals(name)) {
                    obtainAttributes = resources.obtainAttributes(attributeSet, C1342a.f6325f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f6333c;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m20936b(string, C1349e.m20923i(context, resourceId2));
                    }
                } else {
                    continue;
                }
                obtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
        this.f6332b.m20934a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6349a;
        return drawable != null ? C0485a.m24547h(drawable) : this.f6332b.f6340b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f6349a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f6332b.f6341c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.isStateful() : this.f6332b.f6340b.isStateful();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f6332b.f6340b.setBounds(rect);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.setLevel(i) : this.f6332b.f6340b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.setState(iArr) : this.f6332b.f6340b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f6332b.f6340b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24545j(drawable, z);
        } else {
            this.f6332b.f6340b.setAutoMirrored(z);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6332b.f6340b.setColorFilter(colorFilter);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24541n(drawable, i);
        } else {
            this.f6332b.f6340b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24540o(drawable, colorStateList);
        } else {
            this.f6332b.f6340b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24539p(drawable, mode);
        } else {
            this.f6332b.f6340b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f6332b.f6340b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (this.f6332b.f6341c.isStarted()) {
        } else {
            this.f6332b.f6341c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f6332b.f6341c.end();
        }
    }
}
