package tencent.p312j9;

import com.umeng.analytics.pro.UContent;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.j9.v */
/* loaded from: classes.dex */
public final class Dependency {

    /* renamed from: a */
    public final Class<?> f11729a;

    /* renamed from: b */
    public final int f11730b;

    /* renamed from: c */
    public final int f11731c;

    public Dependency(Class<?> cls, int i, int i2) {
        Objects.requireNonNull(cls, "Null dependency anInterface.");
        this.f11729a = cls;
        this.f11730b = i;
        this.f11731c = i2;
    }

    /* renamed from: a */
    public boolean m7743a() {
        return this.f11730b == 2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Dependency)) {
            return false;
        }
        Dependency vVar = (Dependency) obj;
        return this.f11729a == vVar.f11729a && this.f11730b == vVar.f11730b && this.f11731c == vVar.f11731c;
    }

    public int hashCode() {
        return ((((this.f11729a.hashCode() ^ 1000003) * 1000003) ^ this.f11730b) * 1000003) ^ this.f11731c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f11729a);
        sb.append(", type=");
        int i = this.f11730b;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        int i2 = this.f11731c;
        if (i2 == 0) {
            str = "direct";
        } else if (i2 == 1) {
            str = UContent.f3479L;
        } else if (i2 == 2) {
            str = "deferred";
        } else {
            throw new AssertionError(outline.m3595w("Unsupported injection: ", i2));
        }
        return outline.m3653M(sb, str, "}");
    }
}
