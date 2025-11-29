package com.bumptech.glide.load.l.g;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.h;
import com.bumptech.glide.i;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.request.k.p;
import com.bumptech.glide.request.l.f;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GifFrameLoader.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final GifDecoder f4042a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f4043b;

    /* renamed from: c  reason: collision with root package name */
    private final List<b> f4044c;

    /* renamed from: d  reason: collision with root package name */
    final i f4045d;
    private final e e;
    private boolean f;
    private boolean g;
    private boolean h;
    private h<Bitmap> i;
    private a j;
    private boolean k;
    private a l;
    private Bitmap m;
    private com.bumptech.glide.load.i<Bitmap> n;
    private a o;
    @Nullable
    private d p;
    private int q;
    private int r;
    private int s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class a extends com.bumptech.glide.request.k.e<Bitmap> {
        private final Handler r0;
        final int s0;
        private final long t0;
        private Bitmap u0;

        a(Handler handler, int i, long j) {
            this.r0 = handler;
            this.s0 = i;
            this.t0 = j;
        }

        @Override // com.bumptech.glide.request.k.p
        public /* bridge */ /* synthetic */ void a(@NonNull Object obj, @Nullable f fVar) {
            a((Bitmap) obj, (f<? super Bitmap>) fVar);
        }

        Bitmap b() {
            return this.u0;
        }

        @Override // com.bumptech.glide.request.k.p
        public void c(@Nullable Drawable drawable) {
            this.u0 = null;
        }

        public void a(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
            this.u0 = bitmap;
            this.r0.sendMessageAtTime(this.r0.obtainMessage(1, this), this.t0);
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    public interface b {
        void b();
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    private class c implements Handler.Callback {
        static final int p0 = 1;
        static final int q0 = 2;

        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                g.this.a((a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                g.this.f4045d.a((p<?>) ((a) message.obj));
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface d {
        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(com.bumptech.glide.c cVar, GifDecoder gifDecoder, int i, int i2, com.bumptech.glide.load.i<Bitmap> iVar, Bitmap bitmap) {
        this(cVar.d(), com.bumptech.glide.c.e(cVar.f()), gifDecoder, null, a(com.bumptech.glide.c.e(cVar.f()), i, i2), iVar, bitmap);
    }

    private static com.bumptech.glide.load.c m() {
        return new com.bumptech.glide.n.e(Double.valueOf(Math.random()));
    }

    private void n() {
        if (this.f && !this.g) {
            if (this.h) {
                k.a(this.o == null, "Pending target must be null when starting from the first frame");
                this.f4042a.b0();
                this.h = false;
            }
            a aVar = this.o;
            if (aVar != null) {
                this.o = null;
                a(aVar);
                return;
            }
            this.g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f4042a.Z();
            this.f4042a.X();
            this.l = new a(this.f4043b, this.f4042a.c0(), uptimeMillis);
            this.i.a((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.g.b(m())).a((Object) this.f4042a).b((h<Bitmap>) this.l);
        }
    }

    private void o() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.a(bitmap);
            this.m = null;
        }
    }

    private void p() {
        if (!this.f) {
            this.f = true;
            this.k = false;
            n();
        }
    }

    private void q() {
        this.f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bumptech.glide.load.i<Bitmap> iVar, Bitmap bitmap) {
        this.n = (com.bumptech.glide.load.i) k.a(iVar);
        this.m = (Bitmap) k.a(bitmap);
        this.i = this.i.a((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().b(iVar));
        this.q = l.a(bitmap);
        this.r = bitmap.getWidth();
        this.s = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(b bVar) {
        this.f4044c.remove(bVar);
        if (this.f4044c.isEmpty()) {
            q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap c() {
        a aVar = this.j;
        return aVar != null ? aVar.b() : this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.s0;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap e() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f4042a.Y();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.load.i<Bitmap> g() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f4042a.f0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f4042a.e0() + this.q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        k.a(!this.f, "Can't restart a running animation");
        this.h = true;
        a aVar = this.o;
        if (aVar != null) {
            this.f4045d.a((p<?>) aVar);
            this.o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer b() {
        return this.f4042a.V().asReadOnlyBuffer();
    }

    g(e eVar, i iVar, GifDecoder gifDecoder, Handler handler, h<Bitmap> hVar, com.bumptech.glide.load.i<Bitmap> iVar2, Bitmap bitmap) {
        this.f4044c = new ArrayList();
        this.f4045d = iVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = eVar;
        this.f4043b = handler;
        this.i = hVar;
        this.f4042a = gifDecoder;
        a(iVar2, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f4044c.contains(bVar)) {
            boolean isEmpty = this.f4044c.isEmpty();
            this.f4044c.add(bVar);
            if (isEmpty) {
                p();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f4044c.clear();
        o();
        q();
        a aVar = this.j;
        if (aVar != null) {
            this.f4045d.a((p<?>) aVar);
            this.j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.f4045d.a((p<?>) aVar2);
            this.l = null;
        }
        a aVar3 = this.o;
        if (aVar3 != null) {
            this.f4045d.a((p<?>) aVar3);
            this.o = null;
        }
        this.f4042a.clear();
        this.k = true;
    }

    @VisibleForTesting
    void a(@Nullable d dVar) {
        this.p = dVar;
    }

    @VisibleForTesting
    void a(a aVar) {
        d dVar = this.p;
        if (dVar != null) {
            dVar.b();
        }
        this.g = false;
        if (this.k) {
            this.f4043b.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f) {
            this.o = aVar;
        } else {
            if (aVar.b() != null) {
                o();
                a aVar2 = this.j;
                this.j = aVar;
                for (int size = this.f4044c.size() - 1; size >= 0; size--) {
                    this.f4044c.get(size).b();
                }
                if (aVar2 != null) {
                    this.f4043b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            n();
        }
    }

    private static h<Bitmap> a(i iVar, int i, int i2) {
        return iVar.b().a((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.g.b(j.f3829b).c(true).b(true).a(i, i2));
    }
}
