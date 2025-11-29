package androidx.vectordrawable.p058a.p059a;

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
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.p013b.ArrayMap;
import androidx.vectordrawable.p058a.p059a.Animatable2Compat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.vectordrawable.a.a.c */
/* loaded from: classes.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {

    /* renamed from: e */
    private static final String f7595e = "AnimatedVDCompat";

    /* renamed from: f */
    private static final String f7596f = "animated-vector";

    /* renamed from: g */
    private static final String f7597g = "target";

    /* renamed from: h */
    private static final boolean f7598h = false;

    /* renamed from: a */
    C1048b f7599a;

    /* renamed from: b */
    ArrayList<Animatable2Compat.AbstractC1043a> f7600b;

    /* renamed from: c */
    final Drawable.Callback f7601c;

    /* renamed from: i */
    private C1047a f7602i;

    /* renamed from: j */
    private Context f7603j;

    /* renamed from: k */
    private ArgbEvaluator f7604k;

    /* renamed from: l */
    private Animator.AnimatorListener f7605l;

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    private AnimatedVectorDrawableCompat(@Nullable Context context) {
        this(context, null, null);
    }

    private AnimatedVectorDrawableCompat(@Nullable Context context, @Nullable C1047a aVar, @Nullable Resources resources) {
        this.f7604k = null;
        this.f7605l = null;
        this.f7600b = null;
        this.f7601c = new Drawable.Callback() { // from class: androidx.vectordrawable.a.a.c.1
            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                AnimatedVectorDrawableCompat.this.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                AnimatedVectorDrawableCompat.this.scheduleSelf(runnable, j);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                AnimatedVectorDrawableCompat.this.unscheduleSelf(runnable);
            }
        };
        this.f7603j = context;
        if (aVar != null) {
            this.f7602i = aVar;
        } else {
            this.f7602i = new C1047a(context, aVar, this.f7601c, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f7630d != null) {
            this.f7630d.mutate();
        }
        return this;
    }

    @Nullable
    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m31384a(@NonNull Context context, @DrawableRes int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat(context);
            cVar.f7630d = ResourcesCompat.m35808a(context.getResources(), i, context.getTheme());
            cVar.f7630d.setCallback(cVar.f7601c);
            cVar.f7599a = new C1048b(cVar.f7630d.getConstantState());
            return cVar;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return m31383a(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f7595e, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f7595e, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m31383a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat(context);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f7630d == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C1048b(this.f7630d.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f7630d != null) {
            return this.f7630d.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f7602i.f7608a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f7630d != null) {
            this.f7630d.draw(canvas);
            return;
        }
        this.f7602i.f7609b.draw(canvas);
        if (this.f7602i.f7610c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f7630d != null) {
            this.f7630d.setBounds(rect);
        } else {
            this.f7602i.f7609b.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f7630d != null) {
            return this.f7630d.setState(iArr);
        }
        return this.f7602i.f7609b.setState(iArr);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f7630d != null) {
            return this.f7630d.setLevel(i);
        }
        return this.f7602i.f7609b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f7630d != null) {
            return DrawableCompat.m35681c(this.f7630d);
        }
        return this.f7602i.f7609b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f7630d != null) {
            this.f7630d.setAlpha(i);
        } else {
            this.f7602i.f7609b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f7630d != null) {
            this.f7630d.setColorFilter(colorFilter);
        } else {
            this.f7602i.f7609b.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        if (this.f7630d != null) {
            return DrawableCompat.m35679e(this.f7630d);
        }
        return this.f7602i.f7609b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f7630d != null) {
            DrawableCompat.m35690a(this.f7630d, i);
        } else {
            this.f7602i.f7609b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f7630d != null) {
            DrawableCompat.m35688a(this.f7630d, colorStateList);
        } else {
            this.f7602i.f7609b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f7630d != null) {
            DrawableCompat.m35685a(this.f7630d, mode);
        } else {
            this.f7602i.f7609b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f7630d != null) {
            return this.f7630d.setVisible(z, z2);
        }
        this.f7602i.f7609b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.f7630d != null) {
            return this.f7630d.isStateful();
        }
        return this.f7602i.f7609b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f7630d != null) {
            return this.f7630d.getOpacity();
        }
        return this.f7602i.f7609b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f7630d != null) {
            return this.f7630d.getIntrinsicWidth();
        }
        return this.f7602i.f7609b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f7630d != null) {
            return this.f7630d.getIntrinsicHeight();
        }
        return this.f7602i.f7609b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f7630d != null) {
            return DrawableCompat.m35683b(this.f7630d);
        }
        return this.f7602i.f7609b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f7630d != null) {
            DrawableCompat.m35684a(this.f7630d, z);
        } else {
            this.f7602i.f7609b.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f7630d != null) {
            DrawableCompat.m35686a(this.f7630d, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (f7596f.equals(name)) {
                    TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7527M);
                    int resourceId = a.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat a2 = VectorDrawableCompat.m31343a(resources, resourceId, theme);
                        a2.m31337a(false);
                        a2.setCallback(this.f7601c);
                        if (this.f7602i.f7609b != null) {
                            this.f7602i.f7609b.setCallback(null);
                        }
                        this.f7602i.f7609b = a2;
                    }
                    a.recycle();
                } else if (f7597g.equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AndroidResources.f7529O);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f7603j;
                        if (context != null) {
                            m31379a(string, AnimatorInflaterCompat.m31368a(context, resourceId2));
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
        this.f7602i.m31375a();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        if (this.f7630d != null) {
            DrawableCompat.m35687a(this.f7630d, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f7630d != null) {
            return DrawableCompat.m35680d(this.f7630d);
        }
        return false;
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    @RequiresApi(24)
    /* renamed from: androidx.vectordrawable.a.a.c$b */
    /* loaded from: classes.dex */
    private static class C1048b extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f7613a;

        public C1048b(Drawable.ConstantState constantState) {
            this.f7613a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f7630d = this.f7613a.newDrawable();
            cVar.f7630d.setCallback(cVar.f7601c);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f7630d = this.f7613a.newDrawable(resources);
            cVar.f7630d.setCallback(cVar.f7601c);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f7630d = this.f7613a.newDrawable(resources, theme);
            cVar.f7630d.setCallback(cVar.f7601c);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f7613a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f7613a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.c$a */
    /* loaded from: classes.dex */
    public static class C1047a extends Drawable.ConstantState {

        /* renamed from: a */
        int f7608a;

        /* renamed from: b */
        VectorDrawableCompat f7609b;

        /* renamed from: c */
        AnimatorSet f7610c;

        /* renamed from: d */
        ArrayList<Animator> f7611d;

        /* renamed from: e */
        ArrayMap<Animator, String> f7612e;

        public C1047a(Context context, C1047a aVar, Drawable.Callback callback, Resources resources) {
            if (aVar != null) {
                this.f7608a = aVar.f7608a;
                VectorDrawableCompat iVar = aVar.f7609b;
                if (iVar != null) {
                    Drawable.ConstantState constantState = iVar.getConstantState();
                    if (resources != null) {
                        this.f7609b = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f7609b = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    this.f7609b = (VectorDrawableCompat) this.f7609b.mutate();
                    this.f7609b.setCallback(callback);
                    this.f7609b.setBounds(aVar.f7609b.getBounds());
                    this.f7609b.m31337a(false);
                }
                ArrayList<Animator> arrayList = aVar.f7611d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f7611d = new ArrayList<>(size);
                    this.f7612e = new ArrayMap<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = aVar.f7611d.get(i);
                        Animator clone = animator.clone();
                        String str = aVar.f7612e.get(animator);
                        clone.setTarget(this.f7609b.m31338a(str));
                        this.f7611d.add(clone);
                        this.f7612e.put(clone, str);
                    }
                    m31375a();
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f7608a;
        }

        /* renamed from: a */
        public void m31375a() {
            if (this.f7610c == null) {
                this.f7610c = new AnimatorSet();
            }
            this.f7610c.playTogether(this.f7611d);
        }
    }

    /* renamed from: a */
    private void m31385a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m31385a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f7604k == null) {
                    this.f7604k = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f7604k);
            }
        }
    }

    /* renamed from: a */
    private void m31379a(String str, Animator animator) {
        animator.setTarget(this.f7602i.f7609b.m31338a(str));
        if (Build.VERSION.SDK_INT < 21) {
            m31385a(animator);
        }
        if (this.f7602i.f7611d == null) {
            this.f7602i.f7611d = new ArrayList<>();
            this.f7602i.f7612e = new ArrayMap<>();
        }
        this.f7602i.f7611d.add(animator);
        this.f7602i.f7612e.put(animator, str);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.f7630d != null) {
            return ((AnimatedVectorDrawable) this.f7630d).isRunning();
        }
        return this.f7602i.f7610c.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f7630d != null) {
            ((AnimatedVectorDrawable) this.f7630d).start();
        } else if (!this.f7602i.f7610c.isStarted()) {
            this.f7602i.f7610c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f7630d != null) {
            ((AnimatedVectorDrawable) this.f7630d).stop();
        } else {
            this.f7602i.f7610c.end();
        }
    }

    @RequiresApi(23)
    /* renamed from: a */
    private static boolean m31382a(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.AbstractC1043a aVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(aVar.m31388a());
    }

    @Override // androidx.vectordrawable.p058a.p059a.Animatable2Compat
    /* renamed from: a */
    public void mo24592a(@NonNull Animatable2Compat.AbstractC1043a aVar) {
        if (this.f7630d != null) {
            m31377b((AnimatedVectorDrawable) this.f7630d, aVar);
        } else if (aVar != null) {
            if (this.f7600b == null) {
                this.f7600b = new ArrayList<>();
            }
            if (!this.f7600b.contains(aVar)) {
                this.f7600b.add(aVar);
                if (this.f7605l == null) {
                    this.f7605l = new AnimatorListenerAdapter() { // from class: androidx.vectordrawable.a.a.c.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f7600b);
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((Animatable2Compat.AbstractC1043a) arrayList.get(i)).m31387a(AnimatedVectorDrawableCompat.this);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f7600b);
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((Animatable2Compat.AbstractC1043a) arrayList.get(i)).m31386b(AnimatedVectorDrawableCompat.this);
                            }
                        }
                    };
                }
                this.f7602i.f7610c.addListener(this.f7605l);
            }
        }
    }

    @RequiresApi(23)
    /* renamed from: b */
    private static void m31377b(@NonNull AnimatedVectorDrawable animatedVectorDrawable, @NonNull Animatable2Compat.AbstractC1043a aVar) {
        animatedVectorDrawable.registerAnimationCallback(aVar.m31388a());
    }

    /* renamed from: b */
    private void m31378b() {
        if (this.f7605l != null) {
            this.f7602i.f7610c.removeListener(this.f7605l);
            this.f7605l = null;
        }
    }

    @Override // androidx.vectordrawable.p058a.p059a.Animatable2Compat
    /* renamed from: b */
    public boolean mo24588b(@NonNull Animatable2Compat.AbstractC1043a aVar) {
        if (this.f7630d != null) {
            m31382a((AnimatedVectorDrawable) this.f7630d, aVar);
        }
        ArrayList<Animatable2Compat.AbstractC1043a> arrayList = this.f7600b;
        if (arrayList == null || aVar == null) {
            return false;
        }
        boolean remove = arrayList.remove(aVar);
        if (this.f7600b.size() == 0) {
            m31378b();
        }
        return remove;
    }

    @Override // androidx.vectordrawable.p058a.p059a.Animatable2Compat
    /* renamed from: a */
    public void mo24594a() {
        if (this.f7630d != null) {
            ((AnimatedVectorDrawable) this.f7630d).clearAnimationCallbacks();
            return;
        }
        m31378b();
        ArrayList<Animatable2Compat.AbstractC1043a> arrayList = this.f7600b;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    /* renamed from: a */
    public static void m31380a(Drawable drawable, Animatable2Compat.AbstractC1043a aVar) {
        if (drawable != null && aVar != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                m31377b((AnimatedVectorDrawable) drawable, aVar);
            } else {
                ((AnimatedVectorDrawableCompat) drawable).mo24592a(aVar);
            }
        }
    }

    /* renamed from: b */
    public static boolean m31376b(Drawable drawable, Animatable2Compat.AbstractC1043a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return m31382a((AnimatedVectorDrawable) drawable, aVar);
        }
        return ((AnimatedVectorDrawableCompat) drawable).mo24588b(aVar);
    }

    /* renamed from: a */
    public static void m31381a(Drawable drawable) {
        if (drawable instanceof Animatable) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((AnimatedVectorDrawableCompat) drawable).mo24594a();
            }
        }
    }
}
