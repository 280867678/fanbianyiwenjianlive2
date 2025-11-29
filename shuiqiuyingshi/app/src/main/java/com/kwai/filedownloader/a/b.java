package com.kwai.filedownloader.a;

import android.util.SparseArray;
import com.kwai.filedownloader.a.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class b implements com.kwai.filedownloader.a.a {

    /* renamed from: a  reason: collision with root package name */
    final SparseArray<com.kwai.filedownloader.c.c> f3824a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    final SparseArray<List<com.kwai.filedownloader.c.a>> f3825b = new SparseArray<>();

    /* loaded from: classes6.dex */
    class a implements a.AbstractC0327a {
        a() {
        }

        @Override // com.kwai.filedownloader.a.a.AbstractC0327a
        public final void a() {
        }

        @Override // com.kwai.filedownloader.a.a.AbstractC0327a
        public final void a(int i, com.kwai.filedownloader.c.c cVar) {
        }

        @Override // com.kwai.filedownloader.a.a.AbstractC0327a
        public final void a(com.kwai.filedownloader.c.c cVar) {
        }

        @Override // java.lang.Iterable
        public final Iterator<com.kwai.filedownloader.c.c> iterator() {
            return new C0328b();
        }
    }

    /* renamed from: com.kwai.filedownloader.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    class C0328b implements Iterator<com.kwai.filedownloader.c.c> {
        C0328b() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final /* bridge */ /* synthetic */ com.kwai.filedownloader.c.c next() {
            return null;
        }

        @Override // java.util.Iterator
        public final void remove() {
        }
    }

    private void b(com.kwai.filedownloader.c.c cVar) {
        synchronized (this.f3824a) {
            this.f3824a.put(cVar.a(), cVar);
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a() {
        synchronized (this.f3824a) {
            this.f3824a.clear();
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, int i2) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, int i2, long j) {
        List<com.kwai.filedownloader.c.a> list;
        synchronized (this.f3825b) {
            list = this.f3825b.get(i);
        }
        if (list == null) {
            return;
        }
        for (com.kwai.filedownloader.c.a aVar : list) {
            if (aVar.b() == i2) {
                aVar.b(j);
                return;
            }
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, long j) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, long j, String str, String str2) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, String str, long j, long j2, int i2) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, Throwable th) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, Throwable th, long j) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(com.kwai.filedownloader.c.a aVar) {
        List<com.kwai.filedownloader.c.a> list;
        try {
            int a2 = aVar.a();
            synchronized (this.f3825b) {
                list = this.f3825b.get(a2);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f3825b.put(a2, list);
                }
            }
            list.add(aVar);
        } catch (Exception unused) {
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(com.kwai.filedownloader.c.c cVar) {
        if (cVar == null) {
            com.kwai.filedownloader.e.d.d(this, "update but model == null!", new Object[0]);
        } else if (b(cVar.a()) == null) {
            b(cVar);
        } else {
            synchronized (this.f3824a) {
                this.f3824a.remove(cVar.a());
                this.f3824a.put(cVar.a(), cVar);
            }
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final a.AbstractC0327a b() {
        return new a();
    }

    @Override // com.kwai.filedownloader.a.a
    public final com.kwai.filedownloader.c.c b(int i) {
        com.kwai.filedownloader.c.c cVar;
        synchronized (this.f3824a) {
            cVar = this.f3824a.get(i);
        }
        return cVar;
    }

    @Override // com.kwai.filedownloader.a.a
    public final void b(int i, long j) {
        e(i);
    }

    @Override // com.kwai.filedownloader.a.a
    public final List<com.kwai.filedownloader.c.a> c(int i) {
        List<com.kwai.filedownloader.c.a> list;
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (this.f3825b) {
                list = this.f3825b.get(i);
            }
            if (list != null) {
                arrayList.addAll(list);
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void c(int i, long j) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void d(int i) {
        try {
            synchronized (this.f3825b) {
                this.f3825b.remove(i);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final boolean e(int i) {
        synchronized (this.f3824a) {
            this.f3824a.remove(i);
        }
        return true;
    }

    @Override // com.kwai.filedownloader.a.a
    public final void f(int i) {
    }
}
