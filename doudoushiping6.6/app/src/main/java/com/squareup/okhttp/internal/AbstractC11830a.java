package com.squareup.okhttp.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.squareup.okhttp.internal.a */
/* loaded from: classes5.dex */
public interface AbstractC11830a {
    /* renamed from: a */
    void mo32646a();

    /* renamed from: a */
    void mo32645a(int i);

    /* renamed from: b */
    void mo32642b(int i);

    /* renamed from: c */
    boolean mo32641c(int i);

    /* renamed from: d */
    void mo32640d(int i);

    /* renamed from: com.squareup.okhttp.internal.a$a */
    /* loaded from: classes5.dex */
    public static final class C11832a implements AbstractC11830a {

        /* renamed from: a */
        long f40172a = 0;

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: a */
        public void mo32646a() {
            this.f40172a = 0L;
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: a */
        public void mo32645a(int i) {
            this.f40172a |= 1 << m32647e(i);
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: b */
        public void mo32642b(int i) {
            this.f40172a ^= 1 << m32647e(i);
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: c */
        public boolean mo32641c(int i) {
            return ((this.f40172a >> m32647e(i)) & 1) == 1;
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: d */
        public void mo32640d(int i) {
            this.f40172a <<= m32647e(i);
        }

        public String toString() {
            return Long.toBinaryString(this.f40172a);
        }

        /* renamed from: b */
        public AbstractC11830a m32649b() {
            return new C11833b(this);
        }

        /* renamed from: e */
        private static int m32647e(int i) {
            if (i >= 0 && i <= 63) {
                return i;
            }
            throw new IllegalArgumentException(String.format("input must be between 0 and 63: %s", Integer.valueOf(i)));
        }
    }

    /* renamed from: com.squareup.okhttp.internal.a$b */
    /* loaded from: classes5.dex */
    public static final class C11833b implements AbstractC11830a {

        /* renamed from: a */
        long[] f40173a;

        /* renamed from: b */
        private int f40174b;

        public C11833b() {
            this.f40173a = new long[1];
        }

        private C11833b(C11832a aVar) {
            this.f40173a = new long[]{aVar.f40172a, 0};
        }

        /* renamed from: e */
        private void m32639e(int i) {
            long[] jArr = new long[i];
            long[] jArr2 = this.f40173a;
            if (jArr2 != null) {
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            }
            this.f40173a = jArr;
        }

        /* renamed from: f */
        private int m32638f(int i) {
            int i2 = (i + this.f40174b) / 64;
            if (i2 > this.f40173a.length - 1) {
                m32639e(i2 + 1);
            }
            return i2;
        }

        /* renamed from: g */
        private int m32637g(int i) {
            return (i + this.f40174b) % 64;
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: a */
        public void mo32646a() {
            Arrays.fill(this.f40173a, 0L);
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: a */
        public void mo32645a(int i) {
            m32636h(i);
            int f = m32638f(i);
            long[] jArr = this.f40173a;
            jArr[f] = jArr[f] | (1 << m32637g(i));
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: b */
        public void mo32642b(int i) {
            m32636h(i);
            int f = m32638f(i);
            long[] jArr = this.f40173a;
            jArr[f] = jArr[f] ^ (1 << m32637g(i));
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: c */
        public boolean mo32641c(int i) {
            m32636h(i);
            return (this.f40173a[m32638f(i)] & (1 << m32637g(i))) != 0;
        }

        @Override // com.squareup.okhttp.internal.AbstractC11830a
        /* renamed from: d */
        public void mo32640d(int i) {
            this.f40174b -= m32636h(i);
            int i2 = this.f40174b;
            if (i2 < 0) {
                int i3 = (i2 / (-64)) + 1;
                long[] jArr = this.f40173a;
                long[] jArr2 = new long[jArr.length + i3];
                System.arraycopy(jArr, 0, jArr2, i3, jArr.length);
                this.f40173a = jArr2;
                this.f40174b = (this.f40174b % 64) + 64;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            List<Integer> b = m32643b();
            int size = b.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(b.get(i));
            }
            sb.append('}');
            return sb.toString();
        }

        /* renamed from: b */
        List<Integer> m32643b() {
            ArrayList arrayList = new ArrayList();
            int length = (this.f40173a.length * 64) - this.f40174b;
            for (int i = 0; i < length; i++) {
                if (mo32641c(i)) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            return arrayList;
        }

        /* renamed from: h */
        private static int m32636h(int i) {
            if (i >= 0) {
                return i;
            }
            throw new IllegalArgumentException(String.format("input must be a positive number: %s", Integer.valueOf(i)));
        }
    }
}
