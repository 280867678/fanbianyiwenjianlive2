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
public final class ImmutableDoubleArray implements Serializable {

    /* renamed from: a */
    public static final ImmutableDoubleArray f26254a = new ImmutableDoubleArray(new double[0]);

    /* renamed from: b */
    public final double[] f26255b;

    /* renamed from: c */
    public final transient int f26256c;

    /* renamed from: d */
    public final int f26257d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class AsList extends AbstractList<Double> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final ImmutableDoubleArray f26258a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.f26258a.equals(((AsList) obj).f26258a);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i = this.f26258a.f26256c;
            for (Object obj2 : list) {
                if (obj2 instanceof Double) {
                    i++;
                    if (!ImmutableDoubleArray.m17151b(this.f26258a.f26255b[i], ((Double) obj2).doubleValue())) {
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f26258a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Double) {
                return this.f26258a.m17158a(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return this.f26258a.m17152b(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26258a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int i, int i2) {
            return this.f26258a.m17155a(i, i2).m17153b();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f26258a.toString();
        }

        public AsList(ImmutableDoubleArray immutableDoubleArray) {
            this.f26258a = immutableDoubleArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int i) {
            return Double.valueOf(this.f26258a.m17156a(i));
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder {
    }

    public ImmutableDoubleArray(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    /* renamed from: c */
    public boolean m17149c() {
        return this.f26257d == this.f26256c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableDoubleArray)) {
            return false;
        }
        ImmutableDoubleArray immutableDoubleArray = (ImmutableDoubleArray) obj;
        if (length() != immutableDoubleArray.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (!m17151b(m17156a(i), immutableDoubleArray.m17156a(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.f26256c; i2 < this.f26257d; i2++) {
            i = (i * 31) + Doubles.m17176a(this.f26255b[i2]);
        }
        return i;
    }

    public int length() {
        return this.f26257d - this.f26256c;
    }

    public String toString() {
        if (m17149c()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(length() * 5);
        sb.append('[');
        sb.append(this.f26255b[this.f26256c]);
        int i = this.f26256c;
        while (true) {
            i++;
            if (i < this.f26257d) {
                sb.append(", ");
                sb.append(this.f26255b[i]);
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }

    public ImmutableDoubleArray(double[] dArr, int i, int i2) {
        this.f26255b = dArr;
        this.f26256c = i;
        this.f26257d = i2;
    }

    /* renamed from: b */
    public int m17152b(double d) {
        int i = this.f26257d;
        while (true) {
            i--;
            if (i < this.f26256c) {
                return -1;
            }
            if (m17151b(this.f26255b[i], d)) {
                return i - this.f26256c;
            }
        }
    }

    /* renamed from: a */
    public double m17156a(int i) {
        Preconditions.m19038a(i, length());
        return this.f26255b[this.f26256c + i];
    }

    /* renamed from: a */
    public int m17158a(double d) {
        for (int i = this.f26256c; i < this.f26257d; i++) {
            if (m17151b(this.f26255b[i], d)) {
                return i - this.f26256c;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public List<Double> m17153b() {
        return new AsList();
    }

    /* renamed from: b */
    public static boolean m17151b(double d, double d2) {
        return Double.doubleToLongBits(d) == Double.doubleToLongBits(d2);
    }

    /* renamed from: a */
    public ImmutableDoubleArray m17155a(int i, int i2) {
        Preconditions.m19021b(i, i2, length());
        if (i == i2) {
            return f26254a;
        }
        double[] dArr = this.f26255b;
        int i3 = this.f26256c;
        return new ImmutableDoubleArray(dArr, i + i3, i3 + i2);
    }
}
