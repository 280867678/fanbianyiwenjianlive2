package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.z;
import com.google.android.exoplayer2.u;
import com.google.android.exoplayer2.util.b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ConcatenatingMediaSource.java */
/* loaded from: classes.dex */
public class h extends com.google.android.exoplayer2.source.e<f> implements u.b {
    private static final int I0 = 0;
    private static final int J0 = 1;
    private static final int K0 = 2;
    private static final int L0 = 3;
    private static final int M0 = 4;
    private static final int N0 = 5;
    private static final int O0 = 6;
    private final List<e> A0;
    private final boolean B0;
    private final a0.c C0;
    private com.google.android.exoplayer2.g D0;
    private boolean E0;
    private z F0;
    private int G0;
    private int H0;
    private final List<f> w0;
    private final List<f> x0;
    private final f y0;
    private final Map<r, f> z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b extends com.google.android.exoplayer2.source.a {
        private final int e;
        private final int f;
        private final int[] g;
        private final int[] h;
        private final a0[] i;
        private final Object[] j;
        private final HashMap<Object, Integer> k = new HashMap<>();

        public b(Collection<f> collection, int i, int i2, z zVar, boolean z) {
            super(z, zVar);
            this.e = i;
            this.f = i2;
            int size = collection.size();
            this.g = new int[size];
            this.h = new int[size];
            this.i = new a0[size];
            this.j = new Object[size];
            int i3 = 0;
            for (f fVar : collection) {
                this.i[i3] = fVar.q0;
                this.g[i3] = fVar.t0;
                this.h[i3] = fVar.s0;
                Object[] objArr = this.j;
                objArr[i3] = fVar.p0;
                HashMap<Object, Integer> hashMap = this.k;
                Object obj = objArr[i3];
                i3++;
                hashMap.put(obj, Integer.valueOf(i3));
            }
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int a(int i) {
            return b0.a(this.g, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int b(int i) {
            return b0.a(this.h, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.a
        protected Object c(int i) {
            return this.j[i];
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int d(int i) {
            return this.g[i];
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int e(int i) {
            return this.h[i];
        }

        @Override // com.google.android.exoplayer2.source.a
        protected a0 f(int i) {
            return this.i[i];
        }

        @Override // com.google.android.exoplayer2.a0
        public int a() {
            return this.f;
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int b(Object obj) {
            Integer num = this.k.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.a0
        public int b() {
            return this.e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class c extends p {

        /* renamed from: d  reason: collision with root package name */
        private static final Object f5216d = new Object();
        private static final a0.b e = new a0.b();
        private static final d f = new d();

        /* renamed from: c  reason: collision with root package name */
        private final Object f5217c;

        public c() {
            this(f, null);
        }

        public c a(a0 a0Var) {
            return new c(a0Var, (this.f5217c != null || a0Var.a() <= 0) ? this.f5217c : a0Var.a(0, e, true).f4445b);
        }

        public a0 d() {
            return this.f5280b;
        }

        private c(a0 a0Var, Object obj) {
            super(a0Var);
            this.f5217c = obj;
        }

        @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
        public a0.b a(int i, a0.b bVar, boolean z) {
            this.f5280b.a(i, bVar, z);
            if (b0.a(bVar.f4445b, this.f5217c)) {
                bVar.f4445b = f5216d;
            }
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
        public int a(Object obj) {
            a0 a0Var = this.f5280b;
            if (f5216d.equals(obj)) {
                obj = this.f5217c;
            }
            return a0Var.a(obj);
        }
    }

    /* compiled from: ConcatenatingMediaSource.java */
    /* loaded from: classes.dex */
    private static final class d extends a0 {
        private d() {
        }

        @Override // com.google.android.exoplayer2.a0
        public int a() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.a0
        public int a(Object obj) {
            return obj == null ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.a0
        public a0.c a(int i, a0.c cVar, boolean z, long j) {
            long j2 = 0;
            if (j > 0) {
                j2 = C.f4435b;
            }
            return cVar.a(null, C.f4435b, C.f4435b, false, true, j2, C.f4435b, 0, 0, 0L);
        }

        @Override // com.google.android.exoplayer2.a0
        public int b() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.a0
        public a0.b a(int i, a0.b bVar, boolean z) {
            return bVar.a(null, null, 0, C.f4435b, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final Handler f5218a;

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f5219b;

        public e(Runnable runnable) {
            this.f5219b = runnable;
            this.f5218a = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        }

        public void a() {
            this.f5218a.post(this.f5219b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class g<T> {

        /* renamed from: a  reason: collision with root package name */
        public final int f5220a;

        /* renamed from: b  reason: collision with root package name */
        public final T f5221b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final e f5222c;

        public g(int i, T t, @Nullable Runnable runnable) {
            this.f5220a = i;
            this.f5222c = runnable != null ? new e(runnable) : null;
            this.f5221b = t;
        }
    }

    public h() {
        this(false, (z) new z.a(0));
    }

    private int d(int i) {
        f fVar = this.y0;
        fVar.t0 = i;
        int binarySearch = Collections.binarySearch(this.x0, fVar);
        if (binarySearch < 0) {
            return (-binarySearch) - 2;
        }
        while (binarySearch < this.x0.size() - 1) {
            int i2 = binarySearch + 1;
            if (this.x0.get(i2).t0 != i) {
                break;
            }
            binarySearch = i2;
        }
        return binarySearch;
    }

    private void e(int i) {
        f remove = this.x0.remove(i);
        c cVar = remove.q0;
        a(i, -1, -cVar.b(), -cVar.a());
        remove.v0 = true;
        if (remove.w0.isEmpty()) {
            a((h) remove);
        }
    }

    private void o() {
        for (int size = this.x0.size() - 1; size >= 0; size--) {
            e(size);
        }
    }

    private void p() {
        this.E0 = false;
        List emptyList = this.A0.isEmpty() ? Collections.emptyList() : new ArrayList(this.A0);
        this.A0.clear();
        a(new b(this.x0, this.G0, this.H0, this.F0, this.B0), (Object) null);
        if (!emptyList.isEmpty()) {
            this.D0.a((u.b) this).a(6).a(emptyList).l();
        }
    }

    public final synchronized s b(int i) {
        return this.w0.get(i).o0;
    }

    public final synchronized void c(int i) {
        a(i, (Runnable) null);
    }

    public final synchronized void m() {
        a((Runnable) null);
    }

    public final synchronized int n() {
        return this.w0.size();
    }

    public h(boolean z) {
        this(z, new z.a(0));
    }

    private void b(int i, Collection<f> collection) {
        for (f fVar : collection) {
            i++;
            a(i, fVar);
        }
    }

    public h(boolean z, z zVar) {
        this(z, zVar, new s[0]);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public final void c() {
        super.c();
        this.x0.clear();
        this.D0 = null;
        this.F0 = this.F0.d();
        this.G0 = 0;
        this.H0 = 0;
    }

    public h(s... sVarArr) {
        this(false, sVarArr);
    }

    private void b(int i, int i2) {
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        int i3 = this.x0.get(min).s0;
        int i4 = this.x0.get(min).t0;
        List<f> list = this.x0;
        list.add(i2, list.remove(i));
        while (min <= max) {
            f fVar = this.x0.get(min);
            fVar.s0 = i3;
            fVar.t0 = i4;
            i3 += fVar.q0.b();
            i4 += fVar.q0.a();
            min++;
        }
    }

    public final synchronized void a(s sVar) {
        a(this.w0.size(), sVar, (Runnable) null);
    }

    public h(boolean z, s... sVarArr) {
        this(z, new z.a(0), sVarArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class f implements Comparable<f> {
        public final s o0;
        public int r0;
        public int s0;
        public int t0;
        public boolean u0;
        public boolean v0;
        public c q0 = new c();
        public List<k> w0 = new ArrayList();
        public final Object p0 = new Object();

        public f(s sVar) {
            this.o0 = sVar;
        }

        public void a(int i, int i2, int i3) {
            this.r0 = i;
            this.s0 = i2;
            this.t0 = i3;
            this.u0 = false;
            this.v0 = false;
            this.w0.clear();
        }

        /* renamed from: a */
        public int compareTo(@NonNull f fVar) {
            return this.t0 - fVar.t0;
        }
    }

    public h(boolean z, z zVar, s... sVarArr) {
        for (s sVar : sVarArr) {
            com.google.android.exoplayer2.util.a.a(sVar);
        }
        this.F0 = zVar.a() > 0 ? zVar.d() : zVar;
        this.z0 = new IdentityHashMap();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.A0 = new ArrayList();
        this.y0 = new f(null);
        this.B0 = z;
        this.C0 = new a0.c();
        a((Collection<s>) Arrays.asList(sVarArr));
    }

    public final synchronized void a(s sVar, @Nullable Runnable runnable) {
        a(this.w0.size(), sVar, runnable);
    }

    public final synchronized void a(int i, s sVar) {
        a(i, sVar, (Runnable) null);
    }

    public final synchronized void a(int i, s sVar, @Nullable Runnable runnable) {
        com.google.android.exoplayer2.util.a.a(sVar);
        f fVar = new f(sVar);
        this.w0.add(i, fVar);
        if (this.D0 != null) {
            this.D0.a((u.b) this).a(0).a(new g(i, fVar, runnable)).l();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void a(Collection<s> collection) {
        a(this.w0.size(), collection, (Runnable) null);
    }

    public final synchronized void a(Collection<s> collection, @Nullable Runnable runnable) {
        a(this.w0.size(), collection, runnable);
    }

    public final synchronized void a(int i, Collection<s> collection) {
        a(i, collection, (Runnable) null);
    }

    public final synchronized void a(int i, Collection<s> collection, @Nullable Runnable runnable) {
        for (s sVar : collection) {
            com.google.android.exoplayer2.util.a.a(sVar);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (s sVar2 : collection) {
            arrayList.add(new f(sVar2));
        }
        this.w0.addAll(i, arrayList);
        if (this.D0 != null && !collection.isEmpty()) {
            this.D0.a((u.b) this).a(1).a(new g(i, arrayList, runnable)).l();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void a(int i, @Nullable Runnable runnable) {
        this.w0.remove(i);
        if (this.D0 != null) {
            this.D0.a((u.b) this).a(2).a(new g(i, null, runnable)).l();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void a(int i, int i2) {
        a(i, i2, (Runnable) null);
    }

    public final synchronized void a(int i, int i2, @Nullable Runnable runnable) {
        if (i != i2) {
            this.w0.add(i2, this.w0.remove(i));
            if (this.D0 != null) {
                this.D0.a((u.b) this).a(3).a(new g(i, Integer.valueOf(i2), runnable)).l();
            } else if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final synchronized void a(@Nullable Runnable runnable) {
        this.w0.clear();
        if (this.D0 != null) {
            this.D0.a((u.b) this).a(4).a(runnable != null ? new e(runnable) : null).l();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public final synchronized void a(com.google.android.exoplayer2.g gVar, boolean z) {
        super.a(gVar, z);
        this.D0 = gVar;
        if (this.w0.isEmpty()) {
            p();
        } else {
            this.F0 = this.F0.a(0, this.w0.size());
            b(0, this.w0);
            a((e) null);
        }
    }

    @Override // com.google.android.exoplayer2.source.s
    public final r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        f fVar = this.x0.get(d(aVar.f5281a));
        k kVar = new k(fVar.o0, aVar.a(aVar.f5281a - fVar.t0), bVar);
        this.z0.put(kVar, fVar);
        fVar.w0.add(kVar);
        if (fVar.u0) {
            kVar.a();
        }
        return kVar;
    }

    @Override // com.google.android.exoplayer2.source.s
    public final void a(r rVar) {
        f remove = this.z0.remove(rVar);
        ((k) rVar).g();
        remove.w0.remove(rVar);
        if (remove.w0.isEmpty() && remove.v0) {
            a((h) remove);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(f fVar, s sVar, a0 a0Var, @Nullable Object obj) {
        a(fVar, a0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public s.a a(f fVar, s.a aVar) {
        for (int i = 0; i < fVar.w0.size(); i++) {
            if (fVar.w0.get(i).p0.f5284d == aVar.f5284d) {
                return aVar.a(aVar.f5281a + fVar.t0);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(f fVar, int i) {
        return i + fVar.s0;
    }

    @Override // com.google.android.exoplayer2.u.b
    public final void a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 0:
                g gVar = (g) obj;
                this.F0 = this.F0.a(gVar.f5220a, 1);
                a(gVar.f5220a, (f) gVar.f5221b);
                a(gVar.f5222c);
                return;
            case 1:
                g gVar2 = (g) obj;
                this.F0 = this.F0.a(gVar2.f5220a, ((Collection) gVar2.f5221b).size());
                b(gVar2.f5220a, (Collection) gVar2.f5221b);
                a(gVar2.f5222c);
                return;
            case 2:
                g gVar3 = (g) obj;
                this.F0 = this.F0.a(gVar3.f5220a);
                e(gVar3.f5220a);
                a(gVar3.f5222c);
                return;
            case 3:
                g gVar4 = (g) obj;
                this.F0 = this.F0.a(gVar4.f5220a);
                this.F0 = this.F0.a(((Integer) gVar4.f5221b).intValue(), 1);
                b(gVar4.f5220a, ((Integer) gVar4.f5221b).intValue());
                a(gVar4.f5222c);
                return;
            case 4:
                o();
                a((e) obj);
                return;
            case 5:
                p();
                return;
            case 6:
                List list = (List) obj;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ((e) list.get(i2)).a();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    private void a(@Nullable e eVar) {
        if (!this.E0) {
            this.D0.a((u.b) this).a(5).l();
            this.E0 = true;
        }
        if (eVar != null) {
            this.A0.add(eVar);
        }
    }

    private void a(int i, f fVar) {
        if (i > 0) {
            f fVar2 = this.x0.get(i - 1);
            fVar.a(i, fVar2.s0 + fVar2.q0.b(), fVar2.t0 + fVar2.q0.a());
        } else {
            fVar.a(i, 0, 0);
        }
        a(i, 1, fVar.q0.b(), fVar.q0.a());
        this.x0.add(i, fVar);
        a((h) fVar, fVar.o0);
    }

    private void a(f fVar, a0 a0Var) {
        if (fVar != null) {
            c cVar = fVar.q0;
            if (cVar.d() != a0Var) {
                int b2 = a0Var.b() - cVar.b();
                int a2 = a0Var.a() - cVar.a();
                if (!(b2 == 0 && a2 == 0)) {
                    a(fVar.r0 + 1, 0, b2, a2);
                }
                fVar.q0 = cVar.a(a0Var);
                if (!fVar.u0 && !a0Var.c()) {
                    a0Var.a(0, this.C0);
                    long f2 = this.C0.f() + this.C0.b();
                    for (int i = 0; i < fVar.w0.size(); i++) {
                        k kVar = fVar.w0.get(i);
                        kVar.d(f2);
                        kVar.a();
                    }
                    fVar.u0 = true;
                }
                a((e) null);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    private void a(int i, int i2, int i3, int i4) {
        this.G0 += i3;
        this.H0 += i4;
        while (i < this.x0.size()) {
            this.x0.get(i).r0 += i2;
            this.x0.get(i).s0 += i3;
            this.x0.get(i).t0 += i4;
            i++;
        }
    }
}
