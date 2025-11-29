package androidx.work;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class WorkInfo {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private UUID f2153a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private State f2154b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private d f2155c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private Set<String> f2156d;
    @NonNull
    private d e;
    private int f;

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

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkInfo(@NonNull UUID uuid, @NonNull State state, @NonNull d dVar, @NonNull List<String> list, @NonNull d dVar2, int i) {
        this.f2153a = uuid;
        this.f2154b = state;
        this.f2155c = dVar;
        this.f2156d = new HashSet(list);
        this.e = dVar2;
        this.f = i;
    }

    @NonNull
    public UUID a() {
        return this.f2153a;
    }

    @NonNull
    public d b() {
        return this.f2155c;
    }

    @NonNull
    public d c() {
        return this.e;
    }

    @IntRange(from = 0)
    public int d() {
        return this.f;
    }

    @NonNull
    public State e() {
        return this.f2154b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WorkInfo.class != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.f == workInfo.f && this.f2153a.equals(workInfo.f2153a) && this.f2154b == workInfo.f2154b && this.f2155c.equals(workInfo.f2155c) && this.f2156d.equals(workInfo.f2156d)) {
            return this.e.equals(workInfo.e);
        }
        return false;
    }

    @NonNull
    public Set<String> f() {
        return this.f2156d;
    }

    public int hashCode() {
        return (((((((((this.f2153a.hashCode() * 31) + this.f2154b.hashCode()) * 31) + this.f2155c.hashCode()) * 31) + this.f2156d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f2153a + "', mState=" + this.f2154b + ", mOutputData=" + this.f2155c + ", mTags=" + this.f2156d + ", mProgress=" + this.e + '}';
    }
}
