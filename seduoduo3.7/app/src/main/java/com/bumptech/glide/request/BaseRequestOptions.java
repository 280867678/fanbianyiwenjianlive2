package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.DrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableTransformation;
import com.bumptech.glide.load.resource.gif.GifOptions;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.signature.EmptySignature;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {

    /* renamed from: a */
    public int f12171a;
    @Nullable

    /* renamed from: e */
    public Drawable f12175e;

    /* renamed from: f */
    public int f12176f;
    @Nullable

    /* renamed from: g */
    public Drawable f12177g;

    /* renamed from: h */
    public int f12178h;

    /* renamed from: m */
    public boolean f12183m;
    @Nullable

    /* renamed from: o */
    public Drawable f12185o;

    /* renamed from: p */
    public int f12186p;

    /* renamed from: t */
    public boolean f12190t;
    @Nullable

    /* renamed from: u */
    public Resources.Theme f12191u;

    /* renamed from: v */
    public boolean f12192v;

    /* renamed from: w */
    public boolean f12193w;

    /* renamed from: x */
    public boolean f12194x;

    /* renamed from: z */
    public boolean f12196z;

    /* renamed from: b */
    public float f12172b = 1.0f;
    @NonNull

    /* renamed from: c */
    public DiskCacheStrategy f12173c = DiskCacheStrategy.f11563e;
    @NonNull

    /* renamed from: d */
    public Priority f12174d = Priority.NORMAL;

    /* renamed from: i */
    public boolean f12179i = true;

    /* renamed from: j */
    public int f12180j = -1;

    /* renamed from: k */
    public int f12181k = -1;
    @NonNull

    /* renamed from: l */
    public Key f12182l = EmptySignature.m32115a();

    /* renamed from: n */
    public boolean f12184n = true;
    @NonNull

    /* renamed from: q */
    public Options f12187q = new Options();
    @NonNull

    /* renamed from: r */
    public Map<Class<?>, Transformation<?>> f12188r = new CachedHashCodeArrayMap();
    @NonNull

    /* renamed from: s */
    public Class<?> f12189s = Object.class;

    /* renamed from: y */
    public boolean f12195y = true;

    /* renamed from: a */
    public static boolean m32264a(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: A */
    public final boolean m32274A() {
        return this.f12179i;
    }

    /* renamed from: D */
    public final boolean m32273D() {
        return m32265a(8);
    }

    /* renamed from: E */
    public boolean m32272E() {
        return this.f12195y;
    }

    /* renamed from: F */
    public final boolean m32271F() {
        return this.f12184n;
    }

    /* renamed from: G */
    public final boolean m32270G() {
        return this.f12183m;
    }

    /* renamed from: H */
    public final boolean m32269H() {
        return m32265a(2048);
    }

    /* renamed from: I */
    public final boolean m32268I() {
        return Util.m32059b(this.f12181k, this.f12180j);
    }

    @NonNull
    /* renamed from: J */
    public T mo14625J() {
        this.f12190t = true;
        m32267N();
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: K */
    public T mo14624K() {
        return m32259b(DownsampleStrategy.f11963e, new CenterCrop());
    }

    @NonNull
    @CheckResult
    /* renamed from: L */
    public T mo14623L() {
        return m32262a(DownsampleStrategy.f11962d, new CenterInside());
    }

    @NonNull
    @CheckResult
    /* renamed from: M */
    public T mo14622M() {
        return m32262a(DownsampleStrategy.f11961c, new FitCenter());
    }

    /* renamed from: N */
    public final T m32267N() {
        return this;
    }

    @NonNull
    /* renamed from: O */
    public final T m32266O() {
        if (!this.f12190t) {
            m32267N();
            return this;
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14621a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.f12192v) {
            return (T) clone().mo14621a(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f12172b = f;
        this.f12171a |= 2;
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo14606b(boolean z) {
        if (this.f12192v) {
            return (T) clone().mo14606b(z);
        }
        this.f12196z = z;
        this.f12171a |= SKWinNTUtils.MEM_TOP_DOWN;
        return m32266O();
    }

    @NonNull
    /* renamed from: c */
    public final T m32258c(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        return m32261a(downsampleStrategy, transformation, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public T mo14626d() {
        return m32258c(DownsampleStrategy.f11961c, new FitCenter());
    }

    @NonNull
    /* renamed from: e */
    public final DiskCacheStrategy m32256e() {
        return this.f12173c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions baseRequestOptions = (BaseRequestOptions) obj;
        return Float.compare(baseRequestOptions.f12172b, this.f12172b) == 0 && this.f12176f == baseRequestOptions.f12176f && Util.m32058b(this.f12175e, baseRequestOptions.f12175e) && this.f12178h == baseRequestOptions.f12178h && Util.m32058b(this.f12177g, baseRequestOptions.f12177g) && this.f12186p == baseRequestOptions.f12186p && Util.m32058b(this.f12185o, baseRequestOptions.f12185o) && this.f12179i == baseRequestOptions.f12179i && this.f12180j == baseRequestOptions.f12180j && this.f12181k == baseRequestOptions.f12181k && this.f12183m == baseRequestOptions.f12183m && this.f12184n == baseRequestOptions.f12184n && this.f12193w == baseRequestOptions.f12193w && this.f12194x == baseRequestOptions.f12194x && this.f12173c.equals(baseRequestOptions.f12173c) && this.f12174d == baseRequestOptions.f12174d && this.f12187q.equals(baseRequestOptions.f12187q) && this.f12188r.equals(baseRequestOptions.f12188r) && this.f12189s.equals(baseRequestOptions.f12189s) && Util.m32058b(this.f12182l, baseRequestOptions.f12182l) && Util.m32058b(this.f12191u, baseRequestOptions.f12191u);
    }

    /* renamed from: f */
    public final int m32255f() {
        return this.f12176f;
    }

    @Nullable
    /* renamed from: g */
    public final Drawable m32254g() {
        return this.f12175e;
    }

    @Nullable
    /* renamed from: h */
    public final Drawable m32253h() {
        return this.f12185o;
    }

    public int hashCode() {
        return Util.m32068a(this.f12191u, Util.m32068a(this.f12182l, Util.m32068a(this.f12189s, Util.m32068a(this.f12188r, Util.m32068a(this.f12187q, Util.m32068a(this.f12174d, Util.m32068a(this.f12173c, Util.m32064a(this.f12194x, Util.m32064a(this.f12193w, Util.m32064a(this.f12184n, Util.m32064a(this.f12183m, Util.m32072a(this.f12181k, Util.m32072a(this.f12180j, Util.m32064a(this.f12179i, Util.m32068a(this.f12185o, Util.m32072a(this.f12186p, Util.m32068a(this.f12177g, Util.m32072a(this.f12178h, Util.m32068a(this.f12175e, Util.m32072a(this.f12176f, Util.m32075a(this.f12172b)))))))))))))))))))));
    }

    /* renamed from: i */
    public final int m32252i() {
        return this.f12186p;
    }

    /* renamed from: j */
    public final boolean m32251j() {
        return this.f12194x;
    }

    @NonNull
    /* renamed from: k */
    public final Options m32250k() {
        return this.f12187q;
    }

    /* renamed from: l */
    public final int m32249l() {
        return this.f12180j;
    }

    /* renamed from: m */
    public final int m32248m() {
        return this.f12181k;
    }

    @Nullable
    /* renamed from: n */
    public final Drawable m32247n() {
        return this.f12177g;
    }

    /* renamed from: o */
    public final int m32246o() {
        return this.f12178h;
    }

    @NonNull
    /* renamed from: p */
    public final Priority m32245p() {
        return this.f12174d;
    }

    @NonNull
    /* renamed from: q */
    public final Class<?> m32244q() {
        return this.f12189s;
    }

    @NonNull
    /* renamed from: r */
    public final Key m32243r() {
        return this.f12182l;
    }

    /* renamed from: s */
    public final float m32242s() {
        return this.f12172b;
    }

    @Nullable
    /* renamed from: t */
    public final Resources.Theme m32241t() {
        return this.f12191u;
    }

    @NonNull
    /* renamed from: u */
    public final Map<Class<?>, Transformation<?>> m32240u() {
        return this.f12188r;
    }

    /* renamed from: v */
    public final boolean m32239v() {
        return this.f12196z;
    }

    /* renamed from: w */
    public final boolean m32238w() {
        return this.f12193w;
    }

    /* renamed from: x */
    public final boolean m32237x() {
        return this.f12192v;
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public T mo14627c() {
        return mo14618a((Option<Option>) GifOptions.f12104b, (Option) true);
    }

    @CheckResult
    public T clone() {
        try {
            T t = (T) super.clone();
            t.f12187q = new Options();
            t.f12187q.m33016a(this.f12187q);
            t.f12188r = new CachedHashCodeArrayMap();
            t.f12188r.putAll(this.f12188r);
            t.f12190t = false;
            t.f12192v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public final T m32257d(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        if (this.f12192v) {
            return (T) clone().m32257d(downsampleStrategy, transformation);
        }
        mo14615a(downsampleStrategy);
        return mo14617a(transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo14608b(@DrawableRes int i) {
        if (this.f12192v) {
            return (T) clone().mo14608b(i);
        }
        this.f12178h = i;
        this.f12171a |= 128;
        this.f12177g = null;
        this.f12171a &= -65;
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14616a(@NonNull DiskCacheStrategy diskCacheStrategy) {
        if (this.f12192v) {
            return (T) clone().mo14616a(diskCacheStrategy);
        }
        Preconditions.m32081a(diskCacheStrategy);
        this.f12173c = diskCacheStrategy;
        this.f12171a |= 4;
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14620a(@NonNull Priority priority) {
        if (this.f12192v) {
            return (T) clone().mo14620a(priority);
        }
        Preconditions.m32081a(priority);
        this.f12174d = priority;
        this.f12171a |= 8;
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo14607b(int i, int i2) {
        if (this.f12192v) {
            return (T) clone().mo14607b(i, i2);
        }
        this.f12181k = i;
        this.f12180j = i2;
        this.f12171a |= 512;
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14609a(boolean z) {
        if (this.f12192v) {
            return (T) clone().mo14609a(true);
        }
        this.f12179i = !z;
        this.f12171a |= 256;
        return m32266O();
    }

    @NonNull
    /* renamed from: b */
    public final T m32259b(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        if (this.f12192v) {
            return (T) clone().m32259b(downsampleStrategy, transformation);
        }
        mo14615a(downsampleStrategy);
        return m32263a(transformation, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14619a(@NonNull Key key) {
        if (this.f12192v) {
            return (T) clone().mo14619a(key);
        }
        Preconditions.m32081a(key);
        this.f12182l = key;
        this.f12171a |= 1024;
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <Y> T mo14618a(@NonNull Option<Y> option, @NonNull Y y) {
        if (this.f12192v) {
            return (T) clone().mo14618a(option, y);
        }
        Preconditions.m32081a(option);
        Preconditions.m32081a(y);
        this.f12187q.m33018a(option, y);
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14612a(@NonNull Class<?> cls) {
        if (this.f12192v) {
            return (T) clone().mo14612a(cls);
        }
        Preconditions.m32081a(cls);
        this.f12189s = cls;
        this.f12171a |= 4096;
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14615a(@NonNull DownsampleStrategy downsampleStrategy) {
        Option option = DownsampleStrategy.f11966h;
        Preconditions.m32081a(downsampleStrategy);
        return mo14618a((Option<Option>) option, (Option) downsampleStrategy);
    }

    @NonNull
    /* renamed from: a */
    public final T m32262a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        return m32261a(downsampleStrategy, transformation, false);
    }

    @NonNull
    /* renamed from: a */
    public final T m32261a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation, boolean z) {
        T t;
        if (z) {
            t = m32257d(downsampleStrategy, transformation);
        } else {
            t = m32259b(downsampleStrategy, transformation);
        }
        t.f12195y = true;
        return t;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14617a(@NonNull Transformation<Bitmap> transformation) {
        return m32263a(transformation, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    public T m32263a(@NonNull Transformation<Bitmap> transformation, boolean z) {
        if (this.f12192v) {
            return (T) clone().m32263a(transformation, z);
        }
        DrawableTransformation drawableTransformation = new DrawableTransformation(transformation, z);
        m32260a(Bitmap.class, transformation, z);
        m32260a(Drawable.class, drawableTransformation, z);
        m32260a(BitmapDrawable.class, drawableTransformation.m32525a(), z);
        m32260a(GifDrawable.class, new GifDrawableTransformation(transformation), z);
        return m32266O();
    }

    @NonNull
    /* renamed from: a */
    public <Y> T m32260a(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation, boolean z) {
        if (this.f12192v) {
            return (T) clone().m32260a(cls, transformation, z);
        }
        Preconditions.m32081a(cls);
        Preconditions.m32081a(transformation);
        this.f12188r.put(cls, transformation);
        this.f12171a |= 2048;
        this.f12184n = true;
        this.f12171a |= 65536;
        this.f12195y = false;
        if (z) {
            this.f12171a |= VParceledListSlice.MAX_FIRST_IPC_SIZE;
            this.f12183m = true;
        }
        return m32266O();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo14614a(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        if (this.f12192v) {
            return (T) clone().mo14614a(baseRequestOptions);
        }
        if (m32264a(baseRequestOptions.f12171a, 2)) {
            this.f12172b = baseRequestOptions.f12172b;
        }
        if (m32264a(baseRequestOptions.f12171a, 262144)) {
            this.f12193w = baseRequestOptions.f12193w;
        }
        if (m32264a(baseRequestOptions.f12171a, (int) SKWinNTUtils.MEM_TOP_DOWN)) {
            this.f12196z = baseRequestOptions.f12196z;
        }
        if (m32264a(baseRequestOptions.f12171a, 4)) {
            this.f12173c = baseRequestOptions.f12173c;
        }
        if (m32264a(baseRequestOptions.f12171a, 8)) {
            this.f12174d = baseRequestOptions.f12174d;
        }
        if (m32264a(baseRequestOptions.f12171a, 16)) {
            this.f12175e = baseRequestOptions.f12175e;
            this.f12176f = 0;
            this.f12171a &= -33;
        }
        if (m32264a(baseRequestOptions.f12171a, 32)) {
            this.f12176f = baseRequestOptions.f12176f;
            this.f12175e = null;
            this.f12171a &= -17;
        }
        if (m32264a(baseRequestOptions.f12171a, 64)) {
            this.f12177g = baseRequestOptions.f12177g;
            this.f12178h = 0;
            this.f12171a &= -129;
        }
        if (m32264a(baseRequestOptions.f12171a, 128)) {
            this.f12178h = baseRequestOptions.f12178h;
            this.f12177g = null;
            this.f12171a &= -65;
        }
        if (m32264a(baseRequestOptions.f12171a, 256)) {
            this.f12179i = baseRequestOptions.f12179i;
        }
        if (m32264a(baseRequestOptions.f12171a, 512)) {
            this.f12181k = baseRequestOptions.f12181k;
            this.f12180j = baseRequestOptions.f12180j;
        }
        if (m32264a(baseRequestOptions.f12171a, 1024)) {
            this.f12182l = baseRequestOptions.f12182l;
        }
        if (m32264a(baseRequestOptions.f12171a, 4096)) {
            this.f12189s = baseRequestOptions.f12189s;
        }
        if (m32264a(baseRequestOptions.f12171a, 8192)) {
            this.f12185o = baseRequestOptions.f12185o;
            this.f12186p = 0;
            this.f12171a &= -16385;
        }
        if (m32264a(baseRequestOptions.f12171a, (int) SKWinNTUtils.MEM_DECOMMIT)) {
            this.f12186p = baseRequestOptions.f12186p;
            this.f12185o = null;
            this.f12171a &= -8193;
        }
        if (m32264a(baseRequestOptions.f12171a, (int) SKWinNTUtils.MEM_RELEASE)) {
            this.f12191u = baseRequestOptions.f12191u;
        }
        if (m32264a(baseRequestOptions.f12171a, 65536)) {
            this.f12184n = baseRequestOptions.f12184n;
        }
        if (m32264a(baseRequestOptions.f12171a, (int) VParceledListSlice.MAX_FIRST_IPC_SIZE)) {
            this.f12183m = baseRequestOptions.f12183m;
        }
        if (m32264a(baseRequestOptions.f12171a, 2048)) {
            this.f12188r.putAll(baseRequestOptions.f12188r);
            this.f12195y = baseRequestOptions.f12195y;
        }
        if (m32264a(baseRequestOptions.f12171a, (int) SKWinNTUtils.MEM_RESET)) {
            this.f12194x = baseRequestOptions.f12194x;
        }
        if (!this.f12184n) {
            this.f12188r.clear();
            this.f12171a &= -2049;
            this.f12183m = false;
            this.f12171a &= -131073;
            this.f12195y = true;
        }
        this.f12171a |= baseRequestOptions.f12171a;
        this.f12187q.m33016a(baseRequestOptions.f12187q);
        return m32266O();
    }

    @NonNull
    /* renamed from: a */
    public T mo14628a() {
        if (!this.f12190t || this.f12192v) {
            this.f12192v = true;
            return mo14625J();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* renamed from: a */
    public final boolean m32265a(int i) {
        return m32264a(this.f12171a, i);
    }
}
