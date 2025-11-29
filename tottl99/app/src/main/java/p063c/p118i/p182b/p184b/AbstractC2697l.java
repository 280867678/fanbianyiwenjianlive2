package p063c.p118i.p182b.p184b;

import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p186d.C2744a;
import p063c.p118i.p182b.p186d.C2746c;
import p063c.p118i.p182b.p186d.C2748d;

/* renamed from: c.i.b.b.l */
/* loaded from: classes.dex */
public abstract class AbstractC2697l {

    /* renamed from: a */
    private static final AbstractC2697l f12077a = new C2698a();

    /* renamed from: b */
    private static final AbstractC2697l f12078b = new C2699b(-1);

    /* renamed from: c */
    private static final AbstractC2697l f12079c = new C2699b(1);

    /* renamed from: c.i.b.b.l$a */
    /* loaded from: classes.dex */
    static class C2698a extends AbstractC2697l {
        C2698a() {
            super(null);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: d */
        public AbstractC2697l mo9689d(int i, int i2) {
            return mo9695k(C2746c.m13435d(i, i2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: e */
        public AbstractC2697l mo9690e(long j, long j2) {
            return mo9695k(C2748d.m13443a(j, j2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: f */
        public <T> AbstractC2697l mo9691f(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator) {
            return mo9695k(comparator.compare(t, t2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: g */
        public AbstractC2697l mo9692g(boolean z, boolean z2) {
            return mo9695k(C2744a.m13430a(z, z2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: h */
        public AbstractC2697l mo9693h(boolean z, boolean z2) {
            return mo9695k(C2744a.m13430a(z2, z));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: i */
        public int mo9694i() {
            return 0;
        }

        /* renamed from: k */
        AbstractC2697l mo9695k(int i) {
            return i < 0 ? AbstractC2697l.f12078b : i > 0 ? AbstractC2697l.f12079c : AbstractC2697l.f12077a;
        }
    }

    /* renamed from: c.i.b.b.l$b */
    /* loaded from: classes.dex */
    private static final class C2699b extends AbstractC2697l {

        /* renamed from: d */
        final int f12080d;

        C2699b(int i) {
            super(null);
            this.f12080d = i;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: d */
        public AbstractC2697l mo9689d(int i, int i2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: e */
        public AbstractC2697l mo9690e(long j, long j2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: f */
        public <T> AbstractC2697l mo9691f(@NullableDecl T t, @NullableDecl T t2, @NullableDecl Comparator<T> comparator) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: g */
        public AbstractC2697l mo9692g(boolean z, boolean z2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: h */
        public AbstractC2697l mo9693h(boolean z, boolean z2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2697l
        /* renamed from: i */
        public int mo9694i() {
            return this.f12080d;
        }
    }

    private AbstractC2697l() {
    }

    /* synthetic */ AbstractC2697l(C2698a c2698a) {
        this();
    }

    /* renamed from: j */
    public static AbstractC2697l m13251j() {
        return f12077a;
    }

    /* renamed from: d */
    public abstract AbstractC2697l mo9689d(int i, int i2);

    /* renamed from: e */
    public abstract AbstractC2697l mo9690e(long j, long j2);

    /* renamed from: f */
    public abstract <T> AbstractC2697l mo9691f(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator);

    /* renamed from: g */
    public abstract AbstractC2697l mo9692g(boolean z, boolean z2);

    /* renamed from: h */
    public abstract AbstractC2697l mo9693h(boolean z, boolean z2);

    /* renamed from: i */
    public abstract int mo9694i();
}
