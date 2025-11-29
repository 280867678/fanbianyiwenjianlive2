package com.bumptech.glide.integration.webp.p272d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.C3490k;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.ComponentCallbacks2C3492l;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.p274o.AbstractC3627j;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p291r.p292j.AbstractC3919c;
import com.bumptech.glide.p291r.p293k.AbstractC3935d;
import com.bumptech.glide.p294s.C3941d;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.integration.webp.d.o */
/* loaded from: classes.dex */
public class C3478o {

    /* renamed from: a */
    public static final C3539i<C3474n> f13964a = C3539i.m13928f("com.bumptech.glide.integration.webp.decoder.WebpFrameLoader.CacheStrategy", C3474n.f13958b);

    /* renamed from: b */
    private final C3466i f13965b;

    /* renamed from: c */
    private final Handler f13966c;

    /* renamed from: d */
    private final List<AbstractC3480b> f13967d;

    /* renamed from: e */
    final ComponentCallbacks2C3492l f13968e;

    /* renamed from: f */
    private final AbstractC3559e f13969f;

    /* renamed from: g */
    private boolean f13970g;

    /* renamed from: h */
    private boolean f13971h;

    /* renamed from: i */
    private boolean f13972i;

    /* renamed from: j */
    private C3490k<Bitmap> f13973j;

    /* renamed from: k */
    private C3479a f13974k;

    /* renamed from: l */
    private boolean f13975l;

    /* renamed from: m */
    private C3479a f13976m;

    /* renamed from: n */
    private Bitmap f13977n;

    /* renamed from: o */
    private AbstractC3546n<Bitmap> f13978o;

    /* renamed from: p */
    private C3479a f13979p;

    /* renamed from: q */
    private AbstractC3482d f13980q;

    /* renamed from: r */
    private int f13981r;

    /* renamed from: s */
    private int f13982s;

    /* renamed from: t */
    private int f13983t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$a */
    /* loaded from: classes.dex */
    public static class C3479a extends AbstractC3919c<Bitmap> {

        /* renamed from: d */
        private final Handler f13984d;

        /* renamed from: e */
        final int f13985e;

        /* renamed from: f */
        private final long f13986f;

        /* renamed from: g */
        private Bitmap f13987g;

        C3479a(Handler handler, int i, long j) {
            this.f13984d = handler;
            this.f13985e = i;
            this.f13986f = j;
        }

        /* renamed from: f */
        Bitmap m14045f() {
            return this.f13987g;
        }

        @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
        /* renamed from: h */
        public void mo13033d(Bitmap bitmap, AbstractC3935d<? super Bitmap> abstractC3935d) {
            this.f13987g = bitmap;
            this.f13984d.sendMessageAtTime(this.f13984d.obtainMessage(1, this), this.f13986f);
        }

        @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
        /* renamed from: k */
        public void mo13027k(Drawable drawable) {
            this.f13987g = null;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.o$b */
    /* loaded from: classes.dex */
    public interface AbstractC3480b {
        /* renamed from: a */
        void mo14043a();
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.o$c */
    /* loaded from: classes.dex */
    private class C3481c implements Handler.Callback {
        C3481c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C3478o.this.m14052m((C3479a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                C3478o.this.f13968e.m14000o((C3479a) message.obj);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$d */
    /* loaded from: classes.dex */
    public interface AbstractC3482d {
        /* renamed from: a */
        void m14042a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$e */
    /* loaded from: classes.dex */
    public static class C3483e implements AbstractC3537g {

        /* renamed from: b */
        private final AbstractC3537g f13989b;

        /* renamed from: c */
        private final int f13990c;

        C3483e(AbstractC3537g abstractC3537g, int i) {
            this.f13989b = abstractC3537g;
            this.f13990c = i;
        }

        @Override // com.bumptech.glide.load.AbstractC3537g
        public boolean equals(Object obj) {
            if (obj instanceof C3483e) {
                C3483e c3483e = (C3483e) obj;
                return this.f13989b.equals(c3483e.f13989b) && this.f13990c == c3483e.f13990c;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.AbstractC3537g
        public int hashCode() {
            return (this.f13989b.hashCode() * 31) + this.f13990c;
        }

        @Override // com.bumptech.glide.load.AbstractC3537g
        public void updateDiskCacheKey(MessageDigest messageDigest) {
            messageDigest.update(ByteBuffer.allocate(12).putInt(this.f13990c).array());
            this.f13989b.updateDiskCacheKey(messageDigest);
        }
    }

    public C3478o(ComponentCallbacks2C3436c componentCallbacks2C3436c, C3466i c3466i, int i, int i2, AbstractC3546n<Bitmap> abstractC3546n, Bitmap bitmap) {
        this(componentCallbacks2C3436c.m14186g(), ComponentCallbacks2C3436c.m14172u(componentCallbacks2C3436c.m14184i()), c3466i, null, m14056i(ComponentCallbacks2C3436c.m14172u(componentCallbacks2C3436c.m14184i()), i, i2), abstractC3546n, bitmap);
    }

    C3478o(AbstractC3559e abstractC3559e, ComponentCallbacks2C3492l componentCallbacks2C3492l, C3466i c3466i, Handler handler, C3490k<Bitmap> c3490k, AbstractC3546n<Bitmap> abstractC3546n, Bitmap bitmap) {
        this.f13967d = new ArrayList();
        this.f13970g = false;
        this.f13971h = false;
        this.f13972i = false;
        this.f13968e = componentCallbacks2C3492l;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C3481c()) : handler;
        this.f13969f = abstractC3559e;
        this.f13966c = handler;
        this.f13973j = c3490k;
        this.f13965b = c3466i;
        m14050o(abstractC3546n, bitmap);
    }

    /* renamed from: g */
    private AbstractC3537g m14058g(int i) {
        return new C3483e(new C3941d(this.f13965b), i);
    }

    /* renamed from: i */
    private static C3490k<Bitmap> m14056i(ComponentCallbacks2C3492l componentCallbacks2C3492l, int i, int i2) {
        return componentCallbacks2C3492l.mo7555h().mo7597a(C3912f.m13081q0(AbstractC3627j.f14287b).mo7570n0(true).mo7576i0(true).mo7599Z(i, i2));
    }

    /* renamed from: l */
    private void m14053l() {
        if (!this.f13970g || this.f13971h) {
            return;
        }
        if (this.f13972i) {
            C3956j.m12964a(this.f13979p == null, "Pending target must be null when starting from the first frame");
            this.f13965b.mo13167g();
            this.f13972i = false;
        }
        C3479a c3479a = this.f13979p;
        if (c3479a != null) {
            this.f13979p = null;
            m14052m(c3479a);
            return;
        }
        this.f13971h = true;
        int mo13170d = this.f13965b.mo13170d();
        this.f13965b.mo13172b();
        int mo13166h = this.f13965b.mo13166h();
        this.f13976m = new C3479a(this.f13966c, mo13166h, SystemClock.uptimeMillis() + mo13170d);
        this.f13973j.mo7597a(C3912f.m13080r0(m14058g(mo13166h)).mo7576i0(this.f13965b.m14117m().m14071c())).mo7619E0(this.f13965b).m14009w0(this.f13976m);
    }

    /* renamed from: n */
    private void m14051n() {
        Bitmap bitmap = this.f13977n;
        if (bitmap != null) {
            this.f13969f.mo13458c(bitmap);
            this.f13977n = null;
        }
    }

    /* renamed from: p */
    private void m14049p() {
        if (this.f13970g) {
            return;
        }
        this.f13970g = true;
        this.f13975l = false;
        m14053l();
    }

    /* renamed from: q */
    private void m14048q() {
        this.f13970g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14064a() {
        this.f13967d.clear();
        m14051n();
        m14048q();
        C3479a c3479a = this.f13974k;
        if (c3479a != null) {
            this.f13968e.m14000o(c3479a);
            this.f13974k = null;
        }
        C3479a c3479a2 = this.f13976m;
        if (c3479a2 != null) {
            this.f13968e.m14000o(c3479a2);
            this.f13976m = null;
        }
        C3479a c3479a3 = this.f13979p;
        if (c3479a3 != null) {
            this.f13968e.m14000o(c3479a3);
            this.f13979p = null;
        }
        this.f13965b.clear();
        this.f13975l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ByteBuffer m14063b() {
        return this.f13965b.mo13168f().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap m14062c() {
        C3479a c3479a = this.f13974k;
        return c3479a != null ? c3479a.m14045f() : this.f13977n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m14061d() {
        C3479a c3479a = this.f13974k;
        if (c3479a != null) {
            return c3479a.f13985e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Bitmap m14060e() {
        return this.f13977n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m14059f() {
        return this.f13965b.mo13171c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m14057h() {
        return this.f13983t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m14055j() {
        return this.f13965b.mo13165i() + this.f13981r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m14054k() {
        return this.f13982s;
    }

    /* renamed from: m */
    void m14052m(C3479a c3479a) {
        AbstractC3482d abstractC3482d = this.f13980q;
        if (abstractC3482d != null) {
            abstractC3482d.m14042a();
        }
        this.f13971h = false;
        if (this.f13975l) {
            this.f13966c.obtainMessage(2, c3479a).sendToTarget();
        } else if (this.f13970g) {
            if (c3479a.m14045f() != null) {
                m14051n();
                C3479a c3479a2 = this.f13974k;
                this.f13974k = c3479a;
                for (int size = this.f13967d.size() - 1; size >= 0; size--) {
                    this.f13967d.get(size).mo14043a();
                }
                if (c3479a2 != null) {
                    this.f13966c.obtainMessage(2, c3479a2).sendToTarget();
                }
            }
            m14053l();
        } else if (this.f13972i) {
            this.f13966c.obtainMessage(2, c3479a).sendToTarget();
        } else {
            this.f13979p = c3479a;
        }
    }

    /* renamed from: o */
    void m14050o(AbstractC3546n<Bitmap> abstractC3546n, Bitmap bitmap) {
        this.f13978o = (AbstractC3546n) C3956j.m12961d(abstractC3546n);
        this.f13977n = (Bitmap) C3956j.m12961d(bitmap);
        this.f13973j = this.f13973j.mo7597a(new C3912f().mo7574j0(abstractC3546n));
        this.f13981r = C3957k.m12952h(bitmap);
        this.f13982s = bitmap.getWidth();
        this.f13983t = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m14047r(AbstractC3480b abstractC3480b) {
        if (!this.f13975l) {
            if (this.f13967d.contains(abstractC3480b)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean isEmpty = this.f13967d.isEmpty();
            this.f13967d.add(abstractC3480b);
            if (!isEmpty) {
                return;
            }
            m14049p();
            return;
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m14046s(AbstractC3480b abstractC3480b) {
        this.f13967d.remove(abstractC3480b);
        if (this.f13967d.isEmpty()) {
            m14048q();
        }
    }
}
