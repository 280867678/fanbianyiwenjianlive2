package androidx.work.impl.p061a;

/* renamed from: androidx.work.impl.a.b */
/* loaded from: classes.dex */
public class NetworkState {

    /* renamed from: a */
    private boolean f8118a;

    /* renamed from: b */
    private boolean f8119b;

    /* renamed from: c */
    private boolean f8120c;

    /* renamed from: d */
    private boolean f8121d;

    public NetworkState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f8118a = z;
        this.f8119b = z2;
        this.f8120c = z3;
        this.f8121d = z4;
    }

    /* renamed from: a */
    public boolean m30849a() {
        return this.f8118a;
    }

    /* renamed from: b */
    public boolean m30848b() {
        return this.f8119b;
    }

    /* renamed from: c */
    public boolean m30847c() {
        return this.f8120c;
    }

    /* renamed from: d */
    public boolean m30846d() {
        return this.f8121d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworkState bVar = (NetworkState) obj;
        return this.f8118a == bVar.f8118a && this.f8119b == bVar.f8119b && this.f8120c == bVar.f8120c && this.f8121d == bVar.f8121d;
    }

    public int hashCode() {
        int i = this.f8118a ? 1 : 0;
        if (this.f8119b) {
            i += 16;
        }
        if (this.f8120c) {
            i += 256;
        }
        return this.f8121d ? i + 4096 : i;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f8118a), Boolean.valueOf(this.f8119b), Boolean.valueOf(this.f8120c), Boolean.valueOf(this.f8121d));
    }
}
