package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;

@GwtCompatible
/* loaded from: classes.dex */
public abstract class Converter<A, B> implements Function<A, B> {

    /* renamed from: a */
    public final boolean f24394a;

    /* renamed from: com.google.common.base.Converter$1 */
    /* loaded from: classes.dex */
    public class C34611 implements Iterable<B> {

        /* renamed from: a */
        public final /* synthetic */ Iterable f24395a;
        public final /* synthetic */ Converter this$0;

        @Override // java.lang.Iterable
        public Iterator<B> iterator() {
            return new Iterator<B>() { // from class: com.google.common.base.Converter.1.1

                /* renamed from: a */
                public final Iterator<? extends A> f24396a;

                {
                    this.f24396a = C34611.this.f24395a.iterator();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f24396a.hasNext();
                }

                @Override // java.util.Iterator
                public B next() {
                    return (B) C34611.this.this$0.m19103a(this.f24396a.next());
                }

                @Override // java.util.Iterator
                public void remove() {
                    this.f24396a.remove();
                }
            };
        }
    }

    /* loaded from: classes.dex */
    private static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {

        /* renamed from: b */
        public final Converter<A, B> f24397b;

        /* renamed from: c */
        public final Converter<B, C> f24398c;

        @Override // com.google.common.base.Converter
        /* renamed from: b */
        public A mo19102b(C c) {
            return this.f24397b.mo19102b(this.f24398c.mo19102b(c));
        }

        @Override // com.google.common.base.Converter
        /* renamed from: c */
        public C mo19101c(A a) {
            return this.f24398c.mo19101c(this.f24397b.mo19101c(a));
        }

        @Override // com.google.common.base.Converter
        /* renamed from: d */
        public A mo17090d(C c) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        /* renamed from: e */
        public C mo17089e(A a) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof ConverterComposition)) {
                return false;
            }
            ConverterComposition converterComposition = (ConverterComposition) obj;
            return this.f24397b.equals(converterComposition.f24397b) && this.f24398c.equals(converterComposition.f24398c);
        }

        public int hashCode() {
            return (this.f24397b.hashCode() * 31) + this.f24398c.hashCode();
        }

        public String toString() {
            return this.f24397b + ".andThen(" + this.f24398c + ")";
        }
    }

    /* loaded from: classes.dex */
    private static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {

        /* renamed from: b */
        public final Function<? super A, ? extends B> f24399b;

        /* renamed from: c */
        public final Function<? super B, ? extends A> f24400c;

        @Override // com.google.common.base.Converter
        /* renamed from: d */
        public A mo17090d(B b) {
            return this.f24400c.apply(b);
        }

        @Override // com.google.common.base.Converter
        /* renamed from: e */
        public B mo17089e(A a) {
            return this.f24399b.apply(a);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof FunctionBasedConverter)) {
                return false;
            }
            FunctionBasedConverter functionBasedConverter = (FunctionBasedConverter) obj;
            return this.f24399b.equals(functionBasedConverter.f24399b) && this.f24400c.equals(functionBasedConverter.f24400c);
        }

        public int hashCode() {
            return (this.f24399b.hashCode() * 31) + this.f24400c.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.f24399b + ", " + this.f24400c + ")";
        }
    }

    /* loaded from: classes.dex */
    private static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {

        /* renamed from: b */
        public static final IdentityConverter f24401b = new IdentityConverter();

        @Override // com.google.common.base.Converter
        /* renamed from: d */
        public T mo17090d(T t) {
            return t;
        }

        @Override // com.google.common.base.Converter
        /* renamed from: e */
        public T mo17089e(T t) {
            return t;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    /* loaded from: classes.dex */
    private static final class ReverseConverter<A, B> extends Converter<B, A> implements Serializable {

        /* renamed from: b */
        public final Converter<A, B> f24402b;

        @Override // com.google.common.base.Converter
        /* renamed from: b */
        public B mo19102b(A a) {
            return this.f24402b.mo19101c(a);
        }

        @Override // com.google.common.base.Converter
        /* renamed from: c */
        public A mo19101c(B b) {
            return this.f24402b.mo19102b(b);
        }

        @Override // com.google.common.base.Converter
        /* renamed from: d */
        public B mo17090d(A a) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        /* renamed from: e */
        public A mo17089e(B b) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof ReverseConverter) {
                return this.f24402b.equals(((ReverseConverter) obj).f24402b);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f24402b.hashCode();
        }

        public String toString() {
            return this.f24402b + ".reverse()";
        }
    }

    public Converter() {
        this(true);
    }

    /* renamed from: a */
    public final B m19103a(A a) {
        return mo19101c(a);
    }

    @Override // com.google.common.base.Function
    @Deprecated
    public final B apply(A a) {
        return m19103a(a);
    }

    /* renamed from: b */
    public A mo19102b(B b) {
        if (!this.f24394a) {
            return mo17090d(b);
        }
        if (b == null) {
            return null;
        }
        A d = mo17090d(b);
        Preconditions.m19035a(d);
        return d;
    }

    /* renamed from: c */
    public B mo19101c(A a) {
        if (!this.f24394a) {
            return mo17089e(a);
        }
        if (a == null) {
            return null;
        }
        B e = mo17089e(a);
        Preconditions.m19035a(e);
        return e;
    }

    /* renamed from: d */
    public abstract A mo17090d(B b);

    /* renamed from: e */
    public abstract B mo17089e(A a);

    @Override // com.google.common.base.Function
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Converter(boolean z) {
        this.f24394a = z;
    }
}
