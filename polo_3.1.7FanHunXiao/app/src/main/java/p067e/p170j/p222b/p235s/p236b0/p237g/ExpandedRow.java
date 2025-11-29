package p067e.p170j.p222b.p235s.p236b0.p237g;

import java.util.ArrayList;
import java.util.List;

/* renamed from: e.j.b.s.b0.g.c */
/* loaded from: classes.dex */
public final class ExpandedRow {

    /* renamed from: a */
    public final List<ExpandedPair> f16820a;

    /* renamed from: b */
    public final int f16821b;

    /* renamed from: c */
    public final boolean f16822c;

    public ExpandedRow(List<ExpandedPair> list, int i, boolean z) {
        this.f16820a = new ArrayList(list);
        this.f16821b = i;
        this.f16822c = z;
    }

    /* renamed from: a */
    public List<ExpandedPair> m5576a() {
        return this.f16820a;
    }

    /* renamed from: b */
    public int m5574b() {
        return this.f16821b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedRow)) {
            return false;
        }
        ExpandedRow cVar = (ExpandedRow) obj;
        return this.f16820a.equals(cVar.m5576a()) && this.f16822c == cVar.f16822c;
    }

    public int hashCode() {
        return this.f16820a.hashCode() ^ Boolean.valueOf(this.f16822c).hashCode();
    }

    public String toString() {
        return "{ " + this.f16820a + " }";
    }

    /* renamed from: a */
    public boolean m5575a(List<ExpandedPair> list) {
        return this.f16820a.equals(list);
    }
}
