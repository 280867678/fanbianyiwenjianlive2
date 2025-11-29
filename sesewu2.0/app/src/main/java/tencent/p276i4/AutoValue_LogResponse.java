package tencent.p276i4;

import tencent.p583s1.outline;

/* renamed from: tencent.i4.m */
/* loaded from: classes.dex */
public final class AutoValue_LogResponse extends LogResponse {

    /* renamed from: a */
    public final long f10584a;

    public AutoValue_LogResponse(long j) {
        this.f10584a = j;
    }

    @Override // tencent.p276i4.LogResponse
    /* renamed from: b */
    public long mo8169b() {
        return this.f10584a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof LogResponse) && this.f10584a == ((LogResponse) obj).mo8169b();
    }

    public int hashCode() {
        long j = this.f10584a;
        return ((int) (j ^ (j >>> 32))) ^ 1000003;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LogResponse{nextRequestWaitMillis=");
        T.append(this.f10584a);
        T.append("}");
        return T.toString();
    }
}
