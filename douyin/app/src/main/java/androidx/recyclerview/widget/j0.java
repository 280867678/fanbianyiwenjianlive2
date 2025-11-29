package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.i.h;
import androidx.recyclerview.widget.RecyclerView;
import b.b.f;
import b.b.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewInfoStore.java */
/* loaded from: classes.dex */
public class j0 {

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f1709c = false;
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final i<RecyclerView.a0, a> f1710a = new i<>();
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final f<RecyclerView.a0> f1711b = new f<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(RecyclerView.a0 a0Var);

        void a(RecyclerView.a0 a0Var, @Nullable RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2);

        void b(RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @Nullable RecyclerView.ItemAnimator.c cVar2);

        void c(RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f1710a.clear();
        this.f1711b.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(RecyclerView.a0 a0Var) {
        a aVar = this.f1710a.get(a0Var);
        return (aVar == null || (aVar.f1713a & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = this.f1710a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f1710a.put(a0Var, aVar);
        }
        aVar.f1714b = cVar;
        aVar.f1713a |= 4;
    }

    public void d(RecyclerView.a0 a0Var) {
        g(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public RecyclerView.ItemAnimator.c e(RecyclerView.a0 a0Var) {
        return a(a0Var, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public RecyclerView.ItemAnimator.c f(RecyclerView.a0 a0Var) {
        return a(a0Var, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(RecyclerView.a0 a0Var) {
        a aVar = this.f1710a.get(a0Var);
        if (aVar != null) {
            aVar.f1713a &= -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(RecyclerView.a0 a0Var) {
        int e = this.f1711b.e() - 1;
        while (true) {
            if (e < 0) {
                break;
            } else if (a0Var == this.f1711b.c(e)) {
                this.f1711b.b(e);
                break;
            } else {
                e--;
            }
        }
        a remove = this.f1710a.remove(a0Var);
        if (remove != null) {
            a.a(remove);
        }
    }

    private RecyclerView.ItemAnimator.c a(RecyclerView.a0 a0Var, int i) {
        a d2;
        RecyclerView.ItemAnimator.c cVar;
        int a2 = this.f1710a.a(a0Var);
        if (a2 >= 0 && (d2 = this.f1710a.d(a2)) != null) {
            int i2 = d2.f1713a;
            if ((i2 & i) != 0) {
                d2.f1713a = (~i) & i2;
                if (i == 4) {
                    cVar = d2.f1714b;
                } else if (i == 8) {
                    cVar = d2.f1715c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((d2.f1713a & 12) == 0) {
                    this.f1710a.c(a2);
                    a.a(d2);
                }
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = this.f1710a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f1710a.put(a0Var, aVar);
        }
        aVar.f1715c = cVar;
        aVar.f1713a |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d  reason: collision with root package name */
        static final int f1712d = 1;
        static final int e = 2;
        static final int f = 4;
        static final int g = 8;
        static final int h = 3;
        static final int i = 12;
        static final int j = 14;
        static h.a<a> k = new h.b(20);

        /* renamed from: a  reason: collision with root package name */
        int f1713a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        RecyclerView.ItemAnimator.c f1714b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        RecyclerView.ItemAnimator.c f1715c;

        private a() {
        }

        static void a(a aVar) {
            aVar.f1713a = 0;
            aVar.f1714b = null;
            aVar.f1715c = null;
            k.a(aVar);
        }

        static a b() {
            a a2 = k.a();
            return a2 == null ? new a() : a2;
        }

        static void a() {
            do {
            } while (k.a() != null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(RecyclerView.a0 a0Var) {
        a aVar = this.f1710a.get(a0Var);
        return (aVar == null || (aVar.f1713a & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        a.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, RecyclerView.a0 a0Var) {
        this.f1711b.c(j, a0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = this.f1710a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f1710a.put(a0Var, aVar);
        }
        aVar.f1713a |= 2;
        aVar.f1714b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.a0 a(long j) {
        return this.f1711b.c(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.a0 a0Var) {
        a aVar = this.f1710a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f1710a.put(a0Var, aVar);
        }
        aVar.f1713a |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b bVar) {
        for (int size = this.f1710a.size() - 1; size >= 0; size--) {
            RecyclerView.a0 b2 = this.f1710a.b(size);
            a c2 = this.f1710a.c(size);
            int i = c2.f1713a;
            if ((i & 3) == 3) {
                bVar.a(b2);
            } else if ((i & 1) != 0) {
                RecyclerView.ItemAnimator.c cVar = c2.f1714b;
                if (cVar == null) {
                    bVar.a(b2);
                } else {
                    bVar.b(b2, cVar, c2.f1715c);
                }
            } else if ((i & 14) == 14) {
                bVar.a(b2, c2.f1714b, c2.f1715c);
            } else if ((i & 12) == 12) {
                bVar.c(b2, c2.f1714b, c2.f1715c);
            } else if ((i & 4) != 0) {
                bVar.b(b2, c2.f1714b, null);
            } else if ((i & 8) != 0) {
                bVar.a(b2, c2.f1714b, c2.f1715c);
            }
            a.a(c2);
        }
    }
}
