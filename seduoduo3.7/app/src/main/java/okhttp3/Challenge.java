package okhttp3;

import java.util.Map;

/* loaded from: classes3.dex */
public final class Challenge {

    /* renamed from: a */
    public final String f41335a;

    /* renamed from: b */
    public final Map<String, String> f41336b;

    public boolean equals(Object obj) {
        if (obj instanceof Challenge) {
            Challenge challenge = (Challenge) obj;
            if (challenge.f41335a.equals(this.f41335a) && challenge.f41336b.equals(this.f41336b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f41335a.hashCode()) * 31) + this.f41336b.hashCode();
    }

    public String toString() {
        return this.f41335a + " authParams=" + this.f41336b;
    }
}
