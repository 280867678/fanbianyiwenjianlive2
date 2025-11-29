package android.databinding;

import java.util.ArrayList;
import java.util.List;

/* compiled from: CallbackRegistry.java */
/* loaded from: classes.dex */
public class c<C, T, A> implements Cloneable {
    private List<C> a = new ArrayList();
    private long b = 0;
    private long[] c;
    private int d;
    private final a<C, T, A> e;

    /* compiled from: CallbackRegistry.java */
    /* loaded from: classes.dex */
    public static abstract class a<C, T, A> {
        public abstract void a(C c, T t, int i, A a);
    }

    public c(a<C, T, A> aVar) {
        this.e = aVar;
    }

    private void b(T t, int i, A a2) {
        a(t, i, a2, 0, Math.min(64, this.a.size()), this.b);
    }

    private void c(T t, int i, A a2) {
        int size = this.a.size();
        long[] jArr = this.c;
        int length = jArr == null ? -1 : jArr.length - 1;
        a(t, i, a2, length);
        a(t, i, a2, (length + 2) * 64, size, 0L);
    }

    public synchronized void a(T t, int i, A a2) {
        this.d++;
        c(t, i, a2);
        this.d--;
        if (this.d == 0) {
            if (this.c != null) {
                for (int length = this.c.length - 1; length >= 0; length--) {
                    long j = this.c[length];
                    if (j != 0) {
                        a((length + 1) * 64, j);
                        this.c[length] = 0;
                    }
                }
            }
            if (this.b != 0) {
                a(0, this.b);
                this.b = 0L;
            }
        }
    }

    public synchronized c<C, T, A> clone() {
        c<C, T, A> cVar;
        CloneNotSupportedException e;
        try {
            cVar = (c) super.clone();
            try {
                cVar.b = 0L;
                cVar.c = null;
                cVar.d = 0;
                cVar.a = new ArrayList();
                int size = this.a.size();
                for (int i = 0; i < size; i++) {
                    if (!a(i)) {
                        cVar.a.add(this.a.get(i));
                    }
                }
            } catch (CloneNotSupportedException e2) {
                e = e2;
                e.printStackTrace();
                return cVar;
            }
        } catch (CloneNotSupportedException e3) {
            e = e3;
            cVar = null;
        }
        return cVar;
    }

    public synchronized void b(C c) {
        if (this.d == 0) {
            this.a.remove(c);
        } else {
            int lastIndexOf = this.a.lastIndexOf(c);
            if (lastIndexOf >= 0) {
                b(lastIndexOf);
            }
        }
    }

    private void b(int i) {
        if (i < 64) {
            this.b = (1 << i) | this.b;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.c;
        if (jArr == null) {
            this.c = new long[this.a.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.a.size() / 64];
            long[] jArr3 = this.c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.c = jArr2;
        }
        long j = 1 << (i % 64);
        long[] jArr4 = this.c;
        jArr4[i2] = j | jArr4[i2];
    }

    private void a(T t, int i, A a2, int i2) {
        if (i2 < 0) {
            b(t, i, a2);
            return;
        }
        long j = this.c[i2];
        int i3 = (i2 + 1) * 64;
        int min = Math.min(this.a.size(), i3 + 64);
        a(t, i, a2, i2 - 1);
        a(t, i, a2, i3, min, j);
    }

    private void a(T t, int i, A a2, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                this.e.a(this.a.get(i2), t, i, a2);
            }
            j2 <<= 1;
            i2++;
        }
    }

    public synchronized void a(C c) {
        if (c != null) {
            int lastIndexOf = this.a.lastIndexOf(c);
            if (lastIndexOf < 0 || a(lastIndexOf)) {
                this.a.add(c);
            }
        } else {
            throw new IllegalArgumentException("callback cannot be null");
        }
    }

    private boolean a(int i) {
        int i2;
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        long[] jArr = this.c;
        if (jArr != null && (i2 = (i / 64) - 1) < jArr.length) {
            return ((1 << (i % 64)) & jArr[i2]) != 0;
        }
        return false;
    }

    private void a(int i, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = (i + 64) - 1; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.a.remove(i2);
            }
            j2 >>>= 1;
        }
    }
}
