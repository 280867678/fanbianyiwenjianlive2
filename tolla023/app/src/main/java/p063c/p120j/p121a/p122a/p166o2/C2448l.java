package p063c.p120j.p121a.p122a.p166o2;

import java.util.Arrays;

/* renamed from: c.j.a.a.o2.l */
/* loaded from: classes.dex */
public final class C2448l {

    /* renamed from: a */
    public final int f10389a;

    /* renamed from: b */
    private final AbstractC2447k[] f10390b;

    /* renamed from: c */
    private int f10391c;

    public C2448l(AbstractC2447k... abstractC2447kArr) {
        this.f10390b = abstractC2447kArr;
        this.f10389a = abstractC2447kArr.length;
    }

    /* renamed from: a */
    public AbstractC2447k m18671a(int i) {
        return this.f10390b[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2448l.class == obj.getClass()) {
            return Arrays.equals(this.f10390b, ((C2448l) obj).f10390b);
        }
        return false;
    }

    public int hashCode() {
        if (this.f10391c == 0) {
            this.f10391c = 527 + Arrays.hashCode(this.f10390b);
        }
        return this.f10391c;
    }
}
