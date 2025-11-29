package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.amap.api.p213a.p214a.ImageCache;
import com.amap.api.p213a.p214a.TileOverlayDelegateImp;
import java.lang.ref.WeakReference;

/* renamed from: com.amap.api.a.a.eq */
/* loaded from: classes.dex */
public abstract class AbstractImageWorker {

    /* renamed from: a */
    private ImageCache f9450a;

    /* renamed from: b */
    private ImageCache.C2049a f9451b;

    /* renamed from: d */
    protected Resources f9453d;

    /* renamed from: e */
    private boolean f9454e = false;

    /* renamed from: c */
    protected boolean f9452c = false;

    /* renamed from: f */
    private final Object f9455f = new Object();

    /* renamed from: g */
    private AbstractC2047c f9456g = null;

    /* compiled from: AbstractImageWorker.java */
    /* renamed from: com.amap.api.a.a.eq$c */
    /* loaded from: classes.dex */
    public interface AbstractC2047c {
        /* renamed from: a */
        void mo15336a();
    }

    /* renamed from: a */
    protected abstract Bitmap mo15360a(Object obj);

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractImageWorker(Context context) {
        this.f9453d = context.getResources();
    }

    /* renamed from: a */
    public void m15357a(boolean z, TileOverlayDelegateImp.C2010a aVar) {
        if (aVar != null) {
            Bitmap bitmap = null;
            try {
                if (this.f9450a != null) {
                    bitmap = this.f9450a.m15328a(aVar.f9185a + "-" + aVar.f9186b + "-" + aVar.f9187c);
                }
                if (bitmap != null) {
                    aVar.m15689a(bitmap);
                    return;
                }
                C2045a aVar2 = new C2045a(aVar);
                aVar.f9194j = aVar2;
                aVar2.m15594a(AbstractAsyncTask.f9312c, Boolean.valueOf(z));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m15361a(ImageCache.C2049a aVar) {
        this.f9451b = aVar;
        this.f9450a = ImageCache.m15331a(this.f9451b);
        new C2046b().m15585c(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public ImageCache m15365a() {
        return this.f9450a;
    }

    /* renamed from: a */
    public static void m15364a(TileOverlayDelegateImp.C2010a aVar) {
        C2045a c = m15351c(aVar);
        if (c != null) {
            c.m15593a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static C2045a m15351c(TileOverlayDelegateImp.C2010a aVar) {
        if (aVar != null) {
            return aVar.f9194j;
        }
        return null;
    }

    /* compiled from: AbstractImageWorker.java */
    /* renamed from: com.amap.api.a.a.eq$a */
    /* loaded from: classes.dex */
    public class C2045a extends AbstractAsyncTask<Boolean, Void, Bitmap> {

        /* renamed from: e */
        private final WeakReference<TileOverlayDelegateImp.C2010a> f9458e;

        public C2045a(TileOverlayDelegateImp.C2010a aVar) {
            this.f9458e = new WeakReference<>(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Bitmap mo15338a(Boolean... boolArr) {
            try {
                boolean booleanValue = boolArr[0].booleanValue();
                TileOverlayDelegateImp.C2010a aVar = this.f9458e.get();
                if (aVar == null) {
                    return null;
                }
                String str = aVar.f9185a + "-" + aVar.f9186b + "-" + aVar.f9187c;
                synchronized (AbstractImageWorker.this.f9455f) {
                    while (AbstractImageWorker.this.f9452c && !m15584d()) {
                        AbstractImageWorker.this.f9455f.wait();
                    }
                }
                Bitmap b = (AbstractImageWorker.this.f9450a == null || m15584d() || m15339e() == null || AbstractImageWorker.this.f9454e) ? null : AbstractImageWorker.this.f9450a.m15321b(str);
                if (booleanValue && b == null && !m15584d() && m15339e() != null && !AbstractImageWorker.this.f9454e) {
                    synchronized (AbstractImageWorker.class) {
                        b = AbstractImageWorker.this.mo15360a((Object) aVar);
                    }
                }
                if (!(b == null || AbstractImageWorker.this.f9450a == null)) {
                    AbstractImageWorker.this.f9450a.m15327a(str, b);
                }
                return b;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15343a(Bitmap bitmap) {
            try {
                if (m15584d() || AbstractImageWorker.this.f9454e) {
                    bitmap = null;
                }
                TileOverlayDelegateImp.C2010a e = m15339e();
                if (bitmap != null && !bitmap.isRecycled() && e != null) {
                    e.m15689a(bitmap);
                    if (AbstractImageWorker.this.f9456g != null) {
                        AbstractImageWorker.this.f9456g.mo15336a();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo15340b(Bitmap bitmap) {
            super.mo15340b((C2045a) bitmap);
            synchronized (AbstractImageWorker.this.f9455f) {
                AbstractImageWorker.this.f9455f.notifyAll();
            }
        }

        /* renamed from: e */
        private TileOverlayDelegateImp.C2010a m15339e() {
            TileOverlayDelegateImp.C2010a aVar = this.f9458e.get();
            if (this == AbstractImageWorker.m15351c(aVar)) {
                return aVar;
            }
            return null;
        }
    }

    /* renamed from: a */
    public void m15358a(boolean z) {
        synchronized (this.f9455f) {
            this.f9452c = z;
            if (!this.f9452c) {
                this.f9455f.notifyAll();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractImageWorker.java */
    /* renamed from: com.amap.api.a.a.eq$b */
    /* loaded from: classes.dex */
    public class C2046b extends AbstractAsyncTask<Object, Void, Void> {
        protected C2046b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: d */
        public Void mo15338a(Object... objArr) {
            try {
                switch (((Integer) objArr[0]).intValue()) {
                    case 0:
                        AbstractImageWorker.this.m15352c();
                        break;
                    case 1:
                        AbstractImageWorker.this.m15356b();
                        break;
                    case 2:
                        AbstractImageWorker.this.m15348d();
                        break;
                    case 3:
                        AbstractImageWorker.this.m15353b(((Boolean) objArr[1]).booleanValue());
                        break;
                    case 4:
                        AbstractImageWorker.this.m15346e();
                        break;
                }
                return null;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: b */
    protected void m15356b() {
        ImageCache erVar = this.f9450a;
        if (erVar != null) {
            erVar.m15335a();
        }
    }

    /* renamed from: c */
    protected void m15352c() {
        ImageCache erVar = this.f9450a;
        if (erVar != null) {
            erVar.m15324b();
        }
    }

    /* renamed from: d */
    protected void m15348d() {
        ImageCache erVar = this.f9450a;
        if (erVar != null) {
            erVar.m15320c();
        }
    }

    /* renamed from: b */
    protected void m15353b(boolean z) {
        ImageCache erVar = this.f9450a;
        if (erVar != null) {
            erVar.m15326a(z);
            this.f9450a = null;
        }
    }

    /* renamed from: e */
    protected void m15346e() {
        ImageCache erVar = this.f9450a;
        if (erVar != null) {
            erVar.m15326a(false);
            this.f9450a.m15335a();
        }
    }

    /* renamed from: f */
    public void m15345f() {
        new C2046b().m15585c(0);
    }

    /* renamed from: c */
    public void m15349c(boolean z) {
        new C2046b().m15585c(3, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public void m15363a(AbstractC2047c cVar) {
        this.f9456g = cVar;
    }

    /* renamed from: a */
    public void m15359a(String str) {
        this.f9451b.m15308b(str);
        new C2046b().m15585c(4);
    }
}
