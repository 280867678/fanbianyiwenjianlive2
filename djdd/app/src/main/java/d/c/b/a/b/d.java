package d.c.b.a.b;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import d.c.b.a.e.o;
import d.c.b.a.e.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: ImageLoader.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private final o f7318b;

    /* renamed from: d  reason: collision with root package name */
    private final g f7320d;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f7317a = Executors.newCachedThreadPool();

    /* renamed from: c  reason: collision with root package name */
    private int f7319c = 50;

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, f> f7321e = Collections.synchronizedMap(new HashMap());

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, f> f7322f = Collections.synchronizedMap(new HashMap());

    /* renamed from: g  reason: collision with root package name */
    private final Handler f7323g = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7324a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f7325b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f7326c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f7327d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ImageView.ScaleType f7328e;

        a(String str, i iVar, int i2, int i3, ImageView.ScaleType scaleType) {
            this.f7324a = str;
            this.f7325b = iVar;
            this.f7326c = i2;
            this.f7327d = i3;
            this.f7328e = scaleType;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.b(this.f7324a, this.f7325b, this.f7326c, this.f7327d, this.f7328e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f7330a;

        b(i iVar) {
            this.f7330a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7330a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f7332a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f7333b;

        c(i iVar, h hVar) {
            this.f7332a = iVar;
            this.f7333b = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7332a.a(this.f7333b, true);
            this.f7332a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageLoader.java */
    /* renamed from: d.c.b.a.b.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0188d implements p.a<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7335a;

        /* compiled from: ImageLoader.java */
        /* renamed from: d.c.b.a.b.d$d$a */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ p f7337a;

            a(p pVar) {
                this.f7337a = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0188d dVar = C0188d.this;
                d.this.a(dVar.f7335a, this.f7337a);
            }
        }

        /* compiled from: ImageLoader.java */
        /* renamed from: d.c.b.a.b.d$d$b */
        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ p f7339a;

            b(p pVar) {
                this.f7339a = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0188d dVar = C0188d.this;
                d.this.b(dVar.f7335a, this.f7339a);
            }
        }

        C0188d(String str) {
            this.f7335a = str;
        }

        @Override // d.c.b.a.e.p.a
        public void a(p<Bitmap> pVar) {
            d.this.f7317a.execute(new a(pVar));
        }

        @Override // d.c.b.a.e.p.a
        public void b(p<Bitmap> pVar) {
            d.this.f7317a.execute(new b(pVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7341a;

        e(String str) {
            this.f7341a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = (f) d.this.f7322f.get(this.f7341a);
            if (fVar != null) {
                for (h hVar : fVar.f7347e) {
                    if (hVar.f7349b != null) {
                        if (fVar.a() == null) {
                            hVar.f7348a = fVar.f7345c;
                            hVar.f7349b.a(hVar, false);
                        } else {
                            hVar.f7349b.b(fVar.b());
                        }
                        hVar.f7349b.b();
                    }
                }
            }
            d.this.f7322f.remove(this.f7341a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private final d.c.b.a.e.c<?> f7343a;

        /* renamed from: b  reason: collision with root package name */
        private p<Bitmap> f7344b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap f7345c;

        /* renamed from: d  reason: collision with root package name */
        private d.c.b.a.f.a f7346d;

        /* renamed from: e  reason: collision with root package name */
        private final List<h> f7347e = Collections.synchronizedList(new ArrayList());

        public f(d.c.b.a.e.c<?> cVar, h hVar) {
            this.f7343a = cVar;
            this.f7347e.add(hVar);
        }

        public p<Bitmap> b() {
            return this.f7344b;
        }

        public void a(d.c.b.a.f.a aVar) {
            this.f7346d = aVar;
        }

        public d.c.b.a.f.a a() {
            return this.f7346d;
        }

        public void a(p<Bitmap> pVar) {
            this.f7344b = pVar;
        }

        public void a(h hVar) {
            this.f7347e.add(hVar);
        }
    }

    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public interface g {
        Bitmap a(String str);

        String a(String str, int i2, int i3, ImageView.ScaleType scaleType);

        void a(String str, Bitmap bitmap);
    }

    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public class h {

        /* renamed from: a  reason: collision with root package name */
        private Bitmap f7348a;

        /* renamed from: b  reason: collision with root package name */
        private final i f7349b;

        /* renamed from: c  reason: collision with root package name */
        private final String f7350c;

        /* renamed from: d  reason: collision with root package name */
        private final String f7351d;

        public h(Bitmap bitmap, String str, String str2, i iVar) {
            this.f7348a = bitmap;
            this.f7351d = str;
            this.f7350c = str2;
            this.f7349b = iVar;
        }

        public Bitmap a() {
            return this.f7348a;
        }
    }

    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    public interface i extends p.a<Bitmap> {
        void a();

        void a(h hVar, boolean z);

        void b();
    }

    public d(o oVar, g gVar) {
        this.f7318b = oVar;
        this.f7320d = gVar == null ? new d.c.b.a.b.a() : gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, i iVar, int i2, int i3, ImageView.ScaleType scaleType) {
        this.f7323g.post(new b(iVar));
        String a2 = a(str, i2, i3, scaleType);
        Bitmap a3 = this.f7320d.a(a2);
        if (a3 != null) {
            this.f7323g.post(new c(iVar, new h(a3, str, null, null)));
            return;
        }
        h hVar = new h(null, str, a2, iVar);
        f fVar = this.f7321e.get(a2);
        if (fVar == null) {
            fVar = this.f7322f.get(a2);
        }
        if (fVar != null) {
            fVar.a(hVar);
            return;
        }
        d.c.b.a.e.c<Bitmap> a4 = a(str, i2, i3, scaleType, a2);
        this.f7318b.a(a4);
        this.f7321e.put(a2, new f(a4, hVar));
    }

    public void a(String str, i iVar) {
        a(str, iVar, 0, 0);
    }

    public void a(String str, i iVar, int i2, int i3) {
        a(str, iVar, i2, i3, ImageView.ScaleType.CENTER_INSIDE);
    }

    public void a(String str, i iVar, int i2, int i3, ImageView.ScaleType scaleType) {
        this.f7317a.execute(new a(str, iVar, i2, i3, scaleType));
    }

    protected d.c.b.a.e.c<Bitmap> a(String str, int i2, int i3, ImageView.ScaleType scaleType, String str2) {
        return new d.c.b.a.b.e(str, new C0188d(str2), i2, i3, scaleType, Bitmap.Config.RGB_565);
    }

    protected void a(String str, p<Bitmap> pVar) {
        this.f7320d.a(str, pVar.f7462a);
        f remove = this.f7321e.remove(str);
        if (remove != null) {
            remove.f7345c = pVar.f7462a;
            remove.a(pVar);
            a(str, remove);
        }
    }

    private void a(String str, f fVar) {
        this.f7322f.put(str, fVar);
        this.f7323g.postDelayed(new e(str), this.f7319c);
    }

    protected void b(String str, p<Bitmap> pVar) {
        f remove = this.f7321e.remove(str);
        if (remove != null) {
            remove.a(pVar.f7464c);
            remove.a(pVar);
            a(str, remove);
        }
    }

    private String a(String str, int i2, int i3, ImageView.ScaleType scaleType) {
        String a2 = this.f7320d.a(str, i2, i3, scaleType);
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        StringBuilder sb = new StringBuilder(str.length() + 12);
        sb.append("#W");
        sb.append(i2);
        sb.append("#H");
        sb.append(i3);
        sb.append("#S");
        sb.append(scaleType.ordinal());
        sb.append(str);
        return sb.toString();
    }
}
