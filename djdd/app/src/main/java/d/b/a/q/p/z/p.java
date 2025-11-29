package d.b.a.q.p.z;

import a.b.a.h0;
import a.b.a.l0;
import a.b.a.w0;
import android.graphics.Bitmap;
import d.b.a.w.l;
import java.util.NavigableMap;

/* compiled from: SizeStrategy.java */
@l0(19)
/* loaded from: classes.dex */
final class p implements l {

    /* renamed from: d  reason: collision with root package name */
    private static final int f6806d = 8;

    /* renamed from: a  reason: collision with root package name */
    private final b f6807a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Bitmap> f6808b = new h<>();

    /* renamed from: c  reason: collision with root package name */
    private final NavigableMap<Integer, Integer> f6809c = new n();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeStrategy.java */
    @w0
    /* loaded from: classes.dex */
    public static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f6810a;

        /* renamed from: b  reason: collision with root package name */
        int f6811b;

        a(b bVar) {
            this.f6810a = bVar;
        }

        public void a(int i2) {
            this.f6811b = i2;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.f6811b == ((a) obj).f6811b;
        }

        public int hashCode() {
            return this.f6811b;
        }

        public String toString() {
            return p.a(this.f6811b);
        }

        @Override // d.b.a.q.p.z.m
        public void a() {
            this.f6810a.a((b) this);
        }
    }

    /* compiled from: SizeStrategy.java */
    @w0
    /* loaded from: classes.dex */
    static class b extends d<a> {
        b() {
        }

        public a a(int i2) {
            a aVar = (a) super.b();
            aVar.a(i2);
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // d.b.a.q.p.z.d
        public a a() {
            return new a(this);
        }
    }

    p() {
    }

    private static String d(Bitmap bitmap) {
        return a(l.a(bitmap));
    }

    @Override // d.b.a.q.p.z.l
    public void a(Bitmap bitmap) {
        a a2 = this.f6807a.a(l.a(bitmap));
        this.f6808b.a(a2, bitmap);
        Integer num = (Integer) this.f6809c.get(Integer.valueOf(a2.f6811b));
        NavigableMap<Integer, Integer> navigableMap = this.f6809c;
        Integer valueOf = Integer.valueOf(a2.f6811b);
        int i2 = 1;
        if (num != null) {
            i2 = 1 + num.intValue();
        }
        navigableMap.put(valueOf, Integer.valueOf(i2));
    }

    @Override // d.b.a.q.p.z.l
    public String b(int i2, int i3, Bitmap.Config config) {
        return a(l.a(i2, i3, config));
    }

    @Override // d.b.a.q.p.z.l
    public String c(Bitmap bitmap) {
        return d(bitmap);
    }

    @Override // d.b.a.q.p.z.l
    @h0
    public Bitmap removeLast() {
        Bitmap a2 = this.f6808b.a();
        if (a2 != null) {
            a(Integer.valueOf(l.a(a2)));
        }
        return a2;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f6808b + "\n  SortedSizes" + this.f6809c;
    }

    @Override // d.b.a.q.p.z.l
    public int b(Bitmap bitmap) {
        return l.a(bitmap);
    }

    @Override // d.b.a.q.p.z.l
    @h0
    public Bitmap a(int i2, int i3, Bitmap.Config config) {
        int a2 = l.a(i2, i3, config);
        a a3 = this.f6807a.a(a2);
        Integer ceilingKey = this.f6809c.ceilingKey(Integer.valueOf(a2));
        if (!(ceilingKey == null || ceilingKey.intValue() == a2 || ceilingKey.intValue() > a2 * 8)) {
            this.f6807a.a((b) a3);
            a3 = this.f6807a.a(ceilingKey.intValue());
        }
        Bitmap a4 = this.f6808b.a((h<a, Bitmap>) a3);
        if (a4 != null) {
            a4.reconfigure(i2, i3, config);
            a(ceilingKey);
        }
        return a4;
    }

    private void a(Integer num) {
        Integer num2 = (Integer) this.f6809c.get(num);
        if (num2.intValue() == 1) {
            this.f6809c.remove(num);
        } else {
            this.f6809c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    static String a(int i2) {
        return "[" + i2 + "]";
    }
}
