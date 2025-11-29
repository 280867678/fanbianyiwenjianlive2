package tencent.p330jr;

import java.util.Objects;

/* renamed from: tencent.jr.a */
/* loaded from: classes.dex */
public class BarBackground {

    /* renamed from: a */
    public int f12014a;

    /* renamed from: b */
    public int f12015b;

    /* renamed from: c */
    public int f12016c;

    /* renamed from: a */
    public void m7692a() {
        this.f12014a = -16777217;
        this.f12015b = -1;
        this.f12016c = -1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BarBackground)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        BarBackground aVar = (BarBackground) obj;
        return this.f12014a == aVar.f12014a && this.f12015b == aVar.f12015b && this.f12016c == aVar.f12016c;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f12014a), Integer.valueOf(this.f12015b), Integer.valueOf(this.f12016c));
    }
}
