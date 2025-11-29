package d.b.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.j;
import a.b.a.k0;
import a.b.a.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.yalantis.ucrop.view.CropImageView;
import d.b.a.q.p.i;
import d.b.a.u.c;
import d.b.a.u.d;
import d.b.a.u.e;
import d.b.a.u.f;
import d.b.a.u.g;
import d.b.a.u.k.n;
import d.b.a.w.l;
import java.io.File;
import java.net.URL;

/* compiled from: RequestBuilder.java */
/* loaded from: classes.dex */
public class k<TranscodeType> implements Cloneable, h<k<TranscodeType>> {
    protected static final g q = new g().a(i.DATA).a(i.LOW).b(true);

    /* renamed from: a  reason: collision with root package name */
    private final Context f6290a;

    /* renamed from: b  reason: collision with root package name */
    private final l f6291b;

    /* renamed from: c  reason: collision with root package name */
    private final Class<TranscodeType> f6292c;

    /* renamed from: d  reason: collision with root package name */
    private final g f6293d;

    /* renamed from: e  reason: collision with root package name */
    private final c f6294e;

    /* renamed from: f  reason: collision with root package name */
    private final e f6295f;
    @g0

    /* renamed from: g  reason: collision with root package name */
    protected g f6296g;
    @g0

    /* renamed from: h  reason: collision with root package name */
    private m<?, ? super TranscodeType> f6297h;
    @h0

    /* renamed from: i  reason: collision with root package name */
    private Object f6298i;
    @h0

    /* renamed from: j  reason: collision with root package name */
    private f<TranscodeType> f6299j;
    @h0

    /* renamed from: k  reason: collision with root package name */
    private k<TranscodeType> f6300k;
    @h0
    private k<TranscodeType> l;
    @h0
    private Float m;
    private boolean n;
    private boolean o;
    private boolean p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBuilder.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f6301a;

        a(e eVar) {
            this.f6301a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f6301a.isCancelled()) {
                k kVar = k.this;
                e eVar = this.f6301a;
                kVar.a((k) eVar, (f) eVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBuilder.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6303a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f6304b = new int[i.values().length];

        static {
            try {
                f6304b[i.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6304b[i.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6304b[i.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6304b[i.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f6303a = new int[ImageView.ScaleType.values().length];
            try {
                f6303a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6303a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6303a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6303a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6303a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6303a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6303a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6303a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public k(c cVar, l lVar, Class<TranscodeType> cls, Context context) {
        this.n = true;
        this.f6294e = cVar;
        this.f6291b = lVar;
        this.f6292c = cls;
        this.f6293d = lVar.i();
        this.f6290a = context;
        this.f6297h = lVar.b((Class) cls);
        this.f6296g = this.f6293d;
        this.f6295f = cVar.g();
    }

    @g0
    protected g b() {
        g gVar = this.f6293d;
        g gVar2 = this.f6296g;
        return gVar == gVar2 ? gVar2.clone() : gVar2;
    }

    @g0
    public n<TranscodeType> c(int i2, int i3) {
        return b((k<TranscodeType>) d.b.a.u.k.k.a(this.f6291b, i2, i3));
    }

    @j
    public k<TranscodeType> clone() {
        try {
            k<TranscodeType> kVar = (k) super.clone();
            kVar.f6296g = kVar.f6296g.clone();
            kVar.f6297h = kVar.f6297h.clone();
            return kVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> d(@h0 Drawable drawable) {
        return b(drawable).a(g.b(i.NONE));
    }

    @g0
    @j
    public k<TranscodeType> b(@h0 k<TranscodeType> kVar) {
        this.f6300k = kVar;
        return this;
    }

    @g0
    public n<TranscodeType> c() {
        return c(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @g0
    private k<TranscodeType> b(@h0 Object obj) {
        this.f6298i = obj;
        this.o = true;
        return this;
    }

    @g0
    public d.b.a.u.b<TranscodeType> d() {
        return d(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @g0
    public d.b.a.u.b<TranscodeType> d(int i2, int i3) {
        e eVar = new e(this.f6295f.e(), i2, i3);
        if (l.c()) {
            this.f6295f.e().post(new a(eVar));
        } else {
            a((k<TranscodeType>) eVar, eVar);
        }
        return eVar;
    }

    @g0
    public <Y extends n<TranscodeType>> Y b(@g0 Y y) {
        return (Y) a((k<TranscodeType>) y, (f) null);
    }

    private <Y extends n<TranscodeType>> Y b(@g0 Y y, @h0 f<TranscodeType> fVar, @g0 g gVar) {
        l.b();
        d.b.a.w.j.a(y);
        if (this.o) {
            g a2 = gVar.a();
            c a3 = a(y, fVar, a2);
            c c2 = y.c();
            if (!a3.a(c2) || a(a2, c2)) {
                this.f6291b.a((n<?>) y);
                y.a(a3);
                this.f6291b.a(y, a3);
                return y;
            }
            a3.a();
            if (!((c) d.b.a.w.j.a(c2)).isRunning()) {
                c2.g();
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @g0
    @j
    public k<TranscodeType> a(@g0 g gVar) {
        d.b.a.w.j.a(gVar);
        this.f6296g = b().a(gVar);
        return this;
    }

    protected k(Class<TranscodeType> cls, k<?> kVar) {
        this(kVar.f6294e, kVar.f6291b, cls, kVar.f6290a);
        this.f6298i = kVar.f6298i;
        this.o = kVar.o;
        this.f6296g = kVar.f6296g;
    }

    @g0
    @j
    public k<TranscodeType> a(@g0 m<?, ? super TranscodeType> mVar) {
        this.f6297h = (m) d.b.a.w.j.a(mVar);
        this.n = false;
        return this;
    }

    @g0
    @j
    public k<TranscodeType> a(@h0 f<TranscodeType> fVar) {
        this.f6299j = fVar;
        return this;
    }

    @g0
    public k<TranscodeType> a(@h0 k<TranscodeType> kVar) {
        this.l = kVar;
        return this;
    }

    @g0
    @j
    public k<TranscodeType> a(@h0 k<TranscodeType>... kVarArr) {
        k<TranscodeType> kVar = null;
        if (kVarArr == null || kVarArr.length == 0) {
            return b((k) null);
        }
        for (int length = kVarArr.length - 1; length >= 0; length--) {
            k<TranscodeType> kVar2 = kVarArr[length];
            if (kVar2 != null) {
                kVar = kVar == null ? kVar2 : kVar2.b((k) kVar);
            }
        }
        return b((k) kVar);
    }

    @g0
    @j
    public k<TranscodeType> a(float f2) {
        if (f2 < CropImageView.DEFAULT_ASPECT_RATIO || f2 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.m = Float.valueOf(f2);
        return this;
    }

    @Deprecated
    public d.b.a.u.b<TranscodeType> b(int i2, int i3) {
        return d(i2, i3);
    }

    private c b(n<TranscodeType> nVar, f<TranscodeType> fVar, @h0 d dVar, m<?, ? super TranscodeType> mVar, i iVar, int i2, int i3, g gVar) {
        i iVar2;
        k<TranscodeType> kVar = this.f6300k;
        if (kVar != null) {
            if (!this.p) {
                m<?, ? super TranscodeType> mVar2 = kVar.n ? mVar : kVar.f6297h;
                if (this.f6300k.f6296g.F()) {
                    iVar2 = this.f6300k.f6296g.t();
                } else {
                    iVar2 = a(iVar);
                }
                int q2 = this.f6300k.f6296g.q();
                int p = this.f6300k.f6296g.p();
                if (l.b(i2, i3) && !this.f6300k.f6296g.L()) {
                    q2 = gVar.q();
                    p = gVar.p();
                }
                d.b.a.u.j jVar = new d.b.a.u.j(dVar);
                c a2 = a(nVar, fVar, gVar, jVar, mVar, iVar, i2, i3);
                this.p = true;
                k<TranscodeType> kVar2 = this.f6300k;
                c a3 = kVar2.a(nVar, fVar, jVar, mVar2, iVar2, q2, p, kVar2.f6296g);
                this.p = false;
                jVar.a(a2, a3);
                return jVar;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.m == null) {
            return a(nVar, fVar, gVar, dVar, mVar, iVar, i2, i3);
        } else {
            d.b.a.u.j jVar2 = new d.b.a.u.j(dVar);
            jVar2.a(a(nVar, fVar, gVar, jVar2, mVar, iVar, i2, i3), a(nVar, fVar, gVar.clone().a(this.m.floatValue()), jVar2, mVar, a(iVar), i2, i3));
            return jVar2;
        }
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> a(@h0 Object obj) {
        return b(obj);
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> a(@h0 Bitmap bitmap) {
        return b(bitmap).a(g.b(i.NONE));
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> a(@h0 String str) {
        return b(str);
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> a(@h0 Uri uri) {
        return b(uri);
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> a(@h0 File file) {
        return b(file);
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> a(@h0 @p @k0 Integer num) {
        return b(num).a(g.b(d.b.a.v.a.b(this.f6290a)));
    }

    @Override // d.b.a.h
    @j
    @Deprecated
    public k<TranscodeType> a(@h0 URL url) {
        return b(url);
    }

    @Override // d.b.a.h
    @g0
    @j
    public k<TranscodeType> a(@h0 byte[] bArr) {
        k<TranscodeType> b2 = b(bArr);
        if (!b2.f6296g.C()) {
            b2 = b2.a(g.b(i.NONE));
        }
        return !b2.f6296g.H() ? b2.a(g.e(true)) : b2;
    }

    @g0
    <Y extends n<TranscodeType>> Y a(@g0 Y y, @h0 f<TranscodeType> fVar) {
        return (Y) b(y, fVar, b());
    }

    private boolean a(g gVar, c cVar) {
        return !gVar.E() && cVar.h();
    }

    @g0
    public d.b.a.u.k.p<ImageView, TranscodeType> a(@g0 ImageView imageView) {
        l.b();
        d.b.a.w.j.a(imageView);
        g gVar = this.f6296g;
        if (!gVar.K() && gVar.I() && imageView.getScaleType() != null) {
            switch (b.f6303a[imageView.getScaleType().ordinal()]) {
                case 1:
                    gVar = gVar.clone().N();
                    break;
                case 2:
                    gVar = gVar.clone().O();
                    break;
                case 3:
                case 4:
                case 5:
                    gVar = gVar.clone().Q();
                    break;
                case 6:
                    gVar = gVar.clone().O();
                    break;
            }
        }
        return (d.b.a.u.k.p) b(this.f6295f.a(imageView, this.f6292c), null, gVar);
    }

    @j
    @Deprecated
    public <Y extends n<File>> Y a(@g0 Y y) {
        return (Y) a().b((k<File>) y);
    }

    @j
    @Deprecated
    public d.b.a.u.b<File> a(int i2, int i3) {
        return a().d(i2, i3);
    }

    @g0
    @j
    protected k<File> a() {
        return new k(File.class, this).a(q);
    }

    @g0
    private i a(@g0 i iVar) {
        int i2 = b.f6304b[iVar.ordinal()];
        if (i2 == 1) {
            return i.NORMAL;
        }
        if (i2 == 2) {
            return i.HIGH;
        }
        if (i2 == 3 || i2 == 4) {
            return i.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + this.f6296g.t());
    }

    private c a(n<TranscodeType> nVar, @h0 f<TranscodeType> fVar, g gVar) {
        return a(nVar, fVar, (d) null, this.f6297h, gVar.t(), gVar.q(), gVar.p(), gVar);
    }

    private c a(n<TranscodeType> nVar, @h0 f<TranscodeType> fVar, @h0 d dVar, m<?, ? super TranscodeType> mVar, i iVar, int i2, int i3, g gVar) {
        d.b.a.u.a aVar;
        d.b.a.u.a aVar2;
        if (this.l != null) {
            aVar2 = new d.b.a.u.a(dVar);
            aVar = aVar2;
        } else {
            aVar = null;
            aVar2 = dVar;
        }
        c b2 = b(nVar, fVar, aVar2, mVar, iVar, i2, i3, gVar);
        if (aVar == null) {
            return b2;
        }
        int q2 = this.l.f6296g.q();
        int p = this.l.f6296g.p();
        if (l.b(i2, i3) && !this.l.f6296g.L()) {
            q2 = gVar.q();
            p = gVar.p();
        }
        k<TranscodeType> kVar = this.l;
        aVar.a(b2, kVar.a(nVar, fVar, aVar, kVar.f6297h, kVar.f6296g.t(), q2, p, this.l.f6296g));
        return aVar;
    }

    private c a(n<TranscodeType> nVar, f<TranscodeType> fVar, g gVar, d dVar, m<?, ? super TranscodeType> mVar, i iVar, int i2, int i3) {
        Context context = this.f6290a;
        e eVar = this.f6295f;
        return d.b.a.u.i.b(context, eVar, this.f6298i, this.f6292c, gVar, i2, i3, iVar, nVar, fVar, this.f6299j, dVar, eVar.c(), mVar.b());
    }
}
