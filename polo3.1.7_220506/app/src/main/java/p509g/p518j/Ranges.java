package p509g.p518j;

import p509g.p514i.p516b.DefaultConstructorMarker;

/* renamed from: g.j.c */
/* loaded from: classes2.dex */
public final class Ranges extends Progressions implements Range<Character> {

    /* compiled from: Ranges.kt */
    /* renamed from: g.j.c$a */
    /* loaded from: classes2.dex */
    public static final class C6242a {
        public C6242a() {
        }

        public /* synthetic */ C6242a(DefaultConstructorMarker bVar) {
            this();
        }
    }

    static {
        new C6242a(null);
        new Ranges((char) 1, (char) 0);
    }

    public Ranges(char c, char c2) {
        super(c, c2, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Ranges) {
            if (!isEmpty() || !((Ranges) obj).isEmpty()) {
                Ranges cVar = (Ranges) obj;
                if (!(m369a() == cVar.m369a() && m368b() == cVar.m368b())) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m369a() * 31) + m368b();
    }

    public boolean isEmpty() {
        return m369a() > m368b();
    }

    public String toString() {
        return m369a() + ".." + m368b();
    }
}
