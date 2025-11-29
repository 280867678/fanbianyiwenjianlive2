package p063c.p118i.p195d.p207x.p208r.p209g;

import java.util.ArrayList;
import java.util.List;

/* renamed from: c.i.d.x.r.g.c */
/* loaded from: classes.dex */
final class C3002c {

    /* renamed from: a */
    private final List<C3001b> f12677a;

    /* renamed from: b */
    private final int f12678b;

    /* renamed from: c */
    private final boolean f12679c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3002c(List<C3001b> list, int i, boolean z) {
        this.f12677a = new ArrayList(list);
        this.f12678b = i;
        this.f12679c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C3001b> mo10315a() {
        return this.f12677a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo10316b() {
        return this.f12678b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo10317c(List<C3001b> list) {
        return this.f12677a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3002c)) {
            return false;
        }
        C3002c c3002c = (C3002c) obj;
        return this.f12677a.equals(c3002c.mo10315a()) && this.f12679c == c3002c.f12679c;
    }

    public int hashCode() {
        return this.f12677a.hashCode() ^ Boolean.valueOf(this.f12679c).hashCode();
    }

    public String toString() {
        return "{ " + this.f12677a + " }";
    }
}
