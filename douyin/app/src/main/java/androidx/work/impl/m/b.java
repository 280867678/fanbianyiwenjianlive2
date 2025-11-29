package androidx.work.impl.m;

import androidx.annotation.NonNull;

/* compiled from: NetworkState.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f2249a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2250b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2251c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2252d;

    public b(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f2249a = z;
        this.f2250b = z2;
        this.f2251c = z3;
        this.f2252d = z4;
    }

    public boolean a() {
        return this.f2249a;
    }

    public boolean b() {
        return this.f2251c;
    }

    public boolean c() {
        return this.f2252d;
    }

    public boolean d() {
        return this.f2250b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2249a == bVar.f2249a && this.f2250b == bVar.f2250b && this.f2251c == bVar.f2251c && this.f2252d == bVar.f2252d;
    }

    public int hashCode() {
        int i = this.f2249a ? 1 : 0;
        if (this.f2250b) {
            i += 16;
        }
        if (this.f2251c) {
            i += 256;
        }
        return this.f2252d ? i + 4096 : i;
    }

    @NonNull
    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f2249a), Boolean.valueOf(this.f2250b), Boolean.valueOf(this.f2251c), Boolean.valueOf(this.f2252d));
    }
}
