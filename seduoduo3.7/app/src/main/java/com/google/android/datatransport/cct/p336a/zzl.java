package com.google.android.datatransport.cct.p336a;

/* renamed from: com.google.android.datatransport.cct.a.zzl */
/* loaded from: classes.dex */
public final class zzl extends zzs {

    /* renamed from: a */
    public final long f13370a;

    public zzl(long j) {
        this.f13370a = j;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzs
    /* renamed from: a */
    public long mo31112a() {
        return this.f13370a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzs) && this.f13370a == ((zzs) obj).mo31112a();
    }

    public int hashCode() {
        long j = this.f13370a;
        return 1000003 ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f13370a + "}";
    }
}
