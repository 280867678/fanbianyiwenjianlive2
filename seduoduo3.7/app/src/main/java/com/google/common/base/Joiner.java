package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

@GwtCompatible
/* loaded from: classes.dex */
public class Joiner {

    /* renamed from: a */
    public final String f24435a;

    /* renamed from: com.google.common.base.Joiner$2 */
    /* loaded from: classes.dex */
    public class C34662 extends Joiner {
        public final /* synthetic */ Joiner this$0;

        @Override // com.google.common.base.Joiner
        /* renamed from: a */
        public <A extends Appendable> A mo19069a(A a, Iterator<?> it) throws IOException {
            Preconditions.m19034a(a, "appendable");
            Preconditions.m19034a(it, "parts");
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (next != null) {
                        a.append(this.this$0.mo19070a(next));
                        break;
                    }
                } else {
                    break;
                }
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                if (next2 != null) {
                    a.append(this.this$0.f24435a);
                    a.append(this.this$0.mo19070a(next2));
                }
            }
            return a;
        }

        @Override // com.google.common.base.Joiner
        /* renamed from: b */
        public Joiner mo19068b(String str) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // com.google.common.base.Joiner
        /* renamed from: c */
        public MapJoiner mo19067c(String str) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    /* renamed from: com.google.common.base.Joiner$3 */
    /* loaded from: classes.dex */
    public final class C34673 extends AbstractList<Object> {

        /* renamed from: a */
        public final /* synthetic */ Object[] f24437a;

        /* renamed from: b */
        public final /* synthetic */ Object f24438b;

        /* renamed from: c */
        public final /* synthetic */ Object f24439c;

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            if (i == 0) {
                return this.f24438b;
            }
            if (i != 1) {
                return this.f24437a[i - 2];
            }
            return this.f24439c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f24437a.length + 2;
        }
    }

    /* loaded from: classes.dex */
    public static final class MapJoiner {

        /* renamed from: a */
        public final Joiner f24440a;

        /* renamed from: b */
        public final String f24441b;

        @Beta
        /* renamed from: a */
        public <A extends Appendable> A m19066a(A a, Iterator<? extends Map.Entry<?, ?>> it) throws IOException {
            Preconditions.m19035a(a);
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                a.append(this.f24440a.mo19070a(next.getKey()));
                a.append(this.f24441b);
                a.append(this.f24440a.mo19070a(next.getValue()));
                while (it.hasNext()) {
                    a.append(this.f24440a.f24435a);
                    Map.Entry<?, ?> next2 = it.next();
                    a.append(this.f24440a.mo19070a(next2.getKey()));
                    a.append(this.f24441b);
                    a.append(this.f24440a.mo19070a(next2.getValue()));
                }
            }
            return a;
        }

        public MapJoiner(Joiner joiner, String str) {
            this.f24440a = joiner;
            Preconditions.m19035a(str);
            this.f24441b = str;
        }

        @Beta
        /* renamed from: a */
        public StringBuilder m19065a(StringBuilder sb, Iterable<? extends Map.Entry<?, ?>> iterable) {
            return m19064a(sb, iterable.iterator());
        }

        @Beta
        /* renamed from: a */
        public StringBuilder m19064a(StringBuilder sb, Iterator<? extends Map.Entry<?, ?>> it) {
            try {
                m19066a((MapJoiner) sb, it);
                return sb;
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* renamed from: b */
    public Joiner mo19068b(final String str) {
        Preconditions.m19035a(str);
        return new Joiner(this) { // from class: com.google.common.base.Joiner.1
            @Override // com.google.common.base.Joiner
            /* renamed from: a */
            public CharSequence mo19070a(Object obj) {
                return obj == null ? str : Joiner.this.mo19070a(obj);
            }

            @Override // com.google.common.base.Joiner
            /* renamed from: b */
            public Joiner mo19068b(String str2) {
                throw new UnsupportedOperationException("already specified useForNull");
            }
        };
    }

    /* renamed from: c */
    public MapJoiner mo19067c(String str) {
        return new MapJoiner(str);
    }

    public Joiner(String str) {
        Preconditions.m19035a(str);
        this.f24435a = str;
    }

    /* renamed from: a */
    public static Joiner m19075a(String str) {
        return new Joiner(str);
    }

    /* renamed from: a */
    public static Joiner m19078a(char c) {
        return new Joiner(String.valueOf(c));
    }

    public Joiner(Joiner joiner) {
        this.f24435a = joiner.f24435a;
    }

    /* renamed from: a */
    public <A extends Appendable> A mo19069a(A a, Iterator<?> it) throws IOException {
        Preconditions.m19035a(a);
        if (it.hasNext()) {
            a.append(mo19070a(it.next()));
            while (it.hasNext()) {
                a.append(this.f24435a);
                a.append(mo19070a(it.next()));
            }
        }
        return a;
    }

    /* renamed from: a */
    public final StringBuilder m19074a(StringBuilder sb, Iterable<?> iterable) {
        return m19073a(sb, iterable.iterator());
    }

    /* renamed from: a */
    public final StringBuilder m19073a(StringBuilder sb, Iterator<?> it) {
        try {
            mo19069a((Joiner) sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public final String m19076a(Iterable<?> iterable) {
        return m19072a(iterable.iterator());
    }

    /* renamed from: a */
    public final String m19072a(Iterator<?> it) {
        return m19073a(new StringBuilder(), it).toString();
    }

    /* renamed from: a */
    public final String m19071a(Object[] objArr) {
        return m19076a((Iterable<?>) Arrays.asList(objArr));
    }

    /* renamed from: a */
    public CharSequence mo19070a(Object obj) {
        Preconditions.m19035a(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}
