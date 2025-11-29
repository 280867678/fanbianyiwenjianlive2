package p063c.p120j.p184b.p186b;

import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p188d.C2786a;
import p063c.p120j.p184b.p188d.C2788c;
import p063c.p120j.p184b.p188d.C2790d;

/* renamed from: c.j.b.b.l */
/* loaded from: classes.dex */
public abstract class AbstractC2739l {

    /* renamed from: a */
    private static final AbstractC2739l f12111a = new C2740a();

    /* renamed from: b */
    private static final AbstractC2739l f12112b = new C2741b(-1);

    /* renamed from: c */
    private static final AbstractC2739l f12113c = new C2741b(1);

    /* renamed from: c.j.b.b.l$a */
    /* loaded from: classes.dex */
    static class C2740a extends AbstractC2739l {
        C2740a() {
            super(null);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: d */
        public AbstractC2739l mo17241d(int i, int i2) {
            return m17242k(C2788c.m17112d(i, i2));
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: e */
        public AbstractC2739l mo17240e(long j, long j2) {
            return m17242k(C2790d.m17104a(j, j2));
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: f */
        public <T> AbstractC2739l mo17239f(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator) {
            return m17242k(comparator.compare(t, t2));
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: g */
        public AbstractC2739l mo17238g(boolean z, boolean z2) {
            return m17242k(C2786a.m17117a(z, z2));
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: h */
        public AbstractC2739l mo17237h(boolean z, boolean z2) {
            return m17242k(C2786a.m17117a(z2, z));
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: i */
        public int mo17236i() {
            return 0;
        }

        /* renamed from: k */
        AbstractC2739l m17242k(int i) {
            return i < 0 ? AbstractC2739l.f12112b : i > 0 ? AbstractC2739l.f12113c : AbstractC2739l.f12111a;
        }
    }

    /* renamed from: c.j.b.b.l$b */
    /* loaded from: classes.dex */
    private static final class C2741b extends AbstractC2739l {

        /* renamed from: d */
        final int f12114d;

        C2741b(int i) {
            super(null);
            this.f12114d = i;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: d */
        public AbstractC2739l mo17241d(int i, int i2) {
            return this;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: e */
        public AbstractC2739l mo17240e(long j, long j2) {
            return this;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: f */
        public <T> AbstractC2739l mo17239f(@NullableDecl T t, @NullableDecl T t2, @NullableDecl Comparator<T> comparator) {
            return this;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: g */
        public AbstractC2739l mo17238g(boolean z, boolean z2) {
            return this;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: h */
        public AbstractC2739l mo17237h(boolean z, boolean z2) {
            return this;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2739l
        /* renamed from: i */
        public int mo17236i() {
            return this.f12114d;
        }
    }

    private AbstractC2739l() {
    }

    /* synthetic */ AbstractC2739l(C2740a c2740a) {
        this();
    }

    /* renamed from: j */
    public static AbstractC2739l m17243j() {
        return f12111a;
    }

    /* renamed from: d */
    public abstract AbstractC2739l mo17241d(int i, int i2);

    /* renamed from: e */
    public abstract AbstractC2739l mo17240e(long j, long j2);

    /* renamed from: f */
    public abstract <T> AbstractC2739l mo17239f(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator);

    /* renamed from: g */
    public abstract AbstractC2739l mo17238g(boolean z, boolean z2);

    /* renamed from: h */
    public abstract AbstractC2739l mo17237h(boolean z, boolean z2);

    /* renamed from: i */
    public abstract int mo17236i();
}
