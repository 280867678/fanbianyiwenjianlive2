package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.i;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: AsyncListDiffer.java */
/* loaded from: classes.dex */
public class d<T> {
    private static final Executor h = new c();

    /* renamed from: a  reason: collision with root package name */
    private final t f1630a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f1631b;

    /* renamed from: c  reason: collision with root package name */
    Executor f1632c;

    /* renamed from: d  reason: collision with root package name */
    private final List<b<T>> f1633d;
    @Nullable
    private List<T> e;
    @NonNull
    private List<T> f;
    int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncListDiffer.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ List o0;
        final /* synthetic */ List p0;
        final /* synthetic */ int q0;
        final /* synthetic */ Runnable r0;

        /* compiled from: AsyncListDiffer.java */
        /* renamed from: androidx.recyclerview.widget.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0049a extends i.b {
            C0049a() {
            }

            @Override // androidx.recyclerview.widget.i.b
            public int a() {
                return a.this.p0.size();
            }

            @Override // androidx.recyclerview.widget.i.b
            public int b() {
                return a.this.o0.size();
            }

            @Override // androidx.recyclerview.widget.i.b
            @Nullable
            public Object c(int i, int i2) {
                Object obj = a.this.o0.get(i);
                Object obj2 = a.this.p0.get(i2);
                if (obj != null && obj2 != null) {
                    return d.this.f1631b.b().c(obj, obj2);
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.i.b
            public boolean a(int i, int i2) {
                Object obj = a.this.o0.get(i);
                Object obj2 = a.this.p0.get(i2);
                if (obj != null && obj2 != null) {
                    return d.this.f1631b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.i.b
            public boolean b(int i, int i2) {
                Object obj = a.this.o0.get(i);
                Object obj2 = a.this.p0.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return d.this.f1631b.b().b(obj, obj2);
            }
        }

        /* compiled from: AsyncListDiffer.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ i.e o0;

            b(i.e eVar) {
                this.o0 = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.g == aVar.q0) {
                    dVar.a(aVar.p0, this.o0, aVar.r0);
                }
            }
        }

        a(List list, List list2, int i, Runnable runnable) {
            this.o0 = list;
            this.p0 = list2;
            this.q0 = i;
            this.r0 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1632c.execute(new b(i.a(new C0049a())));
        }
    }

    /* compiled from: AsyncListDiffer.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    /* compiled from: AsyncListDiffer.java */
    /* loaded from: classes.dex */
    private static class c implements Executor {
        final Handler o0 = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.o0.post(runnable);
        }
    }

    public d(@NonNull RecyclerView.Adapter adapter, @NonNull i.f<T> fVar) {
        this(new androidx.recyclerview.widget.b(adapter), new c.a(fVar).a());
    }

    private void b(@NonNull List<T> list, @Nullable Runnable runnable) {
        for (b<T> bVar : this.f1633d) {
            bVar.a(list, this.f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @NonNull
    public List<T> a() {
        return this.f;
    }

    public void a(@Nullable List<T> list) {
        a(list, null);
    }

    public void a(@Nullable List<T> list, @Nullable Runnable runnable) {
        int i = this.g + 1;
        this.g = i;
        List<T> list2 = this.e;
        if (list != list2) {
            List<T> list3 = this.f;
            if (list == null) {
                int size = list2.size();
                this.e = null;
                this.f = Collections.emptyList();
                this.f1630a.c(0, size);
                b(list3, runnable);
            } else if (list2 == null) {
                this.e = list;
                this.f = Collections.unmodifiableList(list);
                this.f1630a.b(0, list.size());
                b(list3, runnable);
            } else {
                this.f1631b.a().execute(new a(list2, list, i, runnable));
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public d(@NonNull t tVar, @NonNull androidx.recyclerview.widget.c<T> cVar) {
        this.f1633d = new CopyOnWriteArrayList();
        this.f = Collections.emptyList();
        this.f1630a = tVar;
        this.f1631b = cVar;
        if (cVar.c() != null) {
            this.f1632c = cVar.c();
        } else {
            this.f1632c = h;
        }
    }

    public void b(@NonNull b<T> bVar) {
        this.f1633d.remove(bVar);
    }

    void a(@NonNull List<T> list, @NonNull i.e eVar, @Nullable Runnable runnable) {
        List<T> list2 = this.f;
        this.e = list;
        this.f = Collections.unmodifiableList(list);
        eVar.a(this.f1630a);
        b(list2, runnable);
    }

    public void a(@NonNull b<T> bVar) {
        this.f1633d.add(bVar);
    }
}
