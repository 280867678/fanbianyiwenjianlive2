package com.bumptech.glide.load.p281q.p286h;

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
import com.bumptech.glide.load.p275o.AbstractC3609j;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.p289o.AbstractC3869a;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p292r.p293j.AbstractC3901c;
import com.bumptech.glide.p292r.p294k.AbstractC3917d;
import com.bumptech.glide.p295s.C3923d;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.q.h.g */
/* loaded from: classes.dex */
public class C3818g {

    /* renamed from: a */
    private final AbstractC3869a f14656a;

    /* renamed from: b */
    private final Handler f14657b;

    /* renamed from: c */
    private final List<AbstractC3820b> f14658c;

    /* renamed from: d */
    final ComponentCallbacks2C3474l f14659d;

    /* renamed from: e */
    private final AbstractC3541e f14660e;

    /* renamed from: f */
    private boolean f14661f;

    /* renamed from: g */
    private boolean f14662g;

    /* renamed from: h */
    private boolean f14663h;

    /* renamed from: i */
    private C3472k<Bitmap> f14664i;

    /* renamed from: j */
    private C3819a f14665j;

    /* renamed from: k */
    private boolean f14666k;

    /* renamed from: l */
    private C3819a f14667l;

    /* renamed from: m */
    private Bitmap f14668m;

    /* renamed from: n */
    private AbstractC3528n<Bitmap> f14669n;

    /* renamed from: o */
    private C3819a f14670o;

    /* renamed from: p */
    private AbstractC3822d f14671p;

    /* renamed from: q */
    private int f14672q;

    /* renamed from: r */
    private int f14673r;

    /* renamed from: s */
    private int f14674s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.g$a */
    /* loaded from: classes.dex */
    public static class C3819a extends AbstractC3901c<Bitmap> {

        /* renamed from: d */
        private final Handler f14675d;

        /* renamed from: e */
        final int f14676e;

        /* renamed from: f */
        private final long f14677f;

        /* renamed from: g */
        private Bitmap f14678g;

        C3819a(Handler handler, int i, long j) {
            this.f14675d = handler;
            this.f14676e = i;
            this.f14677f = j;
        }

        /* renamed from: f */
        Bitmap mo13478f() {
            return this.f14678g;
        }

        @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
        /* renamed from: h */
        public void mo12861d(Bitmap bitmap, AbstractC3917d<? super Bitmap> abstractC3917d) {
            this.f14678g = bitmap;
            this.f14675d.sendMessageAtTime(this.f14675d.obtainMessage(1, this), this.f14677f);
        }

        @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
        /* renamed from: k */
        public void mo12864k(Drawable drawable) {
            this.f14678g = null;
        }
    }

    /* renamed from: com.bumptech.glide.load.q.h.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC3820b {
        /* renamed from: a */
        void mo13441a();
    }

    /* renamed from: com.bumptech.glide.load.q.h.g$c */
    /* loaded from: classes.dex */
    private class C3821c implements Handler.Callback {
        C3821c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C3818g.this.mo13474m((C3819a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                C3818g.this.f14659d.mo12919o((C3819a) message.obj);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC3822d {
        /* renamed from: a */
        void mo13481a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3818g(ComponentCallbacks2C3418c componentCallbacks2C3418c, AbstractC3869a abstractC3869a, int i, int i2, AbstractC3528n<Bitmap> abstractC3528n, Bitmap bitmap) {
        this(componentCallbacks2C3418c.mo12715g(), ComponentCallbacks2C3418c.m15647u(componentCallbacks2C3418c.mo12717i()), abstractC3869a, null, m16907i(ComponentCallbacks2C3418c.m15647u(componentCallbacks2C3418c.mo12717i()), i, i2), abstractC3528n, bitmap);
    }

    C3818g(AbstractC3541e abstractC3541e, ComponentCallbacks2C3474l componentCallbacks2C3474l, AbstractC3869a abstractC3869a, Handler handler, C3472k<Bitmap> c3472k, AbstractC3528n<Bitmap> abstractC3528n, Bitmap bitmap) {
        this.f14658c = new ArrayList();
        this.f14659d = componentCallbacks2C3474l;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C3821c()) : handler;
        this.f14660e = abstractC3541e;
        this.f14657b = handler;
        this.f14664i = c3472k;
        this.f14656a = abstractC3869a;
        mo13475o(abstractC3528n, bitmap);
    }

    /* renamed from: g */
    private static AbstractC3519g m16906g() {
        return new C3923d(Double.valueOf(Math.random()));
    }

    /* renamed from: i */
    private static C3472k<Bitmap> m16907i(ComponentCallbacks2C3474l componentCallbacks2C3474l, int i, int i2) {
        return componentCallbacks2C3474l.mo12916h().mo12899a(C3894f.m17278q0(AbstractC3609j.f14281b).mo13641n0(true).mo13632i0(true).mo13616Z(i, i2));
    }

    /* renamed from: l */
    private void m16908l() {
        if (!this.f14661f || this.f14662g) {
            return;
        }
        if (this.f14663h) {
            C3938j.m17436a(this.f14670o == null, "Pending target must be null when starting from the first frame");
            this.f14656a.mo12801g();
            this.f14663h = false;
        }
        C3819a c3819a = this.f14670o;
        if (c3819a != null) {
            this.f14670o = null;
            mo13474m(c3819a);
            return;
        }
        this.f14662g = true;
        long uptimeMillis = SystemClock.uptimeMillis() + this.f14656a.mo12798d();
        this.f14656a.mo12795b();
        this.f14667l = new C3819a(this.f14657b, this.f14656a.mo12802h(), uptimeMillis);
        this.f14664i.mo12899a(C3894f.m17279r0(m16906g())).mo12894E0(this.f14656a).mo12905w0(this.f14667l);
    }

    /* renamed from: n */
    private void m16909n() {
        Bitmap bitmap = this.f14668m;
        if (bitmap != null) {
            this.f14660e.mo13046c(bitmap);
            this.f14668m = null;
        }
    }

    /* renamed from: p */
    private void m16910p() {
        if (this.f14661f) {
            return;
        }
        this.f14661f = true;
        this.f14666k = false;
        m16908l();
    }

    /* renamed from: q */
    private void m16911q() {
        this.f14661f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo13465a() {
        this.f14658c.clear();
        m16909n();
        m16911q();
        C3819a c3819a = this.f14665j;
        if (c3819a != null) {
            this.f14659d.mo12919o(c3819a);
            this.f14665j = null;
        }
        C3819a c3819a2 = this.f14667l;
        if (c3819a2 != null) {
            this.f14659d.mo12919o(c3819a2);
            this.f14667l = null;
        }
        C3819a c3819a3 = this.f14670o;
        if (c3819a3 != null) {
            this.f14659d.mo12919o(c3819a3);
            this.f14670o = null;
        }
        this.f14656a.clear();
        this.f14666k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ByteBuffer mo13466b() {
        return this.f14656a.mo12800f().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap mo13467c() {
        C3819a c3819a = this.f14665j;
        return c3819a != null ? c3819a.mo13478f() : this.f14668m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo13468d() {
        C3819a c3819a = this.f14665j;
        if (c3819a != null) {
            return c3819a.f14676e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Bitmap mo13469e() {
        return this.f14668m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo13470f() {
        return this.f14656a.mo12796c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int mo13471h() {
        return this.f14674s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int mo13472j() {
        return this.f14656a.mo12803i() + this.f14672q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int mo13473k() {
        return this.f14673r;
    }

    /* renamed from: m */
    void mo13474m(C3819a c3819a) {
        AbstractC3822d abstractC3822d = this.f14671p;
        if (abstractC3822d != null) {
            abstractC3822d.mo13481a();
        }
        this.f14662g = false;
        if (this.f14666k) {
            this.f14657b.obtainMessage(2, c3819a).sendToTarget();
        } else if (this.f14661f) {
            if (c3819a.mo13478f() != null) {
                m16909n();
                C3819a c3819a2 = this.f14665j;
                this.f14665j = c3819a;
                for (int size = this.f14658c.size() - 1; size >= 0; size--) {
                    this.f14658c.get(size).mo13441a();
                }
                if (c3819a2 != null) {
                    this.f14657b.obtainMessage(2, c3819a2).sendToTarget();
                }
            }
            m16908l();
        } else if (this.f14663h) {
            this.f14657b.obtainMessage(2, c3819a).sendToTarget();
        } else {
            this.f14670o = c3819a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo13475o(AbstractC3528n<Bitmap> abstractC3528n, Bitmap bitmap) {
        this.f14669n = (AbstractC3528n) C3938j.m17439d(abstractC3528n);
        this.f14668m = (Bitmap) C3938j.m17439d(bitmap);
        this.f14664i = this.f14664i.mo12899a(new C3894f().mo13634j0(abstractC3528n));
        this.f14672q = C3939k.m17448h(bitmap);
        this.f14673r = bitmap.getWidth();
        this.f14674s = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void mo13476r(AbstractC3820b abstractC3820b) {
        if (!this.f14666k) {
            if (this.f14658c.contains(abstractC3820b)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean isEmpty = this.f14658c.isEmpty();
            this.f14658c.add(abstractC3820b);
            if (!isEmpty) {
                return;
            }
            m16910p();
            return;
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void mo13477s(AbstractC3820b abstractC3820b) {
        this.f14658c.remove(abstractC3820b);
        if (this.f14658c.isEmpty()) {
            m16911q();
        }
    }
}
