package android.databinding;

import java.util.ArrayList;
import java.util.List;

/* renamed from: android.databinding.i */
/* loaded from: classes3.dex */
public class C0175i<C, T, A> implements Cloneable {

    /* renamed from: a */
    private static final String f196a = "CallbackRegistry";

    /* renamed from: b */
    private List<C> f197b = new ArrayList();

    /* renamed from: c */
    private long f198c = 0;

    /* renamed from: d */
    private long[] f199d;

    /* renamed from: e */
    private int f200e;

    /* renamed from: f */
    private final AbstractC0176a<C, T, A> f201f;

    /* renamed from: android.databinding.i$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0176a<C, T, A> {
        /* renamed from: a */
        public abstract void mo72245a(C c, T t, int i, A a);
    }

    public C0175i(AbstractC0176a<C, T, A> aVar) {
        this.f201f = aVar;
    }

    /* renamed from: a */
    public synchronized void mo72265a(T t, int i, A a) {
        this.f200e++;
        m72295c(t, i, a);
        this.f200e--;
        if (this.f200e == 0) {
            if (this.f199d != null) {
                for (int length = this.f199d.length - 1; length >= 0; length--) {
                    long j = this.f199d[length];
                    if (j != 0) {
                        m72305a((length + 1) * 64, j);
                        this.f199d[length] = 0;
                    }
                }
            }
            if (this.f198c != 0) {
                m72305a(0, this.f198c);
                this.f198c = 0L;
            }
        }
    }

    /* renamed from: b */
    private void m72297b(T t, int i, A a) {
        m72302a(t, i, a, 0, Math.min(64, this.f197b.size()), this.f198c);
    }

    /* renamed from: c */
    private void m72295c(T t, int i, A a) {
        int size = this.f197b.size();
        long[] jArr = this.f199d;
        int length = jArr == null ? -1 : jArr.length - 1;
        m72303a(t, i, a, length);
        m72302a(t, i, a, (length + 2) * 64, size, 0L);
    }

    /* renamed from: a */
    private void m72303a(T t, int i, A a, int i2) {
        if (i2 < 0) {
            m72297b(t, i, a);
            return;
        }
        long j = this.f199d[i2];
        int i3 = (i2 + 1) * 64;
        int min = Math.min(this.f197b.size(), i3 + 64);
        m72303a(t, i, a, i2 - 1);
        m72302a(t, i, a, i3, min, j);
    }

    /* renamed from: a */
    private void m72302a(T t, int i, A a, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                this.f201f.mo72245a(this.f197b.get(i2), t, i, a);
            }
            j2 <<= 1;
            i2++;
        }
    }

    /* renamed from: a */
    public synchronized void m72304a(C c) {
        if (c != null) {
            int lastIndexOf = this.f197b.lastIndexOf(c);
            if (lastIndexOf < 0 || m72306a(lastIndexOf)) {
                this.f197b.add(c);
            }
        } else {
            throw new IllegalArgumentException("callback cannot be null");
        }
    }

    /* renamed from: a */
    private boolean m72306a(int i) {
        int i2;
        if (i < 64) {
            return ((1 << i) & this.f198c) != 0;
        }
        long[] jArr = this.f199d;
        if (jArr != null && (i2 = (i / 64) - 1) < jArr.length) {
            return ((1 << (i % 64)) & jArr[i2]) != 0;
        }
        return false;
    }

    /* renamed from: a */
    private void m72305a(int i, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = (i + 64) - 1; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.f197b.remove(i2);
            }
            j2 >>>= 1;
        }
    }

    /* renamed from: b */
    public synchronized void m72298b(C c) {
        if (this.f200e == 0) {
            this.f197b.remove(c);
        } else {
            int lastIndexOf = this.f197b.lastIndexOf(c);
            if (lastIndexOf >= 0) {
                m72299b(lastIndexOf);
            }
        }
    }

    /* renamed from: b */
    private void m72299b(int i) {
        if (i < 64) {
            this.f198c = (1 << i) | this.f198c;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.f199d;
        if (jArr == null) {
            this.f199d = new long[this.f197b.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.f197b.size() / 64];
            long[] jArr3 = this.f199d;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f199d = jArr2;
        }
        long j = 1 << (i % 64);
        long[] jArr4 = this.f199d;
        jArr4[i2] = j | jArr4[i2];
    }

    /* renamed from: a */
    public synchronized ArrayList<C> m72307a() {
        ArrayList<C> arrayList;
        arrayList = new ArrayList<>(this.f197b.size());
        int size = this.f197b.size();
        for (int i = 0; i < size; i++) {
            if (!m72306a(i)) {
                arrayList.add(this.f197b.get(i));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized void m72301a(List<C> list) {
        list.clear();
        int size = this.f197b.size();
        for (int i = 0; i < size; i++) {
            if (!m72306a(i)) {
                list.add(this.f197b.get(i));
            }
        }
    }

    /* renamed from: b */
    public synchronized boolean m72300b() {
        if (this.f197b.isEmpty()) {
            return true;
        }
        if (this.f200e == 0) {
            return false;
        }
        int size = this.f197b.size();
        for (int i = 0; i < size; i++) {
            if (!m72306a(i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public synchronized void m72296c() {
        if (this.f200e == 0) {
            this.f197b.clear();
        } else if (!this.f197b.isEmpty()) {
            for (int size = this.f197b.size() - 1; size >= 0; size--) {
                m72299b(size);
            }
        }
    }

    /* renamed from: d */
    public synchronized C0175i<C, T, A> clone() {
        C0175i<C, T, A> iVar;
        CloneNotSupportedException e;
        try {
            iVar = (C0175i) super.clone();
            try {
                iVar.f198c = 0L;
                iVar.f199d = null;
                iVar.f200e = 0;
                iVar.f197b = new ArrayList();
                int size = this.f197b.size();
                for (int i = 0; i < size; i++) {
                    if (!m72306a(i)) {
                        iVar.f197b.add(this.f197b.get(i));
                    }
                }
            } catch (CloneNotSupportedException e2) {
                e = e2;
                e.printStackTrace();
                return iVar;
            }
        } catch (CloneNotSupportedException e3) {
            e = e3;
            iVar = null;
        }
        return iVar;
    }
}
