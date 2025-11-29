package com.bumptech.glide.load.resource.p146d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.p134d.ObjectKey;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p148a.CustomTarget;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.request.p149b.Transition;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.resource.d.g */
/* loaded from: classes.dex */
public class GifFrameLoader {

    /* renamed from: a */
    final RequestManager f12286a;

    /* renamed from: b */
    private final GifDecoder f12287b;

    /* renamed from: c */
    private final Handler f12288c;

    /* renamed from: d */
    private final List<AbstractC1952b> f12289d;

    /* renamed from: e */
    private final BitmapPool f12290e;

    /* renamed from: f */
    private boolean f12291f;

    /* renamed from: g */
    private boolean f12292g;

    /* renamed from: h */
    private boolean f12293h;

    /* renamed from: i */
    private RequestBuilder<Bitmap> f12294i;

    /* renamed from: j */
    private C1951a f12295j;

    /* renamed from: k */
    private boolean f12296k;

    /* renamed from: l */
    private C1951a f12297l;

    /* renamed from: m */
    private Bitmap f12298m;

    /* renamed from: n */
    private Transformation<Bitmap> f12299n;

    /* renamed from: o */
    private C1951a f12300o;
    @Nullable

    /* renamed from: p */
    private AbstractC1954d f12301p;

    /* renamed from: q */
    private int f12302q;

    /* renamed from: r */
    private int f12303r;

    /* renamed from: s */
    private int f12304s;

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.resource.d.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC1952b {
        /* renamed from: i */
        void mo24540i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC1954d {
        /* renamed from: a */
        void m24539a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifFrameLoader(Glide cVar, GifDecoder gifDecoder, int i, int i2, Transformation<Bitmap> iVar, Bitmap bitmap) {
        this(cVar.m25508b(), Glide.m25503c(cVar.m25502d()), gifDecoder, null, m24564a(Glide.m25503c(cVar.m25502d()), i, i2), iVar, bitmap);
    }

    GifFrameLoader(BitmapPool eVar, RequestManager iVar, GifDecoder gifDecoder, Handler handler, RequestBuilder<Bitmap> hVar, Transformation<Bitmap> iVar2, Bitmap bitmap) {
        this.f12289d = new ArrayList();
        this.f12286a = iVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C1953c()) : handler;
        this.f12290e = eVar;
        this.f12288c = handler;
        this.f12294i = hVar;
        this.f12287b = gifDecoder;
        m24563a(iVar2, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24563a(Transformation<Bitmap> iVar, Bitmap bitmap) {
        this.f12299n = (Transformation) C1995k.m24189a(iVar);
        this.f12298m = (Bitmap) C1995k.m24189a(bitmap);
        this.f12294i = this.f12294i.mo9550a((BaseRequestOptions<?>) new RequestOptions().mo9552a(iVar));
        this.f12302q = C1996l.m24166b(bitmap);
        this.f12303r = bitmap.getWidth();
        this.f12304s = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Transformation<Bitmap> m24565a() {
        return this.f12299n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Bitmap m24559b() {
        return this.f12298m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24561a(AbstractC1952b bVar) {
        if (this.f12296k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f12289d.contains(bVar)) {
            boolean isEmpty = this.f12289d.isEmpty();
            this.f12289d.add(bVar);
            if (isEmpty) {
                m24547m();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24558b(AbstractC1952b bVar) {
        this.f12289d.remove(bVar);
        if (this.f12289d.isEmpty()) {
            m24546n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m24557c() {
        return this.f12303r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m24556d() {
        return this.f12304s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m24555e() {
        return this.f12287b.mo25374m() + this.f12302q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m24554f() {
        C1951a aVar = this.f12295j;
        if (aVar != null) {
            return aVar.f12305a;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public ByteBuffer m24553g() {
        return this.f12287b.mo25385c().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m24552h() {
        return this.f12287b.mo25380g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m24551i() {
        return this.f12287b.mo25375l();
    }

    /* renamed from: m */
    private void m24547m() {
        if (!this.f12291f) {
            this.f12291f = true;
            this.f12296k = false;
            m24545o();
        }
    }

    /* renamed from: n */
    private void m24546n() {
        this.f12291f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m24550j() {
        this.f12289d.clear();
        m24544p();
        m24546n();
        C1951a aVar = this.f12295j;
        if (aVar != null) {
            this.f12286a.m25346a((Target<?>) aVar);
            this.f12295j = null;
        }
        C1951a aVar2 = this.f12297l;
        if (aVar2 != null) {
            this.f12286a.m25346a((Target<?>) aVar2);
            this.f12297l = null;
        }
        C1951a aVar3 = this.f12300o;
        if (aVar3 != null) {
            this.f12286a.m25346a((Target<?>) aVar3);
            this.f12300o = null;
        }
        this.f12287b.mo25372o();
        this.f12296k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Bitmap m24549k() {
        C1951a aVar = this.f12295j;
        return aVar != null ? aVar.m24541e() : this.f12298m;
    }

    /* renamed from: o */
    private void m24545o() {
        if (this.f12291f && !this.f12292g) {
            if (this.f12293h) {
                C1995k.m24185a(this.f12300o == null, "Pending target must be null when starting from the first frame");
                this.f12287b.mo25378i();
                this.f12293h = false;
            }
            C1951a aVar = this.f12300o;
            if (aVar != null) {
                this.f12300o = null;
                m24562a(aVar);
                return;
            }
            this.f12292g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f12287b.mo25381f();
            this.f12287b.mo25382e();
            this.f12297l = new C1951a(this.f12288c, this.f12287b.mo25379h(), uptimeMillis);
            this.f12294i.mo9550a((BaseRequestOptions<?>) RequestOptions.m24306b(m24543q())).mo9437a(this.f12287b).m25365a((RequestBuilder<Bitmap>) this.f12297l);
        }
    }

    /* renamed from: p */
    private void m24544p() {
        Bitmap bitmap = this.f12298m;
        if (bitmap != null) {
            this.f12290e.mo24640a(bitmap);
            this.f12298m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m24548l() {
        C1995k.m24185a(!this.f12291f, "Can't restart a running animation");
        this.f12293h = true;
        C1951a aVar = this.f12300o;
        if (aVar != null) {
            this.f12286a.m25346a((Target<?>) aVar);
            this.f12300o = null;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    void m24560a(@Nullable AbstractC1954d dVar) {
        this.f12301p = dVar;
    }

    @VisibleForTesting
    /* renamed from: a */
    void m24562a(C1951a aVar) {
        AbstractC1954d dVar = this.f12301p;
        if (dVar != null) {
            dVar.m24539a();
        }
        this.f12292g = false;
        if (this.f12296k) {
            this.f12288c.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f12291f) {
            this.f12300o = aVar;
        } else {
            if (aVar.m24541e() != null) {
                m24544p();
                C1951a aVar2 = this.f12295j;
                this.f12295j = aVar;
                for (int size = this.f12289d.size() - 1; size >= 0; size--) {
                    this.f12289d.get(size).mo24540i();
                }
                if (aVar2 != null) {
                    this.f12288c.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            m24545o();
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.resource.d.g$c */
    /* loaded from: classes.dex */
    private class C1953c implements Handler.Callback {

        /* renamed from: a */
        static final int f12309a = 1;

        /* renamed from: b */
        static final int f12310b = 2;

        C1953c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                GifFrameLoader.this.m24562a((C1951a) message.obj);
                return true;
            } else if (message.what != 2) {
                return false;
            } else {
                GifFrameLoader.this.f12286a.m25346a((Target<?>) ((C1951a) message.obj));
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.g$a */
    /* loaded from: classes.dex */
    public static class C1951a extends CustomTarget<Bitmap> {

        /* renamed from: a */
        final int f12305a;

        /* renamed from: b */
        private final Handler f12306b;

        /* renamed from: d */
        private final long f12307d;

        /* renamed from: e */
        private Bitmap f12308e;

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo7619a(@NonNull Object obj, @Nullable Transition fVar) {
            m24542a((Bitmap) obj, (Transition<? super Bitmap>) fVar);
        }

        C1951a(Handler handler, int i, long j) {
            this.f12306b = handler;
            this.f12305a = i;
            this.f12307d = j;
        }

        /* renamed from: e */
        Bitmap m24541e() {
            return this.f12308e;
        }

        /* renamed from: a */
        public void m24542a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> fVar) {
            this.f12308e = bitmap;
            this.f12306b.sendMessageAtTime(this.f12306b.obtainMessage(1, this), this.f12307d);
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: c */
        public void mo24322c(@Nullable Drawable drawable) {
            this.f12308e = null;
        }
    }

    /* renamed from: a */
    private static RequestBuilder<Bitmap> m24564a(RequestManager iVar, int i, int i2) {
        return iVar.mo9407k().mo9550a((BaseRequestOptions<?>) RequestOptions.m24304b(DiskCacheStrategy.f11955b).mo9508b(true).mo9478d(true).mo9474e(i, i2));
    }

    /* renamed from: q */
    private static Key m24543q() {
        return new ObjectKey(Double.valueOf(Math.random()));
    }
}
