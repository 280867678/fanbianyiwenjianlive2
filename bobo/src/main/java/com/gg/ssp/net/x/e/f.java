package com.gg.ssp.net.x.e;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.gg.ssp.net.x.a;
import com.gg.ssp.net.x.a.a.d;
import com.gg.ssp.net.x.a.b;
import com.gg.ssp.net.x.a.c;
import com.gg.ssp.net.x.a.e;
import com.gg.ssp.net.x.a.g;
import com.gg.ssp.net.x.a.i;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.LruCache;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* access modifiers changed from: package-private */
/* compiled from: ImageLoader */
public final class f implements b<Drawable>, c, com.gg.ssp.net.x.a.f<File, Drawable>, g<Drawable>, i<Drawable> {
    private static final AtomicLong d = new AtomicLong(0);
    private static final Executor o = new d(10, false);
    private static final LruCache<p, Drawable> p = new g(4194304);
    private static final HashMap<String, j> q = new HashMap<>();
    private static final Type r = File.class;
    private p a;
    private m b;
    private WeakReference<ImageView> c;
    private final long e = d.incrementAndGet();
    private volatile boolean f = false;
    private volatile boolean g = false;
    private volatile boolean h = false;
    private volatile boolean i = false;
    private c j;
    private e<Drawable> k;
    private com.gg.ssp.net.x.a.f<File, Drawable> l;
    private b<Drawable> m;
    private g<Drawable> n;
    private boolean s = false;

    static {
        int memoryClass = (((ActivityManager) a.b().getSystemService("activity")).getMemoryClass() * 1048576) / 8;
        if (memoryClass < 4194304) {
            memoryClass = 4194304;
        }
        p.resize(memoryClass);
    }

    private f() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007b, code lost:
        if (r2.isRecycled() != false) goto L_0x007d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x011b  */
    static c a(ImageView imageView, String str, m mVar, e<Drawable> eVar) {
        Drawable drawable;
        boolean z;
        Throwable th;
        Throwable th2;
        p a2;
        if (imageView == null) {
            a((ImageView) null, mVar, "view is null", eVar);
            return null;
        } else if (TextUtils.isEmpty(str)) {
            a(imageView, mVar, "url is null", eVar);
            return null;
        } else {
            if (mVar == null) {
                mVar = m.a;
            }
            mVar.a(imageView);
            p pVar = new p(str, mVar);
            Drawable drawable2 = imageView.getDrawable();
            if (drawable2 instanceof a) {
                f a3 = ((a) drawable2).a();
                if (a3 != null && !a3.f) {
                    if (pVar.equals(a3.a)) {
                        return null;
                    }
                    a3.cancel();
                }
            } else if ((drawable2 instanceof r) && (a2 = ((r) drawable2).a()) != null && a2.equals(pVar)) {
                p.put(pVar, drawable2);
            }
            if (mVar.r()) {
                drawable = p.get(pVar);
                if (drawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    if (bitmap != null) {
                    }
                }
                if (drawable != null) {
                    return new f().b(imageView, str, mVar, eVar);
                }
                boolean z2 = false;
                try {
                    if (eVar instanceof g) {
                        try {
                            ((g) eVar).a();
                        } catch (Throwable th3) {
                            com.gg.ssp.net.x.a.b.f.b(th3.getMessage(), th3);
                        }
                    }
                    if (eVar instanceof b) {
                        try {
                            z = ((b) eVar).b(drawable);
                        } catch (Throwable th4) {
                            com.gg.ssp.net.x.a.b.f.b(th4.getMessage(), th4);
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    if (z) {
                        try {
                            imageView.setScaleType(mVar.p());
                            imageView.setImageDrawable(drawable);
                            if (eVar != null) {
                                try {
                                    eVar.a(drawable);
                                } catch (Throwable th5) {
                                    eVar.a(th5);
                                }
                            }
                            if (z && eVar != null) {
                                try {
                                    eVar.c();
                                } catch (Throwable th6) {
                                    com.gg.ssp.net.x.a.b.f.b(th6.getMessage(), th6);
                                }
                            }
                            return null;
                        } catch (Throwable th7) {
                            th = th7;
                            try {
                                com.gg.ssp.net.x.a.b.f.b(th.getMessage(), th);
                                try {
                                    f fVar = new f();
                                    fVar.h = true;
                                    return fVar.b(imageView, str, mVar, eVar);
                                } catch (Throwable th8) {
                                    th2 = th8;
                                    if (z2 && eVar != null) {
                                        try {
                                            eVar.c();
                                        } catch (Throwable th9) {
                                            com.gg.ssp.net.x.a.b.f.b(th9.getMessage(), th9);
                                        }
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th10) {
                                th2 = th10;
                                z2 = z;
                                eVar.c();
                                throw th2;
                            }
                        }
                    } else {
                        f fVar2 = new f();
                        fVar2.h = true;
                        c b2 = fVar2.b(imageView, str, mVar, eVar);
                        if (z && eVar != null) {
                            try {
                                eVar.c();
                            } catch (Throwable th11) {
                                com.gg.ssp.net.x.a.b.f.b(th11.getMessage(), th11);
                            }
                        }
                        return b2;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    z = false;
                    com.gg.ssp.net.x.a.b.f.b(th.getMessage(), th);
                    f fVar3 = new f();
                    fVar3.h = true;
                    return fVar3.b(imageView, str, mVar, eVar);
                }
            }
            drawable = null;
            if (drawable != null) {
            }
        }
    }

    private c b(ImageView imageView, String str, m mVar, e<Drawable> eVar) {
        this.c = new WeakReference<>(imageView);
        this.b = mVar;
        this.a = new p(str, mVar);
        this.k = eVar;
        if (eVar instanceof g) {
            this.n = (g) eVar;
        }
        if (eVar instanceof com.gg.ssp.net.x.a.f) {
            this.l = (com.gg.ssp.net.x.a.f) eVar;
        }
        if (eVar instanceof b) {
            this.m = (b) eVar;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || mVar.q()) {
            drawable = mVar.b(imageView);
            imageView.setScaleType(mVar.o());
        }
        imageView.setImageDrawable(new a(this, drawable));
        m a2 = a(imageView.getContext(), str, mVar);
        if (imageView instanceof j) {
            synchronized (q) {
                HashMap<String, j> hashMap = q;
                hashMap.put(imageView.hashCode() + str, (j) imageView);
            }
        }
        c a3 = a.d().a(a2, this);
        this.j = a3;
        return a3;
    }

    @Override // com.gg.ssp.net.x.a.c
    public void cancel() {
        this.f = true;
        this.g = true;
        c cVar = this.j;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    @Override // com.gg.ssp.net.x.a.c
    public boolean isCancelled() {
        return this.g || !a(false);
    }

    @Override // com.gg.ssp.net.x.a.g
    public void a() {
        g<Drawable> gVar;
        if (!this.h && (gVar = this.n) != null) {
            gVar.a();
        }
    }

    @Override // com.gg.ssp.net.x.a.g
    public void b() {
        g<Drawable> gVar;
        if (a(true) && (gVar = this.n) != null) {
            gVar.b();
        }
    }

    @Override // com.gg.ssp.net.x.a.g
    public void a(long j2, long j3, boolean z) {
        g<Drawable> gVar;
        if (a(true) && (gVar = this.n) != null) {
            gVar.a(j2, j3, z);
        }
    }

    @Override // com.gg.ssp.net.x.a.i
    public Type d() {
        return r;
    }

    /* renamed from: a */
    public Drawable c(File file) {
        Drawable drawable = null;
        if (!a(true)) {
            return null;
        }
        if (file.exists()) {
            try {
                if (this.l != null) {
                    drawable = this.l.c(file);
                }
                if (drawable == null) {
                    drawable = d.a(file, this.b, this);
                }
                if (drawable != null && (drawable instanceof r)) {
                    ((r) drawable).a(this.a);
                    p.put(this.a, drawable);
                }
                return drawable;
            } catch (IOException e2) {
                com.gg.ssp.net.x.a.b.d.a(file);
                throw e2;
            }
        } else {
            throw new FileNotFoundException(file.getAbsolutePath());
        }
    }

    /* renamed from: a */
    public boolean b(Drawable drawable) {
        if (!a(true) || drawable == null) {
            return false;
        }
        this.s = true;
        c(drawable);
        b<Drawable> bVar = this.m;
        if (bVar != null) {
            return bVar.b(drawable);
        }
        e<Drawable> eVar = this.k;
        if (eVar != null) {
            eVar.a(drawable);
        }
        return true;
    }

    /* renamed from: b */
    public void a(Drawable drawable) {
        if (a(!this.s) && drawable != null) {
            c(drawable);
            e<Drawable> eVar = this.k;
            if (eVar != null) {
                eVar.a(drawable);
            }
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(Throwable th) {
        this.f = true;
        if (a(false)) {
            if (th instanceof com.gg.ssp.net.x.c.c) {
                com.gg.ssp.net.x.a.b.f.a("ImageFileLocked: " + this.a.a);
                a.c().a(new h(this), 10);
                this.i = true;
                return;
            }
            com.gg.ssp.net.x.a.b.f.b(this.a.a, th);
            e();
            e<Drawable> eVar = this.k;
            if (eVar != null) {
                eVar.a(th);
            }
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(com.gg.ssp.net.x.a.d dVar) {
        e<Drawable> eVar;
        this.f = true;
        if (a(false) && (eVar = this.k) != null) {
            eVar.a(dVar);
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void c() {
        this.f = true;
        if (!this.i) {
            ImageView imageView = this.c.get();
            if (imageView instanceof j) {
                synchronized (q) {
                    HashMap<String, j> hashMap = q;
                    hashMap.remove(imageView.hashCode() + this.a.a);
                }
            }
            e<Drawable> eVar = this.k;
            if (eVar != null) {
                eVar.c();
            }
        }
    }

    private static m a(Context context, String str, m mVar) {
        o s2;
        m mVar2 = new m(str);
        if (context != null) {
            mVar2.a(context);
        }
        mVar2.d("ssp_img");
        mVar2.a(8000);
        mVar2.a(com.gg.ssp.net.x.a.a.c.BG_LOW);
        mVar2.a(o);
        mVar2.d(true);
        mVar2.a(false);
        return (mVar == null || (s2 = mVar.s()) == null) ? mVar2 : s2.a(mVar2, mVar);
    }

    private boolean a(boolean z) {
        ImageView imageView = this.c.get();
        if (imageView == null) {
            return false;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof a) {
            f a2 = ((a) drawable).a();
            if (a2 == null || a2 == this) {
                return true;
            }
            if (this.e > a2.e) {
                a2.cancel();
                return true;
            }
            cancel();
            return false;
        } else if (z) {
            cancel();
            return false;
        }
        return true;
    }

    private void c(Drawable drawable) {
        ImageView imageView = this.c.get();
        if (imageView != null) {
            imageView.setScaleType(this.b.p());
            if (drawable instanceof b) {
                if (imageView.getScaleType() == ImageView.ScaleType.CENTER) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                }
                imageView.setLayerType(1, null);
            }
            if (this.b.n() != null) {
                c.a(imageView, drawable, this.b.n());
            } else if (this.b.m()) {
                c.a(imageView, drawable);
            } else {
                imageView.setImageDrawable(drawable);
            }
        }
    }

    private void e() {
        ImageView imageView = this.c.get();
        if (imageView != null) {
            Drawable c2 = this.b.c(imageView);
            imageView.setScaleType(this.b.o());
            imageView.setImageDrawable(c2);
        }
    }

    private static void a(ImageView imageView, m mVar, String str, e<?> eVar) {
        a.c().a(new i(eVar, imageView, mVar, str));
    }
}
