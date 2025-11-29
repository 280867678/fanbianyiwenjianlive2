package tencent.p189fa;

import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.fa.f */
/* loaded from: classes.dex */
public final class AutoValue_HeartBeatResult extends HeartBeatResult {

    /* renamed from: a */
    public final String f9177a;

    /* renamed from: b */
    public final List<String> f9178b;

    public AutoValue_HeartBeatResult(String str, List<String> list) {
        Objects.requireNonNull(str, "Null userAgent");
        this.f9177a = str;
        Objects.requireNonNull(list, "Null usedDates");
        this.f9178b = list;
    }

    @Override // tencent.p189fa.HeartBeatResult
    /* renamed from: a */
    public List<String> mo8592a() {
        return this.f9178b;
    }

    @Override // tencent.p189fa.HeartBeatResult
    /* renamed from: b */
    public String mo8591b() {
        return this.f9177a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeartBeatResult)) {
            return false;
        }
        HeartBeatResult mVar = (HeartBeatResult) obj;
        return this.f9177a.equals(mVar.mo8591b()) && this.f9178b.equals(mVar.mo8592a());
    }

    public int hashCode() {
        return ((this.f9177a.hashCode() ^ 1000003) * 1000003) ^ this.f9178b.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HeartBeatResult{userAgent=");
        T.append(this.f9177a);
        T.append(", usedDates=");
        T.append(this.f9178b);
        T.append("}");
        return T.toString();
    }
}
