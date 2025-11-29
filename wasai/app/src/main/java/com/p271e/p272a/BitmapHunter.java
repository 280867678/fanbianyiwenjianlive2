package com.p271e.p272a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.p271e.p272a.Downloader;
import com.p271e.p272a.NetworkRequestHandler;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.c */
/* loaded from: classes.dex */
public class BitmapHunter implements Runnable {

    /* renamed from: t */
    private static final Object f14620t = new Object();

    /* renamed from: u */
    private static final ThreadLocal<StringBuilder> f14621u = new ThreadLocal<StringBuilder>() { // from class: com.e.a.c.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    };

    /* renamed from: v */
    private static final AtomicInteger f14622v = new AtomicInteger();

    /* renamed from: w */
    private static final RequestHandler f14623w = new RequestHandler() { // from class: com.e.a.c.2
        @Override // com.p271e.p272a.RequestHandler
        /* renamed from: a */
        public boolean mo10041a(C2999w wVar) {
            return true;
        }

        @Override // com.p271e.p272a.RequestHandler
        /* renamed from: a */
        public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + wVar);
        }
    };

    /* renamed from: a */
    final int f14624a = f14622v.incrementAndGet();

    /* renamed from: b */
    final Picasso f14625b;

    /* renamed from: c */
    final C2979i f14626c;

    /* renamed from: d */
    final AbstractC2975d f14627d;

    /* renamed from: e */
    final Stats f14628e;

    /* renamed from: f */
    final String f14629f;

    /* renamed from: g */
    final C2999w f14630g;

    /* renamed from: h */
    final int f14631h;

    /* renamed from: i */
    int f14632i;

    /* renamed from: j */
    final RequestHandler f14633j;

    /* renamed from: k */
    Action f14634k;

    /* renamed from: l */
    List<Action> f14635l;

    /* renamed from: m */
    Bitmap f14636m;

    /* renamed from: n */
    Future<?> f14637n;

    /* renamed from: o */
    Picasso.EnumC2994d f14638o;

    /* renamed from: p */
    Exception f14639p;

    /* renamed from: q */
    int f14640q;

    /* renamed from: r */
    int f14641r;

    /* renamed from: s */
    Picasso.EnumC2995e f14642s;

    /* renamed from: a */
    private static boolean m10174a(boolean z, int i, int i2, int i3, int i4) {
        return !z || i > i3 || i2 > i4;
    }

    BitmapHunter(Picasso tVar, C2979i iVar, AbstractC2975d dVar, Stats aaVar, Action aVar, RequestHandler yVar) {
        this.f14625b = tVar;
        this.f14626c = iVar;
        this.f14627d = dVar;
        this.f14628e = aaVar;
        this.f14634k = aVar;
        this.f14629f = aVar.m10237e();
        this.f14630g = aVar.m10239c();
        this.f14642s = aVar.m10231k();
        this.f14631h = aVar.m10234h();
        this.f14632i = aVar.m10233i();
        this.f14633j = yVar;
        this.f14641r = yVar.mo10053a();
    }

    /* renamed from: a */
    static Bitmap m10176a(InputStream inputStream, C2999w wVar) throws IOException {
        MarkableInputStream nVar = new MarkableInputStream(inputStream);
        long a = nVar.m10114a(65536);
        BitmapFactory.Options c = RequestHandler.m10047c(wVar);
        boolean a2 = RequestHandler.m10050a(c);
        boolean c2 = C2962ae.m10187c(nVar);
        nVar.m10113a(a);
        if (c2) {
            byte[] b = C2962ae.m10189b(nVar);
            if (a2) {
                BitmapFactory.decodeByteArray(b, 0, b.length, c);
                RequestHandler.m10051a(wVar.f14772h, wVar.f14773i, c, wVar);
            }
            return BitmapFactory.decodeByteArray(b, 0, b.length, c);
        }
        if (a2) {
            BitmapFactory.decodeStream(nVar, null, c);
            RequestHandler.m10051a(wVar.f14772h, wVar.f14773i, c, wVar);
            nVar.m10113a(a);
        }
        Bitmap decodeStream = BitmapFactory.decodeStream(nVar, null, c);
        if (decodeStream != null) {
            return decodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    try {
                        m10178a(this.f14630g);
                        if (this.f14625b.f14725l) {
                            C2962ae.m10194a("Hunter", "executing", C2962ae.m10202a(this));
                        }
                        this.f14636m = m10181a();
                        if (this.f14636m == null) {
                            this.f14626c.m10134c(this);
                        } else {
                            this.f14626c.m10146a(this);
                        }
                    } catch (IOException e) {
                        this.f14639p = e;
                        this.f14626c.m10138b(this);
                    }
                } catch (Exception e2) {
                    this.f14639p = e2;
                    this.f14626c.m10134c(this);
                } catch (OutOfMemoryError e3) {
                    StringWriter stringWriter = new StringWriter();
                    this.f14628e.m10217e().m10216a(new PrintWriter(stringWriter));
                    this.f14639p = new RuntimeException(stringWriter.toString(), e3);
                    this.f14626c.m10134c(this);
                }
            } catch (Downloader.C2985b e4) {
                if (!e4.f14679a || e4.f14680b != 504) {
                    this.f14639p = e4;
                }
                this.f14626c.m10134c(this);
            } catch (NetworkRequestHandler.C2988a e5) {
                this.f14639p = e5;
                this.f14626c.m10138b(this);
            }
        } finally {
            Thread.currentThread().setName("Picasso-Idle");
        }
    }

    /* renamed from: a */
    Bitmap m10181a() throws IOException {
        Bitmap bitmap;
        if (MemoryPolicy.m10108a(this.f14631h)) {
            bitmap = this.f14627d.mo10117a(this.f14629f);
            if (bitmap != null) {
                this.f14628e.m10229a();
                this.f14638o = Picasso.EnumC2994d.MEMORY;
                if (this.f14625b.f14725l) {
                    C2962ae.m10193a("Hunter", "decoded", this.f14630g.m10077a(), "from cache");
                }
                return bitmap;
            }
        } else {
            bitmap = null;
        }
        this.f14630g.f14767c = this.f14641r == 0 ? NetworkPolicy.OFFLINE.f14710d : this.f14632i;
        RequestHandler.C3002a a = this.f14633j.mo10040a(this.f14630g, this.f14632i);
        if (a != null) {
            this.f14638o = a.m10044c();
            this.f14640q = a.m10043d();
            bitmap = a.m10046a();
            if (bitmap == null) {
                InputStream b = a.m10045b();
                try {
                    bitmap = m10176a(b, this.f14630g);
                } finally {
                    C2962ae.m10197a(b);
                }
            }
        }
        if (bitmap != null) {
            if (this.f14625b.f14725l) {
                C2962ae.m10194a("Hunter", "decoded", this.f14630g.m10077a());
            }
            this.f14628e.m10226a(bitmap);
            if (this.f14630g.m10073e() || this.f14640q != 0) {
                synchronized (f14620t) {
                    if (this.f14630g.m10072f() || this.f14640q != 0) {
                        bitmap = m10177a(this.f14630g, bitmap, this.f14640q);
                        if (this.f14625b.f14725l) {
                            C2962ae.m10194a("Hunter", "transformed", this.f14630g.m10077a());
                        }
                    }
                    if (this.f14630g.m10071g()) {
                        bitmap = m10175a(this.f14630g.f14771g, bitmap);
                        if (this.f14625b.f14725l) {
                            C2962ae.m10193a("Hunter", "transformed", this.f14630g.m10077a(), "from custom transformations");
                        }
                    }
                }
                if (bitmap != null) {
                    this.f14628e.m10221b(bitmap);
                }
            }
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10180a(Action aVar) {
        boolean z = this.f14625b.f14725l;
        C2999w wVar = aVar.f14570b;
        if (this.f14634k == null) {
            this.f14634k = aVar;
            if (z) {
                List<Action> list = this.f14635l;
                if (list == null || list.isEmpty()) {
                    C2962ae.m10193a("Hunter", "joined", wVar.m10077a(), "to empty hunter");
                } else {
                    C2962ae.m10193a("Hunter", "joined", wVar.m10077a(), C2962ae.m10201a(this, "to "));
                }
            }
        } else {
            if (this.f14635l == null) {
                this.f14635l = new ArrayList(3);
            }
            this.f14635l.add(aVar);
            if (z) {
                C2962ae.m10193a("Hunter", "joined", wVar.m10077a(), C2962ae.m10201a(this, "to "));
            }
            Picasso.EnumC2995e k = aVar.m10231k();
            if (k.ordinal() > this.f14642s.ordinal()) {
                this.f14642s = k;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10171b(Action aVar) {
        boolean z;
        if (this.f14634k == aVar) {
            this.f14634k = null;
            z = true;
        } else {
            List<Action> list = this.f14635l;
            z = list != null ? list.remove(aVar) : false;
        }
        if (z && aVar.m10231k() == this.f14642s) {
            this.f14642s = m10158o();
        }
        if (this.f14625b.f14725l) {
            C2962ae.m10193a("Hunter", "removed", aVar.f14570b.m10077a(), C2962ae.m10201a(this, "from "));
        }
    }

    /* renamed from: o */
    private Picasso.EnumC2995e m10158o() {
        Picasso.EnumC2995e eVar = Picasso.EnumC2995e.LOW;
        List<Action> list = this.f14635l;
        boolean z = true;
        boolean z2 = list != null && !list.isEmpty();
        if (this.f14634k == null && !z2) {
            z = false;
        }
        if (!z) {
            return eVar;
        }
        Action aVar = this.f14634k;
        if (aVar != null) {
            eVar = aVar.m10231k();
        }
        if (z2) {
            int size = this.f14635l.size();
            for (int i = 0; i < size; i++) {
                Picasso.EnumC2995e k = this.f14635l.get(i).m10231k();
                if (k.ordinal() > eVar.ordinal()) {
                    eVar = k;
                }
            }
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m10172b() {
        Future<?> future;
        if (this.f14634k != null) {
            return false;
        }
        List<Action> list = this.f14635l;
        return (list == null || list.isEmpty()) && (future = this.f14637n) != null && future.cancel(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m10170c() {
        Future<?> future = this.f14637n;
        return future != null && future.isCancelled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m10173a(boolean z, NetworkInfo networkInfo) {
        if (!(this.f14641r > 0)) {
            return false;
        }
        this.f14641r--;
        return this.f14633j.mo10049a(z, networkInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m10169d() {
        return this.f14633j.mo10048b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Bitmap m10168e() {
        return this.f14636m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public String m10167f() {
        return this.f14629f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m10166g() {
        return this.f14631h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public C2999w m10165h() {
        return this.f14630g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public Action m10164i() {
        return this.f14634k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Picasso m10163j() {
        return this.f14625b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public List<Action> m10162k() {
        return this.f14635l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public Exception m10161l() {
        return this.f14639p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public Picasso.EnumC2994d m10160m() {
        return this.f14638o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public Picasso.EnumC2995e m10159n() {
        return this.f14642s;
    }

    /* renamed from: a */
    static void m10178a(C2999w wVar) {
        String c = wVar.m10075c();
        StringBuilder sb = f14621u.get();
        sb.ensureCapacity(c.length() + 8);
        sb.replace(8, sb.length(), c);
        Thread.currentThread().setName(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static BitmapHunter m10179a(Picasso tVar, C2979i iVar, AbstractC2975d dVar, Stats aaVar, Action aVar) {
        C2999w c = aVar.m10239c();
        List<RequestHandler> a = tVar.m10101a();
        int size = a.size();
        for (int i = 0; i < size; i++) {
            RequestHandler yVar = a.get(i);
            if (yVar.mo10041a(c)) {
                return new BitmapHunter(tVar, iVar, dVar, aaVar, aVar, yVar);
            }
        }
        return new BitmapHunter(tVar, iVar, dVar, aaVar, aVar, f14623w);
    }

    /* renamed from: a */
    static Bitmap m10175a(List<AbstractC2959ac> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            final AbstractC2959ac acVar = list.get(i);
            try {
                Bitmap a = acVar.m10214a(bitmap);
                if (a == null) {
                    final StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(acVar.m10215a());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    for (AbstractC2959ac acVar2 : list) {
                        sb.append(acVar2.m10215a());
                        sb.append('\n');
                    }
                    Picasso.f14714a.post(new Runnable() { // from class: com.e.a.c.4
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new NullPointerException(sb.toString());
                        }
                    });
                    return null;
                } else if (a == bitmap && bitmap.isRecycled()) {
                    Picasso.f14714a.post(new Runnable() { // from class: com.e.a.c.5
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + AbstractC2959ac.this.m10215a() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                } else if (a == bitmap || bitmap.isRecycled()) {
                    i++;
                    bitmap = a;
                } else {
                    Picasso.f14714a.post(new Runnable() { // from class: com.e.a.c.6
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + AbstractC2959ac.this.m10215a() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
            } catch (RuntimeException e) {
                Picasso.f14714a.post(new Runnable() { // from class: com.e.a.c.3
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new RuntimeException("Transformation " + AbstractC2959ac.this.m10215a() + " crashed with exception.", e);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static android.graphics.Bitmap m10177a(com.p271e.p272a.C2999w r13, android.graphics.Bitmap r14, int r15) {
        /*
            Method dump skipped, instructions count: 198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p271e.p272a.BitmapHunter.m10177a(com.e.a.w, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }
}
