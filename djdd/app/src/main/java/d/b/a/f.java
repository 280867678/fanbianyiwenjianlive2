package d.b.a;

import a.b.a.g0;
import a.b.a.h0;
import android.widget.AbsListView;
import d.b.a.u.k.m;
import d.b.a.u.k.n;
import d.b.a.w.l;
import java.util.List;
import java.util.Queue;

/* compiled from: ListPreloader.java */
/* loaded from: classes.dex */
public class f<T> implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    private final int f6263a;

    /* renamed from: b  reason: collision with root package name */
    private final d f6264b;

    /* renamed from: c  reason: collision with root package name */
    private final l f6265c;

    /* renamed from: d  reason: collision with root package name */
    private final a<T> f6266d;

    /* renamed from: e  reason: collision with root package name */
    private final b<T> f6267e;

    /* renamed from: f  reason: collision with root package name */
    private int f6268f;

    /* renamed from: g  reason: collision with root package name */
    private int f6269g;

    /* renamed from: i  reason: collision with root package name */
    private int f6271i;

    /* renamed from: h  reason: collision with root package name */
    private int f6270h = -1;

    /* renamed from: j  reason: collision with root package name */
    private boolean f6272j = true;

    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public interface a<U> {
        @h0
        k<?> a(@g0 U u);

        @g0
        List<U> a(int i2);
    }

    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        @h0
        int[] a(@g0 T t, int i2, int i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public static final class c extends d.b.a.u.k.b<Object> {

        /* renamed from: b  reason: collision with root package name */
        int f6273b;

        /* renamed from: c  reason: collision with root package name */
        int f6274c;

        c() {
        }

        @Override // d.b.a.u.k.n
        public void a(@g0 m mVar) {
        }

        @Override // d.b.a.u.k.n
        public void a(@g0 Object obj, @h0 d.b.a.u.l.f<? super Object> fVar) {
        }

        @Override // d.b.a.u.k.n
        public void b(@g0 m mVar) {
            mVar.a(this.f6274c, this.f6273b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPreloader.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<c> f6275a;

        d(int i2) {
            this.f6275a = l.a(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                this.f6275a.offer(new c());
            }
        }

        public c a(int i2, int i3) {
            c poll = this.f6275a.poll();
            this.f6275a.offer(poll);
            poll.f6274c = i2;
            poll.f6273b = i3;
            return poll;
        }
    }

    public f(@g0 l lVar, @g0 a<T> aVar, @g0 b<T> bVar, int i2) {
        this.f6265c = lVar;
        this.f6266d = aVar;
        this.f6267e = bVar;
        this.f6263a = i2;
        this.f6264b = new d(i2 + 1);
    }

    private void a(int i2, boolean z) {
        if (this.f6272j != z) {
            this.f6272j = z;
            a();
        }
        a(i2, (z ? this.f6263a : -this.f6263a) + i2);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        this.f6271i = i4;
        int i5 = this.f6270h;
        if (i2 > i5) {
            a(i3 + i2, true);
        } else if (i2 < i5) {
            a(i2, false);
        }
        this.f6270h = i2;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i2) {
    }

    private void a(int i2, int i3) {
        int i4;
        int i5;
        if (i2 < i3) {
            i4 = Math.max(this.f6268f, i2);
            i5 = i3;
        } else {
            i5 = Math.min(this.f6269g, i2);
            i4 = i3;
        }
        int min = Math.min(this.f6271i, i5);
        int min2 = Math.min(this.f6271i, Math.max(0, i4));
        if (i2 < i3) {
            for (int i6 = min2; i6 < min; i6++) {
                a((List) this.f6266d.a(i6), i6, true);
            }
        } else {
            for (int i7 = min - 1; i7 >= min2; i7--) {
                a((List) this.f6266d.a(i7), i7, false);
            }
        }
        this.f6269g = min2;
        this.f6268f = min;
    }

    private void a(List<T> list, int i2, boolean z) {
        int size = list.size();
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                a((f<T>) list.get(i3), i2, i3);
            }
            return;
        }
        for (int i4 = size - 1; i4 >= 0; i4--) {
            a((f<T>) list.get(i4), i2, i4);
        }
    }

    private void a(@h0 T t, int i2, int i3) {
        int[] a2;
        k<?> a3;
        if (t != null && (a2 = this.f6267e.a(t, i2, i3)) != null && (a3 = this.f6266d.a((a<T>) t)) != null) {
            a3.b((k<?>) this.f6264b.a(a2[0], a2[1]));
        }
    }

    private void a() {
        for (int i2 = 0; i2 < this.f6263a; i2++) {
            this.f6265c.a((n<?>) this.f6264b.a(0, 0));
        }
    }
}
