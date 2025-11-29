package p509g.p518j;

import java.util.Iterator;
import p509g.p511g.progressionUtil;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.p517h.KMarkers;

/* renamed from: g.j.a */
/* loaded from: classes2.dex */
public class Progressions implements Iterable<Character>, KMarkers {

    /* renamed from: b */
    public final char f20878b;

    /* renamed from: c */
    public final char f20879c;

    /* renamed from: d */
    public final int f20880d;

    /* compiled from: Progressions.kt */
    /* renamed from: g.j.a$a */
    /* loaded from: classes2.dex */
    public static final class C6241a {
        public C6241a() {
        }

        public /* synthetic */ C6241a(DefaultConstructorMarker bVar) {
            this();
        }
    }

    static {
        new C6241a(null);
    }

    public Progressions(char c, char c2, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i != Integer.MIN_VALUE) {
            this.f20878b = c;
            this.f20879c = (char) progressionUtil.m388b((int) c, (int) c2, i);
            this.f20880d = i;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final char m369a() {
        return this.f20878b;
    }

    /* renamed from: b */
    public final char m368b() {
        return this.f20879c;
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Character> iterator2() {
        return new ProgressionIterators(this.f20878b, this.f20879c, this.f20880d);
    }
}
