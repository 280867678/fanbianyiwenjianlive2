package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class Chars {

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class CharArrayAsList extends AbstractList<Character> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final char[] f26236a;

        /* renamed from: b */
        public final int f26237b;

        /* renamed from: c */
        public final int f26238c;

        public CharArrayAsList(char[] cArr, int i, int i2) {
            this.f26236a = cArr;
            this.f26237b = i;
            this.f26238c = i2;
        }

        /* renamed from: a */
        public Character set(int i, Character ch) {
            Preconditions.m19038a(i, size());
            char[] cArr = this.f26236a;
            int i2 = this.f26237b;
            char c = cArr[i2 + i];
            Preconditions.m19035a(ch);
            cArr[i2 + i] = ch.charValue();
            return Character.valueOf(c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Character) && Chars.m17181c(this.f26236a, ((Character) obj).charValue(), this.f26237b, this.f26238c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CharArrayAsList)) {
                return super.equals(obj);
            }
            CharArrayAsList charArrayAsList = (CharArrayAsList) obj;
            int size = size();
            if (charArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26236a[this.f26237b + i] != charArrayAsList.f26236a[charArrayAsList.f26237b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26237b; i2 < this.f26238c; i2++) {
                char c = this.f26236a[i2];
                Chars.m17185a(c);
                i = (i * 31) + c;
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Character) || (c = Chars.m17181c(this.f26236a, ((Character) obj).charValue(), this.f26237b, this.f26238c)) < 0) {
                return -1;
            }
            return c - this.f26237b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Character) || (d = Chars.m17180d(this.f26236a, ((Character) obj).charValue(), this.f26237b, this.f26238c)) < 0) {
                return -1;
            }
            return d - this.f26237b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26238c - this.f26237b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Character> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            char[] cArr = this.f26236a;
            int i3 = this.f26237b;
            return new CharArrayAsList(cArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 3);
            sb.append('[');
            sb.append(this.f26236a[this.f26237b]);
            int i = this.f26237b;
            while (true) {
                i++;
                if (i < this.f26238c) {
                    sb.append(", ");
                    sb.append(this.f26236a[i]);
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Character get(int i) {
            Preconditions.m19038a(i, size());
            return Character.valueOf(this.f26236a[this.f26237b + i]);
        }
    }

    /* loaded from: classes2.dex */
    private enum LexicographicalComparator implements Comparator<char[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(char[] cArr, char[] cArr2) {
            int min = Math.min(cArr.length, cArr2.length);
            for (int i = 0; i < min; i++) {
                int a = Chars.m17184a(cArr[i], cArr2[i]);
                if (a != 0) {
                    return a;
                }
            }
            return cArr.length - cArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Chars.lexicographicalComparator()";
        }
    }

    /* renamed from: a */
    public static int m17185a(char c) {
        return c;
    }

    /* renamed from: a */
    public static int m17184a(char c, char c2) {
        return c - c2;
    }

    /* renamed from: c */
    public static int m17181c(char[] cArr, char c, int i, int i2) {
        while (i < i2) {
            if (cArr[i] == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17180d(char[] cArr, char c, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (cArr[i3] == c) {
                return i3;
            }
        }
        return -1;
    }
}
