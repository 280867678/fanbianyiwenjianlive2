package tencent.p646u2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p023a3.CustomTarget;
import tencent.p054b3.Transition;
import tencent.p085c2.C1236i;
import tencent.p085c2.Glide;
import tencent.p085c2.RequestManager;
import tencent.p086c3.ObjectKey;
import tencent.p118d3.C1479j;
import tencent.p118d3.Executors;
import tencent.p149e2.GifDecoder;
import tencent.p212g2.Transformation;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p336k2.BitmapPool;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.u2.g */
/* loaded from: classes.dex */
public class GifFrameLoader {

    /* renamed from: a */
    public final GifDecoder f21000a;

    /* renamed from: b */
    public final Handler f21001b;

    /* renamed from: c */
    public final List<AbstractC5557b> f21002c = new ArrayList();

    /* renamed from: d */
    public final RequestManager f21003d;

    /* renamed from: e */
    public final BitmapPool f21004e;

    /* renamed from: f */
    public boolean f21005f;

    /* renamed from: g */
    public boolean f21006g;

    /* renamed from: h */
    public C1236i<Bitmap> f21007h;

    /* renamed from: i */
    public C5556a f21008i;

    /* renamed from: j */
    public boolean f21009j;

    /* renamed from: k */
    public C5556a f21010k;

    /* renamed from: l */
    public Bitmap f21011l;

    /* renamed from: m */
    public Transformation<Bitmap> f21012m;

    /* renamed from: n */
    public C5556a f21013n;

    /* renamed from: o */
    public int f21014o;

    /* renamed from: p */
    public int f21015p;

    /* renamed from: q */
    public int f21016q;

    /* compiled from: GifFrameLoader.java */
    /* renamed from: tencent.u2.g$a */
    /* loaded from: classes.dex */
    public static class C5556a extends CustomTarget<Bitmap> {

        /* renamed from: d */
        public final Handler f21017d;

        /* renamed from: e */
        public final int f21018e;

        /* renamed from: f */
        public final long f21019f;

        /* renamed from: g */
        public Bitmap f21020g;

        public C5556a(Handler handler, int i, long j) {
            this.f21017d = handler;
            this.f21018e = i;
            this.f21019f = j;
        }

        @Override // tencent.p023a3.Target
        /* renamed from: b */
        public void mo3137b(Object obj, Transition bVar) {
            this.f21020g = (Bitmap) obj;
            this.f21017d.sendMessageAtTime(this.f21017d.obtainMessage(1, this), this.f21019f);
        }

        @Override // tencent.p023a3.Target
        /* renamed from: g */
        public void mo3136g(Drawable drawable) {
            this.f21020g = null;
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* renamed from: tencent.u2.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC5557b {
        /* renamed from: a */
        void mo3135a();
    }

    /* compiled from: GifFrameLoader.java */
    /* renamed from: tencent.u2.g$c */
    /* loaded from: classes.dex */
    public class C5558c implements Handler.Callback {
        public C5558c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                GifFrameLoader.this.m3139b((C5556a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                GifFrameLoader.this.f21003d.m9532o((C5556a) message.obj);
                return false;
            }
        }
    }

    public GifFrameLoader(Glide cVar, GifDecoder aVar, int i, int i2, Transformation<Bitmap> sVar, Bitmap bitmap) {
        BitmapPool dVar = cVar.f6417a;
        Context baseContext = cVar.f6419c.getBaseContext();
        Objects.requireNonNull(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        RequestManager c = Glide.m9552b(baseContext).f6422f.m1916c(baseContext);
        Context baseContext2 = cVar.f6419c.getBaseContext();
        Objects.requireNonNull(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        C1236i<Bitmap> B = Glide.m9552b(baseContext2).f6422f.m1916c(baseContext2).mo8288m().mo436a(new RequestOptions().mo432e(DiskCacheStrategy.f11256b).mo411z(true).mo416u(true).mo422o(i, i2));
        this.f21003d = c;
        Handler handler = new Handler(Looper.getMainLooper(), new C5558c());
        this.f21004e = dVar;
        this.f21001b = handler;
        this.f21007h = B;
        this.f21000a = aVar;
        m3138c(sVar, bitmap);
    }

    /* renamed from: a */
    public final void m3140a() {
        if (this.f21005f && !this.f21006g) {
            C5556a aVar = this.f21013n;
            if (aVar != null) {
                this.f21013n = null;
                m3139b(aVar);
                return;
            }
            this.f21006g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f21000a.mo8958e();
            this.f21000a.mo8960c();
            this.f21010k = new C5556a(this.f21001b, this.f21000a.mo8962a(), uptimeMillis);
            C1236i<Bitmap> H = this.f21007h.mo436a(new RequestOptions().mo417t(new ObjectKey(Double.valueOf(Math.random())))).mo8292H(this.f21000a);
            H.m9536F(this.f21010k, null, H, Executors.f7199a);
        }
    }

    /* renamed from: b */
    public void m3139b(C5556a aVar) {
        this.f21006g = false;
        if (this.f21009j) {
            this.f21001b.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f21005f) {
            this.f21013n = aVar;
        } else {
            if (aVar.f21020g != null) {
                Bitmap bitmap = this.f21011l;
                if (bitmap != null) {
                    this.f21004e.mo4750e(bitmap);
                    this.f21011l = null;
                }
                C5556a aVar2 = this.f21008i;
                this.f21008i = aVar;
                int size = this.f21002c.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.f21002c.get(size).mo3135a();
                }
                if (aVar2 != null) {
                    this.f21001b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            m3140a();
        }
    }

    /* renamed from: c */
    public void m3138c(Transformation<Bitmap> sVar, Bitmap bitmap) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.f21012m = sVar;
        Objects.requireNonNull(bitmap, "Argument must not be null");
        this.f21011l = bitmap;
        this.f21007h = this.f21007h.mo436a(new RequestOptions().m414w(sVar, true));
        this.f21014o = C1479j.m9253d(bitmap);
        this.f21015p = bitmap.getWidth();
        this.f21016q = bitmap.getHeight();
    }
}
