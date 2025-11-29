package com.bumptech.glide.load.resource.p153d;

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
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.p141d.ObjectKey;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p155a.CustomTarget;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.request.p156b.Transition;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.resource.d.g */
/* loaded from: classes.dex */
public class GifFrameLoader {

    /* renamed from: a */
    final RequestManager f14030a;

    /* renamed from: b */
    private final GifDecoder f14031b;

    /* renamed from: c */
    private final Handler f14032c;

    /* renamed from: d */
    private final List<AbstractC2237b> f14033d;

    /* renamed from: e */
    private final BitmapPool f14034e;

    /* renamed from: f */
    private boolean f14035f;

    /* renamed from: g */
    private boolean f14036g;

    /* renamed from: h */
    private boolean f14037h;

    /* renamed from: i */
    private RequestBuilder<Bitmap> f14038i;

    /* renamed from: j */
    private C2236a f14039j;

    /* renamed from: k */
    private boolean f14040k;

    /* renamed from: l */
    private C2236a f14041l;

    /* renamed from: m */
    private Bitmap f14042m;

    /* renamed from: n */
    private Transformation<Bitmap> f14043n;

    /* renamed from: o */
    private C2236a f14044o;
    @Nullable

    /* renamed from: p */
    private AbstractC2239d f14045p;

    /* renamed from: q */
    private int f14046q;

    /* renamed from: r */
    private int f14047r;

    /* renamed from: s */
    private int f14048s;

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.resource.d.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC2237b {
        /* renamed from: i */
        void mo27673i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC2239d {
        /* renamed from: a */
        void m27672a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifFrameLoader(Glide cVar, GifDecoder gifDecoder, int i, int i2, Transformation<Bitmap> iVar, Bitmap bitmap) {
        this(cVar.m28641b(), Glide.m28636c(cVar.m28635d()), gifDecoder, null, m27697a(Glide.m28636c(cVar.m28635d()), i, i2), iVar, bitmap);
    }

    GifFrameLoader(BitmapPool eVar, RequestManager iVar, GifDecoder gifDecoder, Handler handler, RequestBuilder<Bitmap> hVar, Transformation<Bitmap> iVar2, Bitmap bitmap) {
        this.f14033d = new ArrayList();
        this.f14030a = iVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C2238c()) : handler;
        this.f14034e = eVar;
        this.f14032c = handler;
        this.f14038i = hVar;
        this.f14031b = gifDecoder;
        m27696a(iVar2, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27696a(Transformation<Bitmap> iVar, Bitmap bitmap) {
        this.f14043n = (Transformation) C2280k.m27322a(iVar);
        this.f14042m = (Bitmap) C2280k.m27322a(bitmap);
        this.f14038i = this.f14038i.mo11930a((BaseRequestOptions<?>) new RequestOptions().mo11932a(iVar));
        this.f14046q = C2281l.m27299b(bitmap);
        this.f14047r = bitmap.getWidth();
        this.f14048s = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Transformation<Bitmap> m27698a() {
        return this.f14043n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Bitmap m27692b() {
        return this.f14042m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27694a(AbstractC2237b bVar) {
        if (this.f14040k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f14033d.contains(bVar)) {
            boolean isEmpty = this.f14033d.isEmpty();
            this.f14033d.add(bVar);
            if (isEmpty) {
                m27680m();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m27691b(AbstractC2237b bVar) {
        this.f14033d.remove(bVar);
        if (this.f14033d.isEmpty()) {
            m27679n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m27690c() {
        return this.f14047r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m27689d() {
        return this.f14048s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m27688e() {
        return this.f14031b.mo28507m() + this.f14046q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m27687f() {
        C2236a aVar = this.f14039j;
        if (aVar != null) {
            return aVar.f14049a;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public ByteBuffer m27686g() {
        return this.f14031b.mo28518c().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m27685h() {
        return this.f14031b.mo28513g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m27684i() {
        return this.f14031b.mo28508l();
    }

    /* renamed from: m */
    private void m27680m() {
        if (!this.f14035f) {
            this.f14035f = true;
            this.f14040k = false;
            m27678o();
        }
    }

    /* renamed from: n */
    private void m27679n() {
        this.f14035f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m27683j() {
        this.f14033d.clear();
        m27677p();
        m27679n();
        C2236a aVar = this.f14039j;
        if (aVar != null) {
            this.f14030a.m28479a((Target<?>) aVar);
            this.f14039j = null;
        }
        C2236a aVar2 = this.f14041l;
        if (aVar2 != null) {
            this.f14030a.m28479a((Target<?>) aVar2);
            this.f14041l = null;
        }
        C2236a aVar3 = this.f14044o;
        if (aVar3 != null) {
            this.f14030a.m28479a((Target<?>) aVar3);
            this.f14044o = null;
        }
        this.f14031b.mo28505o();
        this.f14040k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Bitmap m27682k() {
        C2236a aVar = this.f14039j;
        return aVar != null ? aVar.m27674e() : this.f14042m;
    }

    /* renamed from: o */
    private void m27678o() {
        if (this.f14035f && !this.f14036g) {
            if (this.f14037h) {
                C2280k.m27318a(this.f14044o == null, "Pending target must be null when starting from the first frame");
                this.f14031b.mo28511i();
                this.f14037h = false;
            }
            C2236a aVar = this.f14044o;
            if (aVar != null) {
                this.f14044o = null;
                m27695a(aVar);
                return;
            }
            this.f14036g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f14031b.mo28514f();
            this.f14031b.mo28515e();
            this.f14041l = new C2236a(this.f14032c, this.f14031b.mo28512h(), uptimeMillis);
            this.f14038i.mo11930a((BaseRequestOptions<?>) RequestOptions.m27439b(m27676q())).mo11817a(this.f14031b).m28498a((RequestBuilder<Bitmap>) this.f14041l);
        }
    }

    /* renamed from: p */
    private void m27677p() {
        Bitmap bitmap = this.f14042m;
        if (bitmap != null) {
            this.f14034e.mo27773a(bitmap);
            this.f14042m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m27681l() {
        C2280k.m27318a(!this.f14035f, "Can't restart a running animation");
        this.f14037h = true;
        C2236a aVar = this.f14044o;
        if (aVar != null) {
            this.f14030a.m28479a((Target<?>) aVar);
            this.f14044o = null;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    void m27693a(@Nullable AbstractC2239d dVar) {
        this.f14045p = dVar;
    }

    @VisibleForTesting
    /* renamed from: a */
    void m27695a(C2236a aVar) {
        AbstractC2239d dVar = this.f14045p;
        if (dVar != null) {
            dVar.m27672a();
        }
        this.f14036g = false;
        if (this.f14040k) {
            this.f14032c.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f14035f) {
            this.f14044o = aVar;
        } else {
            if (aVar.m27674e() != null) {
                m27677p();
                C2236a aVar2 = this.f14039j;
                this.f14039j = aVar;
                for (int size = this.f14033d.size() - 1; size >= 0; size--) {
                    this.f14033d.get(size).mo27673i();
                }
                if (aVar2 != null) {
                    this.f14032c.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            m27678o();
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.resource.d.g$c */
    /* loaded from: classes.dex */
    private class C2238c implements Handler.Callback {

        /* renamed from: a */
        static final int f14053a = 1;

        /* renamed from: b */
        static final int f14054b = 2;

        C2238c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                GifFrameLoader.this.m27695a((C2236a) message.obj);
                return true;
            } else if (message.what != 2) {
                return false;
            } else {
                GifFrameLoader.this.f14030a.m28479a((Target<?>) ((C2236a) message.obj));
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.g$a */
    /* loaded from: classes.dex */
    public static class C2236a extends CustomTarget<Bitmap> {

        /* renamed from: a */
        final int f14049a;

        /* renamed from: b */
        private final Handler f14050b;

        /* renamed from: d */
        private final long f14051d;

        /* renamed from: e */
        private Bitmap f14052e;

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo7038a(@NonNull Object obj, @Nullable Transition fVar) {
            m27675a((Bitmap) obj, (Transition<? super Bitmap>) fVar);
        }

        C2236a(Handler handler, int i, long j) {
            this.f14050b = handler;
            this.f14049a = i;
            this.f14051d = j;
        }

        /* renamed from: e */
        Bitmap m27674e() {
            return this.f14052e;
        }

        /* renamed from: a */
        public void m27675a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> fVar) {
            this.f14052e = bitmap;
            this.f14050b.sendMessageAtTime(this.f14050b.obtainMessage(1, this), this.f14051d);
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: c */
        public void mo27455c(@Nullable Drawable drawable) {
            this.f14052e = null;
        }
    }

    /* renamed from: a */
    private static RequestBuilder<Bitmap> m27697a(RequestManager iVar, int i, int i2) {
        return iVar.mo11787k().mo11930a((BaseRequestOptions<?>) RequestOptions.m27437b(DiskCacheStrategy.f13699b).mo11888b(true).mo11858d(true).mo11854e(i, i2));
    }

    /* renamed from: q */
    private static AbstractC2119c m27676q() {
        return new ObjectKey(Double.valueOf(Math.random()));
    }
}
