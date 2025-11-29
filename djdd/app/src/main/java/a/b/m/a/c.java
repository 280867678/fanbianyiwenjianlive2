package a.b.m.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.p;
import a.b.m.a.b;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.content.m.g;
import android.support.v4.content.m.h;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: AnimatedVectorDrawableCompat.java */
/* loaded from: classes.dex */
public class c extends i implements a.b.m.a.b {

    /* renamed from: i  reason: collision with root package name */
    private static final String f218i = "AnimatedVDCompat";

    /* renamed from: j  reason: collision with root package name */
    private static final String f219j = "animated-vector";

    /* renamed from: k  reason: collision with root package name */
    private static final String f220k = "target";
    private static final boolean l = false;

    /* renamed from: b  reason: collision with root package name */
    private C0012c f221b;

    /* renamed from: c  reason: collision with root package name */
    private Context f222c;

    /* renamed from: d  reason: collision with root package name */
    private ArgbEvaluator f223d;

    /* renamed from: e  reason: collision with root package name */
    d f224e;

    /* renamed from: f  reason: collision with root package name */
    private Animator.AnimatorListener f225f;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<b.a> f226g;

    /* renamed from: h  reason: collision with root package name */
    final Drawable.Callback f227h;

    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* loaded from: classes.dex */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
            c.this.scheduleSelf(runnable, j2);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f226g);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((b.a) arrayList.get(i2)).a(c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f226g);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((b.a) arrayList.get(i2)).b(c.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* renamed from: a.b.m.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0012c extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f230a;

        /* renamed from: b  reason: collision with root package name */
        j f231b;

        /* renamed from: c  reason: collision with root package name */
        AnimatorSet f232c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<Animator> f233d;

        /* renamed from: e  reason: collision with root package name */
        a.b.v.l.a<Animator, String> f234e;

        public C0012c(Context context, C0012c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f230a = cVar.f230a;
                j jVar = cVar.f231b;
                if (jVar != null) {
                    Drawable.ConstantState constantState = jVar.getConstantState();
                    if (resources != null) {
                        this.f231b = (j) constantState.newDrawable(resources);
                    } else {
                        this.f231b = (j) constantState.newDrawable();
                    }
                    this.f231b = (j) this.f231b.mutate();
                    this.f231b.setCallback(callback);
                    this.f231b.setBounds(cVar.f231b.getBounds());
                    this.f231b.a(false);
                }
                ArrayList<Animator> arrayList = cVar.f233d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f233d = new ArrayList<>(size);
                    this.f234e = new a.b.v.l.a<>(size);
                    for (int i2 = 0; i2 < size; i2++) {
                        Animator animator = cVar.f233d.get(i2);
                        Animator clone = animator.clone();
                        String str = cVar.f234e.get(animator);
                        clone.setTarget(this.f231b.a(str));
                        this.f233d.add(clone);
                        this.f234e.put(clone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.f232c == null) {
                this.f232c = new AnimatorSet();
            }
            this.f232c.playTogether(this.f233d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f230a;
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

    c() {
        this(null, null, null);
    }

    @h0
    public static c a(@g0 Context context, @p int i2) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            c cVar = new c(context);
            cVar.f250a = g.c(context.getResources(), i2, context.getTheme());
            cVar.f250a.setCallback(cVar.f227h);
            cVar.f224e = new d(cVar.f250a.getConstantState());
            return cVar;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i2);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return a(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e2) {
            Log.e(f218i, "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e(f218i, "parser error", e3);
            return null;
        }
    }

    @l0(23)
    private static boolean b(AnimatedVectorDrawable animatedVectorDrawable, b.a aVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(aVar.a());
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return android.support.v4.graphics.drawable.a.a(drawable);
        }
        return false;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f221b.f231b.draw(canvas);
        if (this.f221b.f232c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return android.support.v4.graphics.drawable.a.c(drawable);
        }
        return this.f221b.f231b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f221b.f230a;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f250a;
        if (drawable == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(drawable.getConstantState());
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f221b.f231b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f221b.f231b.getIntrinsicWidth();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f221b.f231b.getOpacity();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (f219j.equals(name)) {
                    TypedArray a2 = h.a(resources, theme, attributeSet, a.b.m.a.a.L);
                    int resourceId = a2.getResourceId(0, 0);
                    if (resourceId != 0) {
                        j a3 = j.a(resources, resourceId, theme);
                        a3.a(false);
                        a3.setCallback(this.f227h);
                        j jVar = this.f221b.f231b;
                        if (jVar != null) {
                            jVar.setCallback(null);
                        }
                        this.f221b.f231b = a3;
                    }
                    a2.recycle();
                } else if (f220k.equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.b.m.a.a.N);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f222c;
                        if (context != null) {
                            a(string, e.a(context, resourceId2));
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f221b.a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return android.support.v4.graphics.drawable.a.f(drawable);
        }
        return this.f221b.f231b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f221b.f232c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f221b.f231b.isStateful();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f221b.f231b.setBounds(rect);
        }
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.setLevel(i2);
        }
        return this.f221b.f231b.setLevel(i2);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f221b.f231b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else {
            this.f221b.f231b.setAlpha(i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, z);
        } else {
            this.f221b.f231b.setAutoMirrored(z);
        }
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i2) {
        super.setChangingConfigurations(i2);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i2, PorterDuff.Mode mode) {
        super.setColorFilter(i2, mode);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i2, int i3, int i4, int i5) {
        super.setHotspotBounds(i2, i3, i4, i5);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.b(drawable, i2);
        } else {
            this.f221b.f231b.setTint(i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, colorStateList);
        } else {
            this.f221b.f231b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, mode);
        } else {
            this.f221b.f231b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f221b.f231b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (!this.f221b.f232c.isStarted()) {
            this.f221b.f232c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f221b.f232c.end();
        }
    }

    private c(@h0 Context context) {
        this(context, null, null);
    }

    private void b() {
        Animator.AnimatorListener animatorListener = this.f225f;
        if (animatorListener != null) {
            this.f221b.f232c.removeListener(animatorListener);
            this.f225f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f221b.f231b.setColorFilter(colorFilter);
        }
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    @l0(24)
    /* loaded from: classes.dex */
    private static class d extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f235a;

        public d(Drawable.ConstantState constantState) {
            this.f235a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f235a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f235a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            c cVar = new c();
            cVar.f250a = this.f235a.newDrawable();
            cVar.f250a.setCallback(cVar.f227h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            c cVar = new c();
            cVar.f250a = this.f235a.newDrawable(resources);
            cVar.f250a.setCallback(cVar.f227h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            c cVar = new c();
            cVar.f250a = this.f235a.newDrawable(resources, theme);
            cVar.f250a.setCallback(cVar.f227h);
            return cVar;
        }
    }

    private c(@h0 Context context, @h0 C0012c cVar, @h0 Resources resources) {
        this.f223d = null;
        this.f225f = null;
        this.f226g = null;
        this.f227h = new a();
        this.f222c = context;
        if (cVar != null) {
            this.f221b = cVar;
        } else {
            this.f221b = new C0012c(context, cVar, this.f227h, resources);
        }
    }

    @Override // a.b.m.a.b
    public boolean b(@g0 b.a aVar) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            b((AnimatedVectorDrawable) drawable, aVar);
        }
        ArrayList<b.a> arrayList = this.f226g;
        if (arrayList == null || aVar == null) {
            return false;
        }
        boolean remove = arrayList.remove(aVar);
        if (this.f226g.size() == 0) {
            b();
        }
        return remove;
    }

    public static boolean b(Drawable drawable, b.a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return b((AnimatedVectorDrawable) drawable, aVar);
        }
        return ((c) drawable).b(aVar);
    }

    public static c a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar = new c(context);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    private void a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i2 = 0; i2 < childAnimations.size(); i2++) {
                a(childAnimations.get(i2));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f223d == null) {
                    this.f223d = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f223d);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    private void a(String str, Animator animator) {
        animator.setTarget(this.f221b.f231b.a(str));
        if (Build.VERSION.SDK_INT < 21) {
            a(animator);
        }
        C0012c cVar = this.f221b;
        if (cVar.f233d == null) {
            cVar.f233d = new ArrayList<>();
            this.f221b.f234e = new a.b.v.l.a<>();
        }
        this.f221b.f233d.add(animator);
        this.f221b.f234e.put(animator, str);
    }

    @Override // a.b.m.a.b
    public void a(@g0 b.a aVar) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            a((AnimatedVectorDrawable) drawable, aVar);
        } else if (aVar != null) {
            if (this.f226g == null) {
                this.f226g = new ArrayList<>();
            }
            if (!this.f226g.contains(aVar)) {
                this.f226g.add(aVar);
                if (this.f225f == null) {
                    this.f225f = new b();
                }
                this.f221b.f232c.addListener(this.f225f);
            }
        }
    }

    @l0(23)
    private static void a(@g0 AnimatedVectorDrawable animatedVectorDrawable, @g0 b.a aVar) {
        animatedVectorDrawable.registerAnimationCallback(aVar.a());
    }

    @Override // a.b.m.a.b
    public void a() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            return;
        }
        b();
        ArrayList<b.a> arrayList = this.f226g;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public static void a(Drawable drawable, b.a aVar) {
        if (drawable != null && aVar != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                a((AnimatedVectorDrawable) drawable, aVar);
            } else {
                ((c) drawable).a(aVar);
            }
        }
    }

    public static void a(Drawable drawable) {
        if (drawable != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((c) drawable).a();
            }
        }
    }
}
