package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class WorkInfo {
    @NonNull

    /* renamed from: a */
    private UUID f8034a;
    @NonNull

    /* renamed from: b */
    private State f8035b;
    @NonNull

    /* renamed from: c */
    private Data f8036c;
    @NonNull

    /* renamed from: d */
    private Set<String> f8037d;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkInfo(@NonNull UUID uuid, @NonNull State state, @NonNull Data dVar, @NonNull List<String> list) {
        this.f8034a = uuid;
        this.f8035b = state;
        this.f8036c = dVar;
        this.f8037d = new HashSet(list);
    }

    @NonNull
    /* renamed from: a */
    public UUID m30999a() {
        return this.f8034a;
    }

    @NonNull
    /* renamed from: b */
    public State m30998b() {
        return this.f8035b;
    }

    @NonNull
    /* renamed from: c */
    public Data m30997c() {
        return this.f8036c;
    }

    @NonNull
    /* renamed from: d */
    public Set<String> m30996d() {
        return this.f8037d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        UUID uuid = this.f8034a;
        if (uuid == null ? workInfo.f8034a != null : !uuid.equals(workInfo.f8034a)) {
            return false;
        }
        if (this.f8035b != workInfo.f8035b) {
            return false;
        }
        Data dVar = this.f8036c;
        if (dVar == null ? workInfo.f8036c != null : !dVar.equals(workInfo.f8036c)) {
            return false;
        }
        Set<String> set = this.f8037d;
        return set != null ? set.equals(workInfo.f8037d) : workInfo.f8037d == null;
    }

    public int hashCode() {
        UUID uuid = this.f8034a;
        int i = 0;
        int hashCode = (uuid != null ? uuid.hashCode() : 0) * 31;
        State state = this.f8035b;
        int hashCode2 = (hashCode + (state != null ? state.hashCode() : 0)) * 31;
        Data dVar = this.f8036c;
        int hashCode3 = (hashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        Set<String> set = this.f8037d;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f8034a + "', mState=" + this.f8035b + ", mOutputData=" + this.f8036c + ", mTags=" + this.f8037d + '}';
    }

    /* loaded from: classes.dex */
    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }
}
