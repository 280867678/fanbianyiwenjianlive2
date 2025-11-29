package com.bumptech.glide.integration.webp.p273d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.C3472k;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.ComponentCallbacks2C3474l;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.p275o.AbstractC3609j;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p292r.p293j.AbstractC3901c;
import com.bumptech.glide.p292r.p294k.AbstractC3917d;
import com.bumptech.glide.p295s.C3923d;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.integration.webp.d.o */
/* loaded from: classes.dex */
public class C3460o {

    /* renamed from: a */
    public static final C3521i<C3456n> f13958a = C3521i.m16026f("com.bumptech.glide.integration.webp.decoder.WebpFrameLoader.CacheStrategy", C3456n.f13952b);

    /* renamed from: b */
    private final C3448i f13959b;

    /* renamed from: c */
    private final Handler f13960c;

    /* renamed from: d */
    private final List<AbstractC3462b> f13961d;

    /* renamed from: e */
    final ComponentCallbacks2C3474l f13962e;

    /* renamed from: f */
    private final AbstractC3541e f13963f;

    /* renamed from: g */
    private boolean f13964g;

    /* renamed from: h */
    private boolean f13965h;

    /* renamed from: i */
    private boolean f13966i;

    /* renamed from: j */
    private C3472k<Bitmap> f13967j;

    /* renamed from: k */
    private C3461a f13968k;

    /* renamed from: l */
    private boolean f13969l;

    /* renamed from: m */
    private C3461a f13970m;

    /* renamed from: n */
    private Bitmap f13971n;

    /* renamed from: o */
    private AbstractC3528n<Bitmap> f13972o;

    /* renamed from: p */
    private C3461a f13973p;

    /* renamed from: q */
    private AbstractC3464d f13974q;

    /* renamed from: r */
    private int f13975r;

    /* renamed from: s */
    private int f13976s;

    /* renamed from: t */
    private int f13977t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$a */
    /* loaded from: classes.dex */
    public static class C3461a extends AbstractC3901c<Bitmap> {

        /* renamed from: d */
        private final Handler f13978d;

        /* renamed from: e */
        final int f13979e;

        /* renamed from: f */
        private final long f13980f;

        /* renamed from: g */
        private Bitmap f13981g;

        C3461a(Handler handler, int i, long j) {
            this.f13978d = handler;
            this.f13979e = i;
            this.f13980f = j;
        }

        /* renamed from: f */
        Bitmap mo12862f() {
            return this.f13981g;
        }

        @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
        /* renamed from: h */
        public void mo12861d(Bitmap bitmap, AbstractC3917d<? super Bitmap> abstractC3917d) {
            this.f13981g = bitmap;
            this.f13978d.sendMessageAtTime(this.f13978d.obtainMessage(1, this), this.f13980f);
        }

        @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
        /* renamed from: k */
        public void mo12864k(Drawable drawable) {
            this.f13981g = null;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.o$b */
    /* loaded from: classes.dex */
    public interface AbstractC3462b {
        /* renamed from: a */
        void mo12815a();
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.o$c */
    /* loaded from: classes.dex */
    private class C3463c implements Handler.Callback {
        C3463c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C3460o.this.mo12857m((C3461a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                C3460o.this.f13962e.mo12919o((C3461a) message.obj);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$d */
    /* loaded from: classes.dex */
    public interface AbstractC3464d {
        /* renamed from: a */
        void mo12866a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$e */
    /* loaded from: classes.dex */
    public static class C3465e implements AbstractC3519g {

        /* renamed from: b */
        private final AbstractC3519g f13983b;

        /* renamed from: c */
        private final int f13984c;

        C3465e(AbstractC3519g abstractC3519g, int i) {
            this.f13983b = abstractC3519g;
            this.f13984c = i;
        }

        @Override // com.bumptech.glide.load.AbstractC3519g
        public boolean equals(Object obj) {
            if (obj instanceof C3465e) {
                C3465e c3465e = (C3465e) obj;
                return this.f13983b.equals(c3465e.f13983b) && this.f13984c == c3465e.f13984c;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.AbstractC3519g
        public int hashCode() {
            return (this.f13983b.hashCode() * 31) + this.f13984c;
        }

        @Override // com.bumptech.glide.load.AbstractC3519g
        public void updateDiskCacheKey(MessageDigest messageDigest) {
            messageDigest.update(ByteBuffer.allocate(12).putInt(this.f13984c).array());
            this.f13983b.updateDiskCacheKey(messageDigest);
        }
    }

    public C3460o(ComponentCallbacks2C3418c componentCallbacks2C3418c, C3448i c3448i, int i, int i2, AbstractC3528n<Bitmap> abstractC3528n, Bitmap bitmap) {
        this(componentCallbacks2C3418c.mo12715g(), ComponentCallbacks2C3418c.m15647u(componentCallbacks2C3418c.mo12717i()), c3448i, null, m15807i(ComponentCallbacks2C3418c.m15647u(componentCallbacks2C3418c.mo12717i()), i, i2), abstractC3528n, bitmap);
    }

    C3460o(AbstractC3541e abstractC3541e, ComponentCallbacks2C3474l componentCallbacks2C3474l, C3448i c3448i, Handler handler, C3472k<Bitmap> c3472k, AbstractC3528n<Bitmap> abstractC3528n, Bitmap bitmap) {
        this.f13961d = new ArrayList();
        this.f13964g = false;
        this.f13965h = false;
        this.f13966i = false;
        this.f13962e = componentCallbacks2C3474l;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C3463c()) : handler;
        this.f13963f = abstractC3541e;
        this.f13960c = handler;
        this.f13967j = c3472k;
        this.f13959b = c3448i;
        mo12858o(abstractC3528n, bitmap);
    }

    /* renamed from: g */
    private AbstractC3519g m15806g(int i) {
        return new C3465e(new C3923d(this.f13959b), i);
    }

    /* renamed from: i */
    private static C3472k<Bitmap> m15807i(ComponentCallbacks2C3474l componentCallbacks2C3474l, int i, int i2) {
        return componentCallbacks2C3474l.mo12916h().mo12899a(C3894f.m17278q0(AbstractC3609j.f14281b).mo13641n0(true).mo13632i0(true).mo13616Z(i, i2));
    }

    /* renamed from: l */
    private void m15808l() {
        if (!this.f13964g || this.f13965h) {
            return;
        }
        if (this.f13966i) {
            C3938j.m17436a(this.f13973p == null, "Pending target must be null when starting from the first frame");
            this.f13959b.mo12801g();
            this.f13966i = false;
        }
        C3461a c3461a = this.f13973p;
        if (c3461a != null) {
            this.f13973p = null;
            mo12857m(c3461a);
            return;
        }
        this.f13965h = true;
        int mo12798d = this.f13959b.mo12798d();
        this.f13959b.mo12795b();
        int mo12802h = this.f13959b.mo12802h();
        this.f13970m = new C3461a(this.f13960c, mo12802h, SystemClock.uptimeMillis() + mo12798d);
        this.f13967j.mo12899a(C3894f.m17279r0(m15806g(mo12802h)).mo13632i0(this.f13959b.mo12804m().mo12843c())).mo12894E0(this.f13959b).mo12905w0(this.f13970m);
    }

    /* renamed from: n */
    private void m15809n() {
        Bitmap bitmap = this.f13971n;
        if (bitmap != null) {
            this.f13963f.mo13046c(bitmap);
            this.f13971n = null;
        }
    }

    /* renamed from: p */
    private void m15810p() {
        if (this.f13964g) {
            return;
        }
        this.f13964g = true;
        this.f13969l = false;
        m15808l();
    }

    /* renamed from: q */
    private void m15811q() {
        this.f13964g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo12848a() {
        this.f13961d.clear();
        m15809n();
        m15811q();
        C3461a c3461a = this.f13968k;
        if (c3461a != null) {
            this.f13962e.mo12919o(c3461a);
            this.f13968k = null;
        }
        C3461a c3461a2 = this.f13970m;
        if (c3461a2 != null) {
            this.f13962e.mo12919o(c3461a2);
            this.f13970m = null;
        }
        C3461a c3461a3 = this.f13973p;
        if (c3461a3 != null) {
            this.f13962e.mo12919o(c3461a3);
            this.f13973p = null;
        }
        this.f13959b.clear();
        this.f13969l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ByteBuffer mo12849b() {
        return this.f13959b.mo12800f().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap mo12850c() {
        C3461a c3461a = this.f13968k;
        return c3461a != null ? c3461a.mo12862f() : this.f13971n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo12851d() {
        C3461a c3461a = this.f13968k;
        if (c3461a != null) {
            return c3461a.f13979e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Bitmap mo12852e() {
        return this.f13971n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo12853f() {
        return this.f13959b.mo12796c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int mo12854h() {
        return this.f13977t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int mo12855j() {
        return this.f13959b.mo12803i() + this.f13975r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int mo12856k() {
        return this.f13976s;
    }

    /* renamed from: m */
    void mo12857m(C3461a c3461a) {
        AbstractC3464d abstractC3464d = this.f13974q;
        if (abstractC3464d != null) {
            abstractC3464d.mo12866a();
        }
        this.f13965h = false;
        if (this.f13969l) {
            this.f13960c.obtainMessage(2, c3461a).sendToTarget();
        } else if (this.f13964g) {
            if (c3461a.mo12862f() != null) {
                m15809n();
                C3461a c3461a2 = this.f13968k;
                this.f13968k = c3461a;
                for (int size = this.f13961d.size() - 1; size >= 0; size--) {
                    this.f13961d.get(size).mo12815a();
                }
                if (c3461a2 != null) {
                    this.f13960c.obtainMessage(2, c3461a2).sendToTarget();
                }
            }
            m15808l();
        } else if (this.f13966i) {
            this.f13960c.obtainMessage(2, c3461a).sendToTarget();
        } else {
            this.f13973p = c3461a;
        }
    }

    /* renamed from: o */
    void mo12858o(AbstractC3528n<Bitmap> abstractC3528n, Bitmap bitmap) {
        this.f13972o = (AbstractC3528n) C3938j.m17439d(abstractC3528n);
        this.f13971n = (Bitmap) C3938j.m17439d(bitmap);
        this.f13967j = this.f13967j.mo12899a(new C3894f().mo13634j0(abstractC3528n));
        this.f13975r = C3939k.m17448h(bitmap);
        this.f13976s = bitmap.getWidth();
        this.f13977t = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void mo12859r(AbstractC3462b abstractC3462b) {
        if (!this.f13969l) {
            if (this.f13961d.contains(abstractC3462b)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean isEmpty = this.f13961d.isEmpty();
            this.f13961d.add(abstractC3462b);
            if (!isEmpty) {
                return;
            }
            m15810p();
            return;
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void mo12860s(AbstractC3462b abstractC3462b) {
        this.f13961d.remove(abstractC3462b);
        if (this.f13961d.isEmpty()) {
            m15811q();
        }
    }
}
