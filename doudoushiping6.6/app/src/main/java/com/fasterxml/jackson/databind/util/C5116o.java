package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;
import java.util.List;

/* renamed from: com.fasterxml.jackson.databind.util.o */
/* loaded from: classes3.dex */
public final class C5116o {

    /* renamed from: a */
    private static final int f15080a = 16384;

    /* renamed from: b */
    private static final int f15081b = 262144;

    /* renamed from: c */
    private C5114m<Object[]> f15082c;

    /* renamed from: d */
    private C5114m<Object[]> f15083d;

    /* renamed from: e */
    private int f15084e;

    /* renamed from: f */
    private Object[] f15085f;

    /* renamed from: a */
    public Object[] m52713a() {
        m52704d();
        Object[] objArr = this.f15085f;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.f15085f = objArr2;
        return objArr2;
    }

    /* renamed from: a */
    public Object[] m52710a(Object[] objArr, int i) {
        m52704d();
        Object[] objArr2 = this.f15085f;
        if (objArr2 == null || objArr2.length < i) {
            this.f15085f = new Object[Math.max(12, i)];
        }
        System.arraycopy(objArr, 0, this.f15085f, 0, i);
        return this.f15085f;
    }

    /* renamed from: a */
    public Object[] m52711a(Object[] objArr) {
        C5114m<Object[]> mVar = new C5114m<>(objArr, null);
        if (this.f15082c == null) {
            this.f15083d = mVar;
            this.f15082c = mVar;
        } else {
            this.f15083d.m52716a(mVar);
            this.f15083d = mVar;
        }
        int length = objArr.length;
        this.f15084e += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    /* renamed from: b */
    public Object[] m52706b(Object[] objArr, int i) {
        int i2 = this.f15084e + i;
        Object[] objArr2 = new Object[i2];
        m52712a(objArr2, i2, objArr, i);
        m52704d();
        return objArr2;
    }

    /* renamed from: a */
    public <T> T[] m52709a(Object[] objArr, int i, Class<T> cls) {
        int i2 = this.f15084e + i;
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i2));
        m52712a(tArr, i2, objArr, i);
        m52704d();
        return tArr;
    }

    /* renamed from: a */
    public void m52708a(Object[] objArr, int i, List<Object> list) {
        int i2;
        C5114m<Object[]> mVar = this.f15082c;
        while (true) {
            i2 = 0;
            if (mVar != null) {
                Object[] b = mVar.m52714b();
                int length = b.length;
                while (i2 < length) {
                    list.add(b[i2]);
                    i2++;
                }
                mVar = mVar.m52717a();
            }
        }
        while (i2 < i) {
            list.add(objArr[i2]);
            i2++;
        }
        m52704d();
    }

    /* renamed from: b */
    public int m52707b() {
        Object[] objArr = this.f15085f;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    /* renamed from: c */
    public int m52705c() {
        return this.f15084e;
    }

    /* renamed from: d */
    protected void m52704d() {
        C5114m<Object[]> mVar = this.f15083d;
        if (mVar != null) {
            this.f15085f = mVar.m52714b();
        }
        this.f15083d = null;
        this.f15082c = null;
        this.f15084e = 0;
    }

    /* renamed from: a */
    protected final void m52712a(Object obj, int i, Object[] objArr, int i2) {
        int i3 = 0;
        for (C5114m<Object[]> mVar = this.f15082c; mVar != null; mVar = mVar.m52717a()) {
            Object[] b = mVar.m52714b();
            int length = b.length;
            System.arraycopy(b, 0, obj, i3, length);
            i3 += length;
        }
        System.arraycopy(objArr, 0, obj, i3, i2);
        int i4 = i3 + i2;
        if (i4 != i) {
            throw new IllegalStateException("Should have gotten " + i + " entries, got " + i4);
        }
    }
}
