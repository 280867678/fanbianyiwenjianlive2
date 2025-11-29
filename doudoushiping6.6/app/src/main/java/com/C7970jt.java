package com;

/* compiled from: ۖۢۢۢۖۖۖۢۢۢۖۖۢۖۢۖۢۖۖۢۖۢۢۢۖۖۖۢۢۢ */
/* renamed from: com.jt */
/* loaded from: classes6.dex */
public class C7970jt<E> implements Cloneable {

    /* renamed from: e */
    public static final Object f26044e = new Object();

    /* renamed from: a */
    public boolean f26045a;

    /* renamed from: b */
    public int[] f26046b;

    /* renamed from: c */
    public Object[] f26047c;

    /* renamed from: d */
    public int f26048d;

    public C7970jt() {
        this(10);
    }

    public C7970jt(int i) {
        this.f26045a = false;
        if (i == 0) {
            this.f26046b = C5194gY.f15448a;
            this.f26047c = C5194gY.f15449b;
        } else {
            int a = C5194gY.m52369a(i);
            this.f26046b = new int[a];
            this.f26047c = new Object[a];
        }
        this.f26048d = 0;
    }

    /* renamed from: a */
    public E m43681a(int i) {
        int a = C5194gY.m52367a(this.f26046b, this.f26048d, i);
        if (a >= 0) {
            Object[] objArr = this.f26047c;
            if (objArr[a] != f26044e) {
                return (E) objArr[a];
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m43682a() {
        int i = this.f26048d;
        int[] iArr = this.f26046b;
        Object[] objArr = this.f26047c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f26044e) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f26045a = false;
        this.f26048d = i2;
    }

    /* renamed from: b */
    public int m43680b() {
        if (this.f26045a) {
            m43682a();
        }
        return this.f26048d;
    }

    /* renamed from: b */
    public int m43679b(int i) {
        if (this.f26045a) {
            m43682a();
        }
        return this.f26046b[i];
    }

    /* renamed from: c */
    public void m43678c(int i) {
        int a = C5194gY.m52367a(this.f26046b, this.f26048d, i);
        if (a >= 0) {
            Object[] objArr = this.f26047c;
            Object obj = objArr[a];
            Object obj2 = f26044e;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f26045a = true;
            }
        }
    }

    public Object clone() {
        try {
            C7970jt jtVar = (C7970jt) super.clone();
            jtVar.f26046b = (int[]) this.f26046b.clone();
            jtVar.f26047c = (Object[]) this.f26047c.clone();
            return jtVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: d */
    public E m43677d(int i) {
        if (this.f26045a) {
            m43682a();
        }
        return (E) this.f26047c[i];
    }

    public String toString() {
        if (m43680b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f26048d * 28);
        sb.append('{');
        for (int i = 0; i < this.f26048d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m43679b(i));
            sb.append('=');
            E d = m43677d(i);
            if (d != this) {
                sb.append(d);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
