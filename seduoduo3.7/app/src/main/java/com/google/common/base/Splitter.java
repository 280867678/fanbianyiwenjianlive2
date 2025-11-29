package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Splitter {

    /* renamed from: a */
    public final CharMatcher f24473a;

    /* renamed from: b */
    public final boolean f24474b;

    /* renamed from: c */
    public final Strategy f24475c;

    /* renamed from: d */
    public final int f24476d;

    /* renamed from: com.google.common.base.Splitter$4 */
    /* loaded from: classes.dex */
    public final class C34834 implements Strategy {

        /* renamed from: a */
        public final /* synthetic */ int f24481a;

        @Override // com.google.common.base.Splitter.Strategy
        /* renamed from: a */
        public SplittingIterator mo18972a(Splitter splitter, CharSequence charSequence) {
            return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.4.1
                @Override // com.google.common.base.Splitter.SplittingIterator
                /* renamed from: a */
                public int mo18974a(int i) {
                    return i;
                }

                @Override // com.google.common.base.Splitter.SplittingIterator
                /* renamed from: b */
                public int mo18973b(int i) {
                    int i2 = i + C34834.this.f24481a;
                    if (i2 < this.f24483c.length()) {
                        return i2;
                    }
                    return -1;
                }
            };
        }
    }

    @Beta
    /* loaded from: classes.dex */
    public static final class MapSplitter {
    }

    /* loaded from: classes.dex */
    private static abstract class SplittingIterator extends AbstractIterator<String> {

        /* renamed from: c */
        public final CharSequence f24483c;

        /* renamed from: d */
        public final CharMatcher f24484d;

        /* renamed from: e */
        public final boolean f24485e;

        /* renamed from: f */
        public int f24486f = 0;

        /* renamed from: g */
        public int f24487g;

        public SplittingIterator(Splitter splitter, CharSequence charSequence) {
            this.f24484d = splitter.f24473a;
            this.f24485e = splitter.f24474b;
            this.f24487g = splitter.f24476d;
            this.f24483c = charSequence;
        }

        /* renamed from: a */
        public abstract int mo18974a(int i);

        /* renamed from: b */
        public abstract int mo18973b(int i);

        @Override // com.google.common.base.AbstractIterator
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo18975a() {
            int b;
            int i = this.f24486f;
            while (true) {
                int i2 = this.f24486f;
                if (i2 == -1) {
                    return m19145c();
                }
                b = mo18973b(i2);
                if (b == -1) {
                    b = this.f24483c.length();
                    this.f24486f = -1;
                } else {
                    this.f24486f = mo18974a(b);
                }
                int i3 = this.f24486f;
                if (i3 == i) {
                    this.f24486f = i3 + 1;
                    if (this.f24486f > this.f24483c.length()) {
                        this.f24486f = -1;
                    }
                } else {
                    while (i < b && this.f24484d.mo18992d(this.f24483c.charAt(i))) {
                        i++;
                    }
                    while (b > i && this.f24484d.mo18992d(this.f24483c.charAt(b - 1))) {
                        b--;
                    }
                    if (!this.f24485e || i != b) {
                        break;
                    }
                    i = this.f24486f;
                }
            }
            int i4 = this.f24487g;
            if (i4 == 1) {
                b = this.f24483c.length();
                this.f24486f = -1;
                while (b > i && this.f24484d.mo18992d(this.f24483c.charAt(b - 1))) {
                    b--;
                }
            } else {
                this.f24487g = i4 - 1;
            }
            return this.f24483c.subSequence(i, b).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Strategy {
        /* renamed from: a */
        Iterator<String> mo18972a(Splitter splitter, CharSequence charSequence);
    }

    public Splitter(Strategy strategy) {
        this(strategy, false, CharMatcher.m19115f(), Integer.MAX_VALUE);
    }

    public Splitter(Strategy strategy, boolean z, CharMatcher charMatcher, int i) {
        this.f24475c = strategy;
        this.f24474b = z;
        this.f24473a = charMatcher;
        this.f24476d = i;
    }

    @GwtIncompatible
    /* renamed from: b */
    public static Splitter m18978b(String str) {
        return m18987a(Platform.m19041a(str));
    }

    /* renamed from: c */
    public final Iterator<String> m18976c(CharSequence charSequence) {
        return this.f24475c.mo18972a(this, charSequence);
    }

    /* renamed from: a */
    public static Splitter m18990a(char c) {
        return m18988a(CharMatcher.m19122b(c));
    }

    /* renamed from: b */
    public Splitter m18982b() {
        return m18981b(CharMatcher.m19114g());
    }

    /* renamed from: a */
    public static Splitter m18988a(final CharMatcher charMatcher) {
        Preconditions.m19035a(charMatcher);
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.1
            @Override // com.google.common.base.Splitter.Strategy
            /* renamed from: a */
            public SplittingIterator mo18972a(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.1.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* renamed from: a */
                    public int mo18974a(int i) {
                        return i + 1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* renamed from: b */
                    public int mo18973b(int i) {
                        return CharMatcher.this.mo19109a(this.f24483c, i);
                    }
                };
            }
        });
    }

    /* renamed from: b */
    public Splitter m18981b(CharMatcher charMatcher) {
        Preconditions.m19035a(charMatcher);
        return new Splitter(this.f24475c, this.f24474b, charMatcher, this.f24476d);
    }

    /* renamed from: a */
    public static Splitter m18983a(final String str) {
        Preconditions.m19031a(str.length() != 0, "The separator may not be the empty string.");
        if (str.length() == 1) {
            return m18990a(str.charAt(0));
        }
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.2
            @Override // com.google.common.base.Splitter.Strategy
            /* renamed from: a */
            public SplittingIterator mo18972a(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.2.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* renamed from: a */
                    public int mo18974a(int i) {
                        return i + str.length();
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
                        r6 = r6 + 1;
                     */
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* renamed from: b */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public int mo18973b(int r6) {
                        /*
                            r5 = this;
                            com.google.common.base.Splitter$2 r0 = com.google.common.base.Splitter.C34792.this
                            java.lang.String r0 = r1
                            int r0 = r0.length()
                            java.lang.CharSequence r1 = r5.f24483c
                            int r1 = r1.length()
                            int r1 = r1 - r0
                        Lf:
                            if (r6 > r1) goto L2d
                            r2 = 0
                        L12:
                            if (r2 >= r0) goto L2c
                            java.lang.CharSequence r3 = r5.f24483c
                            int r4 = r2 + r6
                            char r3 = r3.charAt(r4)
                            com.google.common.base.Splitter$2 r4 = com.google.common.base.Splitter.C34792.this
                            java.lang.String r4 = r1
                            char r4 = r4.charAt(r2)
                            if (r3 == r4) goto L29
                            int r6 = r6 + 1
                            goto Lf
                        L29:
                            int r2 = r2 + 1
                            goto L12
                        L2c:
                            return r6
                        L2d:
                            r6 = -1
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.Splitter.C34792.C34801.mo18973b(int):int");
                    }
                };
            }
        });
    }

    /* renamed from: b */
    public List<String> m18979b(CharSequence charSequence) {
        Preconditions.m19035a(charSequence);
        Iterator<String> c = m18976c(charSequence);
        ArrayList arrayList = new ArrayList();
        while (c.hasNext()) {
            arrayList.add(c.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public static Splitter m18987a(final CommonPattern commonPattern) {
        Preconditions.m19026a(!commonPattern.mo19086a("").mo19080c(), "The pattern may not match the empty string: %s", commonPattern);
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.3
            @Override // com.google.common.base.Splitter.Strategy
            /* renamed from: a */
            public SplittingIterator mo18972a(Splitter splitter, CharSequence charSequence) {
                final CommonMatcher a = CommonPattern.this.mo19086a(charSequence);
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.3.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* renamed from: a */
                    public int mo18974a(int i) {
                        return a.mo19083a();
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* renamed from: b */
                    public int mo18973b(int i) {
                        if (a.mo19082a(i)) {
                            return a.mo19079d();
                        }
                        return -1;
                    }
                };
            }
        });
    }

    /* renamed from: a */
    public Splitter m18991a() {
        return new Splitter(this.f24475c, true, this.f24473a, this.f24476d);
    }

    /* renamed from: a */
    public Splitter m18989a(int i) {
        Preconditions.m19029a(i > 0, "must be greater than zero: %s", i);
        return new Splitter(this.f24475c, this.f24474b, this.f24473a, i);
    }

    /* renamed from: a */
    public Iterable<String> m18984a(final CharSequence charSequence) {
        Preconditions.m19035a(charSequence);
        return new Iterable<String>() { // from class: com.google.common.base.Splitter.5
            @Override // java.lang.Iterable
            public Iterator<String> iterator() {
                return Splitter.this.m18976c(charSequence);
            }

            public String toString() {
                Joiner a = Joiner.m19075a(", ");
                StringBuilder sb = new StringBuilder();
                sb.append('[');
                StringBuilder a2 = a.m19074a(sb, this);
                a2.append(']');
                return a2.toString();
            }
        };
    }
}
