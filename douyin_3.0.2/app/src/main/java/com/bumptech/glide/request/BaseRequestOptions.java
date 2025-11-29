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
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.p137b.p138a.HttpGlideUrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.DrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.p146d.GifDrawable;
import com.bumptech.glide.load.resource.p146d.GifDrawableTransformation;
import com.bumptech.glide.load.resource.p146d.GifOptions;
import com.bumptech.glide.p134d.EmptySignature;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.request.a */
/* loaded from: classes.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {

    /* renamed from: a */
    private static final int f12378a = -1;

    /* renamed from: b */
    private static final int f12379b = 2;

    /* renamed from: c */
    private static final int f12380c = 4;

    /* renamed from: d */
    private static final int f12381d = 8;

    /* renamed from: e */
    private static final int f12382e = 16;

    /* renamed from: f */
    private static final int f12383f = 32;

    /* renamed from: g */
    private static final int f12384g = 64;

    /* renamed from: h */
    private static final int f12385h = 128;

    /* renamed from: i */
    private static final int f12386i = 256;

    /* renamed from: j */
    private static final int f12387j = 512;

    /* renamed from: k */
    private static final int f12388k = 1024;

    /* renamed from: l */
    private static final int f12389l = 2048;

    /* renamed from: m */
    private static final int f12390m = 4096;

    /* renamed from: n */
    private static final int f12391n = 8192;

    /* renamed from: o */
    private static final int f12392o = 16384;

    /* renamed from: p */
    private static final int f12393p = 32768;

    /* renamed from: q */
    private static final int f12394q = 65536;

    /* renamed from: r */
    private static final int f12395r = 131072;

    /* renamed from: s */
    private static final int f12396s = 262144;

    /* renamed from: t */
    private static final int f12397t = 524288;

    /* renamed from: u */
    private static final int f12398u = 1048576;

    /* renamed from: A */
    private int f12399A;
    @Nullable

    /* renamed from: B */
    private Drawable f12400B;

    /* renamed from: C */
    private int f12401C;

    /* renamed from: H */
    private boolean f12406H;
    @Nullable

    /* renamed from: J */
    private Drawable f12408J;

    /* renamed from: K */
    private int f12409K;

    /* renamed from: O */
    private boolean f12413O;
    @Nullable

    /* renamed from: P */
    private Resources.Theme f12414P;

    /* renamed from: Q */
    private boolean f12415Q;

    /* renamed from: R */
    private boolean f12416R;

    /* renamed from: S */
    private boolean f12417S;

    /* renamed from: U */
    private boolean f12419U;

    /* renamed from: v */
    private int f12420v;
    @Nullable

    /* renamed from: z */
    private Drawable f12424z;

    /* renamed from: w */
    private float f12421w = 1.0f;
    @NonNull

    /* renamed from: x */
    private DiskCacheStrategy f12422x = DiskCacheStrategy.f11958e;
    @NonNull

    /* renamed from: y */
    private Priority f12423y = Priority.NORMAL;

    /* renamed from: D */
    private boolean f12402D = true;

    /* renamed from: E */
    private int f12403E = -1;

    /* renamed from: F */
    private int f12404F = -1;
    @NonNull

    /* renamed from: G */
    private Key f12405G = EmptySignature.m25440a();

    /* renamed from: I */
    private boolean f12407I = true;
    @NonNull

    /* renamed from: L */
    private Options f12410L = new Options();
    @NonNull

    /* renamed from: M */
    private Map<Class<?>, Transformation<?>> f12411M = new CachedHashCodeArrayMap();
    @NonNull

    /* renamed from: N */
    private Class<?> f12412N = Object.class;

    /* renamed from: T */
    private boolean f12418T = true;

    /* renamed from: a */
    private static boolean m24429a(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: b */
    private T m24424b() {
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo9534b(@FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        if (this.f12415Q) {
            return (T) clone().mo9534b(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f12421w = f;
        this.f12420v |= 2;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9546a(boolean z) {
        if (this.f12415Q) {
            return (T) clone().mo9546a(z);
        }
        this.f12416R = z;
        this.f12420v |= 262144;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo9508b(boolean z) {
        if (this.f12415Q) {
            return (T) clone().mo9508b(z);
        }
        this.f12419U = z;
        this.f12420v |= 1048576;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public T mo9489c(boolean z) {
        if (this.f12415Q) {
            return (T) clone().mo9489c(z);
        }
        this.f12417S = z;
        this.f12420v |= 524288;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9553a(@NonNull DiskCacheStrategy jVar) {
        if (this.f12415Q) {
            return (T) clone().mo9553a(jVar);
        }
        this.f12422x = (DiskCacheStrategy) C1995k.m24189a(jVar);
        this.f12420v |= 4;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9559a(@NonNull Priority priority) {
        if (this.f12415Q) {
            return (T) clone().mo9559a(priority);
        }
        this.f12423y = (Priority) C1995k.m24189a(priority);
        this.f12420v |= 8;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public T mo9501c(@Nullable Drawable drawable) {
        if (this.f12415Q) {
            return (T) clone().mo9501c(drawable);
        }
        this.f12400B = drawable;
        this.f12420v |= 64;
        this.f12401C = 0;
        this.f12420v &= -129;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9563a(@DrawableRes int i) {
        if (this.f12415Q) {
            return (T) clone().mo9563a(i);
        }
        this.f12401C = i;
        this.f12420v |= 128;
        this.f12400B = null;
        this.f12420v &= -65;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public T mo9483d(@Nullable Drawable drawable) {
        if (this.f12415Q) {
            return (T) clone().mo9483d(drawable);
        }
        this.f12408J = drawable;
        this.f12420v |= 8192;
        this.f12409K = 0;
        this.f12420v &= -16385;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo9533b(@DrawableRes int i) {
        if (this.f12415Q) {
            return (T) clone().mo9533b(i);
        }
        this.f12409K = i;
        this.f12420v |= 16384;
        this.f12408J = null;
        this.f12420v &= -8193;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public T mo9473e(@Nullable Drawable drawable) {
        if (this.f12415Q) {
            return (T) clone().mo9473e(drawable);
        }
        this.f12424z = drawable;
        this.f12420v |= 16;
        this.f12399A = 0;
        this.f12420v &= -33;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public T mo9503c(@DrawableRes int i) {
        if (this.f12415Q) {
            return (T) clone().mo9503c(i);
        }
        this.f12399A = i;
        this.f12420v |= 32;
        this.f12424z = null;
        this.f12420v &= -17;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9561a(@Nullable Resources.Theme theme) {
        if (this.f12415Q) {
            return (T) clone().mo9561a(theme);
        }
        this.f12414P = theme;
        this.f12420v |= 32768;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public T mo9478d(boolean z) {
        if (this.f12415Q) {
            return (T) clone().mo9478d(true);
        }
        this.f12402D = !z;
        this.f12420v |= 256;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public T mo9474e(int i, int i2) {
        if (this.f12415Q) {
            return (T) clone().mo9474e(i, i2);
        }
        this.f12404F = i;
        this.f12403E = i2;
        this.f12420v |= 512;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public T mo9484d(int i) {
        return mo9474e(i, i);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9555a(@NonNull Key cVar) {
        if (this.f12415Q) {
            return (T) clone().mo9555a(cVar);
        }
        this.f12405G = (Key) C1995k.m24189a(cVar);
        this.f12420v |= 1024;
        return m24430a();
    }

    @CheckResult
    /* renamed from: e */
    public T clone() {
        try {
            T t = (T) ((BaseRequestOptions) super.clone());
            t.f12410L = new Options();
            t.f12410L.m24788a(this.f12410L);
            t.f12411M = new CachedHashCodeArrayMap();
            t.f12411M.putAll(this.f12411M);
            t.f12413O = false;
            t.f12415Q = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <Y> T mo9554a(@NonNull Option<Y> eVar, @NonNull Y y) {
        if (this.f12415Q) {
            return (T) clone().mo9554a(eVar, y);
        }
        C1995k.m24189a(eVar);
        C1995k.m24189a(y);
        this.f12410L.m24790a(eVar, y);
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9548a(@NonNull Class<?> cls) {
        if (this.f12415Q) {
            return (T) clone().mo9548a(cls);
        }
        this.f12412N = (Class) C1995k.m24189a(cls);
        this.f12420v |= 4096;
        return m24430a();
    }

    /* renamed from: f */
    public final boolean m24420f() {
        return this.f12407I;
    }

    /* renamed from: g */
    public final boolean m24419g() {
        return m24418g(2048);
    }

    /* renamed from: h */
    public final boolean m24417h() {
        return this.f12413O;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9560a(@NonNull Bitmap.CompressFormat compressFormat) {
        return mo9554a((Option<Option>) BitmapEncoder.f12184b, (Option) C1995k.m24189a(compressFormat));
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public T mo9475e(@IntRange(from = 0, m38905to = 100) int i) {
        return mo9554a((Option<Option>) BitmapEncoder.f12183a, (Option) Integer.valueOf(i));
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9562a(@IntRange(from = 0) long j) {
        return mo9554a((Option<Option>) VideoDecoder.f12168c, (Option) Long.valueOf(j));
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9556a(@NonNull DecodeFormat decodeFormat) {
        C1995k.m24189a(decodeFormat);
        return (T) mo9554a((Option<Option>) Downsampler.f12201b, (Option) decodeFormat).mo9554a(GifOptions.f12313a, decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public T mo9461i() {
        return mo9554a((Option<Option>) Downsampler.f12205f, (Option) false);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9551a(@NonNull DownsampleStrategy downsampleStrategy) {
        return mo9554a((Option<Option>) DownsampleStrategy.f12135h, (Option) C1995k.m24189a(downsampleStrategy));
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public T mo9471f(@IntRange(from = 0) int i) {
        return mo9554a((Option<Option>) HttpGlideUrlLoader.f11531a, (Option) Integer.valueOf(i));
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public T mo9458j() {
        return m24427a(DownsampleStrategy.f12132e, new CenterCrop());
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public T mo9456k() {
        return m24423b(DownsampleStrategy.f12132e, new CenterCrop());
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public T mo9454l() {
        return m24421d(DownsampleStrategy.f12130c, new FitCenter());
    }

    @NonNull
    @CheckResult
    /* renamed from: m */
    public T mo9452m() {
        return m24422c(DownsampleStrategy.f12130c, new FitCenter());
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public T mo9451n() {
        return m24421d(DownsampleStrategy.f12131d, new CenterInside());
    }

    @NonNull
    @CheckResult
    /* renamed from: o */
    public T mo9450o() {
        return m24422c(DownsampleStrategy.f12131d, new CenterInside());
    }

    @NonNull
    @CheckResult
    /* renamed from: p */
    public T mo9449p() {
        return m24427a(DownsampleStrategy.f12132e, new CircleCrop());
    }

    @NonNull
    @CheckResult
    /* renamed from: q */
    public T mo9448q() {
        return m24423b(DownsampleStrategy.f12131d, new CircleCrop());
    }

    @NonNull
    /* renamed from: a */
    final T m24427a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        if (this.f12415Q) {
            return (T) clone().m24427a(downsampleStrategy, iVar);
        }
        mo9551a(downsampleStrategy);
        return m24428a(iVar, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    final T m24423b(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        if (this.f12415Q) {
            return (T) clone().m24423b(downsampleStrategy, iVar);
        }
        mo9551a(downsampleStrategy);
        return mo9552a(iVar);
    }

    @NonNull
    /* renamed from: c */
    private T m24422c(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        return m24426a(downsampleStrategy, iVar, true);
    }

    @NonNull
    /* renamed from: d */
    private T m24421d(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        return m24426a(downsampleStrategy, iVar, false);
    }

    @NonNull
    /* renamed from: a */
    private T m24426a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar, boolean z) {
        T t;
        if (z) {
            t = m24423b(downsampleStrategy, iVar);
        } else {
            t = m24427a(downsampleStrategy, iVar);
        }
        t.f12418T = true;
        return t;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9552a(@NonNull Transformation<Bitmap> iVar) {
        return m24428a(iVar, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo9544a(@NonNull Transformation<Bitmap>... iVarArr) {
        if (iVarArr.length > 1) {
            return m24428a((Transformation<Bitmap>) new MultiTransformation(iVarArr), true);
        }
        if (iVarArr.length == 1) {
            return mo9552a(iVarArr[0]);
        }
        return m24430a();
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: b */
    public T mo9505b(@NonNull Transformation<Bitmap>... iVarArr) {
        return m24428a((Transformation<Bitmap>) new MultiTransformation(iVarArr), true);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo9519b(@NonNull Transformation<Bitmap> iVar) {
        return m24428a(iVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    T m24428a(@NonNull Transformation<Bitmap> iVar, boolean z) {
        if (this.f12415Q) {
            return (T) clone().m24428a(iVar, z);
        }
        DrawableTransformation qVar = new DrawableTransformation(iVar, z);
        m24425a(Bitmap.class, iVar, z);
        m24425a(Drawable.class, qVar, z);
        m24425a(BitmapDrawable.class, qVar.m24639a(), z);
        m24425a(GifDrawable.class, new GifDrawableTransformation(iVar), z);
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <Y> T mo9547a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return m24425a((Class) cls, (Transformation) iVar, false);
    }

    @NonNull
    /* renamed from: a */
    <Y> T m24425a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar, boolean z) {
        if (this.f12415Q) {
            return (T) clone().m24425a(cls, iVar, z);
        }
        C1995k.m24189a(cls);
        C1995k.m24189a(iVar);
        this.f12411M.put(cls, iVar);
        this.f12420v |= 2048;
        this.f12407I = true;
        this.f12420v |= 65536;
        this.f12418T = false;
        if (z) {
            this.f12420v |= 131072;
            this.f12406H = true;
        }
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public <Y> T mo9513b(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return m24425a((Class) cls, (Transformation) iVar, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public T mo9447r() {
        if (this.f12415Q) {
            return (T) clone().mo9447r();
        }
        this.f12411M.clear();
        this.f12420v &= -2049;
        this.f12406H = false;
        this.f12420v &= -131073;
        this.f12407I = false;
        this.f12420v |= 65536;
        this.f12418T = true;
        return m24430a();
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public T mo9446s() {
        return mo9554a((Option<Option>) GifOptions.f12314b, (Option) true);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo9517b(@NonNull BaseRequestOptions<?> aVar) {
        if (this.f12415Q) {
            return (T) clone().mo9517b(aVar);
        }
        if (m24429a(aVar.f12420v, 2)) {
            this.f12421w = aVar.f12421w;
        }
        if (m24429a(aVar.f12420v, 262144)) {
            this.f12416R = aVar.f12416R;
        }
        if (m24429a(aVar.f12420v, 1048576)) {
            this.f12419U = aVar.f12419U;
        }
        if (m24429a(aVar.f12420v, 4)) {
            this.f12422x = aVar.f12422x;
        }
        if (m24429a(aVar.f12420v, 8)) {
            this.f12423y = aVar.f12423y;
        }
        if (m24429a(aVar.f12420v, 16)) {
            this.f12424z = aVar.f12424z;
            this.f12399A = 0;
            this.f12420v &= -33;
        }
        if (m24429a(aVar.f12420v, 32)) {
            this.f12399A = aVar.f12399A;
            this.f12424z = null;
            this.f12420v &= -17;
        }
        if (m24429a(aVar.f12420v, 64)) {
            this.f12400B = aVar.f12400B;
            this.f12401C = 0;
            this.f12420v &= -129;
        }
        if (m24429a(aVar.f12420v, 128)) {
            this.f12401C = aVar.f12401C;
            this.f12400B = null;
            this.f12420v &= -65;
        }
        if (m24429a(aVar.f12420v, 256)) {
            this.f12402D = aVar.f12402D;
        }
        if (m24429a(aVar.f12420v, 512)) {
            this.f12404F = aVar.f12404F;
            this.f12403E = aVar.f12403E;
        }
        if (m24429a(aVar.f12420v, 1024)) {
            this.f12405G = aVar.f12405G;
        }
        if (m24429a(aVar.f12420v, 4096)) {
            this.f12412N = aVar.f12412N;
        }
        if (m24429a(aVar.f12420v, 8192)) {
            this.f12408J = aVar.f12408J;
            this.f12409K = 0;
            this.f12420v &= -16385;
        }
        if (m24429a(aVar.f12420v, 16384)) {
            this.f12409K = aVar.f12409K;
            this.f12408J = null;
            this.f12420v &= -8193;
        }
        if (m24429a(aVar.f12420v, 32768)) {
            this.f12414P = aVar.f12414P;
        }
        if (m24429a(aVar.f12420v, 65536)) {
            this.f12407I = aVar.f12407I;
        }
        if (m24429a(aVar.f12420v, 131072)) {
            this.f12406H = aVar.f12406H;
        }
        if (m24429a(aVar.f12420v, 2048)) {
            this.f12411M.putAll(aVar.f12411M);
            this.f12418T = aVar.f12418T;
        }
        if (m24429a(aVar.f12420v, 524288)) {
            this.f12417S = aVar.f12417S;
        }
        if (!this.f12407I) {
            this.f12411M.clear();
            this.f12420v &= -2049;
            this.f12406H = false;
            this.f12420v &= -131073;
            this.f12418T = true;
        }
        this.f12420v |= aVar.f12420v;
        this.f12410L.m24788a(aVar.f12410L);
        return m24430a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions aVar = (BaseRequestOptions) obj;
        return Float.compare(aVar.f12421w, this.f12421w) == 0 && this.f12399A == aVar.f12399A && C1996l.m24175a(this.f12424z, aVar.f12424z) && this.f12401C == aVar.f12401C && C1996l.m24175a(this.f12400B, aVar.f12400B) && this.f12409K == aVar.f12409K && C1996l.m24175a(this.f12408J, aVar.f12408J) && this.f12402D == aVar.f12402D && this.f12403E == aVar.f12403E && this.f12404F == aVar.f12404F && this.f12406H == aVar.f12406H && this.f12407I == aVar.f12407I && this.f12416R == aVar.f12416R && this.f12417S == aVar.f12417S && this.f12422x.equals(aVar.f12422x) && this.f12423y == aVar.f12423y && this.f12410L.equals(aVar.f12410L) && this.f12411M.equals(aVar.f12411M) && this.f12412N.equals(aVar.f12412N) && C1996l.m24175a(this.f12405G, aVar.f12405G) && C1996l.m24175a(this.f12414P, aVar.f12414P);
    }

    public int hashCode() {
        return C1996l.m24176a(this.f12414P, C1996l.m24176a(this.f12405G, C1996l.m24176a(this.f12412N, C1996l.m24176a(this.f12411M, C1996l.m24176a(this.f12410L, C1996l.m24176a(this.f12423y, C1996l.m24176a(this.f12422x, C1996l.m24172a(this.f12417S, C1996l.m24172a(this.f12416R, C1996l.m24172a(this.f12407I, C1996l.m24172a(this.f12406H, C1996l.m24167b(this.f12404F, C1996l.m24167b(this.f12403E, C1996l.m24172a(this.f12402D, C1996l.m24176a(this.f12408J, C1996l.m24167b(this.f12409K, C1996l.m24176a(this.f12400B, C1996l.m24167b(this.f12401C, C1996l.m24176a(this.f12424z, C1996l.m24167b(this.f12399A, C1996l.m24183a(this.f12421w)))))))))))))))))))));
    }

    @NonNull
    /* renamed from: t */
    public T mo9574t() {
        this.f12413O = true;
        return m24424b();
    }

    @NonNull
    /* renamed from: u */
    public T mo9572u() {
        if (!this.f12413O || this.f12415Q) {
            this.f12415Q = true;
            return mo9574t();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    @NonNull
    /* renamed from: a */
    private T m24430a() {
        if (!this.f12413O) {
            return m24424b();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    /* renamed from: v */
    protected boolean m24416v() {
        return this.f12415Q;
    }

    /* renamed from: w */
    public final boolean m24415w() {
        return m24418g(4);
    }

    /* renamed from: x */
    public final boolean m24414x() {
        return m24418g(256);
    }

    @NonNull
    /* renamed from: y */
    public final Map<Class<?>, Transformation<?>> m24413y() {
        return this.f12411M;
    }

    /* renamed from: z */
    public final boolean m24412z() {
        return this.f12406H;
    }

    @NonNull
    /* renamed from: A */
    public final Options m24452A() {
        return this.f12410L;
    }

    @NonNull
    /* renamed from: B */
    public final Class<?> m24451B() {
        return this.f12412N;
    }

    @NonNull
    /* renamed from: C */
    public final DiskCacheStrategy m24450C() {
        return this.f12422x;
    }

    @Nullable
    /* renamed from: D */
    public final Drawable m24449D() {
        return this.f12424z;
    }

    /* renamed from: E */
    public final int m24448E() {
        return this.f12399A;
    }

    /* renamed from: F */
    public final int m24447F() {
        return this.f12401C;
    }

    @Nullable
    /* renamed from: G */
    public final Drawable m24446G() {
        return this.f12400B;
    }

    /* renamed from: H */
    public final int m24445H() {
        return this.f12409K;
    }

    @Nullable
    /* renamed from: I */
    public final Drawable m24444I() {
        return this.f12408J;
    }

    @Nullable
    /* renamed from: J */
    public final Resources.Theme m24443J() {
        return this.f12414P;
    }

    /* renamed from: K */
    public final boolean m24442K() {
        return this.f12402D;
    }

    @NonNull
    /* renamed from: L */
    public final Key m24441L() {
        return this.f12405G;
    }

    /* renamed from: M */
    public final boolean m24440M() {
        return m24418g(8);
    }

    @NonNull
    /* renamed from: N */
    public final Priority m24439N() {
        return this.f12423y;
    }

    /* renamed from: O */
    public final int m24438O() {
        return this.f12404F;
    }

    /* renamed from: P */
    public final boolean m24437P() {
        return C1996l.m24180a(this.f12404F, this.f12403E);
    }

    /* renamed from: Q */
    public final int m24436Q() {
        return this.f12403E;
    }

    /* renamed from: R */
    public final float m24435R() {
        return this.f12421w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: S */
    public boolean m24434S() {
        return this.f12418T;
    }

    /* renamed from: g */
    private boolean m24418g(int i) {
        return m24429a(this.f12420v, i);
    }

    /* renamed from: T */
    public final boolean m24433T() {
        return this.f12416R;
    }

    /* renamed from: U */
    public final boolean m24432U() {
        return this.f12419U;
    }

    /* renamed from: V */
    public final boolean m24431V() {
        return this.f12417S;
    }
}
