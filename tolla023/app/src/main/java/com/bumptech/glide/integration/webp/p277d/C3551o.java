package com.bumptech.glide.integration.webp.p277d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.C3563k;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.ComponentCallbacks2C3565l;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.p279o.AbstractC3700j;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p296r.p297j.AbstractC3992c;
import com.bumptech.glide.p296r.p298k.AbstractC4008d;
import com.bumptech.glide.p299s.C4014d;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.integration.webp.d.o */
/* loaded from: classes.dex */
public class C3551o {

    /* renamed from: a */
    public static final C3612i<C3547n> f14137a = C3612i.m14839f("com.bumptech.glide.integration.webp.decoder.WebpFrameLoader.CacheStrategy", C3547n.f14131b);

    /* renamed from: b */
    private final C3539i f14138b;

    /* renamed from: c */
    private final Handler f14139c;

    /* renamed from: d */
    private final List<AbstractC3553b> f14140d;

    /* renamed from: e */
    final ComponentCallbacks2C3565l f14141e;

    /* renamed from: f */
    private final AbstractC3632e f14142f;

    /* renamed from: g */
    private boolean f14143g;

    /* renamed from: h */
    private boolean f14144h;

    /* renamed from: i */
    private boolean f14145i;

    /* renamed from: j */
    private C3563k<Bitmap> f14146j;

    /* renamed from: k */
    private C3552a f14147k;

    /* renamed from: l */
    private boolean f14148l;

    /* renamed from: m */
    private C3552a f14149m;

    /* renamed from: n */
    private Bitmap f14150n;

    /* renamed from: o */
    private AbstractC3619n<Bitmap> f14151o;

    /* renamed from: p */
    private C3552a f14152p;

    /* renamed from: q */
    private AbstractC3555d f14153q;

    /* renamed from: r */
    private int f14154r;

    /* renamed from: s */
    private int f14155s;

    /* renamed from: t */
    private int f14156t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$a */
    /* loaded from: classes.dex */
    public static class C3552a extends AbstractC3992c<Bitmap> {

        /* renamed from: d */
        private final Handler f14157d;

        /* renamed from: e */
        final int f14158e;

        /* renamed from: f */
        private final long f14159f;

        /* renamed from: g */
        private Bitmap f14160g;

        C3552a(Handler handler, int i, long j) {
            this.f14157d = handler;
            this.f14158e = i;
            this.f14159f = j;
        }

        /* renamed from: f */
        Bitmap m14956f() {
            return this.f14160g;
        }

        @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
        /* renamed from: h */
        public void mo13944d(Bitmap bitmap, AbstractC4008d<? super Bitmap> abstractC4008d) {
            this.f14160g = bitmap;
            this.f14157d.sendMessageAtTime(this.f14157d.obtainMessage(1, this), this.f14159f);
        }

        @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
        /* renamed from: k */
        public void mo13938k(Drawable drawable) {
            this.f14160g = null;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.o$b */
    /* loaded from: classes.dex */
    public interface AbstractC3553b {
        /* renamed from: a */
        void mo14954a();
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.o$c */
    /* loaded from: classes.dex */
    private class C3554c implements Handler.Callback {
        C3554c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C3551o.this.m14963m((C3552a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                C3551o.this.f14141e.m14911o((C3552a) message.obj);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$d */
    /* loaded from: classes.dex */
    public interface AbstractC3555d {
        /* renamed from: a */
        void m14953a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.d.o$e */
    /* loaded from: classes.dex */
    public static class C3556e implements AbstractC3610g {

        /* renamed from: b */
        private final AbstractC3610g f14162b;

        /* renamed from: c */
        private final int f14163c;

        C3556e(AbstractC3610g abstractC3610g, int i) {
            this.f14162b = abstractC3610g;
            this.f14163c = i;
        }

        @Override // com.bumptech.glide.load.AbstractC3610g
        public boolean equals(Object obj) {
            if (obj instanceof C3556e) {
                C3556e c3556e = (C3556e) obj;
                return this.f14162b.equals(c3556e.f14162b) && this.f14163c == c3556e.f14163c;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.AbstractC3610g
        public int hashCode() {
            return (this.f14162b.hashCode() * 31) + this.f14163c;
        }

        @Override // com.bumptech.glide.load.AbstractC3610g
        public void updateDiskCacheKey(MessageDigest messageDigest) {
            messageDigest.update(ByteBuffer.allocate(12).putInt(this.f14163c).array());
            this.f14162b.updateDiskCacheKey(messageDigest);
        }
    }

    public C3551o(ComponentCallbacks2C3509c componentCallbacks2C3509c, C3539i c3539i, int i, int i2, AbstractC3619n<Bitmap> abstractC3619n, Bitmap bitmap) {
        this(componentCallbacks2C3509c.m15097g(), ComponentCallbacks2C3509c.m15083u(componentCallbacks2C3509c.m15095i()), c3539i, null, m14967i(ComponentCallbacks2C3509c.m15083u(componentCallbacks2C3509c.m15095i()), i, i2), abstractC3619n, bitmap);
    }

    C3551o(AbstractC3632e abstractC3632e, ComponentCallbacks2C3565l componentCallbacks2C3565l, C3539i c3539i, Handler handler, C3563k<Bitmap> c3563k, AbstractC3619n<Bitmap> abstractC3619n, Bitmap bitmap) {
        this.f14140d = new ArrayList();
        this.f14143g = false;
        this.f14144h = false;
        this.f14145i = false;
        this.f14141e = componentCallbacks2C3565l;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C3554c()) : handler;
        this.f14142f = abstractC3632e;
        this.f14139c = handler;
        this.f14146j = c3563k;
        this.f14138b = c3539i;
        m14961o(abstractC3619n, bitmap);
    }

    /* renamed from: g */
    private AbstractC3610g m14969g(int i) {
        return new C3556e(new C4014d(this.f14138b), i);
    }

    /* renamed from: i */
    private static C3563k<Bitmap> m14967i(ComponentCallbacks2C3565l componentCallbacks2C3565l, int i, int i2) {
        return componentCallbacks2C3565l.mo8364h().mo8413a(C3985f.m13992s0(AbstractC3700j.f14460b).mo8381p0(true).mo8388k0(true).mo8411b0(i, i2));
    }

    /* renamed from: l */
    private void m14964l() {
        if (!this.f14143g || this.f14144h) {
            return;
        }
        if (this.f14145i) {
            C4029j.m13875a(this.f14152p == null, "Pending target must be null when starting from the first frame");
            this.f14138b.mo14078g();
            this.f14145i = false;
        }
        C3552a c3552a = this.f14152p;
        if (c3552a != null) {
            this.f14152p = null;
            m14963m(c3552a);
            return;
        }
        this.f14144h = true;
        int mo14081d = this.f14138b.mo14081d();
        this.f14138b.mo14083b();
        int mo14077h = this.f14138b.mo14077h();
        this.f14149m = new C3552a(this.f14139c, mo14077h, SystemClock.uptimeMillis() + mo14081d);
        this.f14146j.mo8413a(C3985f.m13991t0(m14969g(mo14077h)).mo8388k0(this.f14138b.m15028m().m14982c())).mo8432G0(this.f14138b).m14918y0(this.f14149m);
    }

    /* renamed from: n */
    private void m14962n() {
        Bitmap bitmap = this.f14150n;
        if (bitmap != null) {
            this.f14142f.mo14369c(bitmap);
            this.f14150n = null;
        }
    }

    /* renamed from: p */
    private void m14960p() {
        if (this.f14143g) {
            return;
        }
        this.f14143g = true;
        this.f14148l = false;
        m14964l();
    }

    /* renamed from: q */
    private void m14959q() {
        this.f14143g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14975a() {
        this.f14140d.clear();
        m14962n();
        m14959q();
        C3552a c3552a = this.f14147k;
        if (c3552a != null) {
            this.f14141e.m14911o(c3552a);
            this.f14147k = null;
        }
        C3552a c3552a2 = this.f14149m;
        if (c3552a2 != null) {
            this.f14141e.m14911o(c3552a2);
            this.f14149m = null;
        }
        C3552a c3552a3 = this.f14152p;
        if (c3552a3 != null) {
            this.f14141e.m14911o(c3552a3);
            this.f14152p = null;
        }
        this.f14138b.clear();
        this.f14148l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ByteBuffer m14974b() {
        return this.f14138b.mo14079f().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap m14973c() {
        C3552a c3552a = this.f14147k;
        return c3552a != null ? c3552a.m14956f() : this.f14150n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m14972d() {
        C3552a c3552a = this.f14147k;
        if (c3552a != null) {
            return c3552a.f14158e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Bitmap m14971e() {
        return this.f14150n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m14970f() {
        return this.f14138b.mo14082c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m14968h() {
        return this.f14156t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m14966j() {
        return this.f14138b.mo14076i() + this.f14154r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m14965k() {
        return this.f14155s;
    }

    /* renamed from: m */
    void m14963m(C3552a c3552a) {
        AbstractC3555d abstractC3555d = this.f14153q;
        if (abstractC3555d != null) {
            abstractC3555d.m14953a();
        }
        this.f14144h = false;
        if (this.f14148l) {
            this.f14139c.obtainMessage(2, c3552a).sendToTarget();
        } else if (this.f14143g) {
            if (c3552a.m14956f() != null) {
                m14962n();
                C3552a c3552a2 = this.f14147k;
                this.f14147k = c3552a;
                for (int size = this.f14140d.size() - 1; size >= 0; size--) {
                    this.f14140d.get(size).mo14954a();
                }
                if (c3552a2 != null) {
                    this.f14139c.obtainMessage(2, c3552a2).sendToTarget();
                }
            }
            m14964l();
        } else if (this.f14145i) {
            this.f14139c.obtainMessage(2, c3552a).sendToTarget();
        } else {
            this.f14152p = c3552a;
        }
    }

    /* renamed from: o */
    void m14961o(AbstractC3619n<Bitmap> abstractC3619n, Bitmap bitmap) {
        this.f14151o = (AbstractC3619n) C4029j.m13872d(abstractC3619n);
        this.f14150n = (Bitmap) C4029j.m13872d(bitmap);
        this.f14146j = this.f14146j.mo8413a(new C3985f().mo8386l0(abstractC3619n));
        this.f14154r = C4030k.m13863h(bitmap);
        this.f14155s = bitmap.getWidth();
        this.f14156t = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m14958r(AbstractC3553b abstractC3553b) {
        if (!this.f14148l) {
            if (this.f14140d.contains(abstractC3553b)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean isEmpty = this.f14140d.isEmpty();
            this.f14140d.add(abstractC3553b);
            if (!isEmpty) {
                return;
            }
            m14960p();
            return;
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m14957s(AbstractC3553b abstractC3553b) {
        this.f14140d.remove(abstractC3553b);
        if (this.f14140d.isEmpty()) {
            m14959q();
        }
    }
}
