package p063c.p118i.p119a.p120a.p164o2;

import java.util.Arrays;

/* renamed from: c.i.a.a.o2.l */
/* loaded from: classes.dex */
public final class C2406l {

    /* renamed from: a */
    public final int f10355a;

    /* renamed from: b */
    private final AbstractC2405k[] f10356b;

    /* renamed from: c */
    private int f10357c;

    public C2406l(AbstractC2405k... abstractC2405kArr) {
        this.f10356b = abstractC2405kArr;
        this.f10355a = abstractC2405kArr.length;
    }

    /* renamed from: a */
    public AbstractC2405k mo8815a(int i) {
        return this.f10356b[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2406l.class == obj.getClass()) {
            return Arrays.equals(this.f10356b, ((C2406l) obj).f10356b);
        }
        return false;
    }

    public int hashCode() {
        if (this.f10357c == 0) {
            this.f10357c = 527 + Arrays.hashCode(this.f10356b);
        }
        return this.f10357c;
    }
}
