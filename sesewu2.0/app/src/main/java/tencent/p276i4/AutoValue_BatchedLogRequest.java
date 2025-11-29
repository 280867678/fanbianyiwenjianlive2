package tencent.p276i4;

import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.i4.i */
/* loaded from: classes.dex */
public final class AutoValue_BatchedLogRequest extends BatchedLogRequest {

    /* renamed from: a */
    public final List<LogRequest> f10560a;

    public AutoValue_BatchedLogRequest(List<LogRequest> list) {
        Objects.requireNonNull(list, "Null logRequests");
        this.f10560a = list;
    }

    @Override // tencent.p276i4.BatchedLogRequest
    /* renamed from: a */
    public List<LogRequest> mo8187a() {
        return this.f10560a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BatchedLogRequest) {
            return this.f10560a.equals(((BatchedLogRequest) obj).mo8187a());
        }
        return false;
    }

    public int hashCode() {
        return this.f10560a.hashCode() ^ 1000003;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BatchedLogRequest{logRequests=");
        T.append(this.f10560a);
        T.append("}");
        return T.toString();
    }
}
