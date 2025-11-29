package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.d;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.q;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.request.a;
import com.bumptech.glide.util.b;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.l;
import java.util.Map;

/* compiled from: BaseRequestOptions.java */
/* loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private static final int O0 = -1;
    private static final int P0 = 2;
    private static final int Q0 = 4;
    private static final int R0 = 8;
    private static final int S0 = 16;
    private static final int T0 = 32;
    private static final int U0 = 64;
    private static final int V0 = 128;
    private static final int W0 = 256;
    private static final int X0 = 512;
    private static final int Y0 = 1024;
    private static final int Z0 = 2048;
    private static final int a1 = 4096;
    private static final int b1 = 8192;
    private static final int c1 = 16384;
    private static final int d1 = 32768;
    private static final int e1 = 65536;
    private static final int f1 = 131072;
    private static final int g1 = 262144;
    private static final int h1 = 524288;
    private static final int i1 = 1048576;
    private boolean A0;
    @Nullable
    private Drawable C0;
    private int D0;
    private boolean H0;
    @Nullable
    private Resources.Theme I0;
    private boolean J0;
    private boolean K0;
    private boolean L0;
    private boolean N0;
    private int o0;
    @Nullable
    private Drawable s0;
    private int t0;
    @Nullable
    private Drawable u0;
    private int v0;
    private float p0 = 1.0f;
    @NonNull
    private j q0 = j.e;
    @NonNull
    private Priority r0 = Priority.NORMAL;
    private boolean w0 = true;
    private int x0 = -1;
    private int y0 = -1;
    @NonNull
    private c z0 = com.bumptech.glide.n.c.a();
    private boolean B0 = true;
    @NonNull
    private f E0 = new f();
    @NonNull
    private Map<Class<?>, i<?>> F0 = new b();
    @NonNull
    private Class<?> G0 = Object.class;
    private boolean M0 = true;

    private T Y() {
        return this;
    }

    @NonNull
    private T Z() {
        if (!this.H0) {
            return Y();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    private static boolean b(int i, int i2) {
        return (i & i2) != 0;
    }

    @NonNull
    public final Priority A() {
        return this.r0;
    }

    @NonNull
    public final Class<?> B() {
        return this.G0;
    }

    @NonNull
    public final c C() {
        return this.z0;
    }

    public final float D() {
        return this.p0;
    }

    @Nullable
    public final Resources.Theme E() {
        return this.I0;
    }

    @NonNull
    public final Map<Class<?>, i<?>> F() {
        return this.F0;
    }

    public final boolean G() {
        return this.N0;
    }

    public final boolean H() {
        return this.K0;
    }

    protected boolean I() {
        return this.J0;
    }

    public final boolean J() {
        return g(4);
    }

    public final boolean K() {
        return this.H0;
    }

    public final boolean L() {
        return this.w0;
    }

    public final boolean M() {
        return g(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean N() {
        return this.M0;
    }

    public final boolean O() {
        return g(256);
    }

    public final boolean P() {
        return this.B0;
    }

    public final boolean Q() {
        return this.A0;
    }

    public final boolean R() {
        return g(2048);
    }

    public final boolean S() {
        return l.b(this.y0, this.x0);
    }

    @NonNull
    public T T() {
        this.H0 = true;
        return Y();
    }

    @NonNull
    @CheckResult
    public T U() {
        return a(DownsampleStrategy.e, new com.bumptech.glide.load.resource.bitmap.l());
    }

    @NonNull
    @CheckResult
    public T V() {
        return c(DownsampleStrategy.f4073d, new m());
    }

    @NonNull
    @CheckResult
    public T W() {
        return a(DownsampleStrategy.e, new n());
    }

    @NonNull
    @CheckResult
    public T X() {
        return c(DownsampleStrategy.f4072c, new s());
    }

    @NonNull
    @CheckResult
    public T a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.J0) {
            return (T) clone().a(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.p0 = f;
        this.o0 |= 2;
        return Z();
    }

    @NonNull
    @CheckResult
    public T b(@Nullable Drawable drawable) {
        if (this.J0) {
            return (T) clone().b(drawable);
        }
        this.C0 = drawable;
        this.o0 |= 8192;
        this.D0 = 0;
        this.o0 &= -16385;
        return Z();
    }

    @NonNull
    @CheckResult
    public T c(boolean z) {
        if (this.J0) {
            return (T) clone().c(z);
        }
        this.N0 = z;
        this.o0 |= 1048576;
        return Z();
    }

    @NonNull
    @CheckResult
    public T d(boolean z) {
        if (this.J0) {
            return (T) clone().d(z);
        }
        this.K0 = z;
        this.o0 |= 262144;
        return Z();
    }

    @NonNull
    @CheckResult
    public T e(@DrawableRes int i) {
        if (this.J0) {
            return (T) clone().e(i);
        }
        this.v0 = i;
        this.o0 |= 128;
        this.u0 = null;
        this.o0 &= -65;
        return Z();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.p0, this.p0) == 0 && this.t0 == aVar.t0 && l.b(this.s0, aVar.s0) && this.v0 == aVar.v0 && l.b(this.u0, aVar.u0) && this.D0 == aVar.D0 && l.b(this.C0, aVar.C0) && this.w0 == aVar.w0 && this.x0 == aVar.x0 && this.y0 == aVar.y0 && this.A0 == aVar.A0 && this.B0 == aVar.B0 && this.K0 == aVar.K0 && this.L0 == aVar.L0 && this.q0.equals(aVar.q0) && this.r0 == aVar.r0 && this.E0.equals(aVar.E0) && this.F0.equals(aVar.F0) && this.G0.equals(aVar.G0) && l.b(this.z0, aVar.z0) && l.b(this.I0, aVar.I0);
    }

    @NonNull
    @CheckResult
    public T f(@IntRange(from = 0) int i) {
        return a((e<e>) com.bumptech.glide.load.k.y.b.f4002b, (e) Integer.valueOf(i));
    }

    @NonNull
    @CheckResult
    public T g() {
        return a((e<e>) o.k, (e) false);
    }

    @NonNull
    @CheckResult
    public T h() {
        return a((e<e>) com.bumptech.glide.load.l.g.i.f4048b, (e) true);
    }

    public int hashCode() {
        return l.a(this.I0, l.a(this.z0, l.a(this.G0, l.a(this.F0, l.a(this.E0, l.a(this.r0, l.a(this.q0, l.a(this.L0, l.a(this.K0, l.a(this.B0, l.a(this.A0, l.a(this.y0, l.a(this.x0, l.a(this.w0, l.a(this.C0, l.a(this.D0, l.a(this.u0, l.a(this.v0, l.a(this.s0, l.a(this.t0, l.a(this.p0)))))))))))))))))))));
    }

    @NonNull
    @CheckResult
    public T i() {
        if (this.J0) {
            return (T) clone().i();
        }
        this.F0.clear();
        this.o0 &= -2049;
        this.A0 = false;
        this.o0 &= -131073;
        this.B0 = false;
        this.o0 |= 65536;
        this.M0 = true;
        return Z();
    }

    @NonNull
    @CheckResult
    public T j() {
        return d(DownsampleStrategy.f4072c, new s());
    }

    @NonNull
    public final j k() {
        return this.q0;
    }

    public final int l() {
        return this.t0;
    }

    @Nullable
    public final Drawable m() {
        return this.s0;
    }

    @Nullable
    public final Drawable n() {
        return this.C0;
    }

    public final int o() {
        return this.D0;
    }

    public final boolean p() {
        return this.L0;
    }

    @NonNull
    public final f q() {
        return this.E0;
    }

    public final int r() {
        return this.x0;
    }

    public final int s() {
        return this.y0;
    }

    @Nullable
    public final Drawable y() {
        return this.u0;
    }

    public final int z() {
        return this.v0;
    }

    private boolean g(int i) {
        return b(this.o0, i);
    }

    @CheckResult
    public T clone() {
        try {
            T t = (T) ((a) super.clone());
            t.E0 = new f();
            t.E0.a(this.E0);
            t.F0 = new b();
            t.F0.putAll(this.F0);
            t.H0 = false;
            t.J0 = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    public T f() {
        return b(DownsampleStrategy.f4073d, new n());
    }

    @NonNull
    @CheckResult
    public T c(@Nullable Drawable drawable) {
        if (this.J0) {
            return (T) clone().c(drawable);
        }
        this.u0 = drawable;
        this.o0 |= 64;
        this.v0 = 0;
        this.o0 &= -129;
        return Z();
    }

    @NonNull
    @CheckResult
    public T d(int i) {
        return a(i, i);
    }

    @NonNull
    @CheckResult
    public T a(boolean z) {
        if (this.J0) {
            return (T) clone().a(z);
        }
        this.L0 = z;
        this.o0 |= 524288;
        return Z();
    }

    @NonNull
    @CheckResult
    public T d() {
        return b(DownsampleStrategy.e, new com.bumptech.glide.load.resource.bitmap.l());
    }

    @NonNull
    private T d(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        return a(downsampleStrategy, iVar, true);
    }

    @NonNull
    @CheckResult
    public T b(@DrawableRes int i) {
        if (this.J0) {
            return (T) clone().b(i);
        }
        this.t0 = i;
        this.o0 |= 32;
        this.s0 = null;
        this.o0 &= -17;
        return Z();
    }

    @NonNull
    @CheckResult
    public T e() {
        return d(DownsampleStrategy.f4073d, new m());
    }

    @NonNull
    @CheckResult
    public T a(@NonNull j jVar) {
        if (this.J0) {
            return (T) clone().a(jVar);
        }
        this.q0 = (j) k.a(jVar);
        this.o0 |= 4;
        return Z();
    }

    @NonNull
    @CheckResult
    public T c(@DrawableRes int i) {
        if (this.J0) {
            return (T) clone().c(i);
        }
        this.D0 = i;
        this.o0 |= 16384;
        this.C0 = null;
        this.o0 &= -8193;
        return Z();
    }

    @NonNull
    @CheckResult
    public T b(boolean z) {
        if (this.J0) {
            return (T) clone().b(true);
        }
        this.w0 = !z;
        this.o0 |= 256;
        return Z();
    }

    @NonNull
    @CheckResult
    public T a(@NonNull Priority priority) {
        if (this.J0) {
            return (T) clone().a(priority);
        }
        this.r0 = (Priority) k.a(priority);
        this.o0 |= 8;
        return Z();
    }

    @NonNull
    private T c(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        return a(downsampleStrategy, iVar, false);
    }

    @NonNull
    @CheckResult
    final T b(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        if (this.J0) {
            return (T) clone().b(downsampleStrategy, iVar);
        }
        a(downsampleStrategy);
        return b(iVar);
    }

    @NonNull
    public T c() {
        if (!this.H0 || this.J0) {
            this.J0 = true;
            return T();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    @NonNull
    @CheckResult
    public T a(@Nullable Drawable drawable) {
        if (this.J0) {
            return (T) clone().a(drawable);
        }
        this.s0 = drawable;
        this.o0 |= 16;
        this.t0 = 0;
        this.o0 &= -33;
        return Z();
    }

    @NonNull
    @CheckResult
    public T b(@NonNull i<Bitmap> iVar) {
        return a(iVar, true);
    }

    @NonNull
    @CheckResult
    @Deprecated
    public T b(@NonNull i<Bitmap>... iVarArr) {
        return a((i<Bitmap>) new d(iVarArr), true);
    }

    @NonNull
    @CheckResult
    public <Y> T b(@NonNull Class<Y> cls, @NonNull i<Y> iVar) {
        return a((Class) cls, (i) iVar, true);
    }

    @NonNull
    @CheckResult
    public T a(@Nullable Resources.Theme theme) {
        if (this.J0) {
            return (T) clone().a(theme);
        }
        this.I0 = theme;
        this.o0 |= 32768;
        return Z();
    }

    @NonNull
    @CheckResult
    public T a(int i, int i2) {
        if (this.J0) {
            return (T) clone().a(i, i2);
        }
        this.y0 = i;
        this.x0 = i2;
        this.o0 |= 512;
        return Z();
    }

    @NonNull
    @CheckResult
    public T a(@NonNull c cVar) {
        if (this.J0) {
            return (T) clone().a(cVar);
        }
        this.z0 = (c) k.a(cVar);
        this.o0 |= 1024;
        return Z();
    }

    @NonNull
    @CheckResult
    public <Y> T a(@NonNull e<Y> eVar, @NonNull Y y) {
        if (this.J0) {
            return (T) clone().a(eVar, y);
        }
        k.a(eVar);
        k.a(y);
        this.E0.a(eVar, y);
        return Z();
    }

    @NonNull
    @CheckResult
    public T a(@NonNull Class<?> cls) {
        if (this.J0) {
            return (T) clone().a(cls);
        }
        this.G0 = (Class) k.a(cls);
        this.o0 |= 4096;
        return Z();
    }

    @NonNull
    @CheckResult
    public T a(@NonNull Bitmap.CompressFormat compressFormat) {
        return a((e<e>) com.bumptech.glide.load.resource.bitmap.e.f4090c, (e) k.a(compressFormat));
    }

    @NonNull
    @CheckResult
    public T a(@IntRange(from = 0, to = 100) int i) {
        return a((e<e>) com.bumptech.glide.load.resource.bitmap.e.f4089b, (e) Integer.valueOf(i));
    }

    @NonNull
    @CheckResult
    public T a(@IntRange(from = 0) long j) {
        return a((e<e>) h0.g, (e) Long.valueOf(j));
    }

    @NonNull
    @CheckResult
    public T a(@NonNull DecodeFormat decodeFormat) {
        k.a(decodeFormat);
        return (T) a((e<e>) o.g, (e) decodeFormat).a(com.bumptech.glide.load.l.g.i.f4047a, decodeFormat);
    }

    @NonNull
    @CheckResult
    public T a(@NonNull DownsampleStrategy downsampleStrategy) {
        return a((e<e>) DownsampleStrategy.h, (e) k.a(downsampleStrategy));
    }

    @NonNull
    final T a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        if (this.J0) {
            return (T) clone().a(downsampleStrategy, iVar);
        }
        a(downsampleStrategy);
        return a(iVar, false);
    }

    @NonNull
    private T a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar, boolean z) {
        T t;
        if (z) {
            t = b(downsampleStrategy, iVar);
        } else {
            t = a(downsampleStrategy, iVar);
        }
        t.M0 = true;
        return t;
    }

    @NonNull
    @CheckResult
    public T a(@NonNull i<Bitmap>... iVarArr) {
        if (iVarArr.length > 1) {
            return a((i<Bitmap>) new d(iVarArr), true);
        }
        if (iVarArr.length == 1) {
            return b(iVarArr[0]);
        }
        return Z();
    }

    @NonNull
    @CheckResult
    public T a(@NonNull i<Bitmap> iVar) {
        return a(iVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    T a(@NonNull i<Bitmap> iVar, boolean z) {
        if (this.J0) {
            return (T) clone().a(iVar, z);
        }
        q qVar = new q(iVar, z);
        a(Bitmap.class, iVar, z);
        a(Drawable.class, qVar, z);
        a(BitmapDrawable.class, qVar.a(), z);
        a(com.bumptech.glide.load.l.g.c.class, new com.bumptech.glide.load.l.g.f(iVar), z);
        return Z();
    }

    @NonNull
    @CheckResult
    public <Y> T a(@NonNull Class<Y> cls, @NonNull i<Y> iVar) {
        return a((Class) cls, (i) iVar, false);
    }

    @NonNull
    <Y> T a(@NonNull Class<Y> cls, @NonNull i<Y> iVar, boolean z) {
        if (this.J0) {
            return (T) clone().a(cls, iVar, z);
        }
        k.a(cls);
        k.a(iVar);
        this.F0.put(cls, iVar);
        this.o0 |= 2048;
        this.B0 = true;
        this.o0 |= 65536;
        this.M0 = false;
        if (z) {
            this.o0 |= 131072;
            this.A0 = true;
        }
        return Z();
    }

    @NonNull
    @CheckResult
    public T a(@NonNull a<?> aVar) {
        if (this.J0) {
            return (T) clone().a(aVar);
        }
        if (b(aVar.o0, 2)) {
            this.p0 = aVar.p0;
        }
        if (b(aVar.o0, 262144)) {
            this.K0 = aVar.K0;
        }
        if (b(aVar.o0, 1048576)) {
            this.N0 = aVar.N0;
        }
        if (b(aVar.o0, 4)) {
            this.q0 = aVar.q0;
        }
        if (b(aVar.o0, 8)) {
            this.r0 = aVar.r0;
        }
        if (b(aVar.o0, 16)) {
            this.s0 = aVar.s0;
            this.t0 = 0;
            this.o0 &= -33;
        }
        if (b(aVar.o0, 32)) {
            this.t0 = aVar.t0;
            this.s0 = null;
            this.o0 &= -17;
        }
        if (b(aVar.o0, 64)) {
            this.u0 = aVar.u0;
            this.v0 = 0;
            this.o0 &= -129;
        }
        if (b(aVar.o0, 128)) {
            this.v0 = aVar.v0;
            this.u0 = null;
            this.o0 &= -65;
        }
        if (b(aVar.o0, 256)) {
            this.w0 = aVar.w0;
        }
        if (b(aVar.o0, 512)) {
            this.y0 = aVar.y0;
            this.x0 = aVar.x0;
        }
        if (b(aVar.o0, 1024)) {
            this.z0 = aVar.z0;
        }
        if (b(aVar.o0, 4096)) {
            this.G0 = aVar.G0;
        }
        if (b(aVar.o0, 8192)) {
            this.C0 = aVar.C0;
            this.D0 = 0;
            this.o0 &= -16385;
        }
        if (b(aVar.o0, 16384)) {
            this.D0 = aVar.D0;
            this.C0 = null;
            this.o0 &= -8193;
        }
        if (b(aVar.o0, 32768)) {
            this.I0 = aVar.I0;
        }
        if (b(aVar.o0, 65536)) {
            this.B0 = aVar.B0;
        }
        if (b(aVar.o0, 131072)) {
            this.A0 = aVar.A0;
        }
        if (b(aVar.o0, 2048)) {
            this.F0.putAll(aVar.F0);
            this.M0 = aVar.M0;
        }
        if (b(aVar.o0, 524288)) {
            this.L0 = aVar.L0;
        }
        if (!this.B0) {
            this.F0.clear();
            this.o0 &= -2049;
            this.A0 = false;
            this.o0 &= -131073;
            this.M0 = true;
        }
        this.o0 |= aVar.o0;
        this.E0.a(aVar.E0);
        return Z();
    }
}
