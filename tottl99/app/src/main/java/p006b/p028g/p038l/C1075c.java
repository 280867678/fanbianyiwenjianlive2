package p006b.p028g.p038l;

/* renamed from: b.g.l.c */
/* loaded from: classes.dex */
public final class C1075c {

    /* renamed from: a */
    private final Object f5660a;

    private C1075c(Object obj) {
        this.f5660a = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C1075c m6015a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C1075c(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1075c.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f5660a;
        Object obj3 = ((C1075c) obj).f5660a;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f5660a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f5660a + "}";
    }
}
