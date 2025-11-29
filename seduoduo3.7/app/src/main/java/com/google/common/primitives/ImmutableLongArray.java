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
public final class ImmutableLongArray implements Serializable {

    /* renamed from: a */
    public static final ImmutableLongArray f26264a = new ImmutableLongArray(new long[0]);

    /* renamed from: b */
    public final long[] f26265b;

    /* renamed from: c */
    public final transient int f26266c;

    /* renamed from: d */
    public final int f26267d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final ImmutableLongArray f26268a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.f26268a.equals(((AsList) obj).f26268a);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i = this.f26268a.f26266c;
            for (Object obj2 : list) {
                if (obj2 instanceof Long) {
                    i++;
                    if (this.f26268a.f26265b[i] != ((Long) obj2).longValue()) {
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f26268a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Long) {
                return this.f26268a.m17138a(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return this.f26268a.m17135b(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26268a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int i, int i2) {
            return this.f26268a.m17139a(i, i2).m17136b();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f26268a.toString();
        }

        public AsList(ImmutableLongArray immutableLongArray) {
            this.f26268a = immutableLongArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int i) {
            return Long.valueOf(this.f26268a.m17140a(i));
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder {
    }

    public ImmutableLongArray(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    /* renamed from: c */
    public boolean m17133c() {
        return this.f26267d == this.f26266c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
        if (length() != immutableLongArray.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (m17140a(i) != immutableLongArray.m17140a(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.f26266c; i2 < this.f26267d; i2++) {
            i = (i * 31) + Longs.m17114a(this.f26265b[i2]);
        }
        return i;
    }

    public int length() {
        return this.f26267d - this.f26266c;
    }

    public String toString() {
        if (m17133c()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(length() * 5);
        sb.append('[');
        sb.append(this.f26265b[this.f26266c]);
        int i = this.f26266c;
        while (true) {
            i++;
            if (i < this.f26267d) {
                sb.append(", ");
                sb.append(this.f26265b[i]);
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }

    public ImmutableLongArray(long[] jArr, int i, int i2) {
        this.f26265b = jArr;
        this.f26266c = i;
        this.f26267d = i2;
    }

    /* renamed from: a */
    public long m17140a(int i) {
        Preconditions.m19038a(i, length());
        return this.f26265b[this.f26266c + i];
    }

    /* renamed from: b */
    public int m17135b(long j) {
        int i = this.f26267d;
        while (true) {
            i--;
            int i2 = this.f26266c;
            if (i < i2) {
                return -1;
            }
            if (this.f26265b[i] == j) {
                return i - i2;
            }
        }
    }

    /* renamed from: a */
    public int m17138a(long j) {
        for (int i = this.f26266c; i < this.f26267d; i++) {
            if (this.f26265b[i] == j) {
                return i - this.f26266c;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public List<Long> m17136b() {
        return new AsList();
    }

    /* renamed from: a */
    public ImmutableLongArray m17139a(int i, int i2) {
        Preconditions.m19021b(i, i2, length());
        if (i == i2) {
            return f26264a;
        }
        long[] jArr = this.f26265b;
        int i3 = this.f26266c;
        return new ImmutableLongArray(jArr, i + i3, i3 + i2);
    }
}
