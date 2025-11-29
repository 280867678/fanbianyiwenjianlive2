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
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.p144b.p145a.HttpGlideUrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.DrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.p153d.GifDrawable;
import com.bumptech.glide.load.resource.p153d.GifDrawableTransformation;
import com.bumptech.glide.load.resource.p153d.GifOptions;
import com.bumptech.glide.p141d.EmptySignature;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.request.a */
/* loaded from: classes.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {

    /* renamed from: a */
    private static final int f14122a = -1;

    /* renamed from: b */
    private static final int f14123b = 2;

    /* renamed from: c */
    private static final int f14124c = 4;

    /* renamed from: d */
    private static final int f14125d = 8;

    /* renamed from: e */
    private static final int f14126e = 16;

    /* renamed from: f */
    private static final int f14127f = 32;

    /* renamed from: g */
    private static final int f14128g = 64;

    /* renamed from: h */
    private static final int f14129h = 128;

    /* renamed from: i */
    private static final int f14130i = 256;

    /* renamed from: j */
    private static final int f14131j = 512;

    /* renamed from: k */
    private static final int f14132k = 1024;

    /* renamed from: l */
    private static final int f14133l = 2048;

    /* renamed from: m */
    private static final int f14134m = 4096;

    /* renamed from: n */
    private static final int f14135n = 8192;

    /* renamed from: o */
    private static final int f14136o = 16384;

    /* renamed from: p */
    private static final int f14137p = 32768;

    /* renamed from: q */
    private static final int f14138q = 65536;

    /* renamed from: r */
    private static final int f14139r = 131072;

    /* renamed from: s */
    private static final int f14140s = 262144;

    /* renamed from: t */
    private static final int f14141t = 524288;

    /* renamed from: u */
    private static final int f14142u = 1048576;

    /* renamed from: A */
    private int f14143A;
    @Nullable

    /* renamed from: B */
    private Drawable f14144B;

    /* renamed from: C */
    private int f14145C;

    /* renamed from: H */
    private boolean f14150H;
    @Nullable

    /* renamed from: J */
    private Drawable f14152J;

    /* renamed from: K */
    private int f14153K;

    /* renamed from: O */
    private boolean f14157O;
    @Nullable

    /* renamed from: P */
    private Resources.Theme f14158P;

    /* renamed from: Q */
    private boolean f14159Q;

    /* renamed from: R */
    private boolean f14160R;

    /* renamed from: S */
    private boolean f14161S;

    /* renamed from: U */
    private boolean f14163U;

    /* renamed from: v */
    private int f14164v;
    @Nullable

    /* renamed from: z */
    private Drawable f14168z;

    /* renamed from: w */
    private float f14165w = 1.0f;
    @NonNull

    /* renamed from: x */
    private DiskCacheStrategy f14166x = DiskCacheStrategy.f13702e;
    @NonNull

    /* renamed from: y */
    private Priority f14167y = Priority.NORMAL;

    /* renamed from: D */
    private boolean f14146D = true;

    /* renamed from: E */
    private int f14147E = -1;

    /* renamed from: F */
    private int f14148F = -1;
    @NonNull

    /* renamed from: G */
    private AbstractC2119c f14149G = EmptySignature.m28573a();

    /* renamed from: I */
    private boolean f14151I = true;
    @NonNull

    /* renamed from: L */
    private Options f14154L = new Options();
    @NonNull

    /* renamed from: M */
    private Map<Class<?>, Transformation<?>> f14155M = new CachedHashCodeArrayMap();
    @NonNull

    /* renamed from: N */
    private Class<?> f14156N = Object.class;

    /* renamed from: T */
    private boolean f14162T = true;

    /* renamed from: a */
    private static boolean m27562a(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: b */
    private T m27557b() {
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo11914b(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        if (this.f14159Q) {
            return (T) clone().mo11914b(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f14165w = f;
        this.f14164v |= 2;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11926a(boolean z) {
        if (this.f14159Q) {
            return (T) clone().mo11926a(z);
        }
        this.f14160R = z;
        this.f14164v |= 262144;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo11888b(boolean z) {
        if (this.f14159Q) {
            return (T) clone().mo11888b(z);
        }
        this.f14163U = z;
        this.f14164v |= 1048576;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public T mo11869c(boolean z) {
        if (this.f14159Q) {
            return (T) clone().mo11869c(z);
        }
        this.f14161S = z;
        this.f14164v |= 524288;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11933a(@NonNull DiskCacheStrategy jVar) {
        if (this.f14159Q) {
            return (T) clone().mo11933a(jVar);
        }
        this.f14166x = (DiskCacheStrategy) C2280k.m27322a(jVar);
        this.f14164v |= 4;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11939a(@NonNull Priority priority) {
        if (this.f14159Q) {
            return (T) clone().mo11939a(priority);
        }
        this.f14167y = (Priority) C2280k.m27322a(priority);
        this.f14164v |= 8;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public T mo11881c(@Nullable Drawable drawable) {
        if (this.f14159Q) {
            return (T) clone().mo11881c(drawable);
        }
        this.f14144B = drawable;
        this.f14164v |= 64;
        this.f14145C = 0;
        this.f14164v &= -129;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11943a(@DrawableRes int i) {
        if (this.f14159Q) {
            return (T) clone().mo11943a(i);
        }
        this.f14145C = i;
        this.f14164v |= 128;
        this.f14144B = null;
        this.f14164v &= -65;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public T mo11863d(@Nullable Drawable drawable) {
        if (this.f14159Q) {
            return (T) clone().mo11863d(drawable);
        }
        this.f14152J = drawable;
        this.f14164v |= 8192;
        this.f14153K = 0;
        this.f14164v &= -16385;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo11913b(@DrawableRes int i) {
        if (this.f14159Q) {
            return (T) clone().mo11913b(i);
        }
        this.f14153K = i;
        this.f14164v |= 16384;
        this.f14152J = null;
        this.f14164v &= -8193;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public T mo11853e(@Nullable Drawable drawable) {
        if (this.f14159Q) {
            return (T) clone().mo11853e(drawable);
        }
        this.f14168z = drawable;
        this.f14164v |= 16;
        this.f14143A = 0;
        this.f14164v &= -33;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public T mo11883c(@DrawableRes int i) {
        if (this.f14159Q) {
            return (T) clone().mo11883c(i);
        }
        this.f14143A = i;
        this.f14164v |= 32;
        this.f14168z = null;
        this.f14164v &= -17;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11941a(@Nullable Resources.Theme theme) {
        if (this.f14159Q) {
            return (T) clone().mo11941a(theme);
        }
        this.f14158P = theme;
        this.f14164v |= 32768;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public T mo11858d(boolean z) {
        if (this.f14159Q) {
            return (T) clone().mo11858d(true);
        }
        this.f14146D = !z;
        this.f14164v |= 256;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public T mo11854e(int i, int i2) {
        if (this.f14159Q) {
            return (T) clone().mo11854e(i, i2);
        }
        this.f14148F = i;
        this.f14147E = i2;
        this.f14164v |= 512;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public T mo11864d(int i) {
        return mo11854e(i, i);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11935a(@NonNull AbstractC2119c cVar) {
        if (this.f14159Q) {
            return (T) clone().mo11935a(cVar);
        }
        this.f14149G = (AbstractC2119c) C2280k.m27322a(cVar);
        this.f14164v |= 1024;
        return m27563a();
    }

    @CheckResult
    /* renamed from: e */
    public T clone() {
        try {
            T t = (T) ((BaseRequestOptions) super.clone());
            t.f14154L = new Options();
            t.f14154L.m27921a(this.f14154L);
            t.f14155M = new CachedHashCodeArrayMap();
            t.f14155M.putAll(this.f14155M);
            t.f14157O = false;
            t.f14159Q = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <Y> T mo11934a(@NonNull Option<Y> eVar, @NonNull Y y) {
        if (this.f14159Q) {
            return (T) clone().mo11934a(eVar, y);
        }
        C2280k.m27322a(eVar);
        C2280k.m27322a(y);
        this.f14154L.m27923a(eVar, y);
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11928a(@NonNull Class<?> cls) {
        if (this.f14159Q) {
            return (T) clone().mo11928a(cls);
        }
        this.f14156N = (Class) C2280k.m27322a(cls);
        this.f14164v |= 4096;
        return m27563a();
    }

    /* renamed from: f */
    public final boolean m27553f() {
        return this.f14151I;
    }

    /* renamed from: g */
    public final boolean m27552g() {
        return m27551g(2048);
    }

    /* renamed from: h */
    public final boolean m27550h() {
        return this.f14157O;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11940a(@NonNull Bitmap.CompressFormat compressFormat) {
        return mo11934a((Option<Option>) BitmapEncoder.f13928b, (Option) C2280k.m27322a(compressFormat));
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public T mo11855e(@IntRange(from = 0, m43838to = 100) int i) {
        return mo11934a((Option<Option>) BitmapEncoder.f13927a, (Option) Integer.valueOf(i));
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11942a(@IntRange(from = 0) long j) {
        return mo11934a((Option<Option>) VideoDecoder.f13912c, (Option) Long.valueOf(j));
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11936a(@NonNull DecodeFormat decodeFormat) {
        C2280k.m27322a(decodeFormat);
        return (T) mo11934a((Option<Option>) Downsampler.f13945b, (Option) decodeFormat).mo11934a(GifOptions.f14057a, decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public T mo11841i() {
        return mo11934a((Option<Option>) Downsampler.f13949f, (Option) false);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11931a(@NonNull DownsampleStrategy downsampleStrategy) {
        return mo11934a((Option<Option>) DownsampleStrategy.f13879h, (Option) C2280k.m27322a(downsampleStrategy));
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public T mo11851f(@IntRange(from = 0) int i) {
        return mo11934a((Option<Option>) HttpGlideUrlLoader.f13275a, (Option) Integer.valueOf(i));
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public T mo11838j() {
        return m27560a(DownsampleStrategy.f13876e, new CenterCrop());
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public T mo11836k() {
        return m27556b(DownsampleStrategy.f13876e, new CenterCrop());
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public T mo11834l() {
        return m27554d(DownsampleStrategy.f13874c, new FitCenter());
    }

    @NonNull
    @CheckResult
    /* renamed from: m */
    public T mo11832m() {
        return m27555c(DownsampleStrategy.f13874c, new FitCenter());
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public T mo11831n() {
        return m27554d(DownsampleStrategy.f13875d, new CenterInside());
    }

    @NonNull
    @CheckResult
    /* renamed from: o */
    public T mo11830o() {
        return m27555c(DownsampleStrategy.f13875d, new CenterInside());
    }

    @NonNull
    @CheckResult
    /* renamed from: p */
    public T mo11829p() {
        return m27560a(DownsampleStrategy.f13876e, new CircleCrop());
    }

    @NonNull
    @CheckResult
    /* renamed from: q */
    public T mo11828q() {
        return m27556b(DownsampleStrategy.f13875d, new CircleCrop());
    }

    @NonNull
    /* renamed from: a */
    final T m27560a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        if (this.f14159Q) {
            return (T) clone().m27560a(downsampleStrategy, iVar);
        }
        mo11931a(downsampleStrategy);
        return m27561a(iVar, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    final T m27556b(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        if (this.f14159Q) {
            return (T) clone().m27556b(downsampleStrategy, iVar);
        }
        mo11931a(downsampleStrategy);
        return mo11932a(iVar);
    }

    @NonNull
    /* renamed from: c */
    private T m27555c(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        return m27559a(downsampleStrategy, iVar, true);
    }

    @NonNull
    /* renamed from: d */
    private T m27554d(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar) {
        return m27559a(downsampleStrategy, iVar, false);
    }

    @NonNull
    /* renamed from: a */
    private T m27559a(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> iVar, boolean z) {
        T t;
        if (z) {
            t = m27556b(downsampleStrategy, iVar);
        } else {
            t = m27560a(downsampleStrategy, iVar);
        }
        t.f14162T = true;
        return t;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11932a(@NonNull Transformation<Bitmap> iVar) {
        return m27561a(iVar, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public T mo11924a(@NonNull Transformation<Bitmap>... iVarArr) {
        if (iVarArr.length > 1) {
            return m27561a((Transformation<Bitmap>) new MultiTransformation(iVarArr), true);
        }
        if (iVarArr.length == 1) {
            return mo11932a(iVarArr[0]);
        }
        return m27563a();
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: b */
    public T mo11885b(@NonNull Transformation<Bitmap>... iVarArr) {
        return m27561a((Transformation<Bitmap>) new MultiTransformation(iVarArr), true);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo11899b(@NonNull Transformation<Bitmap> iVar) {
        return m27561a(iVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    T m27561a(@NonNull Transformation<Bitmap> iVar, boolean z) {
        if (this.f14159Q) {
            return (T) clone().m27561a(iVar, z);
        }
        DrawableTransformation qVar = new DrawableTransformation(iVar, z);
        m27558a(Bitmap.class, iVar, z);
        m27558a(Drawable.class, qVar, z);
        m27558a(BitmapDrawable.class, qVar.m27772a(), z);
        m27558a(GifDrawable.class, new GifDrawableTransformation(iVar), z);
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <Y> T mo11927a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return m27558a((Class) cls, (Transformation) iVar, false);
    }

    @NonNull
    /* renamed from: a */
    <Y> T m27558a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar, boolean z) {
        if (this.f14159Q) {
            return (T) clone().m27558a(cls, iVar, z);
        }
        C2280k.m27322a(cls);
        C2280k.m27322a(iVar);
        this.f14155M.put(cls, iVar);
        this.f14164v |= 2048;
        this.f14151I = true;
        this.f14164v |= 65536;
        this.f14162T = false;
        if (z) {
            this.f14164v |= 131072;
            this.f14150H = true;
        }
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public <Y> T mo11893b(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return m27558a((Class) cls, (Transformation) iVar, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public T mo11827r() {
        if (this.f14159Q) {
            return (T) clone().mo11827r();
        }
        this.f14155M.clear();
        this.f14164v &= -2049;
        this.f14150H = false;
        this.f14164v &= -131073;
        this.f14151I = false;
        this.f14164v |= 65536;
        this.f14162T = true;
        return m27563a();
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public T mo11826s() {
        return mo11934a((Option<Option>) GifOptions.f14058b, (Option) true);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo11897b(@NonNull BaseRequestOptions<?> aVar) {
        if (this.f14159Q) {
            return (T) clone().mo11897b(aVar);
        }
        if (m27562a(aVar.f14164v, 2)) {
            this.f14165w = aVar.f14165w;
        }
        if (m27562a(aVar.f14164v, 262144)) {
            this.f14160R = aVar.f14160R;
        }
        if (m27562a(aVar.f14164v, 1048576)) {
            this.f14163U = aVar.f14163U;
        }
        if (m27562a(aVar.f14164v, 4)) {
            this.f14166x = aVar.f14166x;
        }
        if (m27562a(aVar.f14164v, 8)) {
            this.f14167y = aVar.f14167y;
        }
        if (m27562a(aVar.f14164v, 16)) {
            this.f14168z = aVar.f14168z;
            this.f14143A = 0;
            this.f14164v &= -33;
        }
        if (m27562a(aVar.f14164v, 32)) {
            this.f14143A = aVar.f14143A;
            this.f14168z = null;
            this.f14164v &= -17;
        }
        if (m27562a(aVar.f14164v, 64)) {
            this.f14144B = aVar.f14144B;
            this.f14145C = 0;
            this.f14164v &= -129;
        }
        if (m27562a(aVar.f14164v, 128)) {
            this.f14145C = aVar.f14145C;
            this.f14144B = null;
            this.f14164v &= -65;
        }
        if (m27562a(aVar.f14164v, 256)) {
            this.f14146D = aVar.f14146D;
        }
        if (m27562a(aVar.f14164v, 512)) {
            this.f14148F = aVar.f14148F;
            this.f14147E = aVar.f14147E;
        }
        if (m27562a(aVar.f14164v, 1024)) {
            this.f14149G = aVar.f14149G;
        }
        if (m27562a(aVar.f14164v, 4096)) {
            this.f14156N = aVar.f14156N;
        }
        if (m27562a(aVar.f14164v, 8192)) {
            this.f14152J = aVar.f14152J;
            this.f14153K = 0;
            this.f14164v &= -16385;
        }
        if (m27562a(aVar.f14164v, 16384)) {
            this.f14153K = aVar.f14153K;
            this.f14152J = null;
            this.f14164v &= -8193;
        }
        if (m27562a(aVar.f14164v, 32768)) {
            this.f14158P = aVar.f14158P;
        }
        if (m27562a(aVar.f14164v, 65536)) {
            this.f14151I = aVar.f14151I;
        }
        if (m27562a(aVar.f14164v, 131072)) {
            this.f14150H = aVar.f14150H;
        }
        if (m27562a(aVar.f14164v, 2048)) {
            this.f14155M.putAll(aVar.f14155M);
            this.f14162T = aVar.f14162T;
        }
        if (m27562a(aVar.f14164v, 524288)) {
            this.f14161S = aVar.f14161S;
        }
        if (!this.f14151I) {
            this.f14155M.clear();
            this.f14164v &= -2049;
            this.f14150H = false;
            this.f14164v &= -131073;
            this.f14162T = true;
        }
        this.f14164v |= aVar.f14164v;
        this.f14154L.m27921a(aVar.f14154L);
        return m27563a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions aVar = (BaseRequestOptions) obj;
        return Float.compare(aVar.f14165w, this.f14165w) == 0 && this.f14143A == aVar.f14143A && C2281l.m27308a(this.f14168z, aVar.f14168z) && this.f14145C == aVar.f14145C && C2281l.m27308a(this.f14144B, aVar.f14144B) && this.f14153K == aVar.f14153K && C2281l.m27308a(this.f14152J, aVar.f14152J) && this.f14146D == aVar.f14146D && this.f14147E == aVar.f14147E && this.f14148F == aVar.f14148F && this.f14150H == aVar.f14150H && this.f14151I == aVar.f14151I && this.f14160R == aVar.f14160R && this.f14161S == aVar.f14161S && this.f14166x.equals(aVar.f14166x) && this.f14167y == aVar.f14167y && this.f14154L.equals(aVar.f14154L) && this.f14155M.equals(aVar.f14155M) && this.f14156N.equals(aVar.f14156N) && C2281l.m27308a(this.f14149G, aVar.f14149G) && C2281l.m27308a(this.f14158P, aVar.f14158P);
    }

    public int hashCode() {
        return C2281l.m27309a(this.f14158P, C2281l.m27309a(this.f14149G, C2281l.m27309a(this.f14156N, C2281l.m27309a(this.f14155M, C2281l.m27309a(this.f14154L, C2281l.m27309a(this.f14167y, C2281l.m27309a(this.f14166x, C2281l.m27305a(this.f14161S, C2281l.m27305a(this.f14160R, C2281l.m27305a(this.f14151I, C2281l.m27305a(this.f14150H, C2281l.m27300b(this.f14148F, C2281l.m27300b(this.f14147E, C2281l.m27305a(this.f14146D, C2281l.m27309a(this.f14152J, C2281l.m27300b(this.f14153K, C2281l.m27309a(this.f14144B, C2281l.m27300b(this.f14145C, C2281l.m27309a(this.f14168z, C2281l.m27300b(this.f14143A, C2281l.m27316a(this.f14165w)))))))))))))))))))));
    }

    @NonNull
    /* renamed from: t */
    public T mo11954t() {
        this.f14157O = true;
        return m27557b();
    }

    @NonNull
    /* renamed from: u */
    public T mo11952u() {
        if (!this.f14157O || this.f14159Q) {
            this.f14159Q = true;
            return mo11954t();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    @NonNull
    /* renamed from: a */
    private T m27563a() {
        if (!this.f14157O) {
            return m27557b();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    /* renamed from: v */
    protected boolean m27549v() {
        return this.f14159Q;
    }

    /* renamed from: w */
    public final boolean m27548w() {
        return m27551g(4);
    }

    /* renamed from: x */
    public final boolean m27547x() {
        return m27551g(256);
    }

    @NonNull
    /* renamed from: y */
    public final Map<Class<?>, Transformation<?>> m27546y() {
        return this.f14155M;
    }

    /* renamed from: z */
    public final boolean m27545z() {
        return this.f14150H;
    }

    @NonNull
    /* renamed from: A */
    public final Options m27585A() {
        return this.f14154L;
    }

    @NonNull
    /* renamed from: B */
    public final Class<?> m27584B() {
        return this.f14156N;
    }

    @NonNull
    /* renamed from: C */
    public final DiskCacheStrategy m27583C() {
        return this.f14166x;
    }

    @Nullable
    /* renamed from: D */
    public final Drawable m27582D() {
        return this.f14168z;
    }

    /* renamed from: E */
    public final int m27581E() {
        return this.f14143A;
    }

    /* renamed from: F */
    public final int m27580F() {
        return this.f14145C;
    }

    @Nullable
    /* renamed from: G */
    public final Drawable m27579G() {
        return this.f14144B;
    }

    /* renamed from: H */
    public final int m27578H() {
        return this.f14153K;
    }

    @Nullable
    /* renamed from: I */
    public final Drawable m27577I() {
        return this.f14152J;
    }

    @Nullable
    /* renamed from: J */
    public final Resources.Theme m27576J() {
        return this.f14158P;
    }

    /* renamed from: K */
    public final boolean m27575K() {
        return this.f14146D;
    }

    @NonNull
    /* renamed from: L */
    public final AbstractC2119c m27574L() {
        return this.f14149G;
    }

    /* renamed from: M */
    public final boolean m27573M() {
        return m27551g(8);
    }

    @NonNull
    /* renamed from: N */
    public final Priority m27572N() {
        return this.f14167y;
    }

    /* renamed from: O */
    public final int m27571O() {
        return this.f14148F;
    }

    /* renamed from: P */
    public final boolean m27570P() {
        return C2281l.m27313a(this.f14148F, this.f14147E);
    }

    /* renamed from: Q */
    public final int m27569Q() {
        return this.f14147E;
    }

    /* renamed from: R */
    public final float m27568R() {
        return this.f14165w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: S */
    public boolean m27567S() {
        return this.f14162T;
    }

    /* renamed from: g */
    private boolean m27551g(int i) {
        return m27562a(this.f14164v, i);
    }

    /* renamed from: T */
    public final boolean m27566T() {
        return this.f14160R;
    }

    /* renamed from: U */
    public final boolean m27565U() {
        return this.f14163U;
    }

    /* renamed from: V */
    public final boolean m27564V() {
        return this.f14161S;
    }
}
