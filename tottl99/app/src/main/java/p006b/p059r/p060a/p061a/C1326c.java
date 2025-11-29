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
import androidx.core.content.p005d.C0473g;
import androidx.core.graphics.drawable.C0474a;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import p006b.p020d.C0908a;

/* renamed from: b.r.a.a.c */
/* loaded from: classes.dex */
public class C1326c extends AbstractC1335h implements Animatable {

    /* renamed from: b */
    private C1328b f6326b;

    /* renamed from: c */
    private Context f6327c;

    /* renamed from: d */
    private ArgbEvaluator f6328d;

    /* renamed from: e */
    private Animator.AnimatorListener f6329e;

    /* renamed from: f */
    ArrayList<AbstractC1325b> f6330f;

    /* renamed from: g */
    final Drawable.Callback f6331g;

    /* renamed from: b.r.a.a.c$a */
    /* loaded from: classes.dex */
    class C1327a implements Drawable.Callback {
        C1327a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C1326c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            C1326c.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C1326c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.r.a.a.c$b */
    /* loaded from: classes.dex */
    public static class C1328b extends Drawable.ConstantState {

        /* renamed from: a */
        int f6333a;

        /* renamed from: b */
        C1336i f6334b;

        /* renamed from: c */
        AnimatorSet f6335c;

        /* renamed from: d */
        ArrayList<Animator> f6336d;

        /* renamed from: e */
        C0908a<Animator, String> f6337e;

        public C1328b(Context context, C1328b c1328b, Drawable.Callback callback, Resources resources) {
            if (c1328b != null) {
                this.f6333a = c1328b.f6333a;
                C1336i c1336i = c1328b.f6334b;
                if (c1336i != null) {
                    Drawable.ConstantState constantState = c1336i.getConstantState();
                    this.f6334b = (C1336i) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    C1336i c1336i2 = (C1336i) this.f6334b.mutate();
                    this.f6334b = c1336i2;
                    c1336i2.setCallback(callback);
                    this.f6334b.setBounds(c1328b.f6334b.getBounds());
                    this.f6334b.mo6588h(false);
                }
                ArrayList<Animator> arrayList = c1328b.f6336d;
                if (arrayList == null) {
                    return;
                }
                int size = arrayList.size();
                this.f6336d = new ArrayList<>(size);
                this.f6337e = new C0908a<>(size);
                for (int i = 0; i < size; i++) {
                    Animator animator = c1328b.f6336d.get(i);
                    Animator clone = animator.clone();
                    String str = c1328b.f6337e.get(animator);
                    clone.setTarget(this.f6334b.mo6579d(str));
                    this.f6336d.add(clone);
                    this.f6337e.put(clone, str);
                }
                mo6565a();
            }
        }

        /* renamed from: a */
        public void mo6565a() {
            if (this.f6335c == null) {
                this.f6335c = new AnimatorSet();
            }
            this.f6335c.playTogether(this.f6336d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6333a;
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
    private static class C1329c extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f6338a;

        public C1329c(Drawable.ConstantState constantState) {
            this.f6338a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6338a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6338a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1326c c1326c = new C1326c();
            Drawable newDrawable = this.f6338a.newDrawable();
            c1326c.f6343a = newDrawable;
            newDrawable.setCallback(c1326c.f6331g);
            return c1326c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1326c c1326c = new C1326c();
            Drawable newDrawable = this.f6338a.newDrawable(resources);
            c1326c.f6343a = newDrawable;
            newDrawable.setCallback(c1326c.f6331g);
            return c1326c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1326c c1326c = new C1326c();
            Drawable newDrawable = this.f6338a.newDrawable(resources, theme);
            c1326c.f6343a = newDrawable;
            newDrawable.setCallback(c1326c.f6331g);
            return c1326c;
        }
    }

    C1326c() {
        this(null, null, null);
    }

    private C1326c(Context context) {
        this(context, null, null);
    }

    private C1326c(Context context, C1328b c1328b, Resources resources) {
        this.f6328d = null;
        this.f6329e = null;
        this.f6330f = null;
        C1327a c1327a = new C1327a();
        this.f6331g = c1327a;
        this.f6327c = context;
        if (c1328b != null) {
            this.f6326b = c1328b;
        } else {
            this.f6326b = new C1328b(context, c1328b, c1327a, resources);
        }
    }

    /* renamed from: a */
    public static C1326c m7088a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1326c c1326c = new C1326c(context);
        c1326c.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1326c;
    }

    /* renamed from: b */
    private void m7089b(String str, Animator animator) {
        animator.setTarget(this.f6326b.f6334b.mo6579d(str));
        if (Build.VERSION.SDK_INT < 21) {
            m7090c(animator);
        }
        C1328b c1328b = this.f6326b;
        if (c1328b.f6336d == null) {
            c1328b.f6336d = new ArrayList<>();
            this.f6326b.f6337e = new C0908a<>();
        }
        this.f6326b.f6336d.add(animator);
        this.f6326b.f6337e.put(animator, str);
    }

    /* renamed from: c */
    private void m7090c(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m7090c(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if (!"fillColor".equals(propertyName) && !"strokeColor".equals(propertyName)) {
                return;
            }
            if (this.f6328d == null) {
                this.f6328d = new ArgbEvaluator();
            }
            objectAnimator.setEvaluator(this.f6328d);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2561a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            return C0474a.m2562b(drawable);
        }
        return false;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f6326b.f6334b.draw(canvas);
        if (!this.f6326b.f6335c.isStarted()) {
            return;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6343a;
        return drawable != null ? C0474a.m2564d(drawable) : this.f6326b.f6334b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f6326b.f6333a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6343a;
        return drawable != null ? C0474a.m2565e(drawable) : this.f6326b.f6334b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f6343a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C1329c(this.f6343a.getConstantState());
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f6326b.f6334b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f6326b.f6334b.getIntrinsicWidth();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.getOpacity() : this.f6326b.f6334b.getOpacity();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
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
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2567g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    obtainAttributes = C0473g.m2543k(resources, theme, attributeSet, C1324a.f6318e);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C1336i m7120b = C1336i.m7120b(resources, resourceId, theme);
                        m7120b.mo6588h(false);
                        m7120b.setCallback(this.f6331g);
                        C1336i c1336i = this.f6326b.f6334b;
                        if (c1336i != null) {
                            c1336i.setCallback(null);
                        }
                        this.f6326b.f6334b = m7120b;
                    }
                } else if ("target".equals(name)) {
                    obtainAttributes = resources.obtainAttributes(attributeSet, C1324a.f6319f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f6327c;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m7089b(string, C1331e.m7102i(context, resourceId2));
                    }
                } else {
                    continue;
                }
                obtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
        this.f6326b.mo6565a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6343a;
        return drawable != null ? C0474a.m2568h(drawable) : this.f6326b.f6334b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f6343a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f6326b.f6335c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.isStateful() : this.f6326b.f6334b.isStateful();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f6326b.f6334b.setBounds(rect);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.setLevel(i) : this.f6326b.f6334b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.setState(iArr) : this.f6326b.f6334b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f6326b.f6334b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2570j(drawable, z);
        } else {
            this.f6326b.f6334b.setAutoMirrored(z);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6326b.f6334b.setColorFilter(colorFilter);
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTint(int i) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2574n(drawable, i);
        } else {
            this.f6326b.f6334b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2575o(drawable, colorStateList);
        } else {
            this.f6326b.f6334b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2576p(drawable, mode);
        } else {
            this.f6326b.f6334b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f6326b.f6334b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (this.f6326b.f6335c.isStarted()) {
        } else {
            this.f6326b.f6335c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f6326b.f6335c.end();
        }
    }
}
