package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.b;
import com.bumptech.glide.request.c;
import com.bumptech.glide.request.d;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.i;
import com.bumptech.glide.request.k.m;
import com.bumptech.glide.request.k.p;
import com.bumptech.glide.request.k.r;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.l;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: RequestBuilder.java */
/* loaded from: classes.dex */
public class h<TranscodeType> extends com.bumptech.glide.request.a<h<TranscodeType>> implements Cloneable, g<h<TranscodeType>> {
    protected static final g x1 = new g().a(j.f3830c).a(Priority.LOW).b(true);
    private final Context j1;
    private final i k1;
    private final Class<TranscodeType> l1;
    private final c m1;
    private final e n1;
    @NonNull
    private j<?, ? super TranscodeType> o1;
    @Nullable
    private Object p1;
    @Nullable
    private List<f<TranscodeType>> q1;
    @Nullable
    private h<TranscodeType> r1;
    @Nullable
    private h<TranscodeType> s1;
    @Nullable
    private Float t1;
    private boolean u1;
    private boolean v1;
    private boolean w1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBuilder.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3694a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f3695b = new int[Priority.values().length];

        static {
            try {
                f3695b[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3695b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3695b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3695b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3694a = new int[ImageView.ScaleType.values().length];
            try {
                f3694a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3694a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3694a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3694a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3694a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3694a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3694a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3694a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"CheckResult"})
    public h(@NonNull c cVar, i iVar, Class<TranscodeType> cls, Context context) {
        this.u1 = true;
        this.m1 = cVar;
        this.k1 = iVar;
        this.l1 = cls;
        this.j1 = context;
        this.o1 = iVar.b((Class) cls);
        this.n1 = cVar.g();
        a(iVar.h());
        a((com.bumptech.glide.request.a<?>) iVar.i());
    }

    @NonNull
    @CheckResult
    protected h<File> Y() {
        return new h(File.class, this).a((com.bumptech.glide.request.a<?>) x1);
    }

    @NonNull
    public p<TranscodeType> Z() {
        return d(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public c<TranscodeType> a0() {
        return e(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Deprecated
    public c<TranscodeType> c(int i, int i2) {
        return e(i, i2);
    }

    @NonNull
    public c<TranscodeType> e(int i, int i2) {
        e eVar = new e(i, i2);
        return (c) a((h<TranscodeType>) eVar, eVar, com.bumptech.glide.util.e.a());
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> b(@Nullable f<TranscodeType> fVar) {
        this.q1 = null;
        return a((f) fVar);
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> d(@Nullable Drawable drawable) {
        return b((Object) drawable).a((com.bumptech.glide.request.a<?>) g.b(j.f3829b));
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    public h<TranscodeType> clone() {
        h<TranscodeType> hVar = (h) super.clone();
        hVar.o1 = hVar.o1.clone();
        return hVar;
    }

    @NonNull
    public p<TranscodeType> d(int i, int i2) {
        return b((h<TranscodeType>) m.a(this.k1, i, i2));
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> b(@Nullable h<TranscodeType> hVar) {
        this.r1 = hVar;
        return this;
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> b(float f) {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.t1 = Float.valueOf(f);
        return this;
    }

    @NonNull
    private h<TranscodeType> b(@Nullable Object obj) {
        this.p1 = obj;
        this.v1 = true;
        return this;
    }

    @SuppressLint({"CheckResult"})
    private void a(List<f<Object>> list) {
        for (f<Object> fVar : list) {
            a((f) fVar);
        }
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> b(@Nullable byte[] bArr) {
        h<TranscodeType> b2 = b((Object) bArr);
        if (!b2.J()) {
            b2 = b2.a((com.bumptech.glide.request.a<?>) g.b(j.f3829b));
        }
        return !b2.O() ? b2.a((com.bumptech.glide.request.a<?>) g.e(true)) : b2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"CheckResult"})
    public h(Class<TranscodeType> cls, h<?> hVar) {
        this(hVar.m1, hVar.k1, cls, hVar.j1);
        this.p1 = hVar.p1;
        this.v1 = hVar.v1;
        a((com.bumptech.glide.request.a<?>) hVar);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public h<TranscodeType> a(@NonNull com.bumptech.glide.request.a<?> aVar) {
        k.a(aVar);
        return (h) super.a(aVar);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> a(@NonNull j<?, ? super TranscodeType> jVar) {
        this.o1 = (j) k.a(jVar);
        this.u1 = false;
        return this;
    }

    @NonNull
    public <Y extends p<TranscodeType>> Y b(@NonNull Y y) {
        return (Y) a((h<TranscodeType>) y, (f) null, com.bumptech.glide.util.e.b());
    }

    private <Y extends p<TranscodeType>> Y b(@NonNull Y y, @Nullable f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        k.a(y);
        if (this.v1) {
            d a2 = a(y, fVar, aVar, executor);
            d c2 = y.c();
            if (!a2.a(c2) || a(aVar, c2)) {
                this.k1.a((p<?>) y);
                y.a(a2);
                this.k1.a(y, a2);
                return y;
            }
            if (!((d) k.a(c2)).isRunning()) {
                c2.a();
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable f<TranscodeType> fVar) {
        if (fVar != null) {
            if (this.q1 == null) {
                this.q1 = new ArrayList();
            }
            this.q1.add(fVar);
        }
        return this;
    }

    @NonNull
    public h<TranscodeType> a(@Nullable h<TranscodeType> hVar) {
        this.s1 = hVar;
        return this;
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable h<TranscodeType>... hVarArr) {
        h<TranscodeType> hVar = null;
        if (hVarArr == null || hVarArr.length == 0) {
            return b((h) null);
        }
        for (int length = hVarArr.length - 1; length >= 0; length--) {
            h<TranscodeType> hVar2 = hVarArr[length];
            if (hVar2 != null) {
                hVar = hVar == null ? hVar2 : hVar2.b((h) hVar);
            }
        }
        return b((h) hVar);
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable Object obj) {
        return b(obj);
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable Bitmap bitmap) {
        return b(bitmap).a((com.bumptech.glide.request.a<?>) g.b(j.f3829b));
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable String str) {
        return b(str);
    }

    @CheckResult
    @Deprecated
    public c<File> b(int i, int i2) {
        return Y().e(i, i2);
    }

    @NonNull
    private Priority b(@NonNull Priority priority) {
        int i = a.f3695b[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + A());
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable Uri uri) {
        return b(uri);
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable File file) {
        return b(file);
    }

    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<TranscodeType> a(@Nullable @DrawableRes @RawRes Integer num) {
        return b(num).a((com.bumptech.glide.request.a<?>) g.b(com.bumptech.glide.n.a.a(this.j1)));
    }

    @Override // com.bumptech.glide.g
    @CheckResult
    @Deprecated
    public h<TranscodeType> a(@Nullable URL url) {
        return b(url);
    }

    @NonNull
    <Y extends p<TranscodeType>> Y a(@NonNull Y y, @Nullable f<TranscodeType> fVar, Executor executor) {
        return (Y) b(y, fVar, this, executor);
    }

    private boolean a(com.bumptech.glide.request.a<?> aVar, d dVar) {
        return !aVar.L() && dVar.d();
    }

    private d b(Object obj, p<TranscodeType> pVar, f<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, j<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        Priority priority2;
        h<TranscodeType> hVar = this.r1;
        if (hVar != null) {
            if (!this.w1) {
                j<?, ? super TranscodeType> jVar2 = hVar.u1 ? jVar : hVar.o1;
                if (this.r1.M()) {
                    priority2 = this.r1.A();
                } else {
                    priority2 = b(priority);
                }
                int s = this.r1.s();
                int r = this.r1.r();
                if (l.b(i, i2) && !this.r1.S()) {
                    s = aVar.s();
                    r = aVar.r();
                }
                com.bumptech.glide.request.j jVar3 = new com.bumptech.glide.request.j(obj, requestCoordinator);
                d a2 = a(obj, pVar, fVar, aVar, jVar3, jVar, priority, i, i2, executor);
                this.w1 = true;
                h<TranscodeType> hVar2 = this.r1;
                d a3 = hVar2.a(obj, pVar, fVar, jVar3, jVar2, priority2, s, r, hVar2, executor);
                this.w1 = false;
                jVar3.a(a2, a3);
                return jVar3;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.t1 == null) {
            return a(obj, pVar, fVar, aVar, requestCoordinator, jVar, priority, i, i2, executor);
        } else {
            com.bumptech.glide.request.j jVar4 = new com.bumptech.glide.request.j(obj, requestCoordinator);
            jVar4.a(a(obj, pVar, fVar, aVar, jVar4, jVar, priority, i, i2, executor), a(obj, pVar, fVar, aVar.clone().a(this.t1.floatValue()), jVar4, jVar, b(priority), i, i2, executor));
            return jVar4;
        }
    }

    @NonNull
    public r<ImageView, TranscodeType> a(@NonNull ImageView imageView) {
        com.bumptech.glide.request.a<?> aVar;
        l.b();
        k.a(imageView);
        if (!R() && P() && imageView.getScaleType() != null) {
            switch (a.f3694a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVar = clone().U();
                    break;
                case 2:
                    aVar = clone().V();
                    break;
                case 3:
                case 4:
                case 5:
                    aVar = clone().X();
                    break;
                case 6:
                    aVar = clone().V();
                    break;
            }
            return (r) b(this.n1.a(imageView, this.l1), null, aVar, com.bumptech.glide.util.e.b());
        }
        aVar = this;
        return (r) b(this.n1.a(imageView, this.l1), null, aVar, com.bumptech.glide.util.e.b());
    }

    @CheckResult
    @Deprecated
    public <Y extends p<File>> Y a(@NonNull Y y) {
        return (Y) Y().b((h<File>) y);
    }

    private d a(p<TranscodeType> pVar, @Nullable f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return a(new Object(), pVar, fVar, (RequestCoordinator) null, this.o1, aVar.A(), aVar.s(), aVar.r(), aVar, executor);
    }

    private d a(Object obj, p<TranscodeType> pVar, @Nullable f<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, j<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        b bVar;
        b bVar2;
        if (this.s1 != null) {
            bVar2 = new b(obj, requestCoordinator);
            bVar = bVar2;
        } else {
            bVar = null;
            bVar2 = requestCoordinator;
        }
        d b2 = b(obj, pVar, fVar, bVar2, jVar, priority, i, i2, aVar, executor);
        if (bVar == null) {
            return b2;
        }
        int s = this.s1.s();
        int r = this.s1.r();
        if (l.b(i, i2) && !this.s1.S()) {
            s = aVar.s();
            r = aVar.r();
        }
        h<TranscodeType> hVar = this.s1;
        bVar.a(b2, hVar.a(obj, pVar, fVar, bVar, hVar.o1, hVar.A(), s, r, this.s1, executor));
        return bVar;
    }

    private d a(Object obj, p<TranscodeType> pVar, f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, RequestCoordinator requestCoordinator, j<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.j1;
        e eVar = this.n1;
        return i.a(context, eVar, obj, this.p1, this.l1, aVar, i, i2, priority, pVar, fVar, this.q1, requestCoordinator, eVar.d(), jVar.d(), executor);
    }
}
