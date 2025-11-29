package g.j;

import g.g.c;
import g.i.b.b;
import java.util.Iterator;

/* compiled from: Progressions.kt */
/* loaded from: classes2.dex */
public class a implements Iterable<Character>, g.i.b.h.a {

    /* renamed from: b  reason: collision with root package name */
    public final char f14598b;

    /* renamed from: c  reason: collision with root package name */
    public final char f14599c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14600d;

    /* compiled from: Progressions.kt */
    /* renamed from: g.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0185a {
        public C0185a() {
        }

        public /* synthetic */ C0185a(b bVar) {
            this();
        }
    }

    static {
        new C0185a(null);
    }

    public a(char c2, char c3, int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i2 != Integer.MIN_VALUE) {
            this.f14598b = c2;
            this.f14599c = (char) c.b((int) c2, (int) c3, i2);
            this.f14600d = i2;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final char a() {
        return this.f14598b;
    }

    public final char b() {
        return this.f14599c;
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Character> iterator2() {
        return new b(this.f14598b, this.f14599c, this.f14600d);
    }
}
