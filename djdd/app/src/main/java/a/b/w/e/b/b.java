package a.b.w.e.b;

import a.b.a.g0;
import a.b.a.h0;
import a.b.w.e.b.a;
import a.b.w.g.d;
import a.b.w.g.e;
import android.os.Handler;
import android.os.Looper;
import android.support.v7.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: AsyncListDiffer.java */
/* loaded from: classes.dex */
public class b<T> {

    /* renamed from: g  reason: collision with root package name */
    private static final Executor f728g = new ExecutorC0044b();

    /* renamed from: a  reason: collision with root package name */
    private final e f729a;

    /* renamed from: b  reason: collision with root package name */
    final a.b.w.e.b.a<T> f730b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f731c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private List<T> f732d;
    @g0

    /* renamed from: e  reason: collision with root package name */
    private List<T> f733e;

    /* renamed from: f  reason: collision with root package name */
    int f734f;

    /* compiled from: AsyncListDiffer.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f735a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f736b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f737c;

        /* compiled from: AsyncListDiffer.java */
        /* renamed from: a.b.w.e.b.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0042a extends d.b {
            C0042a() {
            }

            @Override // a.b.w.g.d.b
            public int a() {
                return a.this.f736b.size();
            }

            @Override // a.b.w.g.d.b
            public int b() {
                return a.this.f735a.size();
            }

            @Override // a.b.w.g.d.b
            @h0
            public Object c(int i2, int i3) {
                Object obj = a.this.f735a.get(i2);
                Object obj2 = a.this.f736b.get(i3);
                if (obj != null && obj2 != null) {
                    return b.this.f730b.b().c(obj, obj2);
                }
                throw new AssertionError();
            }

            @Override // a.b.w.g.d.b
            public boolean a(int i2, int i3) {
                Object obj = a.this.f735a.get(i2);
                Object obj2 = a.this.f736b.get(i3);
                if (obj != null && obj2 != null) {
                    return b.this.f730b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // a.b.w.g.d.b
            public boolean b(int i2, int i3) {
                Object obj = a.this.f735a.get(i2);
                Object obj2 = a.this.f736b.get(i3);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return b.this.f730b.b().b(obj, obj2);
            }
        }

        /* compiled from: AsyncListDiffer.java */
        /* renamed from: a.b.w.e.b.b$a$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0043b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d.c f740a;

            RunnableC0043b(d.c cVar) {
                this.f740a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                b bVar = b.this;
                if (bVar.f734f == aVar.f737c) {
                    bVar.a(aVar.f736b, this.f740a);
                }
            }
        }

        a(List list, List list2, int i2) {
            this.f735a = list;
            this.f736b = list2;
            this.f737c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f731c.execute(new RunnableC0043b(d.a(new C0042a())));
        }
    }

    /* compiled from: AsyncListDiffer.java */
    /* renamed from: a.b.w.e.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class ExecutorC0044b implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final Handler f742a = new Handler(Looper.getMainLooper());

        ExecutorC0044b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@g0 Runnable runnable) {
            this.f742a.post(runnable);
        }
    }

    public b(@g0 RecyclerView.g gVar, @g0 d.AbstractC0046d<T> dVar) {
        this(new a.b.w.g.a(gVar), new a.C0041a(dVar).a());
    }

    @g0
    public List<T> a() {
        return this.f733e;
    }

    public void a(@h0 List<T> list) {
        int i2 = this.f734f + 1;
        this.f734f = i2;
        List<T> list2 = this.f732d;
        if (list != list2) {
            if (list == null) {
                int size = list2.size();
                this.f732d = null;
                this.f733e = Collections.emptyList();
                this.f729a.c(0, size);
            } else if (list2 == null) {
                this.f732d = list;
                this.f733e = Collections.unmodifiableList(list);
                this.f729a.b(0, list.size());
            } else {
                this.f730b.a().execute(new a(list2, list, i2));
            }
        }
    }

    public b(@g0 e eVar, @g0 a.b.w.e.b.a<T> aVar) {
        this.f733e = Collections.emptyList();
        this.f729a = eVar;
        this.f730b = aVar;
        if (aVar.c() != null) {
            this.f731c = aVar.c();
        } else {
            this.f731c = f728g;
        }
    }

    void a(@g0 List<T> list, @g0 d.c cVar) {
        this.f732d = list;
        this.f733e = Collections.unmodifiableList(list);
        cVar.a(this.f729a);
    }
}
