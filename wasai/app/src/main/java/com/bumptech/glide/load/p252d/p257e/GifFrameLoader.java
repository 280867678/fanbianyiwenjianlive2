package com.bumptech.glide.load.p252d.p257e;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.p234b.GifDecoder;
import com.bumptech.glide.p237e.BaseRequestOptions;
import com.bumptech.glide.p237e.RequestOptions;
import com.bumptech.glide.p237e.p238a.SimpleTarget;
import com.bumptech.glide.p237e.p238a.Target;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;
import com.bumptech.glide.p240f.ObjectKey;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.d.e.g */
/* loaded from: classes.dex */
public class GifFrameLoader {

    /* renamed from: a */
    final RequestManager f14302a;

    /* renamed from: b */
    private final GifDecoder f14303b;

    /* renamed from: c */
    private final Handler f14304c;

    /* renamed from: d */
    private final List<AbstractC2896b> f14305d;

    /* renamed from: e */
    private final BitmapPool f14306e;

    /* renamed from: f */
    private boolean f14307f;

    /* renamed from: g */
    private boolean f14308g;

    /* renamed from: h */
    private boolean f14309h;

    /* renamed from: i */
    private RequestBuilder<Bitmap> f14310i;

    /* renamed from: j */
    private C2895a f14311j;

    /* renamed from: k */
    private boolean f14312k;

    /* renamed from: l */
    private C2895a f14313l;

    /* renamed from: m */
    private Bitmap f14314m;

    /* renamed from: n */
    private Transformation<Bitmap> f14315n;

    /* renamed from: o */
    private C2895a f14316o;

    /* renamed from: p */
    private AbstractC2898d f14317p;

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.d.e.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC2896b {
        /* renamed from: f */
        void mo10504f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.d.e.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC2898d {
        /* renamed from: a */
        void m10503a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifFrameLoader(Glide cVar, GifDecoder aVar, int i, int i2, Transformation<Bitmap> mVar, Bitmap bitmap) {
        this(cVar.m11482a(), Glide.m11470b(cVar.m11468c()), aVar, null, m10525a(Glide.m11470b(cVar.m11468c()), i, i2), mVar, bitmap);
    }

    GifFrameLoader(BitmapPool eVar, RequestManager jVar, GifDecoder aVar, Handler handler, RequestBuilder<Bitmap> iVar, Transformation<Bitmap> mVar, Bitmap bitmap) {
        this.f14305d = new ArrayList();
        this.f14302a = jVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new C2897c()) : handler;
        this.f14306e = eVar;
        this.f14304c = handler;
        this.f14310i = iVar;
        this.f14303b = aVar;
        m10522a(mVar, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10522a(Transformation<Bitmap> mVar, Bitmap bitmap) {
        this.f14315n = (Transformation) C2725j.m11214a(mVar);
        this.f14314m = (Bitmap) C2725j.m11214a(bitmap);
        this.f14310i = this.f14310i.m11161a((BaseRequestOptions<?>) new RequestOptions().m11396a(mVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Bitmap m10526a() {
        return this.f14314m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10523a(AbstractC2896b bVar) {
        if (this.f14312k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f14305d.contains(bVar)) {
            boolean isEmpty = this.f14305d.isEmpty();
            this.f14305d.add(bVar);
            if (isEmpty) {
                m10511k();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10520b(AbstractC2896b bVar) {
        this.f14305d.remove(bVar);
        if (this.f14305d.isEmpty()) {
            m10510l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m10521b() {
        return m10513i().getWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m10519c() {
        return m10513i().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m10518d() {
        return this.f14303b.mo11488g() + m10512j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m10517e() {
        C2895a aVar = this.f14311j;
        if (aVar != null) {
            return aVar.f14318a;
        }
        return -1;
    }

    /* renamed from: j */
    private int m10512j() {
        return C2726k.m11204a(m10513i().getWidth(), m10513i().getHeight(), m10513i().getConfig());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public ByteBuffer m10516f() {
        return this.f14303b.mo11502a().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m10515g() {
        return this.f14303b.mo11491d();
    }

    /* renamed from: k */
    private void m10511k() {
        if (!this.f14307f) {
            this.f14307f = true;
            this.f14312k = false;
            m10509m();
        }
    }

    /* renamed from: l */
    private void m10510l() {
        this.f14307f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m10514h() {
        this.f14305d.clear();
        m10508n();
        m10510l();
        C2895a aVar = this.f14311j;
        if (aVar != null) {
            this.f14302a.m11139a((Target<?>) aVar);
            this.f14311j = null;
        }
        C2895a aVar2 = this.f14313l;
        if (aVar2 != null) {
            this.f14302a.m11139a((Target<?>) aVar2);
            this.f14313l = null;
        }
        C2895a aVar3 = this.f14316o;
        if (aVar3 != null) {
            this.f14302a.m11139a((Target<?>) aVar3);
            this.f14316o = null;
        }
        this.f14303b.mo11486i();
        this.f14312k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public Bitmap m10513i() {
        C2895a aVar = this.f14311j;
        return aVar != null ? aVar.m10505f_() : this.f14314m;
    }

    /* renamed from: m */
    private void m10509m() {
        if (this.f14307f && !this.f14308g) {
            if (this.f14309h) {
                C2725j.m11210a(this.f14316o == null, "Pending target must be null when starting from the first frame");
                this.f14303b.mo11489f();
                this.f14309h = false;
            }
            C2895a aVar = this.f14316o;
            if (aVar != null) {
                this.f14316o = null;
                m10524a(aVar);
                return;
            }
            this.f14308g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f14303b.mo11493c();
            this.f14303b.mo11495b();
            this.f14313l = new C2895a(this.f14304c, this.f14303b.mo11490e(), uptimeMillis);
            this.f14310i.m11161a((BaseRequestOptions<?>) RequestOptions.m11313b(m10507o())).m11155a(this.f14303b).m11166a((RequestBuilder<Bitmap>) this.f14313l);
        }
    }

    /* renamed from: n */
    private void m10508n() {
        Bitmap bitmap = this.f14314m;
        if (bitmap != null) {
            this.f14306e.mo10640a(bitmap);
            this.f14314m = null;
        }
    }

    /* renamed from: a */
    void m10524a(C2895a aVar) {
        AbstractC2898d dVar = this.f14317p;
        if (dVar != null) {
            dVar.m10503a();
        }
        this.f14308g = false;
        if (this.f14312k) {
            this.f14304c.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f14307f) {
            this.f14316o = aVar;
        } else {
            if (aVar.m10505f_() != null) {
                m10508n();
                C2895a aVar2 = this.f14311j;
                this.f14311j = aVar;
                for (int size = this.f14305d.size() - 1; size >= 0; size--) {
                    this.f14305d.get(size).mo10504f();
                }
                if (aVar2 != null) {
                    this.f14304c.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            m10509m();
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.d.e.g$c */
    /* loaded from: classes.dex */
    private class C2897c implements Handler.Callback {
        C2897c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                GifFrameLoader.this.m10524a((C2895a) message.obj);
                return true;
            } else if (message.what != 2) {
                return false;
            } else {
                GifFrameLoader.this.f14302a.m11139a((Target<?>) ((C2895a) message.obj));
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.d.e.g$a */
    /* loaded from: classes.dex */
    public static class C2895a extends SimpleTarget<Bitmap> {

        /* renamed from: a */
        final int f14318a;

        /* renamed from: b */
        private final Handler f14319b;

        /* renamed from: c */
        private final long f14320c;

        /* renamed from: d */
        private Bitmap f14321d;

        @Override // com.bumptech.glide.p237e.p238a.Target
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo3930a(Object obj, AbstractC2705d dVar) {
            m10506a((Bitmap) obj, (AbstractC2705d<? super Bitmap>) dVar);
        }

        C2895a(Handler handler, int i, long j) {
            this.f14319b = handler;
            this.f14318a = i;
            this.f14320c = j;
        }

        /* renamed from: f_ */
        Bitmap m10505f_() {
            return this.f14321d;
        }

        /* renamed from: a */
        public void m10506a(Bitmap bitmap, AbstractC2705d<? super Bitmap> dVar) {
            this.f14321d = bitmap;
            this.f14319b.sendMessageAtTime(this.f14319b.obtainMessage(1, this), this.f14320c);
        }
    }

    /* renamed from: a */
    private static RequestBuilder<Bitmap> m10525a(RequestManager jVar, int i, int i2) {
        return jVar.m11127f().m11161a((BaseRequestOptions<?>) RequestOptions.m11314b(DiskCacheStrategy.f13961b).m11392a(true).m11387b(true).m11385c(i, i2));
    }

    /* renamed from: o */
    private static Key m10507o() {
        return new ObjectKey(Double.valueOf(Math.random()));
    }
}
