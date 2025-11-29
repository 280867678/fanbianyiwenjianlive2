package p063c.p118i.p182b.p184b;

import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p186d.C2762a;
import p063c.p118i.p182b.p186d.C2764c;
import p063c.p118i.p182b.p186d.C2766d;

/* renamed from: c.i.b.b.l */
/* loaded from: classes.dex */
public abstract class AbstractC2715l {

    /* renamed from: a */
    private static final AbstractC2715l f12083a = new C2716a();

    /* renamed from: b */
    private static final AbstractC2715l f12084b = new C2717b(-1);

    /* renamed from: c */
    private static final AbstractC2715l f12085c = new C2717b(1);

    /* renamed from: c.i.b.b.l$a */
    /* loaded from: classes.dex */
    static class C2716a extends AbstractC2715l {
        C2716a() {
            super(null);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: d */
        public AbstractC2715l mo16234d(int i, int i2) {
            return m16235k(C2764c.m16105d(i, i2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: e */
        public AbstractC2715l mo16233e(long j, long j2) {
            return m16235k(C2766d.m16097a(j, j2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: f */
        public <T> AbstractC2715l mo16232f(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator) {
            return m16235k(comparator.compare(t, t2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: g */
        public AbstractC2715l mo16231g(boolean z, boolean z2) {
            return m16235k(C2762a.m16110a(z, z2));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: h */
        public AbstractC2715l mo16230h(boolean z, boolean z2) {
            return m16235k(C2762a.m16110a(z2, z));
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: i */
        public int mo16229i() {
            return 0;
        }

        /* renamed from: k */
        AbstractC2715l m16235k(int i) {
            return i < 0 ? AbstractC2715l.f12084b : i > 0 ? AbstractC2715l.f12085c : AbstractC2715l.f12083a;
        }
    }

    /* renamed from: c.i.b.b.l$b */
    /* loaded from: classes.dex */
    private static final class C2717b extends AbstractC2715l {

        /* renamed from: d */
        final int f12086d;

        C2717b(int i) {
            super(null);
            this.f12086d = i;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: d */
        public AbstractC2715l mo16234d(int i, int i2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: e */
        public AbstractC2715l mo16233e(long j, long j2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: f */
        public <T> AbstractC2715l mo16232f(@NullableDecl T t, @NullableDecl T t2, @NullableDecl Comparator<T> comparator) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: g */
        public AbstractC2715l mo16231g(boolean z, boolean z2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: h */
        public AbstractC2715l mo16230h(boolean z, boolean z2) {
            return this;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2715l
        /* renamed from: i */
        public int mo16229i() {
            return this.f12086d;
        }
    }

    private AbstractC2715l() {
    }

    /* synthetic */ AbstractC2715l(C2716a c2716a) {
        this();
    }

    /* renamed from: j */
    public static AbstractC2715l m16236j() {
        return f12083a;
    }

    /* renamed from: d */
    public abstract AbstractC2715l mo16234d(int i, int i2);

    /* renamed from: e */
    public abstract AbstractC2715l mo16233e(long j, long j2);

    /* renamed from: f */
    public abstract <T> AbstractC2715l mo16232f(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator);

    /* renamed from: g */
    public abstract AbstractC2715l mo16231g(boolean z, boolean z2);

    /* renamed from: h */
    public abstract AbstractC2715l mo16230h(boolean z, boolean z2);

    /* renamed from: i */
    public abstract int mo16229i();
}
