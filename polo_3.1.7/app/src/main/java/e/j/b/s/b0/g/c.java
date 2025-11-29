package e.j.b.s.b0.g;

import java.util.ArrayList;
import java.util.List;

/* compiled from: ExpandedRow.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final List<b> f11186a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11187b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f11188c;

    public c(List<b> list, int i2, boolean z) {
        this.f11186a = new ArrayList(list);
        this.f11187b = i2;
        this.f11188c = z;
    }

    public List<b> a() {
        return this.f11186a;
    }

    public int b() {
        return this.f11187b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f11186a.equals(cVar.a()) && this.f11188c == cVar.f11188c;
    }

    public int hashCode() {
        return this.f11186a.hashCode() ^ Boolean.valueOf(this.f11188c).hashCode();
    }

    public String toString() {
        return "{ " + this.f11186a + " }";
    }

    public boolean a(List<b> list) {
        return this.f11186a.equals(list);
    }
}
