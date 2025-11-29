package p006b.p028g.p038l;

/* renamed from: b.g.l.c */
/* loaded from: classes.dex */
public final class C1093c {

    /* renamed from: a */
    private final Object f5666a;

    private C1093c(Object obj) {
        this.f5666a = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C1093c m21810a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C1093c(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1093c.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f5666a;
        Object obj3 = ((C1093c) obj).f5666a;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f5666a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f5666a + "}";
    }
}
