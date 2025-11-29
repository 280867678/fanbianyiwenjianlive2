package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.DrawableContainer;
import androidx.appcompat.graphics.drawable.StateListDrawable;
import androidx.appcompat.resources.C0111R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public class AnimatedStateListDrawableCompat extends StateListDrawable implements TintAwareDrawable {

    /* renamed from: o */
    public AnimatedStateListState f416o;

    /* renamed from: p */
    public Transition f417p;

    /* renamed from: q */
    public int f418q;

    /* renamed from: r */
    public int f419r;

    /* renamed from: s */
    public boolean f420s;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AnimatableTransition extends Transition {

        /* renamed from: a */
        public final Animatable f421a;

        public AnimatableTransition(Animatable animatable) {
            super();
            this.f421a = animatable;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: c */
        public void mo42452c() {
            this.f421a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: d */
        public void mo42451d() {
            this.f421a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AnimatedStateListState extends StateListDrawable.StateListState {

        /* renamed from: K */
        public LongSparseArray<Long> f422K;

        /* renamed from: L */
        public SparseArrayCompat<Integer> f423L;

        public AnimatedStateListState(@Nullable AnimatedStateListState animatedStateListState, @NonNull AnimatedStateListDrawableCompat animatedStateListDrawableCompat, @Nullable Resources resources) {
            super(animatedStateListState, animatedStateListDrawableCompat, resources);
            if (animatedStateListState != null) {
                this.f422K = animatedStateListState.f422K;
                this.f423L = animatedStateListState.f423L;
                return;
            }
            this.f422K = new LongSparseArray<>();
            this.f423L = new SparseArrayCompat<>();
        }

        /* renamed from: c */
        public static long m42461c(int i, int i2) {
            return i2 | (i << 32);
        }

        /* renamed from: a */
        public int m42464a(int i, int i2, @NonNull Drawable drawable, boolean z) {
            int a = super.m42434a(drawable);
            long c = m42461c(i, i2);
            long j = z ? IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT : 0L;
            long j2 = a;
            this.f422K.m41467a(c, Long.valueOf(j2 | j));
            if (z) {
                this.f422K.m41467a(m42461c(i2, i), Long.valueOf(IjkMediaMeta.AV_CH_WIDE_RIGHT | j2 | j));
            }
            return a;
        }

        /* renamed from: b */
        public int m42462b(@NonNull int[] iArr) {
            int a = super.m42405a(iArr);
            return a >= 0 ? a : super.m42405a(StateSet.WILD_CARD);
        }

        /* renamed from: d */
        public int m42460d(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f423L.m41415b(i, 0).intValue();
        }

        /* renamed from: e */
        public boolean m42458e(int i, int i2) {
            return (this.f422K.m41464b(m42461c(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_WIDE_RIGHT) != 0;
        }

        /* renamed from: f */
        public boolean m42457f(int i, int i2) {
            return (this.f422K.m41464b(m42461c(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) != 0;
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.StateListState, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new AnimatedStateListDrawableCompat(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.StateListState, androidx.appcompat.graphics.drawable.DrawableContainer.DrawableContainerState
        /* renamed from: o */
        public void mo42403o() {
            this.f422K = this.f422K.clone();
            this.f423L = this.f423L.clone();
        }

        /* renamed from: d */
        public int m42459d(int i, int i2) {
            return (int) this.f422K.m41464b(m42461c(i, i2), -1L).longValue();
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.StateListState, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new AnimatedStateListDrawableCompat(this, resources);
        }

        /* renamed from: a */
        public int m42463a(@NonNull int[] iArr, @NonNull Drawable drawable, int i) {
            int a = super.m42404a(iArr, drawable);
            this.f423L.m41412c(a, Integer.valueOf(i));
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AnimatedVectorDrawableTransition extends Transition {

        /* renamed from: a */
        public final AnimatedVectorDrawableCompat f424a;

        public AnimatedVectorDrawableTransition(AnimatedVectorDrawableCompat animatedVectorDrawableCompat) {
            super();
            this.f424a = animatedVectorDrawableCompat;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: c */
        public void mo42452c() {
            this.f424a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: d */
        public void mo42451d() {
            this.f424a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AnimationDrawableTransition extends Transition {

        /* renamed from: a */
        public final ObjectAnimator f425a;

        /* renamed from: b */
        public final boolean f426b;

        public AnimationDrawableTransition(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            FrameInterpolator frameInterpolator = new FrameInterpolator(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(frameInterpolator.m42456a());
            ofInt.setInterpolator(frameInterpolator);
            this.f426b = z2;
            this.f425a = ofInt;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: a */
        public boolean mo42454a() {
            return this.f426b;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: b */
        public void mo42453b() {
            this.f425a.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: c */
        public void mo42452c() {
            this.f425a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* renamed from: d */
        public void mo42451d() {
            this.f425a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class Transition {
        public Transition() {
        }

        /* renamed from: a */
        public boolean mo42454a() {
            return false;
        }

        /* renamed from: b */
        public void mo42453b() {
        }

        /* renamed from: c */
        public abstract void mo42452c();

        /* renamed from: d */
        public abstract void mo42451d();
    }

    public AnimatedStateListDrawableCompat() {
        this(null, null);
    }

    /* renamed from: b */
    public void m42469b(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, C0111R.styleable.AnimatedStateListDrawableCompat);
        setVisible(a.getBoolean(C0111R.styleable.AnimatedStateListDrawableCompat_android_visible, true), true);
        m42471a(a);
        m42449a(resources);
        a.recycle();
        m42468c(context, resources, xmlPullParser, attributeSet, theme);
        m42467d();
    }

    /* renamed from: c */
    public final void m42468c(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals("item")) {
                        m42466d(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals("transition")) {
                        m42465e(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    public final void m42467d() {
        onStateChange(getState());
    }

    /* renamed from: e */
    public final int m42465e(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, C0111R.styleable.AnimatedStateListDrawableTransition);
        int resourceId = a.getResourceId(C0111R.styleable.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = a.getResourceId(C0111R.styleable.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = a.getResourceId(C0111R.styleable.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable b = resourceId3 > 0 ? ResourceManagerInternal.m41828a().m41808b(context, resourceId3) : null;
        boolean z = a.getBoolean(C0111R.styleable.AnimatedStateListDrawableTransition_android_reversible, false);
        a.recycle();
        if (b == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            } else if (xmlPullParser.getName().equals("animated-vector")) {
                b = AnimatedVectorDrawableCompat.m36398a(context, resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (b == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f416o.m42464a(resourceId, resourceId2, b, z);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        Transition transition = this.f417p;
        if (transition != null) {
            transition.mo42451d();
            this.f417p = null;
            m42450a(this.f418q);
            this.f418q = -1;
            this.f419r = -1;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f420s) {
            super.mutate();
            if (this == this) {
                this.f416o.mo42403o();
                this.f420s = true;
            }
        }
        return this;
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int b = this.f416o.m42462b(iArr);
        boolean z = b != m42445b() && (m42470b(b) || m42450a(b));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (this.f417p != null && (visible || z2)) {
            if (z) {
                this.f417p.mo42452c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    public AnimatedStateListDrawableCompat(@Nullable AnimatedStateListState animatedStateListState, @Nullable Resources resources) {
        super(null);
        this.f418q = -1;
        this.f419r = -1;
        mo42407a(new AnimatedStateListState(animatedStateListState, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: d */
    public final int m42466d(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, C0111R.styleable.AnimatedStateListDrawableItem);
        int resourceId = a.getResourceId(C0111R.styleable.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = a.getResourceId(C0111R.styleable.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable b = resourceId2 > 0 ? ResourceManagerInternal.m41828a().m41808b(context, resourceId2) : null;
        a.recycle();
        int[] a2 = m42408a(attributeSet);
        if (b == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            } else if (xmlPullParser.getName().equals("vector")) {
                b = VectorDrawableCompat.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (b != null) {
            return this.f416o.m42463a(a2, b, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* renamed from: a */
    public static AnimatedStateListDrawableCompat m42472a(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            AnimatedStateListDrawableCompat animatedStateListDrawableCompat = new AnimatedStateListDrawableCompat();
            animatedStateListDrawableCompat.m42469b(context, resources, xmlPullParser, attributeSet, theme);
            return animatedStateListDrawableCompat;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* loaded from: classes.dex */
    private static class FrameInterpolator implements TimeInterpolator {

        /* renamed from: a */
        public int[] f427a;

        /* renamed from: b */
        public int f428b;

        /* renamed from: c */
        public int f429c;

        public FrameInterpolator(AnimationDrawable animationDrawable, boolean z) {
            m42455a(animationDrawable, z);
        }

        /* renamed from: a */
        public int m42455a(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f428b = numberOfFrames;
            int[] iArr = this.f427a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f427a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f427a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f429c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f429c) + 0.5f);
            int i2 = this.f428b;
            int[] iArr = this.f427a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f429c : 0.0f);
        }

        /* renamed from: a */
        public int m42456a() {
            return this.f429c;
        }
    }

    /* renamed from: b */
    public final boolean m42470b(int i) {
        int i2;
        int d;
        Transition transition;
        Transition transition2 = this.f417p;
        if (transition2 == null) {
            i2 = m42445b();
        } else if (i == this.f418q) {
            return true;
        } else {
            if (i != this.f419r || !transition2.mo42454a()) {
                i2 = this.f418q;
                transition2.mo42451d();
            } else {
                transition2.mo42453b();
                this.f418q = this.f419r;
                this.f419r = i;
                return true;
            }
        }
        this.f417p = null;
        this.f419r = -1;
        this.f418q = -1;
        AnimatedStateListState animatedStateListState = this.f416o;
        int d2 = animatedStateListState.m42460d(i2);
        int d3 = animatedStateListState.m42460d(i);
        if (d3 == 0 || d2 == 0 || (d = animatedStateListState.m42459d(d2, d3)) < 0) {
            return false;
        }
        boolean f = animatedStateListState.m42457f(d2, d3);
        m42450a(d);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            transition = new AnimationDrawableTransition((AnimationDrawable) current, animatedStateListState.m42458e(d2, d3), f);
        } else if (current instanceof AnimatedVectorDrawableCompat) {
            transition = new AnimatedVectorDrawableTransition((AnimatedVectorDrawableCompat) current);
        } else {
            if (current instanceof Animatable) {
                transition = new AnimatableTransition((Animatable) current);
            }
            return false;
        }
        transition.mo42452c();
        this.f417p = transition;
        this.f419r = i2;
        this.f418q = i;
        return true;
    }

    /* renamed from: a */
    public final void m42471a(TypedArray typedArray) {
        AnimatedStateListState animatedStateListState = this.f416o;
        if (Build.VERSION.SDK_INT >= 21) {
            animatedStateListState.f455d |= typedArray.getChangingConfigurations();
        }
        animatedStateListState.m42428b(typedArray.getBoolean(C0111R.styleable.AnimatedStateListDrawableCompat_android_variablePadding, animatedStateListState.f460i));
        animatedStateListState.m42433a(typedArray.getBoolean(C0111R.styleable.AnimatedStateListDrawableCompat_android_constantSize, animatedStateListState.f463l));
        animatedStateListState.m42431b(typedArray.getInt(C0111R.styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration, animatedStateListState.f443A));
        animatedStateListState.m42426c(typedArray.getInt(C0111R.styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration, animatedStateListState.f444B));
        setDither(typedArray.getBoolean(C0111R.styleable.AnimatedStateListDrawableCompat_android_dither, animatedStateListState.f475x));
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    public AnimatedStateListState mo42409a() {
        return new AnimatedStateListState(this.f416o, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    public void mo42407a(@NonNull DrawableContainer.DrawableContainerState drawableContainerState) {
        super.mo42407a(drawableContainerState);
        if (drawableContainerState instanceof AnimatedStateListState) {
            this.f416o = (AnimatedStateListState) drawableContainerState;
        }
    }
}
