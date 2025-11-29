package com.p271e.p272a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import com.p271e.p272a.Action;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* renamed from: com.e.a.t */
/* loaded from: classes.dex */
public class Picasso {

    /* renamed from: a */
    static final Handler f14714a = new Handler(Looper.getMainLooper()) { // from class: com.e.a.t.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 3) {
                int i2 = 0;
                if (i == 8) {
                    List list = (List) message.obj;
                    int size = list.size();
                    while (i2 < size) {
                        BitmapHunter cVar = (BitmapHunter) list.get(i2);
                        cVar.f14625b.m10094a(cVar);
                        i2++;
                    }
                } else if (i == 13) {
                    List list2 = (List) message.obj;
                    int size2 = list2.size();
                    while (i2 < size2) {
                        Action aVar = (Action) list2.get(i2);
                        aVar.f14569a.m10088c(aVar);
                        i2++;
                    }
                } else {
                    throw new AssertionError("Unknown handler message received: " + message.what);
                }
            } else {
                Action aVar2 = (Action) message.obj;
                if (aVar2.m10232j().f14725l) {
                    C2962ae.m10193a("Main", "canceled", aVar2.f14570b.m10077a(), "target got garbage collected");
                }
                aVar2.f14569a.m10091a(aVar2.m10238d());
            }
        }
    };

    /* renamed from: b */
    static volatile Picasso f14715b = null;

    /* renamed from: c */
    final Context f14716c;

    /* renamed from: d */
    final C2979i f14717d;

    /* renamed from: e */
    final AbstractC2975d f14718e;

    /* renamed from: f */
    final Stats f14719f;

    /* renamed from: g */
    final Map<Object, Action> f14720g;

    /* renamed from: h */
    final Map<ImageView, DeferredRequestCreator> f14721h;

    /* renamed from: i */
    final ReferenceQueue<Object> f14722i;

    /* renamed from: j */
    final Bitmap.Config f14723j;

    /* renamed from: k */
    boolean f14724k;

    /* renamed from: l */
    volatile boolean f14725l;

    /* renamed from: m */
    boolean f14726m;

    /* renamed from: n */
    private final AbstractC2993c f14727n;

    /* renamed from: o */
    private final AbstractC2996f f14728o;

    /* renamed from: p */
    private final C2991b f14729p;

    /* renamed from: q */
    private final List<RequestHandler> f14730q;

    /* compiled from: Picasso.java */
    /* renamed from: com.e.a.t$c */
    /* loaded from: classes.dex */
    public interface AbstractC2993c {
        /* renamed from: a */
        void m10086a(Picasso tVar, Uri uri, Exception exc);
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.e.a.t$e */
    /* loaded from: classes.dex */
    public enum EnumC2995e {
        LOW,
        NORMAL,
        HIGH
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.e.a.t$f */
    /* loaded from: classes.dex */
    public interface AbstractC2996f {

        /* renamed from: a */
        public static final AbstractC2996f f14754a = new AbstractC2996f() { // from class: com.e.a.t.f.1
            @Override // com.p271e.p272a.Picasso.AbstractC2996f
            /* renamed from: a */
            public C2999w mo10085a(C2999w wVar) {
                return wVar;
            }
        };

        /* renamed from: a */
        C2999w mo10085a(C2999w wVar);
    }

    Picasso(Context context, C2979i iVar, AbstractC2975d dVar, AbstractC2993c cVar, AbstractC2996f fVar, List<RequestHandler> list, Stats aaVar, Bitmap.Config config, boolean z, boolean z2) {
        this.f14716c = context;
        this.f14717d = iVar;
        this.f14718e = dVar;
        this.f14727n = cVar;
        this.f14728o = fVar;
        this.f14723j = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new ResourceRequestHandler(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new ContactsPhotoRequestHandler(context));
        arrayList.add(new MediaStoreRequestHandler(context));
        arrayList.add(new ContentStreamRequestHandler(context));
        arrayList.add(new AssetRequestHandler(context));
        arrayList.add(new FileRequestHandler(context));
        arrayList.add(new NetworkRequestHandler(iVar.f14658d, aaVar));
        this.f14730q = Collections.unmodifiableList(arrayList);
        this.f14719f = aaVar;
        this.f14720g = new WeakHashMap();
        this.f14721h = new WeakHashMap();
        this.f14724k = z;
        this.f14725l = z2;
        this.f14722i = new ReferenceQueue<>();
        this.f14729p = new C2991b(this.f14722i, f14714a);
        this.f14729p.start();
    }

    /* renamed from: a */
    public void m10097a(ImageView imageView) {
        m10091a((Object) imageView);
    }

    /* renamed from: a */
    public RequestCreator m10098a(Uri uri) {
        return new RequestCreator(this, uri, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<RequestHandler> m10101a() {
        return this.f14730q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2999w m10092a(C2999w wVar) {
        C2999w a = this.f14728o.mo10085a(wVar);
        if (a != null) {
            return a;
        }
        throw new IllegalStateException("Request transformer " + this.f14728o.getClass().getCanonicalName() + " returned null for " + wVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10096a(ImageView imageView, DeferredRequestCreator hVar) {
        this.f14721h.put(imageView, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10095a(Action aVar) {
        Object d = aVar.m10238d();
        if (!(d == null || this.f14720g.get(d) == aVar)) {
            m10091a(d);
            this.f14720g.put(d, aVar);
        }
        m10089b(aVar);
    }

    /* renamed from: b */
    void m10089b(Action aVar) {
        this.f14717d.m10148a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Bitmap m10090a(String str) {
        Bitmap a = this.f14718e.mo10117a(str);
        if (a != null) {
            this.f14719f.m10229a();
        } else {
            this.f14719f.m10223b();
        }
        return a;
    }

    /* renamed from: a */
    void m10094a(BitmapHunter cVar) {
        Action i = cVar.m10164i();
        List<Action> k = cVar.m10162k();
        boolean z = true;
        boolean z2 = k != null && !k.isEmpty();
        if (i == null && !z2) {
            z = false;
        }
        if (z) {
            Uri uri = cVar.m10165h().f14768d;
            Exception l = cVar.m10161l();
            Bitmap e = cVar.m10168e();
            EnumC2994d m = cVar.m10160m();
            if (i != null) {
                m10099a(e, m, i);
            }
            if (z2) {
                int size = k.size();
                for (int i2 = 0; i2 < size; i2++) {
                    m10099a(e, m, k.get(i2));
                }
            }
            AbstractC2993c cVar2 = this.f14727n;
            if (!(cVar2 == null || l == null)) {
                cVar2.m10086a(this, uri, l);
            }
        }
    }

    /* renamed from: c */
    void m10088c(Action aVar) {
        Bitmap a = MemoryPolicy.m10108a(aVar.f14573e) ? m10090a(aVar.m10237e()) : null;
        if (a != null) {
            m10099a(a, EnumC2994d.MEMORY, aVar);
            if (this.f14725l) {
                String a2 = aVar.f14570b.m10077a();
                C2962ae.m10193a("Main", "completed", a2, "from " + EnumC2994d.MEMORY);
                return;
            }
            return;
        }
        m10095a(aVar);
        if (this.f14725l) {
            C2962ae.m10194a("Main", "resumed", aVar.f14570b.m10077a());
        }
    }

    /* renamed from: a */
    private void m10099a(Bitmap bitmap, EnumC2994d dVar, Action aVar) {
        if (!aVar.m10236f()) {
            if (!aVar.m10235g()) {
                this.f14720g.remove(aVar.m10238d());
            }
            if (bitmap == null) {
                aVar.mo10122a();
                if (this.f14725l) {
                    C2962ae.m10194a("Main", "errored", aVar.f14570b.m10077a());
                }
            } else if (dVar != null) {
                aVar.mo10121a(bitmap, dVar);
                if (this.f14725l) {
                    String a = aVar.f14570b.m10077a();
                    C2962ae.m10193a("Main", "completed", a, "from " + dVar);
                }
            } else {
                throw new AssertionError("LoadedFrom cannot be null.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10091a(Object obj) {
        C2962ae.m10209a();
        Action remove = this.f14720g.remove(obj);
        if (remove != null) {
            remove.mo10120b();
            this.f14717d.m10139b(remove);
        }
        if (obj instanceof ImageView) {
            DeferredRequestCreator remove2 = this.f14721h.remove((ImageView) obj);
            if (remove2 != null) {
                remove2.m10151a();
            }
        }
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.e.a.t$b */
    /* loaded from: classes.dex */
    private static class C2991b extends Thread {

        /* renamed from: a */
        private final ReferenceQueue<Object> f14741a;

        /* renamed from: b */
        private final Handler f14742b;

        C2991b(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.f14741a = referenceQueue;
            this.f14742b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    Action.C2956a aVar = (Action.C2956a) this.f14741a.remove(1000L);
                    Message obtainMessage = this.f14742b.obtainMessage();
                    if (aVar != null) {
                        obtainMessage.what = 3;
                        obtainMessage.obj = aVar.f14581a;
                        this.f14742b.sendMessage(obtainMessage);
                    } else {
                        obtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    this.f14742b.post(new Runnable() { // from class: com.e.a.t.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new RuntimeException(e);
                        }
                    });
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static Picasso m10100a(Context context) {
        if (f14715b == null) {
            synchronized (Picasso.class) {
                if (f14715b == null) {
                    f14715b = new C2990a(context).m10087a();
                }
            }
        }
        return f14715b;
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.e.a.t$a */
    /* loaded from: classes.dex */
    public static class C2990a {

        /* renamed from: a */
        private final Context f14731a;

        /* renamed from: b */
        private Downloader f14732b;

        /* renamed from: c */
        private ExecutorService f14733c;

        /* renamed from: d */
        private AbstractC2975d f14734d;

        /* renamed from: e */
        private AbstractC2993c f14735e;

        /* renamed from: f */
        private AbstractC2996f f14736f;

        /* renamed from: g */
        private List<RequestHandler> f14737g;

        /* renamed from: h */
        private Bitmap.Config f14738h;

        /* renamed from: i */
        private boolean f14739i;

        /* renamed from: j */
        private boolean f14740j;

        public C2990a(Context context) {
            if (context != null) {
                this.f14731a = context.getApplicationContext();
                return;
            }
            throw new IllegalArgumentException("Context must not be null.");
        }

        /* renamed from: a */
        public Picasso m10087a() {
            Context context = this.f14731a;
            if (this.f14732b == null) {
                this.f14732b = C2962ae.m10208a(context);
            }
            if (this.f14734d == null) {
                this.f14734d = new C2986m(context);
            }
            if (this.f14733c == null) {
                this.f14733c = new PicassoExecutorService();
            }
            if (this.f14736f == null) {
                this.f14736f = AbstractC2996f.f14754a;
            }
            Stats aaVar = new Stats(this.f14734d);
            return new Picasso(context, new C2979i(context, this.f14733c, Picasso.f14714a, this.f14732b, this.f14734d, aaVar), this.f14734d, this.f14735e, this.f14736f, this.f14737g, aaVar, this.f14738h, this.f14739i, this.f14740j);
        }
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.e.a.t$d */
    /* loaded from: classes.dex */
    public enum EnumC2994d {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);
        

        /* renamed from: d */
        final int f14749d;

        EnumC2994d(int i) {
            this.f14749d = i;
        }
    }
}
