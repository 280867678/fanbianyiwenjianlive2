package tencent.p455ns;

import java.io.Serializable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: Tuples.kt */
/* renamed from: tencent.ns.i */
/* loaded from: classes.dex */
public final class C3562i<A, B, C> implements Serializable {
    private final A first;
    private final B second;
    private final C third;

    public C3562i(A a, B b, C c) {
        this.first = a;
        this.second = b;
        this.third = c;
    }

    /* renamed from: a */
    public final A m6698a() {
        return this.first;
    }

    /* renamed from: b */
    public final B m6697b() {
        return this.second;
    }

    /* renamed from: c */
    public final C m6696c() {
        return this.third;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3562i)) {
            return false;
        }
        C3562i iVar = (C3562i) obj;
        return C5964j.m2157a(this.first, iVar.first) && C5964j.m2157a(this.second, iVar.second) && C5964j.m2157a(this.third, iVar.third);
    }

    public int hashCode() {
        A a = this.first;
        int i = 0;
        int hashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.second;
        int hashCode2 = (hashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.third;
        if (c != null) {
            i = c.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder P = outline.m3650P('(');
        P.append(this.first);
        P.append(", ");
        P.append(this.second);
        P.append(", ");
        return outline.m3655K(P, this.third, ')');
    }
}
