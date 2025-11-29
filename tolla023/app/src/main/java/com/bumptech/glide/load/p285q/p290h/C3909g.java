package com.bumptech.glide.load.p285q.p290h;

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
import com.bumptech.glide.load.p279o.AbstractC3700j;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.p293o.AbstractC3960a;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p296r.p297j.AbstractC3992c;
import com.bumptech.glide.p296r.p298k.AbstractC4008d;
import com.bumptech.glide.p299s.C4014d;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.q.h.g */
/* loaded from: classes.dex */
public class C3909g {

    /* renamed from: a */
    private final AbstractC3960a f14835a;

    /* renamed from: b */
    private final Handler f14836b;

    /* renamed from: c */
    private final List<AbstractC3911b> f14837c;

    /* renamed from: d */
    final ComponentCallbacks2C3565l f14838d;

    /* renamed from: e */
    private final AbstractC3632e f14839e;

    /* renamed from: f */
    private boolean f14840f;

    /* renamed from: g */
    private boolean f14841g;

    /* renamed from: h */
    private boolean f14842h;

    /* renamed from: i */
    private C3563k<Bitmap> f14843i;

    /* renamed from: j */
    private C3910a f14844j;

    /* renamed from: k */
    private boolean f14845k;

    /* renamed from: l */
    private C3910a f14846l;

    /* renamed from: m */
    private Bitmap f14847m;

    /* renamed from: n */
    private AbstractC3619n<Bitmap> f14848n;

    /* renamed from: o */
    private C3910a f14849o;

    /* renamed from: p */
    private AbstractC3913d f14850p;

    /* renamed from: q */
    private int f14851q;

    /* renamed from: r */
    private int f14852r;

    /* renamed from: s */
    private int f14853s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.g$a */
    /* loaded from: classes.dex */
    public static class C3910a extends AbstractC3992c<Bitmap> {

        /* renamed from: d */
        private final Handler f14854d;

        /* renamed from: e */
        final int f14855e;

        /* renamed from: f */
        private final long f14856f;

        /* renamed from: g */
        private Bitmap f14857g;

        C3910a(Handler handler, int i, long j) {
            this.f14854d = handler;
            this.f14855e = i;
            this.f14856f = j;
        }

        /* renamed from: f */
        Bitmap m14260f() {
            return this.f14857g;
        }

        @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
        /* renamed from: h */
        public void mo13944d(Bitmap bitmap, AbstractC4008d<? super Bitmap> abstractC4008d) {
            this.f14857g = bitmap;
            this.f14854d.sendMessageAtTime(this.f14854d.obtainMessage(1, this), this.f14856f);
        }

        @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
        /* renamed from: k */
        public void mo13938k(Drawable drawable) {
            this.f14857g = null;
        }
    }

    /* renamed from: com.bumptech.glide.load.q.h.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC3911b {
        /* renamed from: a */
        void mo14258a();
    }

    /* renamed from: com.bumptech.glide.load.q.h.g$c */
    /* loaded from: classes.dex */
    private class C3912c implements Handler.Callback {
        C3912c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C3909g.this.m14267m((C3910a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                C3909g.this.f14838d.m14911o((C3910a) message.obj);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC3913d {
        /* renamed from: a */
        void m14257a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3909g(ComponentCallbacks2C3509c componentCallbacks2C3509c, AbstractC3960a abstractC3960a, int i, int i2, AbstractC3619n<Bitmap> abstractC3619n, Bitmap bitmap) {
        this(componentCallbacks2C3509c.m15097g(), ComponentCallbacks2C3509c.m15083u(componentCallbacks2C3509c.m15095i()), abstractC3960a, null, m14271i(ComponentCallbacks2C3509c.m15083u(componentCallbacks2C3509c.m15095i()), i, i2), abstractC3619n, bitmap);
    }

    C3909g(AbstractC3632e abstractC3632e, ComponentCallbacks2C3565l componentCallbacks2C3565l, AbstractC3960a abstractC3960a, Handler handler, C3563k<Bitmap> c3563k, AbstractC3619n<Bitmap> abstractC3619n, Bitmap bitmap) {
        this.f14837c = new ArrayList();
        this.f14838d = componentCallbacks2C3565l;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C3912c()) : handler;
        this.f14839e = abstractC3632e;
        this.f14836b = handler;
        this.f14843i = c3563k;
        this.f14835a = abstractC3960a;
        m14265o(abstractC3619n, bitmap);
    }

    /* renamed from: g */
    private static AbstractC3610g m14273g() {
        return new C4014d(Double.valueOf(Math.random()));
    }

    /* renamed from: i */
    private static C3563k<Bitmap> m14271i(ComponentCallbacks2C3565l componentCallbacks2C3565l, int i, int i2) {
        return componentCallbacks2C3565l.mo8364h().mo8413a(C3985f.m13992s0(AbstractC3700j.f14460b).mo8381p0(true).mo8388k0(true).mo8411b0(i, i2));
    }

    /* renamed from: l */
    private void m14268l() {
        if (!this.f14840f || this.f14841g) {
            return;
        }
        if (this.f14842h) {
            C4029j.m13875a(this.f14849o == null, "Pending target must be null when starting from the first frame");
            this.f14835a.mo14078g();
            this.f14842h = false;
        }
        C3910a c3910a = this.f14849o;
        if (c3910a != null) {
            this.f14849o = null;
            m14267m(c3910a);
            return;
        }
        this.f14841g = true;
        long uptimeMillis = SystemClock.uptimeMillis() + this.f14835a.mo14081d();
        this.f14835a.mo14083b();
        this.f14846l = new C3910a(this.f14836b, this.f14835a.mo14077h(), uptimeMillis);
        this.f14843i.mo8413a(C3985f.m13991t0(m14273g())).mo8432G0(this.f14835a).m14918y0(this.f14846l);
    }

    /* renamed from: n */
    private void m14266n() {
        Bitmap bitmap = this.f14847m;
        if (bitmap != null) {
            this.f14839e.mo14369c(bitmap);
            this.f14847m = null;
        }
    }

    /* renamed from: p */
    private void m14264p() {
        if (this.f14840f) {
            return;
        }
        this.f14840f = true;
        this.f14845k = false;
        m14268l();
    }

    /* renamed from: q */
    private void m14263q() {
        this.f14840f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14279a() {
        this.f14837c.clear();
        m14266n();
        m14263q();
        C3910a c3910a = this.f14844j;
        if (c3910a != null) {
            this.f14838d.m14911o(c3910a);
            this.f14844j = null;
        }
        C3910a c3910a2 = this.f14846l;
        if (c3910a2 != null) {
            this.f14838d.m14911o(c3910a2);
            this.f14846l = null;
        }
        C3910a c3910a3 = this.f14849o;
        if (c3910a3 != null) {
            this.f14838d.m14911o(c3910a3);
            this.f14849o = null;
        }
        this.f14835a.clear();
        this.f14845k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ByteBuffer m14278b() {
        return this.f14835a.mo14079f().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap m14277c() {
        C3910a c3910a = this.f14844j;
        return c3910a != null ? c3910a.m14260f() : this.f14847m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m14276d() {
        C3910a c3910a = this.f14844j;
        if (c3910a != null) {
            return c3910a.f14855e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Bitmap m14275e() {
        return this.f14847m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m14274f() {
        return this.f14835a.mo14082c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m14272h() {
        return this.f14853s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m14270j() {
        return this.f14835a.mo14076i() + this.f14851q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m14269k() {
        return this.f14852r;
    }

    /* renamed from: m */
    void m14267m(C3910a c3910a) {
        AbstractC3913d abstractC3913d = this.f14850p;
        if (abstractC3913d != null) {
            abstractC3913d.m14257a();
        }
        this.f14841g = false;
        if (this.f14845k) {
            this.f14836b.obtainMessage(2, c3910a).sendToTarget();
        } else if (this.f14840f) {
            if (c3910a.m14260f() != null) {
                m14266n();
                C3910a c3910a2 = this.f14844j;
                this.f14844j = c3910a;
                for (int size = this.f14837c.size() - 1; size >= 0; size--) {
                    this.f14837c.get(size).mo14258a();
                }
                if (c3910a2 != null) {
                    this.f14836b.obtainMessage(2, c3910a2).sendToTarget();
                }
            }
            m14268l();
        } else if (this.f14842h) {
            this.f14836b.obtainMessage(2, c3910a).sendToTarget();
        } else {
            this.f14849o = c3910a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m14265o(AbstractC3619n<Bitmap> abstractC3619n, Bitmap bitmap) {
        this.f14848n = (AbstractC3619n) C4029j.m13872d(abstractC3619n);
        this.f14847m = (Bitmap) C4029j.m13872d(bitmap);
        this.f14843i = this.f14843i.mo8413a(new C3985f().mo8386l0(abstractC3619n));
        this.f14851q = C4030k.m13863h(bitmap);
        this.f14852r = bitmap.getWidth();
        this.f14853s = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m14262r(AbstractC3911b abstractC3911b) {
        if (!this.f14845k) {
            if (this.f14837c.contains(abstractC3911b)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean isEmpty = this.f14837c.isEmpty();
            this.f14837c.add(abstractC3911b);
            if (!isEmpty) {
                return;
            }
            m14264p();
            return;
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m14261s(AbstractC3911b abstractC3911b) {
        this.f14837c.remove(abstractC3911b);
        if (this.f14837c.isEmpty()) {
            m14263q();
        }
    }
}
