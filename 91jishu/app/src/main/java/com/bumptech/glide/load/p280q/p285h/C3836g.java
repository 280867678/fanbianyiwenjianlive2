package com.bumptech.glide.load.p280q.p285h;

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
import com.bumptech.glide.load.p274o.AbstractC3627j;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.p288o.AbstractC3887a;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p291r.p292j.AbstractC3919c;
import com.bumptech.glide.p291r.p293k.AbstractC3935d;
import com.bumptech.glide.p294s.C3941d;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.q.h.g */
/* loaded from: classes.dex */
public class C3836g {

    /* renamed from: a */
    private final AbstractC3887a f14662a;

    /* renamed from: b */
    private final Handler f14663b;

    /* renamed from: c */
    private final List<AbstractC3838b> f14664c;

    /* renamed from: d */
    final ComponentCallbacks2C3492l f14665d;

    /* renamed from: e */
    private final AbstractC3559e f14666e;

    /* renamed from: f */
    private boolean f14667f;

    /* renamed from: g */
    private boolean f14668g;

    /* renamed from: h */
    private boolean f14669h;

    /* renamed from: i */
    private C3490k<Bitmap> f14670i;

    /* renamed from: j */
    private C3837a f14671j;

    /* renamed from: k */
    private boolean f14672k;

    /* renamed from: l */
    private C3837a f14673l;

    /* renamed from: m */
    private Bitmap f14674m;

    /* renamed from: n */
    private AbstractC3546n<Bitmap> f14675n;

    /* renamed from: o */
    private C3837a f14676o;

    /* renamed from: p */
    private AbstractC3840d f14677p;

    /* renamed from: q */
    private int f14678q;

    /* renamed from: r */
    private int f14679r;

    /* renamed from: s */
    private int f14680s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.g$a */
    /* loaded from: classes.dex */
    public static class C3837a extends AbstractC3919c<Bitmap> {

        /* renamed from: d */
        private final Handler f14681d;

        /* renamed from: e */
        final int f14682e;

        /* renamed from: f */
        private final long f14683f;

        /* renamed from: g */
        private Bitmap f14684g;

        C3837a(Handler handler, int i, long j) {
            this.f14681d = handler;
            this.f14682e = i;
            this.f14683f = j;
        }

        /* renamed from: f */
        Bitmap m13349f() {
            return this.f14684g;
        }

        @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
        /* renamed from: h */
        public void mo13033d(Bitmap bitmap, AbstractC3935d<? super Bitmap> abstractC3935d) {
            this.f14684g = bitmap;
            this.f14681d.sendMessageAtTime(this.f14681d.obtainMessage(1, this), this.f14683f);
        }

        @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
        /* renamed from: k */
        public void mo13027k(Drawable drawable) {
            this.f14684g = null;
        }
    }

    /* renamed from: com.bumptech.glide.load.q.h.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC3838b {
        /* renamed from: a */
        void mo13347a();
    }

    /* renamed from: com.bumptech.glide.load.q.h.g$c */
    /* loaded from: classes.dex */
    private class C3839c implements Handler.Callback {
        C3839c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C3836g.this.m13356m((C3837a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                C3836g.this.f14665d.m14000o((C3837a) message.obj);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC3840d {
        /* renamed from: a */
        void m13346a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3836g(ComponentCallbacks2C3436c componentCallbacks2C3436c, AbstractC3887a abstractC3887a, int i, int i2, AbstractC3546n<Bitmap> abstractC3546n, Bitmap bitmap) {
        this(componentCallbacks2C3436c.m14186g(), ComponentCallbacks2C3436c.m14172u(componentCallbacks2C3436c.m14184i()), abstractC3887a, null, m13360i(ComponentCallbacks2C3436c.m14172u(componentCallbacks2C3436c.m14184i()), i, i2), abstractC3546n, bitmap);
    }

    C3836g(AbstractC3559e abstractC3559e, ComponentCallbacks2C3492l componentCallbacks2C3492l, AbstractC3887a abstractC3887a, Handler handler, C3490k<Bitmap> c3490k, AbstractC3546n<Bitmap> abstractC3546n, Bitmap bitmap) {
        this.f14664c = new ArrayList();
        this.f14665d = componentCallbacks2C3492l;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C3839c()) : handler;
        this.f14666e = abstractC3559e;
        this.f14663b = handler;
        this.f14670i = c3490k;
        this.f14662a = abstractC3887a;
        m13354o(abstractC3546n, bitmap);
    }

    /* renamed from: g */
    private static AbstractC3537g m13362g() {
        return new C3941d(Double.valueOf(Math.random()));
    }

    /* renamed from: i */
    private static C3490k<Bitmap> m13360i(ComponentCallbacks2C3492l componentCallbacks2C3492l, int i, int i2) {
        return componentCallbacks2C3492l.mo7555h().mo7597a(C3912f.m13081q0(AbstractC3627j.f14287b).mo7570n0(true).mo7576i0(true).mo7599Z(i, i2));
    }

    /* renamed from: l */
    private void m13357l() {
        if (!this.f14667f || this.f14668g) {
            return;
        }
        if (this.f14669h) {
            C3956j.m12964a(this.f14676o == null, "Pending target must be null when starting from the first frame");
            this.f14662a.mo13167g();
            this.f14669h = false;
        }
        C3837a c3837a = this.f14676o;
        if (c3837a != null) {
            this.f14676o = null;
            m13356m(c3837a);
            return;
        }
        this.f14668g = true;
        long uptimeMillis = SystemClock.uptimeMillis() + this.f14662a.mo13170d();
        this.f14662a.mo13172b();
        this.f14673l = new C3837a(this.f14663b, this.f14662a.mo13166h(), uptimeMillis);
        this.f14670i.mo7597a(C3912f.m13080r0(m13362g())).mo7619E0(this.f14662a).m14009w0(this.f14673l);
    }

    /* renamed from: n */
    private void m13355n() {
        Bitmap bitmap = this.f14674m;
        if (bitmap != null) {
            this.f14666e.mo13458c(bitmap);
            this.f14674m = null;
        }
    }

    /* renamed from: p */
    private void m13353p() {
        if (this.f14667f) {
            return;
        }
        this.f14667f = true;
        this.f14672k = false;
        m13357l();
    }

    /* renamed from: q */
    private void m13352q() {
        this.f14667f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13368a() {
        this.f14664c.clear();
        m13355n();
        m13352q();
        C3837a c3837a = this.f14671j;
        if (c3837a != null) {
            this.f14665d.m14000o(c3837a);
            this.f14671j = null;
        }
        C3837a c3837a2 = this.f14673l;
        if (c3837a2 != null) {
            this.f14665d.m14000o(c3837a2);
            this.f14673l = null;
        }
        C3837a c3837a3 = this.f14676o;
        if (c3837a3 != null) {
            this.f14665d.m14000o(c3837a3);
            this.f14676o = null;
        }
        this.f14662a.clear();
        this.f14672k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ByteBuffer m13367b() {
        return this.f14662a.mo13168f().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap m13366c() {
        C3837a c3837a = this.f14671j;
        return c3837a != null ? c3837a.m13349f() : this.f14674m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m13365d() {
        C3837a c3837a = this.f14671j;
        if (c3837a != null) {
            return c3837a.f14682e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Bitmap m13364e() {
        return this.f14674m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m13363f() {
        return this.f14662a.mo13171c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m13361h() {
        return this.f14680s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m13359j() {
        return this.f14662a.mo13165i() + this.f14678q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m13358k() {
        return this.f14679r;
    }

    /* renamed from: m */
    void m13356m(C3837a c3837a) {
        AbstractC3840d abstractC3840d = this.f14677p;
        if (abstractC3840d != null) {
            abstractC3840d.m13346a();
        }
        this.f14668g = false;
        if (this.f14672k) {
            this.f14663b.obtainMessage(2, c3837a).sendToTarget();
        } else if (this.f14667f) {
            if (c3837a.m13349f() != null) {
                m13355n();
                C3837a c3837a2 = this.f14671j;
                this.f14671j = c3837a;
                for (int size = this.f14664c.size() - 1; size >= 0; size--) {
                    this.f14664c.get(size).mo13347a();
                }
                if (c3837a2 != null) {
                    this.f14663b.obtainMessage(2, c3837a2).sendToTarget();
                }
            }
            m13357l();
        } else if (this.f14669h) {
            this.f14663b.obtainMessage(2, c3837a).sendToTarget();
        } else {
            this.f14676o = c3837a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m13354o(AbstractC3546n<Bitmap> abstractC3546n, Bitmap bitmap) {
        this.f14675n = (AbstractC3546n) C3956j.m12961d(abstractC3546n);
        this.f14674m = (Bitmap) C3956j.m12961d(bitmap);
        this.f14670i = this.f14670i.mo7597a(new C3912f().mo7574j0(abstractC3546n));
        this.f14678q = C3957k.m12952h(bitmap);
        this.f14679r = bitmap.getWidth();
        this.f14680s = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m13351r(AbstractC3838b abstractC3838b) {
        if (!this.f14672k) {
            if (this.f14664c.contains(abstractC3838b)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean isEmpty = this.f14664c.isEmpty();
            this.f14664c.add(abstractC3838b);
            if (!isEmpty) {
                return;
            }
            m13353p();
            return;
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m13350s(AbstractC3838b abstractC3838b) {
        this.f14664c.remove(abstractC3838b);
        if (this.f14664c.isEmpty()) {
            m13352q();
        }
    }
}
