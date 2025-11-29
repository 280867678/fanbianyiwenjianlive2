package e;

import d.j.b.c;
import d.j.b.d;
import d.m.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class w implements Iterable<d.b<? extends String, ? extends String>>, d.j.b.k.a {

    /* renamed from: c  reason: collision with root package name */
    public static final b f3403c = new b(null);

    /* renamed from: b  reason: collision with root package name */
    public final String[] f3404b;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f3405a = new ArrayList(20);

        public final a a(String str, String str2) {
            d.d(str, "name");
            d.d(str2, "value");
            this.f3405a.add(str);
            this.f3405a.add(e.x(str2).toString());
            return this;
        }

        public final w b() {
            Object[] array = this.f3405a.toArray(new String[0]);
            if (array != null) {
                return new w((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public final a c(String str) {
            d.d(str, "name");
            int i = 0;
            while (i < this.f3405a.size()) {
                if (e.d(str, this.f3405a.get(i), true)) {
                    this.f3405a.remove(i);
                    this.f3405a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public b(c cVar) {
        }

        public final void a(String str) {
            if (str.length() > 0) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (!('!' <= charAt && '~' >= charAt)) {
                        throw new IllegalArgumentException(e.j0.c.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        public final void b(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (!(charAt == '\t' || (' ' <= charAt && '~' >= charAt))) {
                    throw new IllegalArgumentException(e.j0.c.h("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str).toString());
                }
            }
        }

        public final w c(String... strArr) {
            d.d(strArr, "namesAndValues");
            if (strArr.length % 2 == 0) {
                Object clone = strArr.clone();
                if (clone != null) {
                    String[] strArr2 = (String[]) clone;
                    int length = strArr2.length;
                    for (int i = 0; i < length; i++) {
                        if (strArr2[i] != null) {
                            String str = strArr2[i];
                            if (str != null) {
                                strArr2[i] = e.x(str).toString();
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                            }
                        } else {
                            throw new IllegalArgumentException("Headers cannot be null".toString());
                        }
                    }
                    d.k.a b2 = d.k.d.b(d.k.d.c(0, strArr2.length), 2);
                    int i2 = b2.f2910b;
                    int i3 = b2.f2911c;
                    int i4 = b2.f2912d;
                    if (i4 < 0 ? i2 >= i3 : i2 <= i3) {
                        while (true) {
                            String str2 = strArr2[i2];
                            String str3 = strArr2[i2 + 1];
                            a(str2);
                            b(str3, str2);
                            if (i2 == i3) {
                                break;
                            }
                            i2 += i4;
                        }
                    }
                    return new w(strArr2, null);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
    }

    public w(String[] strArr, c cVar) {
        this.f3404b = strArr;
    }

    public final String a(String str) {
        d.d(str, "name");
        String[] strArr = this.f3404b;
        d.k.a b2 = d.k.d.b(d.k.d.a(strArr.length - 2, 0), 2);
        int i = b2.f2910b;
        int i2 = b2.f2911c;
        int i3 = b2.f2912d;
        if (i3 < 0 ? i >= i2 : i <= i2) {
            while (!e.d(str, strArr[i], true)) {
                if (i != i2) {
                    i += i3;
                }
            }
            return strArr[i + 1];
        }
        return null;
    }

    public final String b(int i) {
        return this.f3404b[i * 2];
    }

    public final a c() {
        a aVar = new a();
        List<String> list = aVar.f3405a;
        String[] strArr = this.f3404b;
        d.d(list, "$this$addAll");
        d.d(strArr, "elements");
        list.addAll(d.g.e.a(strArr));
        return aVar;
    }

    public final String d(int i) {
        return this.f3404b[(i * 2) + 1];
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && Arrays.equals(this.f3404b, ((w) obj).f3404b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f3404b);
    }

    @Override // java.lang.Iterable
    public Iterator<d.b<? extends String, ? extends String>> iterator() {
        int size = size();
        d.b[] bVarArr = new d.b[size];
        for (int i = 0; i < size; i++) {
            bVarArr[i] = new d.b(b(i), d(i));
        }
        d.d(bVarArr, "array");
        return new d.j.b.a(bVarArr);
    }

    public final int size() {
        return this.f3404b.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(b(i));
            sb.append(": ");
            sb.append(d(i));
            sb.append("\n");
        }
        String sb2 = sb.toString();
        d.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
