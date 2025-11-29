package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class ImmutableIntArray implements Serializable {

    /* renamed from: a */
    public static final ImmutableIntArray f26259a = new ImmutableIntArray(new int[0]);

    /* renamed from: b */
    public final int[] f26260b;

    /* renamed from: c */
    public final transient int f26261c;

    /* renamed from: d */
    public final int f26262d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final ImmutableIntArray f26263a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.f26263a.equals(((AsList) obj).f26263a);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i = this.f26263a.f26261c;
            for (Object obj2 : list) {
                if (obj2 instanceof Integer) {
                    i++;
                    if (this.f26263a.f26260b[i] != ((Integer) obj2).intValue()) {
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f26263a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.f26263a.m17144b(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.f26263a.m17141c(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26263a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i, int i2) {
            return this.f26263a.m17147a(i, i2).m17145b();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f26263a.toString();
        }

        public AsList(ImmutableIntArray immutableIntArray) {
            this.f26263a = immutableIntArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i) {
            return Integer.valueOf(this.f26263a.m17148a(i));
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder {
    }

    public ImmutableIntArray(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    /* renamed from: c */
    public boolean m17142c() {
        return this.f26262d == this.f26261c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
        if (length() != immutableIntArray.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (m17148a(i) != immutableIntArray.m17148a(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.f26261c; i2 < this.f26262d; i2++) {
            int i3 = this.f26260b[i2];
            Ints.m17131a(i3);
            i = (i * 31) + i3;
        }
        return i;
    }

    public int length() {
        return this.f26262d - this.f26261c;
    }

    public String toString() {
        if (m17142c()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(length() * 5);
        sb.append('[');
        sb.append(this.f26260b[this.f26261c]);
        int i = this.f26261c;
        while (true) {
            i++;
            if (i < this.f26262d) {
                sb.append(", ");
                sb.append(this.f26260b[i]);
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }

    public ImmutableIntArray(int[] iArr, int i, int i2) {
        this.f26260b = iArr;
        this.f26261c = i;
        this.f26262d = i2;
    }

    /* renamed from: a */
    public int m17148a(int i) {
        Preconditions.m19038a(i, length());
        return this.f26260b[this.f26261c + i];
    }

    /* renamed from: b */
    public int m17144b(int i) {
        for (int i2 = this.f26261c; i2 < this.f26262d; i2++) {
            if (this.f26260b[i2] == i) {
                return i2 - this.f26261c;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public int m17141c(int i) {
        int i2 = this.f26262d;
        while (true) {
            i2--;
            int i3 = this.f26261c;
            if (i2 < i3) {
                return -1;
            }
            if (this.f26260b[i2] == i) {
                return i2 - i3;
            }
        }
    }

    /* renamed from: a */
    public ImmutableIntArray m17147a(int i, int i2) {
        Preconditions.m19021b(i, i2, length());
        if (i == i2) {
            return f26259a;
        }
        int[] iArr = this.f26260b;
        int i3 = this.f26261c;
        return new ImmutableIntArray(iArr, i + i3, i3 + i2);
    }

    /* renamed from: b */
    public List<Integer> m17145b() {
        return new AsList();
    }
}
