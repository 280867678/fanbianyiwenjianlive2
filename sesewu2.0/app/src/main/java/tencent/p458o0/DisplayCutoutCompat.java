package tencent.p458o0;

import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.o0.d */
/* loaded from: classes.dex */
public final class DisplayCutoutCompat {

    /* renamed from: a */
    public final Object f15268a;

    public DisplayCutoutCompat(Object obj) {
        this.f15268a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DisplayCutoutCompat.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f15268a, ((DisplayCutoutCompat) obj).f15268a);
    }

    public int hashCode() {
        Object obj = this.f15268a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DisplayCutoutCompat{");
        T.append(this.f15268a);
        T.append("}");
        return T.toString();
    }
}
