package p006b.p028g.p038l;

/* renamed from: b.g.l.c */
/* loaded from: classes.dex */
public final class C1101c {

    /* renamed from: a */
    private final Object f5651a;

    private C1101c(Object obj) {
        this.f5651a = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C1101c m22855a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C1101c(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1101c.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f5651a;
        Object obj3 = ((C1101c) obj).f5651a;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f5651a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f5651a + "}";
    }
}
