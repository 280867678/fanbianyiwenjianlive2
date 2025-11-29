package a.b.e.a;

import a.b.e.a.b;
import a.b.e.a.e;
import a.e.i;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public class a extends a.b.e.a.e implements a.h.d.l.a {
    public c q;
    public g r;
    public int s;
    public int t;
    public boolean u;

    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: a  reason: collision with root package name */
        public final Animatable f122a;

        public b(Animatable animatable) {
            super(null);
            this.f122a = animatable;
        }

        @Override // a.b.e.a.a.g
        public void c() {
            this.f122a.start();
        }

        @Override // a.b.e.a.a.g
        public void d() {
            this.f122a.stop();
        }
    }

    /* loaded from: classes.dex */
    public static class c extends e.a {
        public a.e.e<Long> K;
        public i<Integer> L;

        public c(c cVar, a aVar, Resources resources) {
            super(cVar, aVar, resources);
            i<Integer> iVar;
            if (cVar != null) {
                this.K = cVar.K;
                iVar = cVar.L;
            } else {
                this.K = new a.e.e<>();
                iVar = new i<>(10);
            }
            this.L = iVar;
        }

        public static long h(int i, int i2) {
            return i2 | (i << 32);
        }

        @Override // a.b.e.a.e.a, a.b.e.a.b.c
        public void e() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        public int i(int i) {
            if (i < 0) {
                return 0;
            }
            return this.L.e(i, 0).intValue();
        }

        @Override // a.b.e.a.e.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // a.b.e.a.e.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends g {

        /* renamed from: a  reason: collision with root package name */
        public final a.u.a.a.b f123a;

        public d(a.u.a.a.b bVar) {
            super(null);
            this.f123a = bVar;
        }

        @Override // a.b.e.a.a.g
        public void c() {
            this.f123a.start();
        }

        @Override // a.b.e.a.a.g
        public void d() {
            this.f123a.stop();
        }
    }

    /* loaded from: classes.dex */
    public static class e extends g {

        /* renamed from: a  reason: collision with root package name */
        public final ObjectAnimator f124a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f125b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super(null);
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(fVar.f128c);
            ofInt.setInterpolator(fVar);
            this.f125b = z2;
            this.f124a = ofInt;
        }

        @Override // a.b.e.a.a.g
        public boolean a() {
            return this.f125b;
        }

        @Override // a.b.e.a.a.g
        public void b() {
            this.f124a.reverse();
        }

        @Override // a.b.e.a.a.g
        public void c() {
            this.f124a.start();
        }

        @Override // a.b.e.a.a.g
        public void d() {
            this.f124a.cancel();
        }
    }

    /* loaded from: classes.dex */
    public static class f implements TimeInterpolator {

        /* renamed from: a  reason: collision with root package name */
        public int[] f126a;

        /* renamed from: b  reason: collision with root package name */
        public int f127b;

        /* renamed from: c  reason: collision with root package name */
        public int f128c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f127b = numberOfFrames;
            int[] iArr = this.f126a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f126a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f126a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f128c = i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            int i = (int) ((f2 * this.f128c) + 0.5f);
            int i2 = this.f127b;
            int[] iArr = this.f126a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f128c : 0.0f);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class g {
        public g(C0003a aVar) {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(c cVar, Resources resources) {
        super(null);
        this.s = -1;
        this.t = -1;
        c cVar2 = new c(cVar, this, resources);
        super.e(cVar2);
        this.q = cVar2;
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0213, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(b.a.a.a.a.h(r21, new java.lang.StringBuilder(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static a.b.e.a.a g(android.content.Context r19, android.content.res.Resources r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.content.res.Resources.Theme r23) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.e.a.a.g(android.content.Context, android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):a.b.e.a.a");
    }

    @Override // a.b.e.a.e, a.b.e.a.b
    public b.c b() {
        return new c(this.q, this, null);
    }

    @Override // a.b.e.a.e, a.b.e.a.b
    public void e(b.c cVar) {
        super.e(cVar);
        if (cVar instanceof c) {
            this.q = (c) cVar;
        }
    }

    @Override // a.b.e.a.e
    public e.a f() {
        return new c(this.q, this, null);
    }

    @Override // a.b.e.a.e, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // a.b.e.a.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.r;
        if (gVar != null) {
            gVar.d();
            this.r = null;
            d(this.s);
            this.s = -1;
            this.t = -1;
        }
    }

    @Override // a.b.e.a.e, a.b.e.a.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.u) {
            super.mutate();
            if (this == this) {
                this.q.e();
                this.u = true;
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00eb  */
    @Override // a.b.e.a.e, a.b.e.a.b, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onStateChange(int[] r19) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.e.a.a.onStateChange(int[]):boolean");
    }

    @Override // a.b.e.a.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        g gVar = this.r;
        if (gVar != null && (visible || z2)) {
            if (z) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
