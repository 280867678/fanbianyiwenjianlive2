package androidx.work.impl.p063a;

import androidx.annotation.NonNull;

/* renamed from: androidx.work.impl.a.b */
/* loaded from: classes.dex */
public class NetworkState {

    /* renamed from: a */
    private boolean f9514a;

    /* renamed from: b */
    private boolean f9515b;

    /* renamed from: c */
    private boolean f9516c;

    /* renamed from: d */
    private boolean f9517d;

    public NetworkState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f9514a = z;
        this.f9515b = z2;
        this.f9516c = z3;
        this.f9517d = z4;
    }

    /* renamed from: a */
    public boolean m34816a() {
        return this.f9514a;
    }

    /* renamed from: b */
    public boolean m34815b() {
        return this.f9515b;
    }

    /* renamed from: c */
    public boolean m34814c() {
        return this.f9516c;
    }

    /* renamed from: d */
    public boolean m34813d() {
        return this.f9517d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkState)) {
            return false;
        }
        NetworkState bVar = (NetworkState) obj;
        return this.f9514a == bVar.f9514a && this.f9515b == bVar.f9515b && this.f9516c == bVar.f9516c && this.f9517d == bVar.f9517d;
    }

    public int hashCode() {
        int i = this.f9514a ? 1 : 0;
        if (this.f9515b) {
            i += 16;
        }
        if (this.f9516c) {
            i += 256;
        }
        return this.f9517d ? i + 4096 : i;
    }

    @NonNull
    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f9514a), Boolean.valueOf(this.f9515b), Boolean.valueOf(this.f9516c), Boolean.valueOf(this.f9517d));
    }
}
