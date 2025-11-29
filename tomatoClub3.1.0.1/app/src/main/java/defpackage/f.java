package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: f  reason: default package */
/* loaded from: classes.dex */
public class f {
    private String a;
    private String[] b;

    public f(String str, String... strArr) {
        this.a = str;
        this.b = strArr;
    }

    public String a() {
        return this.a;
    }

    public String[] b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Objects.equals(this.a, fVar.a) && Arrays.equals(this.b, fVar.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 47) + Arrays.hashCode(this.b);
    }
}
