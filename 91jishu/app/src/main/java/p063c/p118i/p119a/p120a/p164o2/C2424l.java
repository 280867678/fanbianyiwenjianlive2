package p063c.p118i.p119a.p120a.p164o2;

import java.util.Arrays;

/* renamed from: c.i.a.a.o2.l */
/* loaded from: classes.dex */
public final class C2424l {

    /* renamed from: a */
    public final int f10361a;

    /* renamed from: b */
    private final AbstractC2423k[] f10362b;

    /* renamed from: c */
    private int f10363c;

    public C2424l(AbstractC2423k... abstractC2423kArr) {
        this.f10362b = abstractC2423kArr;
        this.f10361a = abstractC2423kArr.length;
    }

    /* renamed from: a */
    public AbstractC2423k m17664a(int i) {
        return this.f10362b[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2424l.class == obj.getClass()) {
            return Arrays.equals(this.f10362b, ((C2424l) obj).f10362b);
        }
        return false;
    }

    public int hashCode() {
        if (this.f10363c == 0) {
            this.f10363c = 527 + Arrays.hashCode(this.f10362b);
        }
        return this.f10363c;
    }
}
