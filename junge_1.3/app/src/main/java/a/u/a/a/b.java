package a.u.a.a;

import a.h.c.b.g;
import a.u.a.a.g;
import android.animation.Animator;
import android.animation.AnimatorInflater;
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
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class b extends f implements Animatable {

    /* renamed from: c  reason: collision with root package name */
    public C0032b f1480c;

    /* renamed from: d  reason: collision with root package name */
    public Context f1481d;

    /* renamed from: e  reason: collision with root package name */
    public ArgbEvaluator f1482e;

    /* renamed from: f  reason: collision with root package name */
    public final Drawable.Callback f1483f;

    /* loaded from: classes.dex */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            b.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            b.this.unscheduleSelf(runnable);
        }
    }

    /* renamed from: a.u.a.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0032b extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public int f1485a;

        /* renamed from: b  reason: collision with root package name */
        public g f1486b;

        /* renamed from: c  reason: collision with root package name */
        public AnimatorSet f1487c;

        /* renamed from: d  reason: collision with root package name */
        public ArrayList<Animator> f1488d;

        /* renamed from: e  reason: collision with root package name */
        public a.e.a<Animator, String> f1489e;

        public C0032b(C0032b bVar, Drawable.Callback callback, Resources resources) {
            if (bVar != null) {
                this.f1485a = bVar.f1485a;
                g gVar = bVar.f1486b;
                if (gVar != null) {
                    Drawable.ConstantState constantState = gVar.getConstantState();
                    g gVar2 = (g) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    this.f1486b = gVar2;
                    gVar2.mutate();
                    this.f1486b = gVar2;
                    gVar2.setCallback(callback);
                    this.f1486b.setBounds(bVar.f1486b.getBounds());
                    this.f1486b.f1500g = false;
                }
                ArrayList<Animator> arrayList = bVar.f1488d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f1488d = new ArrayList<>(size);
                    this.f1489e = new a.e.a<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = bVar.f1488d.get(i);
                        Animator clone = animator.clone();
                        String orDefault = bVar.f1489e.getOrDefault(animator, null);
                        clone.setTarget(this.f1486b.f1496c.f1523b.p.getOrDefault(orDefault, null));
                        this.f1488d.add(clone);
                        this.f1489e.put(clone, orDefault);
                    }
                    if (this.f1487c == null) {
                        this.f1487c = new AnimatorSet();
                    }
                    this.f1487c.playTogether(this.f1488d);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1485a;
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

    public b() {
        this(null, null, null);
    }

    public b(Context context, C0032b bVar, Resources resources) {
        this.f1482e = null;
        a aVar = new a();
        this.f1483f = aVar;
        this.f1481d = context;
        this.f1480c = new C0032b(null, aVar, null);
    }

    public final void a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f1482e == null) {
                    this.f1482e = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f1482e);
            }
        }
    }

    @Override // a.u.a.a.f, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f1495b;
        if (drawable != null && Build.VERSION.SDK_INT >= 21) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f1495b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        return drawable.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f1480c.f1486b.draw(canvas);
        if (this.f1480c.f1487c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f1495b;
        if (drawable == null) {
            return this.f1480c.f1486b.getAlpha();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f1480c.f1485a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f1495b;
        if (drawable == null) {
            return this.f1480c.f1486b.getColorFilter();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f1495b == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new c(this.f1495b.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f1480c.f1486b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f1480c.f1486b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.getOpacity() : this.f1480c.f1486b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Animator animator;
        XmlResourceParser xmlResourceParser;
        Throwable th;
        XmlPullParserException e2;
        IOException e3;
        g gVar;
        int next;
        int i = Build.VERSION.SDK_INT;
        Drawable drawable = this.f1495b;
        if (drawable == null) {
            int eventType = xmlPullParser.getEventType();
            int depth = xmlPullParser.getDepth() + 1;
            while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if ("animated-vector".equals(name)) {
                        TypedArray j = g.j(resources, theme, attributeSet, a.u.a.a.a.f1477e);
                        int resourceId = j.getResourceId(0, 0);
                        if (resourceId != 0) {
                            PorterDuff.Mode mode = g.k;
                            if (i >= 24) {
                                gVar = new g();
                                gVar.f1495b = i >= 21 ? resources.getDrawable(resourceId, theme) : resources.getDrawable(resourceId);
                                new g.i(gVar.f1495b.getConstantState());
                            } else {
                                try {
                                    XmlResourceParser xml = resources.getXml(resourceId);
                                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                                    while (true) {
                                        next = xml.next();
                                        if (next == 2 || next == 1) {
                                            break;
                                        }
                                    }
                                    if (next != 2) {
                                        throw new XmlPullParserException("No start tag found");
                                        break;
                                    }
                                    gVar = g.a(resources, xml, asAttributeSet, theme);
                                } catch (IOException | XmlPullParserException e4) {
                                    Log.e("VectorDrawableCompat", "parser error", e4);
                                    gVar = null;
                                }
                            }
                            gVar.f1500g = false;
                            gVar.setCallback(this.f1483f);
                            g gVar2 = this.f1480c.f1486b;
                            if (gVar2 != null) {
                                gVar2.setCallback(null);
                            }
                            this.f1480c.f1486b = gVar;
                        }
                        j.recycle();
                    } else if ("target".equals(name)) {
                        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.u.a.a.a.f1478f);
                        String string = obtainAttributes.getString(0);
                        int resourceId2 = obtainAttributes.getResourceId(1, 0);
                        if (resourceId2 != 0) {
                            Context context = this.f1481d;
                            if (context != null) {
                                if (i >= 24) {
                                    animator = AnimatorInflater.loadAnimator(context, resourceId2);
                                } else {
                                    Resources resources2 = context.getResources();
                                    Resources.Theme theme2 = context.getTheme();
                                    try {
                                        try {
                                            xmlResourceParser = resources2.getAnimation(resourceId2);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            xmlResourceParser = null;
                                        }
                                    } catch (IOException e5) {
                                        e3 = e5;
                                    } catch (XmlPullParserException e6) {
                                        e2 = e6;
                                    }
                                    try {
                                        animator = a.u.a.a.c.a(context, resources2, theme2, xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), null, 0, 1.0f);
                                        xmlResourceParser.close();
                                    } catch (IOException e7) {
                                        e3 = e7;
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e3);
                                        throw notFoundException;
                                    } catch (XmlPullParserException e8) {
                                        e2 = e8;
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e2);
                                        throw notFoundException2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (xmlResourceParser != null) {
                                            xmlResourceParser.close();
                                        }
                                        throw th;
                                    }
                                }
                                animator.setTarget(this.f1480c.f1486b.f1496c.f1523b.p.getOrDefault(string, null));
                                if (i < 21) {
                                    a(animator);
                                }
                                C0032b bVar = this.f1480c;
                                if (bVar.f1488d == null) {
                                    bVar.f1488d = new ArrayList<>();
                                    this.f1480c.f1489e = new a.e.a<>();
                                }
                                this.f1480c.f1488d.add(animator);
                                this.f1480c.f1489e.put(animator, string);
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
            C0032b bVar2 = this.f1480c;
            if (bVar2.f1487c == null) {
                bVar2.f1487c = new AnimatorSet();
            }
            bVar2.f1487c.playTogether(bVar2.f1488d);
        } else if (i >= 21) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        } else {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f1495b;
        return drawable != null ? a.h.b.g.D(drawable) : this.f1480c.f1486b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f1495b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f1480c.f1487c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.isStateful() : this.f1480c.f1486b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f1480c.f1486b.setBounds(rect);
        }
    }

    @Override // a.u.a.a.f, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.setLevel(i) : this.f1480c.f1486b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.setState(iArr) : this.f1480c.f1486b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f1480c.f1486b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.L(drawable, z);
            return;
        }
        g gVar = this.f1480c.f1486b;
        Drawable drawable2 = gVar.f1495b;
        if (drawable2 != null) {
            a.h.b.g.L(drawable2, z);
        } else {
            gVar.f1496c.f1526e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        g gVar = this.f1480c.f1486b;
        Drawable drawable2 = gVar.f1495b;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
            return;
        }
        gVar.f1498e = colorFilter;
        gVar.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTint(int i) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.Y(drawable, i);
        } else {
            this.f1480c.f1486b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.Z(drawable, colorStateList);
        } else {
            this.f1480c.f1486b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.a0(drawable, mode);
        } else {
            this.f1480c.f1486b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f1480c.f1486b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (!this.f1480c.f1487c.isStarted()) {
            this.f1480c.f1487c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f1480c.f1487c.end();
        }
    }

    /* loaded from: classes.dex */
    public static class c extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public final Drawable.ConstantState f1490a;

        public c(Drawable.ConstantState constantState) {
            this.f1490a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f1490a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1490a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            b bVar = new b(null, null, null);
            Drawable newDrawable = this.f1490a.newDrawable();
            bVar.f1495b = newDrawable;
            newDrawable.setCallback(bVar.f1483f);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            b bVar = new b(null, null, null);
            Drawable newDrawable = this.f1490a.newDrawable(resources);
            bVar.f1495b = newDrawable;
            newDrawable.setCallback(bVar.f1483f);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            b bVar = new b(null, null, null);
            Drawable newDrawable = this.f1490a.newDrawable(resources, theme);
            bVar.f1495b = newDrawable;
            newDrawable.setCallback(bVar.f1483f);
            return bVar;
        }
    }
}
